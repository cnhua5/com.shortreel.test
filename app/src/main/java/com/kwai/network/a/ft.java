package com.kwai.network.a;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class ft implements Runnable {
    public int a;
    public ServerSocket b;

    public static class a extends InputStream {
        public InputStream a;
        public int b;

        public a(InputStream inputStream, int i) {
            this.a = inputStream;
            this.b = i;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.b;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.close();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return false;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.b <= 0) {
                return -1;
            }
            int i = this.a.read();
            if (i != -1) {
                this.b--;
            }
            return i;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            throw new IOException("unsupported");
        }

        @Override // java.io.InputStream
        public long skip(long j) throws IOException {
            throw new IOException("unsupported");
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.b;
            if (i3 <= 0) {
                return -1;
            }
            InputStream inputStream = this.a;
            if (i2 >= i3) {
                i2 = i3;
            }
            int i4 = inputStream.read(bArr, i, i2);
            if (i4 != -1) {
                this.b -= i4;
            }
            return i4;
        }
    }

    public static class b extends OutputStream {
        public static final byte[] c = {13, 10};
        public OutputStream a;
        public int b;

        public b(OutputStream outputStream) {
            this.a = outputStream;
        }

        public void a(int i) throws IOException {
            String strValueOf;
            if (i == 301) {
                strValueOf = "301 Moved Permanently";
            } else if (i == 304) {
                strValueOf = "304 Not Modified";
            } else if (i == 400) {
                strValueOf = "400 Bad Request";
            } else if (i == 401) {
                strValueOf = "401 Unauthorized";
            } else if (i == 500) {
                strValueOf = "500 Internal Server Error";
            } else if (i != 501) {
                switch (i) {
                    case 200:
                        strValueOf = "200 OK";
                        break;
                    case 201:
                        strValueOf = "201 Created";
                        break;
                    case 202:
                        strValueOf = "202 Accepted";
                        break;
                    default:
                        switch (i) {
                            case 403:
                                strValueOf = "403 Forbidden";
                                break;
                            case 404:
                                strValueOf = "404 Not Found";
                                break;
                            case 405:
                                strValueOf = "405 Method Not Allowed";
                                break;
                            default:
                                strValueOf = String.valueOf(i);
                                break;
                        }
                }
            } else {
                strValueOf = "501 Not Implemented";
            }
            a(strValueOf);
        }

        public void b(String str) throws IOException {
            write(str.getBytes(StandardCharsets.UTF_8));
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.b < 1) {
                a(404);
            }
            if (this.b < 2) {
                this.a.write(c);
                this.b = 2;
            }
            if (this.b < 3) {
                this.a.close();
                this.b = 3;
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            if (this.b < 1) {
                a(200);
            }
            if (this.b < 2) {
                this.a.write(c);
                this.b = 2;
            }
            this.a.write(i);
        }

        public void a(String str) throws IOException {
            if (this.b != 0) {
                throw new IOException("status line is already set");
            }
            this.a.write("HTTP/1.1 ".getBytes("ASCII"));
            this.a.write(str.getBytes("ASCII"));
            this.a.write(c);
            this.b = 1;
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            if (this.b < 1) {
                a(200);
            }
            if (this.b < 2) {
                this.a.write(c);
                this.b = 2;
            }
            this.a.write(bArr, i, i2);
        }

        public void a() throws IOException {
            if (this.b < 1) {
                a(200);
            }
            if (this.b != 1) {
                throw new IOException("headers is already set");
            }
            this.a.write("Content-Type".getBytes("ASCII"));
            this.a.write(58);
            this.a.write(32);
            this.a.write("text/plain; charset=utf-8".getBytes("ASCII"));
            this.a.write(c);
        }
    }

    public ft(int i) {
        this.a = i;
    }

    public void a(String str, String str2, HashMap<String, String> map, InputStream inputStream, b bVar) {
        throw null;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        ft ftVar;
        Socket socketAccept;
        HashMap<String, String> map;
        String str;
        String str2;
        a aVar;
        b bVar;
        ServerSocket serverSocket = this.b;
        while (serverSocket == this.b) {
            try {
                socketAccept = serverSocket.accept();
                try {
                    map = new HashMap<>();
                    InputStream inputStream = socketAccept.getInputStream();
                    StringBuilder sb = new StringBuilder(512);
                    String strTrim = null;
                    str = null;
                    while (true) {
                        int i = inputStream.read();
                        if (i == -1) {
                            break;
                        }
                        if (i == 10) {
                            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '\r') {
                                sb.setLength(sb.length() - 1);
                            }
                            if (sb.length() == 0) {
                                break;
                            }
                            if (str == null) {
                                int iIndexOf = sb.indexOf(" ");
                                String strSubstring = sb.substring(0, iIndexOf);
                                strTrim = sb.substring(iIndexOf + 1, sb.lastIndexOf(" HTTP/")).trim();
                                str = strSubstring;
                            } else {
                                int iIndexOf2 = sb.indexOf(":");
                                map.put(sb.substring(0, iIndexOf2).trim(), sb.substring(iIndexOf2 + 1).trim());
                            }
                            sb.setLength(0);
                        } else {
                            sb.append((char) i);
                        }
                    }
                    String str3 = map.get("Content-Length");
                    int i2 = str3 != null ? Integer.parseInt(str3) : 0;
                    OutputStream outputStream = socketAccept.getOutputStream();
                    if ("100-Continue".equalsIgnoreCase(map.get("Expect"))) {
                        outputStream.write("HTTP/1.1 100 Continue\r\n\r\n".getBytes("ASCII"));
                        outputStream.flush();
                    }
                    str2 = strTrim;
                    aVar = new a(inputStream, i2);
                    bVar = new b(outputStream);
                    ftVar = this;
                } catch (Exception unused) {
                    ftVar = this;
                }
            } catch (Exception unused2) {
                ftVar = this;
                socketAccept = null;
            }
            try {
                ftVar.a(str, str2, map, aVar, bVar);
                bVar.close();
                socketAccept.close();
            } catch (Exception unused3) {
                if (socketAccept != null) {
                    try {
                        socketAccept.close();
                    } catch (Exception unused4) {
                    }
                }
                if (serverSocket.isBound()) {
                }
                ftVar.b = null;
            }
            if (serverSocket.isBound() || serverSocket.isClosed()) {
                ftVar.b = null;
            }
        }
    }
}
