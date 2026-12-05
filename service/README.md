# PPTX 转换服务（第一版）

服务接收 PPTX，异步生成 PDF 或 HTML，附带原始可编辑 PPTX。各调用方使用独立 Bearer Token，任务只能由提交方查询和下载；可为每个调用方配置多个 HTTPS 回调。每个任务运行独立转换进程，`workers` 控制并发，`queue_size` 控制等待数量。转换器当前会同时生成 PDF 和 HTML，仅提供请求的格式。原库许可、评估水印和页数限制不变。

## 构建及部署

需要 Python 3.9+、JDK 26 和按仓库根目录 README 构建的源代码 JAR。Linux 示例（生产应使用非特权账户运行）：

```sh
python3 tools/build-source.py --java-home /opt/jdk-26 --api-java-home /opt/jdk-17 --output build/source
mkdir -p build/launcher
/opt/jdk-26/bin/javac -d build/launcher tools/PptxSourceConvert.java
mkdir -p /var/lib/ppt-converter
chmod 700 /var/lib/ppt-converter
```

创建仅服务账户可读的 JSON 配置，例如 `/etc/ppt-converter/config.json`（将路径换为实际绝对路径；密钥示例必须替换）：

```json
{
  "host": "127.0.0.1", "port": 8080,
  "data_dir": "/var/lib/ppt-converter", "workers": 2, "queue_size": 10,
  "max_upload_bytes": 52428800, "conversion_timeout_seconds": 300,
  "converter_command": [
    "/opt/jdk-26/bin/java",
    "--add-exports=java.base/sun.security.x509=ALL-UNNAMED",
    "--add-exports=java.base/sun.security.util=ALL-UNNAMED",
    "--add-exports=java.base/sun.text=ALL-UNNAMED",
    "--add-exports=java.desktop/com.sun.imageio.plugins.png=ALL-UNNAMED",
    "--add-exports=java.desktop/com.sun.imageio.plugins.jpeg=ALL-UNNAMED",
    "--add-exports=java.desktop/com.sun.imageio.plugins.common=ALL-UNNAMED",
    "--add-exports=java.desktop/sun.awt.image=ALL-UNNAMED",
    "-cp", "/srv/spire-ppt/build/source/spire.presentation-11.8.3-source.jar:/srv/spire-ppt/build/launcher",
    "PptxSourceConvert"
  ],
  "clients": {
    "service-a": {
      "token": "replace-with-random-token-at-least-32-characters",
      "callbacks": [
        {"url": "https://service-a.example.com/conversion", "secret": "replace-with-random-secret-at-least-32-characters"},
        {"url": "https://audit.example.com/conversion", "secret": "replace-with-another-secret-at-least-32-characters"}
      ]
    },
    "service-b": {"token": "replace-with-another-random-token-32-characters", "callbacks": []}
  }
}
```

生成随机密钥可用 `python3 -c 'import secrets; print(secrets.token_urlsafe(32))'`。保护配置和数据目录，配置变更需重启；不要将密钥提交到版本控制。启动：

```sh
CONVERTER_CONFIG=/etc/ppt-converter/config.json python3 service/server.py
```

仅启动一个实例，不要让多个进程共享数据目录；重启时未完成任务被标为 failed。对外必须由反向代理提供 HTTPS，限制请求体大小、连接数、请求速率和请求读取时间；限制出站连接，仅允许访问可信回调服务。回调地址由运维配置，调用方无法指定。服务不自带 TLS、速率限制、进程沙箱或磁盘配额；需在部署环境限制 CPU、内存、存储及转换子进程权限。定期在停机维护窗口清理旧任务文件及数据库，按业务合规要求设置保留期。此版本无自动过期或分布式调度。

## API

所有请求使用 `Authorization: Bearer <token>`，包括下载。原始 PPTX 二进制作为请求体，必须提供 Content-Length，格式仅为 pdf 或 html：

```sh
curl --fail-with-body -H "Authorization: Bearer $TOKEN" -H 'Content-Type: application/octet-stream' \
  --data-binary @input.pptx 'https://converter.example.com/jobs?format=pdf'
curl --fail-with-body -H "Authorization: Bearer $TOKEN" 'https://converter.example.com/jobs/JOB_ID'
curl --fail-with-body -H "Authorization: Bearer $TOKEN" 'https://converter.example.com/jobs/JOB_ID/output' -o output.pdf
curl --fail-with-body -H "Authorization: Bearer $TOKEN" 'https://converter.example.com/jobs/JOB_ID/editable' -o editable.pptx
```

提交返回 202 和 `job_id`；状态为 `queued`、`running`、`succeeded` 或 `failed`。返回时间是 Unix 秒。队列满返回 503，错误密钥返回 401，其他调用方的任务返回 404。下载只在成功后可用。接收端在超时或 503 时应退避重试；提交接口不提供幂等性，重复提交会创建新任务。

## 回调协议

任务结束后向该调用方配置的每个地址 POST JSON，例如 `{"job_id":"...","status":"succeeded"}`。`X-Converter-Signature` 是 `sha256=` 加 HMAC-SHA256 十六进制值，密钥为目标对应的 secret，消息为 HTTP 原始请求体字节；接收方须常量时间校验。`X-Converter-Event-Id` 为 `job_id:status`，供接收方去重。2xx 表示成功，其他结果或超时最多重试三次，间隔 1、2 秒；不会跟随重定向。

回调是尽力通知：进程中断或重试耗尽后不持久重放，也没有投递结果查询。调用方必须轮询任务状态作为兜底，不可将回调作为唯一完成依据。输入及输出文件保存在数据目录，数据库和文件均需备份及访问控制。

## 验证

`python -m unittest discover -s tests -p test_service.py -v` 使用本地 HTTPS 接收端和模拟转换进程验证多租户鉴权、并发任务、状态、下载及多目标签名回调；这不替代真实 JAR 的转换验收。真实环境应额外调用上述 API 并核对实际内容、页数与水印。
