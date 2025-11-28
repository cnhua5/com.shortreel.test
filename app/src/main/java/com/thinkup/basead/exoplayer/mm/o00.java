package com.thinkup.basead.exoplayer.mm;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.webkit.ProxyConfig;
import com.mbridge.msdk.foundation.download.Command;
import com.thinkup.basead.exoplayer.mm.o0n;
import com.thinkup.basead.exoplayer.mn.m00;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public final class o00 implements o0n {
    public static final int m = 8000;
    public static final int o = 8000;
    private static final String o0 = "DefaultHttpDataSource";
    private static final long om = 2048;
    private static final int oo = 20;
    private final int mm;
    private final int mn;
    private final boolean mo;
    private final String n0;
    private final o0n.om nm;
    private final o0n.om nn;
    private final com.thinkup.basead.exoplayer.mn.ooo<String> no;
    private final omn<? super o00> o00;
    private HttpURLConnection o0m;
    private InputStream o0n;
    private mn o0o;
    private long om0;
    private boolean oo0;
    private long oom;
    private long oon;
    private long ooo;
    private static final Pattern on = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    private static final AtomicReference<byte[]> m0 = new AtomicReference<>();

    private o00(String str, com.thinkup.basead.exoplayer.mn.ooo<String> oooVar) {
        this(str, oooVar, null);
    }

    private long m0() {
        long j = this.oom;
        return j == -1 ? j : j - this.om0;
    }

    private void mm() {
        HttpURLConnection httpURLConnection = this.o0m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.e(o0, "Unexpected error while disconnecting", e);
            }
            this.o0m = null;
        }
    }

    private void mo() throws IOException {
        if (this.oon == this.ooo) {
            return;
        }
        byte[] andSet = m0.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[4096];
        }
        while (true) {
            long j = this.oon;
            long j2 = this.ooo;
            if (j == j2) {
                m0.set(andSet);
                return;
            }
            int i = this.o0n.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if (i == -1) {
                throw new EOFException();
            }
            this.oon += i;
            omn<? super o00> omnVar = this.o00;
            if (omnVar != null) {
                omnVar.o(i);
            }
        }
    }

    private long om() {
        return this.oon;
    }

    private long on() {
        return this.om0;
    }

    private HttpURLConnection oo() {
        return this.o0m;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036 A[Catch: all -> 0x002e, Exception -> 0x0063, TryCatch #1 {Exception -> 0x0063, blocks: (B:14:0x001e, B:16:0x0026, B:23:0x0036, B:25:0x0046, B:27:0x004e), top: B:48:0x001e }] */
    @Override // com.thinkup.basead.exoplayer.mm.o0n, com.thinkup.basead.exoplayer.mm.m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m() {
        /*
            r9 = this;
            r0 = 0
            r1 = 0
            java.io.InputStream r2 = r9.o0n     // Catch: java.lang.Throwable -> L2e
            if (r2 == 0) goto L73
            java.net.HttpURLConnection r2 = r9.o0m     // Catch: java.lang.Throwable -> L2e
            long r3 = r9.oom     // Catch: java.lang.Throwable -> L2e
            r5 = -1
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L11
            goto L14
        L11:
            long r7 = r9.om0     // Catch: java.lang.Throwable -> L2e
            long r3 = r3 - r7
        L14:
            int r7 = com.thinkup.basead.exoplayer.mn.m00.o     // Catch: java.lang.Throwable -> L2e
            r8 = 19
            if (r7 == r8) goto L1e
            r8 = 20
            if (r7 != r8) goto L63
        L1e:
            java.io.InputStream r2 = r2.getInputStream()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L63
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L30
            int r3 = r2.read()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L63
            r4 = -1
            if (r3 != r4) goto L36
            goto L63
        L2e:
            r2 = move-exception
            goto L86
        L30:
            r5 = 2048(0x800, double:1.012E-320)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L63
        L36:
            java.lang.Class r3 = r2.getClass()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L63
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L63
            java.lang.String r4 = "com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream"
            boolean r4 = r4.equals(r3)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L63
            if (r4 != 0) goto L4e
            java.lang.String r4 = "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream"
            boolean r3 = r4.equals(r3)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L63
            if (r3 == 0) goto L63
        L4e:
            java.lang.Class r3 = r2.getClass()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L63
            java.lang.Class r3 = r3.getSuperclass()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L63
            java.lang.String r4 = "unexpectedEndOfInput"
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r1)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L63
            r4 = 1
            r3.setAccessible(r4)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L63
            r3.invoke(r2, r1)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L63
        L63:
            java.io.InputStream r2 = r9.o0n     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L69
            r2.close()     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L69
            goto L73
        L69:
            r2 = move-exception
            com.thinkup.basead.exoplayer.mm.o0n$n r3 = new com.thinkup.basead.exoplayer.mm.o0n$n     // Catch: java.lang.Throwable -> L2e
            com.thinkup.basead.exoplayer.mm.mn r4 = r9.o0o     // Catch: java.lang.Throwable -> L2e
            r5 = 3
            r3.<init>(r2, r4, r5)     // Catch: java.lang.Throwable -> L2e
            throw r3     // Catch: java.lang.Throwable -> L2e
        L73:
            r9.o0n = r1
            r9.mm()
            boolean r1 = r9.oo0
            if (r1 == 0) goto L85
            r9.oo0 = r0
            com.thinkup.basead.exoplayer.mm.omn<? super com.thinkup.basead.exoplayer.mm.o00> r0 = r9.o00
            if (r0 == 0) goto L85
            r0.n()
        L85:
            return
        L86:
            r9.o0n = r1
            r9.mm()
            boolean r1 = r9.oo0
            if (r1 == 0) goto L98
            r9.oo0 = r0
            com.thinkup.basead.exoplayer.mm.omn<? super com.thinkup.basead.exoplayer.mm.o00> r0 = r9.o00
            if (r0 == 0) goto L98
            r0.n()
        L98:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mm.o00.m():void");
    }

    @Override // com.thinkup.basead.exoplayer.mm.o0n
    public final Map<String, List<String>> n() {
        HttpURLConnection httpURLConnection = this.o0m;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final Uri o() {
        HttpURLConnection httpURLConnection = this.o0m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.thinkup.basead.exoplayer.mm.o0n
    public final void o0() {
        this.nn.o();
    }

    private o00(String str, com.thinkup.basead.exoplayer.mn.ooo<String> oooVar, omn<? super o00> omnVar) {
        this(str, oooVar, omnVar, (byte) 0);
    }

    @Override // com.thinkup.basead.exoplayer.mm.o0n
    public final void o(String str, String str2) {
        com.thinkup.basead.exoplayer.mn.o.o(str);
        com.thinkup.basead.exoplayer.mn.o.o(str2);
        this.nn.o(str, str2);
    }

    private o00(String str, com.thinkup.basead.exoplayer.mn.ooo<String> oooVar, omn<? super o00> omnVar, byte b) {
        this(str, oooVar, omnVar, 8000, 8000, false, null);
    }

    public o00(String str, com.thinkup.basead.exoplayer.mn.ooo<String> oooVar, omn<? super o00> omnVar, int i, int i2, boolean z, o0n.om omVar) {
        if (!TextUtils.isEmpty(str)) {
            this.n0 = str;
            this.no = oooVar;
            this.o00 = omnVar;
            this.nn = new o0n.om();
            this.mm = i;
            this.mn = i2;
            this.mo = z;
            this.nm = omVar;
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.thinkup.basead.exoplayer.mm.o0n
    public final void o(String str) {
        com.thinkup.basead.exoplayer.mn.o.o(str);
        this.nn.o(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x009b  */
    @Override // com.thinkup.basead.exoplayer.mm.o0n, com.thinkup.basead.exoplayer.mm.m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long o(com.thinkup.basead.exoplayer.mm.mn r19) throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mm.o00.o(com.thinkup.basead.exoplayer.mm.mn):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.net.HttpURLConnection m(com.thinkup.basead.exoplayer.mm.mn r13) throws java.io.IOException {
        /*
            r12 = this;
            java.net.URL r1 = new java.net.URL
            android.net.Uri r0 = r13.n
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            byte[] r2 = r13.o0
            long r3 = r13.om
            long r5 = r13.on
            r0 = 1
            boolean r7 = r13.o(r0)
            boolean r13 = r12.mo
            if (r13 != 0) goto L21
            r8 = 1
            r0 = r12
            java.net.HttpURLConnection r13 = r0.o(r1, r2, r3, r5, r7, r8)
            return r13
        L21:
            r13 = 0
        L22:
            int r0 = r13 + 1
            r8 = 20
            if (r13 > r8) goto L97
            r11 = 0
            r8 = r5
            r10 = r7
            r5 = r2
            r6 = r3
            r3 = r12
            r4 = r1
            java.net.HttpURLConnection r13 = r3.o(r4, r5, r6, r8, r10, r11)
            r3 = r6
            r5 = r8
            r7 = r10
            int r8 = r13.getResponseCode()
            r9 = 300(0x12c, float:4.2E-43)
            if (r8 == r9) goto L56
            r9 = 301(0x12d, float:4.22E-43)
            if (r8 == r9) goto L56
            r9 = 302(0x12e, float:4.23E-43)
            if (r8 == r9) goto L56
            r9 = 303(0x12f, float:4.25E-43)
            if (r8 == r9) goto L56
            if (r2 != 0) goto L55
            r2 = 307(0x133, float:4.3E-43)
            if (r8 == r2) goto L56
            r2 = 308(0x134, float:4.32E-43)
            if (r8 != r2) goto L55
            goto L56
        L55:
            return r13
        L56:
            java.lang.String r2 = "Location"
            java.lang.String r2 = r13.getHeaderField(r2)
            r13.disconnect()
            if (r2 == 0) goto L8f
            java.net.URL r13 = new java.net.URL
            r13.<init>(r1, r2)
            java.lang.String r1 = r13.getProtocol()
            java.lang.String r2 = "https"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L8b
            java.lang.String r2 = "http"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L7b
            goto L8b
        L7b:
            java.net.ProtocolException r13 = new java.net.ProtocolException
            java.lang.String r0 = "Unsupported protocol redirect: "
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r0 = r0.concat(r1)
            r13.<init>(r0)
            throw r13
        L8b:
            r2 = 0
            r1 = r13
            r13 = r0
            goto L22
        L8f:
            java.net.ProtocolException r13 = new java.net.ProtocolException
            java.lang.String r0 = "Null location redirect"
            r13.<init>(r0)
            throw r13
        L97:
            java.net.NoRouteToHostException r13 = new java.net.NoRouteToHostException
            java.lang.String r1 = "Too many redirects: "
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r1.concat(r0)
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mm.o00.m(com.thinkup.basead.exoplayer.mm.mn):java.net.HttpURLConnection");
    }

    private int m(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.oom;
        if (j != -1) {
            long j2 = j - this.om0;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int i3 = this.o0n.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.oom == -1) {
                return -1;
            }
            throw new EOFException();
        }
        this.om0 += i3;
        omn<? super o00> omnVar = this.o00;
        if (omnVar != null) {
            omnVar.o(i3);
        }
        return i3;
    }

    private HttpURLConnection o(URL url, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.mm);
        httpURLConnection.setReadTimeout(this.mn);
        o0n.om omVar = this.nm;
        if (omVar != null) {
            for (Map.Entry<String, String> entry : omVar.m().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.nn.m().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (j != 0 || j2 != -1) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty(Command.HTTP_HEADER_RANGE, str);
        }
        httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, this.n0);
        if (!z) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        }
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        if (bArr != null) {
            httpURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
            if (bArr.length != 0) {
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpURLConnection.connect();
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.close();
                return httpURLConnection;
            }
        }
        httpURLConnection.connect();
        return httpURLConnection;
    }

    private static URL o(URL url, String str) throws ProtocolException {
        if (str != null) {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if ("https".equals(protocol) || ProxyConfig.MATCH_HTTP.equals(protocol)) {
                return url2;
            }
            throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(protocol)));
        }
        throw new ProtocolException("Null location redirect");
    }

    private static long o(HttpURLConnection httpURLConnection) throws NumberFormatException {
        long j;
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (TextUtils.isEmpty(headerField)) {
            j = -1;
        } else {
            try {
                j = Long.parseLong(headerField);
            } catch (NumberFormatException unused) {
                Log.e(o0, "Unexpected Content-Length [" + headerField + "]");
            }
        }
        String headerField2 = httpURLConnection.getHeaderField("Content-Range");
        if (TextUtils.isEmpty(headerField2)) {
            return j;
        }
        Matcher matcher = on.matcher(headerField2);
        if (!matcher.find()) {
            return j;
        }
        try {
            long j2 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
            if (j < 0) {
                return j2;
            }
            if (j == j2) {
                return j;
            }
            Log.w(o0, "Inconsistent headers [" + headerField + "] [" + headerField2 + "]");
            return Math.max(j, j2);
        } catch (NumberFormatException unused2) {
            Log.e(o0, "Unexpected Content-Range [" + headerField2 + "]");
            return j;
        }
    }

    private static void o(HttpURLConnection httpURLConnection, long j) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i = m00.o;
        if (i == 19 || i == 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j <= 2048) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", null);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream, null);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.o0n, com.thinkup.basead.exoplayer.mm.m0
    public final int o(byte[] bArr, int i, int i2) throws IOException {
        try {
            if (this.oon != this.ooo) {
                byte[] andSet = m0.getAndSet(null);
                if (andSet == null) {
                    andSet = new byte[4096];
                }
                while (true) {
                    long j = this.oon;
                    long j2 = this.ooo;
                    if (j != j2) {
                        int i3 = this.o0n.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                        if (Thread.currentThread().isInterrupted()) {
                            throw new InterruptedIOException();
                        }
                        if (i3 != -1) {
                            this.oon += i3;
                            omn<? super o00> omnVar = this.o00;
                            if (omnVar != null) {
                                omnVar.o(i3);
                            }
                        } else {
                            throw new EOFException();
                        }
                    } else {
                        m0.set(andSet);
                        break;
                    }
                }
            }
            if (i2 == 0) {
                return 0;
            }
            long j3 = this.oom;
            if (j3 != -1) {
                long j4 = j3 - this.om0;
                if (j4 == 0) {
                    return -1;
                }
                i2 = (int) Math.min(i2, j4);
            }
            int i4 = this.o0n.read(bArr, i, i2);
            if (i4 == -1) {
                if (this.oom == -1) {
                    return -1;
                }
                throw new EOFException();
            }
            this.om0 += i4;
            omn<? super o00> omnVar2 = this.o00;
            if (omnVar2 != null) {
                omnVar2.o(i4);
            }
            return i4;
        } catch (IOException e) {
            throw new o0n.n(e, this.o0o, 2);
        }
    }
}
