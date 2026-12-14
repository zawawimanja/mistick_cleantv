"""
TV Malaysia - laptop version.

Runs a tiny local web server that:
  * serves the player page in this folder, and
  * proxies the official RTMKlik HLS streams so the browser can play them.

The proxy only adds the Referer/User-Agent headers that RTMKlik expects.
No content is copied or stored; everything is fetched live from the national
broadcaster's own CDN.

Run:  double-click start.bat   (or: python server.py)
"""

import os
import sys
import threading
import webbrowser
from http.server import SimpleHTTPRequestHandler, ThreadingHTTPServer
from urllib.error import HTTPError, URLError
from urllib.request import Request, urlopen

ROOT = os.path.dirname(os.path.abspath(__file__))
PORT = 8765

RTM_HOST = "https://d25tgymtnqzu8s.cloudfront.net"
RTM_REFERER = "https://rtmklik.rtm.gov.my/"
USER_AGENT = (
    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 "
    "(KHTML, like Gecko) Chrome/124.0 Safari/537.36"
)


class Handler(SimpleHTTPRequestHandler):
    def __init__(self, *args, **kwargs):
        super().__init__(*args, directory=ROOT, **kwargs)

    def log_message(self, fmt, *args):
        # Keep the console quiet: only real problems are printed.
        pass

    def log_error(self, fmt, *args):
        # Browser cancellations are normal (hls.js aborts requests on seek).
        pass

    def handle_one_request(self):
        try:
            super().handle_one_request()
        except (ConnectionAbortedError, ConnectionResetError, BrokenPipeError):
            self.close_connection = True

    def do_GET(self):
        if self.path.startswith("/rtm/"):
            self.proxy(self.path[len("/rtm/"):])
        elif self.path == "/":
            self.path = "/index.html"
            super().do_GET()
        else:
            super().do_GET()

    def do_HEAD(self):
        if self.path.startswith("/rtm/"):
            self.send_response(200)
            self.end_headers()
        else:
            super().do_HEAD()

    def proxy(self, path):
        url = RTM_HOST + "/" + path
        request = Request(
            url,
            headers={
                "Referer": RTM_REFERER,
                "Origin": RTM_REFERER.rstrip("/"),
                "User-Agent": USER_AGENT,
                "Accept": "*/*",
            },
        )
        try:
            with urlopen(request, timeout=25) as response:
                body = response.read()
                ctype = response.headers.get("Content-Type", "application/octet-stream")
        except HTTPError as error:
            if error.code != 404:
                print(f"  [proxy] {error.code} untuk {path}")
            # Forward the real status so the player can tell "off air" apart
            # from a network problem.
            self.fail(error.code, "Upstream refused")
            return
        except (URLError, OSError):
            self.fail(502, "Upstream unreachable")
            return

        try:
            self.send_response(200)
            self.send_header("Content-Type", ctype)
            self.send_header("Content-Length", str(len(body)))
            self.send_header("Access-Control-Allow-Origin", "*")
            self.send_header("Cache-Control", "no-store")
            self.end_headers()
            self.wfile.write(body)
        except (ConnectionAbortedError, ConnectionResetError, BrokenPipeError):
            # The player closed the connection (seek or channel change).
            pass

    def fail(self, code, message):
        try:
            self.send_error(code, message)
        except (ConnectionAbortedError, ConnectionResetError, BrokenPipeError):
            pass


def main():
    try:
        server = ThreadingHTTPServer(("127.0.0.1", PORT), Handler)
    except OSError:
        print(f"Port {PORT} already in use - is TV Malaysia already running?")
        print(f"Try opening http://127.0.0.1:{PORT}/ in your browser.")
        input("Press Enter to close...")
        return

    url = f"http://127.0.0.1:{PORT}/"
    print("=" * 58)
    print("  TV Malaysia (laptop)")
    print(f"  Buka: {url}")
    print("  Tutup: tekan Ctrl+C di tetingkap ini")
    print("=" * 58)

    if "--no-open" not in sys.argv:
        threading.Timer(1.0, lambda: webbrowser.open(url)).start()
    try:
        server.serve_forever()
    except KeyboardInterrupt:
        print("\nBerhenti. Selamat menonton.")
    finally:
        server.server_close()


if __name__ == "__main__":
    sys.exit(main())
