package sg.bigo.ads.core.player.a;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.ss.ttm.player.MediaPlayer;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes7.dex */
public final class d {
    ServerSocket b;
    public int c;
    private Thread f;
    private h g;
    private final Object d = new Object();
    final sg.bigo.ads.common.n.e a = new sg.bigo.ads.common.n.e("Play", 3, 0);
    private final Map<String, e> e = new ConcurrentHashMap();

    public final class a implements Runnable {
        private final Socket b;

        public a(Socket socket) {
            this.b = socket;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            d dVar;
            StringBuilder sb;
            String string;
            d dVar2;
            c cVar;
            BufferedOutputStream bufferedOutputStream;
            String mimeTypeFromExtension;
            boolean zIsEmpty;
            long jA;
            boolean z;
            long j;
            boolean z2;
            StringBuilder sb2;
            String str;
            d dVar3 = d.this;
            Socket socket = this.b;
            int i = 3;
            int i2 = 0;
            try {
                try {
                    try {
                        sg.bigo.ads.core.player.a.b bVarA = sg.bigo.ads.core.player.a.b.a(socket.getInputStream());
                        if (bVarA == null) {
                            d.a(socket);
                            string = "Opened connections: " + dVar3.b();
                        } else {
                            sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "Request to cache proxy:request=".concat(String.valueOf(bVarA)));
                            String strF = q.f(bVarA.a);
                            if ("ping".equals(strF)) {
                                try {
                                    OutputStream outputStream = socket.getOutputStream();
                                    outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
                                    outputStream.write("ping ok".getBytes());
                                } catch (IOException e) {
                                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Pinger#responseToPing, error message is : " + e.toString());
                                }
                            } else if (!TextUtils.isEmpty(strF)) {
                                e eVarA = dVar3.a(strF);
                                try {
                                    if (eVarA.a()) {
                                        try {
                                            if (SystemClock.elapsedRealtime() - eVarA.e > 300000) {
                                                int andSet = eVarA.f.getAndSet(0);
                                                eVarA.e = SystemClock.elapsedRealtime();
                                                sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "reset resetRetryCount=".concat(String.valueOf(andSet)));
                                            }
                                            eVarA.a.incrementAndGet();
                                            if (eVarA.c != null && eVarA.c.j != 1 && !eVarA.c.b() && SystemClock.elapsedRealtime() - eVarA.d > 15000 && eVarA.f.getAndIncrement() < 3) {
                                                sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "keepDownloadTaskAlive retryCount=" + eVarA.f.get());
                                                eVarA.d = SystemClock.elapsedRealtime();
                                                sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.a.e.1
                                                    public AnonymousClass1() {
                                                    }

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        sg.bigo.ads.core.player.b.a().g.a(e.this.c, true);
                                                    }
                                                });
                                            }
                                            cVar = eVarA.b;
                                            bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
                                            String strF2 = q.f(bVarA.a);
                                            MimeTypeMap singleton = MimeTypeMap.getSingleton();
                                            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(strF2);
                                            mimeTypeFromExtension = TextUtils.isEmpty(fileExtensionFromUrl) ? null : singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
                                            zIsEmpty = TextUtils.isEmpty(mimeTypeFromExtension);
                                            jA = cVar.a.c() ? cVar.a.a() : cVar.a.b.i;
                                            z = jA >= 0;
                                            boolean z3 = bVarA.c;
                                            j = z3 ? jA - bVarA.b : jA;
                                            z2 = z && z3;
                                            sb2 = new StringBuilder();
                                            dVar2 = dVar3;
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                        try {
                                            sb2.append(bVarA.c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
                                            sb2.append("Accept-Ranges: bytes\n");
                                            String strA = "";
                                            if (z) {
                                                str = "";
                                                strA = c.a("Content-Length: %d\n", Long.valueOf(j));
                                            } else {
                                                str = "";
                                            }
                                            sb2.append(strA);
                                            sb2.append(z2 ? c.a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(bVarA.b), Long.valueOf(jA - 1), Long.valueOf(jA)) : str);
                                            sb2.append(!zIsEmpty ? c.a("Content-Type: %s\n", mimeTypeFromExtension) : str);
                                            sb2.append("\n");
                                            String string2 = sb2.toString();
                                            sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "newResponseHeaders =".concat(String.valueOf(string2)));
                                            bufferedOutputStream.write(string2.getBytes("UTF-8"));
                                            cVar.a(bufferedOutputStream, bVarA.b);
                                            eVarA.b();
                                            d.a(socket);
                                            string = "Opened connections: " + dVar2.b();
                                            i = 3;
                                            i2 = 0;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            eVarA.b();
                                            throw th;
                                        }
                                    } else {
                                        sg.bigo.ads.common.t.a.a(0, "ProxyCache", "startProcessRequest failed");
                                        eVarA.b();
                                    }
                                } catch (SocketException unused) {
                                    i2 = 0;
                                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Closing socket… Socket is closed by client.");
                                    d.a(socket);
                                    sb = new StringBuilder("Opened connections: ");
                                    sb.append(dVar.b());
                                    string = sb.toString();
                                    i = 3;
                                    sg.bigo.ads.common.t.a.a(i2, i, "ProxyCache", string);
                                } catch (IOException e2) {
                                    e = e2;
                                    i2 = 0;
                                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                                    d.a(socket);
                                    sb = new StringBuilder("Opened connections: ");
                                    sb.append(dVar.b());
                                    string = sb.toString();
                                    i = 3;
                                    sg.bigo.ads.common.t.a.a(i2, i, "ProxyCache", string);
                                } catch (j e3) {
                                    e = e3;
                                    i2 = 0;
                                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                                    d.a(socket);
                                    sb = new StringBuilder("Opened connections: ");
                                    sb.append(dVar.b());
                                    string = sb.toString();
                                    i = 3;
                                    sg.bigo.ads.common.t.a.a(i2, i, "ProxyCache", string);
                                }
                            }
                            dVar2 = dVar3;
                            d.a(socket);
                            string = "Opened connections: " + dVar2.b();
                            i = 3;
                            i2 = 0;
                        }
                    } catch (j e4) {
                        e = e4;
                        dVar = dVar3;
                        i2 = 0;
                        sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                        d.a(socket);
                        sb = new StringBuilder("Opened connections: ");
                        sb.append(dVar.b());
                        string = sb.toString();
                        i = 3;
                        sg.bigo.ads.common.t.a.a(i2, i, "ProxyCache", string);
                    } catch (Throwable th3) {
                        th = th3;
                        d.a(socket);
                        sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "Opened connections: " + dVar3.b());
                        throw th;
                    }
                } catch (SocketException unused2) {
                    dVar = dVar3;
                } catch (IOException e5) {
                    e = e5;
                    dVar = dVar3;
                    i2 = 0;
                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error processing request, error message is : " + e.toString());
                    d.a(socket);
                    sb = new StringBuilder("Opened connections: ");
                    sb.append(dVar.b());
                    string = sb.toString();
                    i = 3;
                    sg.bigo.ads.common.t.a.a(i2, i, "ProxyCache", string);
                }
                sg.bigo.ads.common.t.a.a(i2, i, "ProxyCache", string);
            } catch (Throwable th4) {
                th = th4;
                d.a(socket);
                sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "Opened connections: " + dVar3.b());
                throw th;
            }
        }
    }

    public final class b implements Runnable {
        private final CountDownLatch b;

        public b(CountDownLatch countDownLatch) {
            this.b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.countDown();
            d dVar = d.this;
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Socket socketAccept = dVar.b.accept();
                    sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "Accept new socket socket=".concat(String.valueOf(socketAccept)));
                    dVar.a.submit(dVar.new a(socketAccept));
                } catch (Throwable th) {
                    sg.bigo.ads.core.d.b.a(AuthApiStatusCodes.AUTH_URL_RESOLUTION, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_METRIC_GET_RESULT_BEFORE_AE, th.toString());
                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error during waiting connection, error message is : " + th.toString());
                    return;
                }
            }
        }
    }

    public d() throws InterruptedException {
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.b = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.c = localPort;
            f.a("127.0.0.1", localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new b(countDownLatch));
            this.f = thread;
            thread.setName("BGAd-Conn");
            this.f.start();
            countDownLatch.await();
            this.g = new h("127.0.0.1", this.c);
            sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "Proxy cache server started. Is it alive? " + a());
        } catch (IOException | InterruptedException e) {
            this.a.shutdown();
            sg.bigo.ads.core.d.b.a(AuthApiStatusCodes.AUTH_URL_RESOLUTION, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_METRIC_MODEL_PATH, "Error starting local proxy server, error message is : " + e.toString());
            sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error starting local proxy server, error message is : " + e.toString());
        }
    }

    public final e a(String str) {
        e eVar;
        synchronized (this.d) {
            try {
                eVar = this.e.get(str);
                if (eVar == null) {
                    eVar = new e(str);
                    this.e.put(str, eVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public final int b() {
        int i;
        synchronized (this.d) {
            try {
                Iterator<e> it = this.e.values().iterator();
                i = 0;
                while (it.hasNext()) {
                    i += it.next().a.get();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x002d A[Catch: IOException -> 0x0031, TRY_LEAVE, TryCatch #1 {IOException -> 0x0031, blocks: (B:44:0x0027, B:46:0x002d), top: B:61:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x004d A[Catch: IOException -> 0x0051, TRY_LEAVE, TryCatch #0 {IOException -> 0x0051, blocks: (B:50:0x0047, B:52:0x004d), top: B:59:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0053 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.net.Socket r5) throws java.io.IOException {
        /*
            java.lang.String r0 = "ProxyCache"
            r1 = 0
            boolean r2 = r5.isInputShutdown()     // Catch: java.io.IOException -> Ld java.net.SocketException -> L24
            if (r2 != 0) goto L27
            r5.shutdownInput()     // Catch: java.io.IOException -> Ld java.net.SocketException -> L24
            goto L27
        Ld:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Error closing socket input stream, error message is "
            r3.<init>(r4)
            java.lang.String r2 = r2.getMessage()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
        L20:
            sg.bigo.ads.common.t.a.a(r1, r0, r2)
            goto L27
        L24:
            java.lang.String r2 = "Releasing input stream… Socket is closed by client."
            goto L20
        L27:
            boolean r2 = r5.isOutputShutdown()     // Catch: java.io.IOException -> L31
            if (r2 != 0) goto L47
            r5.shutdownOutput()     // Catch: java.io.IOException -> L31
            goto L47
        L31:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Failed to close socket on proxy side: {}. It seems client have already closed connection."
            r3.<init>(r4)
            java.lang.String r2 = r2.getMessage()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            sg.bigo.ads.common.t.a.a(r1, r0, r2)
        L47:
            boolean r2 = r5.isClosed()     // Catch: java.io.IOException -> L51
            if (r2 != 0) goto L53
            r5.close()     // Catch: java.io.IOException -> L51
            goto L53
        L51:
            r5 = move-exception
            goto L54
        L53:
            return
        L54:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error closing socket"
            r2.<init>(r3)
            java.lang.String r5 = r5.getMessage()
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            sg.bigo.ads.common.t.a.a(r1, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.player.a.d.a(java.net.Socket):void");
    }

    public final boolean a() {
        h hVar = this.g;
        return hVar != null && hVar.a();
    }
}
