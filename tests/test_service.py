import concurrent.futures
import hashlib
import hmac
import json
import os
import ssl
import subprocess
import sys
import tempfile
import threading
import time
import unittest
import urllib.error
import urllib.request
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
EVENTS = []


class Receiver(BaseHTTPRequestHandler):
    def do_POST(self):
        payload = self.rfile.read(int(self.headers['Content-Length']))
        EVENTS.append((self.path, payload, self.headers.get('X-Converter-Signature')))
        self.send_response(204)
        self.end_headers()

    def log_message(self, *args):
        pass


class ServiceTest(unittest.TestCase):
    def test_end_to_end(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)
            cert, key = root / 'cert.pem', root / 'key.pem'
            subprocess.run(['openssl', 'req', '-x509', '-newkey', 'rsa:2048', '-nodes', '-days', '1',
                            '-keyout', str(key), '-out', str(cert), '-subj', '/CN=localhost',
                            '-addext', 'subjectAltName=DNS:localhost'], check=True, capture_output=True)
            receiver = ThreadingHTTPServer(('127.0.0.1', 0), Receiver)
            context = ssl.SSLContext(ssl.PROTOCOL_TLS_SERVER)
            context.load_cert_chain(cert, key)
            receiver.socket = context.wrap_socket(receiver.socket, server_side=True)
            threading.Thread(target=receiver.serve_forever, daemon=True).start()
            fake = root / 'fake.py'
            fake.write_text('import pathlib,sys,time\ntime.sleep(.3)\n'
                            '[(pathlib.Path(p).write_bytes(b"converted"), '
                            'pathlib.Path(p+".editable.pptx").write_bytes(pathlib.Path(sys.argv[1]).read_bytes())) '
                            'for p in sys.argv[2:]]\n')
            command = json.loads(os.environ['TEST_CONVERTER_COMMAND']) if 'TEST_CONVERTER_COMMAND' in os.environ else [sys.executable, str(fake)]
            input_bytes = Path(os.environ['TEST_PPTX_FILE']).read_bytes() if 'TEST_PPTX_FILE' in os.environ else b'PK\x03\x04test'
            secret = 's' * 32
            token_a, token_b = 'a' * 32, 'b' * 32
            config = {'data_dir': str(root / 'data'), 'port': 0, 'workers': 2, 'queue_size': 4,
                      'converter_command': command,
                      'clients': {name: {'token': token, 'callbacks': [
                          {'url': f'https://localhost:{receiver.server_port}/{name}1', 'secret': secret},
                          {'url': f'https://localhost:{receiver.server_port}/{name}2', 'secret': secret}]}
                          for name, token in [('a', token_a), ('b', token_b)]}}
            config_path = root / 'config.json'
            config_path.write_text(json.dumps(config))
            env = os.environ.copy()
            env.update(CONVERTER_CONFIG=str(config_path), SSL_CERT_FILE=str(cert))
            # Launch in a subprocess and report its dynamically assigned loopback port.
            bootstrap = ('import sys;sys.path.insert(0,sys.argv[1]);import server;'
                         's=server.ThreadingHTTPServer(("127.0.0.1",0),server.Handler);'
                         'print(s.server_port,flush=True);s.serve_forever()')
            process = subprocess.Popen([sys.executable, '-c', bootstrap, str(ROOT / 'service')], env=env,
                                       stdout=subprocess.PIPE, stderr=subprocess.PIPE, text=True)
            try:
                port = int(process.stdout.readline())
                def request(path, token, data=None):
                    req = urllib.request.Request(f'http://127.0.0.1:{port}' + path, data=data,
                                                 headers={'Authorization': 'Bearer ' + token})
                    try:
                        with urllib.request.urlopen(req, timeout=10) as response:
                            return response.status, response.read()
                    except urllib.error.HTTPError as exc:
                        return exc.code, exc.read()
                self.assertEqual(401, request('/jobs/x', 'wrong')[0])
                with concurrent.futures.ThreadPoolExecutor(max_workers=4) as pool:
                    jobs = list(pool.map(lambda pair: json.loads(request('/jobs?format=' + pair[1], pair[0], input_bytes)[1])['job_id'],
                                         [(token_a, 'pdf'), (token_b, 'html'), (token_a, 'pdf'), (token_b, 'html')]))
                self.assertEqual(404, request('/jobs/' + jobs[0], token_b)[0])
                for job, token, fmt in zip(jobs, [token_a, token_b, token_a, token_b], ['pdf', 'html', 'pdf', 'html']):
                    for _ in range(600):
                        status = json.loads(request('/jobs/' + job, token)[1])['status']
                        if status in ('succeeded', 'failed'):
                            break
                        time.sleep(.1)
                    self.assertEqual('succeeded', status)
                    output = request('/jobs/' + job + '/output', token)[1]
                    self.assertTrue((output.startswith(b'%PDF') if fmt == 'pdf' else b'<html' in output.lower())
                                    if 'TEST_CONVERTER_COMMAND' in os.environ else output == b'converted')
                    self.assertEqual(input_bytes, request('/jobs/' + job + '/editable', token)[1])
                for _ in range(100):
                    if len(EVENTS) == 8:
                        break
                    time.sleep(.1)
                self.assertEqual(8, len(EVENTS))
                for path, payload, signature in EVENTS:
                    self.assertEqual('sha256=' + hmac.new(secret.encode(), payload, hashlib.sha256).hexdigest(), signature)
                    self.assertEqual('succeeded', json.loads(payload)['status'])
            finally:
                process.terminate()
                process.wait(timeout=10)
                process.stdout.close()
                process.stderr.close()
                receiver.shutdown()
                receiver.server_close()


if __name__ == '__main__':
    unittest.main()
