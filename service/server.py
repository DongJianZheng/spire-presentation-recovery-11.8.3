"""Authenticated, bounded conversion service. See service/README.md for deployment."""
import concurrent.futures
import hashlib
import hmac
import json
import logging
import os
import sqlite3
import subprocess
import threading
import time
import urllib.error
import urllib.parse
import urllib.request
import uuid
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path

CONFIG = json.loads(Path(os.environ['CONVERTER_CONFIG']).read_text(encoding='utf-8'))
ROOT = Path(CONFIG['data_dir']).resolve()
ROOT.mkdir(parents=True, exist_ok=True)
DB = ROOT / 'jobs.sqlite3'
CLIENTS = CONFIG['clients']
MAX_BYTES = int(CONFIG.get('max_upload_bytes', 50 * 1024 * 1024))
WORKERS = int(CONFIG.get('workers', 2))
QUEUE = int(CONFIG.get('queue_size', 10))
if MAX_BYTES < 1 or WORKERS < 1 or QUEUE < 0 or not CLIENTS:
    raise ValueError('invalid limits or empty clients')
for name, client in CLIENTS.items():
    if not name or len(client.get('token', '')) < 32:
        raise ValueError('client tokens must have at least 32 characters')
    for callback in client.get('callbacks', []):
        if urllib.parse.urlsplit(callback['url']).scheme != 'https' or len(callback.get('secret', '')) < 32:
            raise ValueError('callbacks require HTTPS and a secret of at least 32 characters')
if len({v['token'] for v in CLIENTS.values()}) != len(CLIENTS):
    raise ValueError('client tokens must be unique')
SLOTS = threading.BoundedSemaphore(WORKERS + QUEUE)
POOL = concurrent.futures.ThreadPoolExecutor(max_workers=WORKERS, thread_name_prefix='conversion')
CALLBACK_POOL = concurrent.futures.ThreadPoolExecutor(max_workers=2, thread_name_prefix='callback')
logging.basicConfig(level=logging.INFO, format='%(asctime)s %(levelname)s %(message)s')


def database():
    connection = sqlite3.connect(DB, timeout=30)
    connection.row_factory = sqlite3.Row
    return connection


with database() as db:
    db.execute('CREATE TABLE IF NOT EXISTS jobs (id TEXT PRIMARY KEY, owner TEXT NOT NULL, format TEXT NOT NULL, '
               'status TEXT NOT NULL, created REAL NOT NULL, updated REAL NOT NULL, error TEXT)')
    db.execute("UPDATE jobs SET status='failed', error='service restarted', updated=? "
               "WHERE status IN ('queued','running')", (time.time(),))


def update(job_id, status, error=None):
    with database() as db:
        db.execute('UPDATE jobs SET status=?, error=?, updated=? WHERE id=?', (status, error, time.time(), job_id))


def notify(job_id, owner, status):
    payload = json.dumps({'job_id': job_id, 'status': status}, separators=(',', ':')).encode()
    for index, callback in enumerate(CLIENTS[owner].get('callbacks', [])):
        signature = hmac.new(callback['secret'].encode(), payload, hashlib.sha256).hexdigest()
        request = urllib.request.Request(callback['url'], data=payload, method='POST', headers={
            'Content-Type': 'application/json', 'X-Converter-Signature': 'sha256=' + signature,
            'X-Converter-Event-Id': job_id + ':' + status})
        for attempt in range(3):
            try:
                # Disable redirects to prevent forwarding signed events to an unintended destination.
                opener = urllib.request.build_opener(NoRedirect())
                with opener.open(request, timeout=5) as response:
                    if 200 <= response.status < 300:
                        logging.info('callback delivered job=%s target=%d', job_id, index)
                        break
            except (OSError, urllib.error.URLError):
                pass
            if attempt < 2:
                time.sleep(2 ** attempt)
        else:
            logging.warning('callback failed job=%s target=%d', job_id, index)


class NoRedirect(urllib.request.HTTPRedirectHandler):
    def redirect_request(self, req, fp, code, msg, headers, newurl):
        return None


def run_job(job_id, owner):
    try:
        update(job_id, 'running')
        directory = ROOT / job_id
        command = CONFIG['converter_command'] + [str(directory / 'input.pptx'), str(directory / 'output.pdf'),
                                                  str(directory / 'output.html')]
        result = subprocess.run(command, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL,
                                timeout=int(CONFIG.get('conversion_timeout_seconds', 300)), check=False)
        if result.returncode != 0 or not (directory / 'output.pdf').is_file() or not (directory / 'output.html').is_file():
            raise RuntimeError('converter failed')
        status = 'succeeded'
        update(job_id, status)
        logging.info('conversion succeeded job=%s', job_id)
    except Exception:
        status = 'failed'
        update(job_id, status, 'conversion failed or timed out')
        logging.exception('conversion failed job=%s', job_id)
    finally:
        SLOTS.release()
    CALLBACK_POOL.submit(notify, job_id, owner, status)


class Handler(BaseHTTPRequestHandler):
    protocol_version = 'HTTP/1.1'

    def log_message(self, format, *args):
        pass

    def send_json(self, code, obj):
        data = json.dumps(obj, ensure_ascii=False).encode()
        self.send_response(code)
        self.send_header('Content-Type', 'application/json; charset=utf-8')
        self.send_header('Content-Length', str(len(data)))
        self.send_header('Cache-Control', 'no-store')
        self.send_header('Connection', 'close')
        self.end_headers()
        self.wfile.write(data)
        self.close_connection = True

    def owner(self):
        authorization = self.headers.get('Authorization', '')
        token = authorization[7:] if authorization.startswith('Bearer ') else ''
        for name, client in CLIENTS.items():
            if hmac.compare_digest(token, client['token']):
                return name
        return None

    def do_POST(self):
        owner = self.owner()
        if owner is None:
            return self.send_json(401, {'error': 'unauthorized'})
        parsed = urllib.parse.urlsplit(self.path)
        params = urllib.parse.parse_qs(parsed.query)
        fmt = params.get('format', [''])[0]
        if parsed.path != '/jobs' or fmt not in ('pdf', 'html'):
            return self.send_json(400, {'error': 'use /jobs?format=pdf or html'})
        try:
            length = int(self.headers.get('Content-Length', ''))
        except ValueError:
            return self.send_json(411, {'error': 'Content-Length required'})
        if length <= 0 or length > MAX_BYTES:
            return self.send_json(413, {'error': 'invalid upload size'})
        if not SLOTS.acquire(blocking=False):
            return self.send_json(503, {'error': 'queue full'})
        job_id = uuid.uuid4().hex
        directory = ROOT / job_id
        try:
            directory.mkdir(mode=0o700)
            self.connection.settimeout(30)
            body = self.rfile.read(length)
            if len(body) != length or not body.startswith(b'PK\x03\x04'):
                SLOTS.release()
                return self.send_json(400, {'error': 'invalid PPTX upload'})
            (directory / 'input.pptx').write_bytes(body)
            with database() as db:
                now = time.time()
                db.execute('INSERT INTO jobs VALUES (?, ?, ?, ?, ?, ?, ?)',
                           (job_id, owner, fmt, 'queued', now, now, None))
            POOL.submit(run_job, job_id, owner)
        except Exception:
            SLOTS.release()
            raise
        self.send_json(202, {'job_id': job_id, 'status': 'queued'})

    def do_GET(self):
        owner = self.owner()
        if owner is None:
            return self.send_json(401, {'error': 'unauthorized'})
        parts = urllib.parse.urlsplit(self.path).path.strip('/').split('/')
        if len(parts) not in (2, 3) or parts[0] != 'jobs' or len(parts[1]) != 32:
            return self.send_json(404, {'error': 'not found'})
        with database() as db:
            job = db.execute('SELECT * FROM jobs WHERE id=? AND owner=?', (parts[1], owner)).fetchone()
        if job is None:
            return self.send_json(404, {'error': 'not found'})
        if len(parts) == 2:
            return self.send_json(200, {key: job[key] for key in ('id', 'format', 'status', 'created', 'updated', 'error')})
        if parts[2] not in ('output', 'editable') or job['status'] != 'succeeded':
            return self.send_json(404, {'error': 'not found'})
        filename = 'output.' + job['format'] + ('.editable.pptx' if parts[2] == 'editable' else '')
        path = ROOT / job['id'] / filename
        if not path.is_file():
            return self.send_json(404, {'error': 'not found'})
        self.send_response(200)
        self.send_header('Content-Type', 'application/octet-stream')
        self.send_header('Content-Length', str(path.stat().st_size))
        self.send_header('Cache-Control', 'no-store')
        self.send_header('Connection', 'close')
        self.end_headers()
        with path.open('rb') as source:
            while chunk := source.read(65536):
                self.wfile.write(chunk)
        self.close_connection = True


def main():
    server = ThreadingHTTPServer((CONFIG.get('host', '127.0.0.1'), int(CONFIG.get('port', 8080))), Handler)
    try:
        server.serve_forever()
    finally:
        server.server_close()
        POOL.shutdown(wait=True)
        CALLBACK_POOL.shutdown(wait=True)


if __name__ == '__main__':
    main()
