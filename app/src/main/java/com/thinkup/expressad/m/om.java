package com.thinkup.expressad.m;

import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.browser.trusted.sharing.ShareTarget;
import com.mbridge.msdk.foundation.download.Command;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes7.dex */
public class om {
    private static final int m = 60000;
    private static final String o = "om";
    private com.thinkup.expressad.om.o n;
    private String o0;
    private com.thinkup.expressad.m.o.o on;
    private boolean oo = true;
    private final int om = 3145728;

    public om() {
        com.thinkup.expressad.om.m.o();
        com.thinkup.expressad.foundation.m.m.n().om();
        com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
        this.n = oVarM;
        if (oVarM == null) {
            com.thinkup.expressad.om.m.o();
            this.n = com.thinkup.expressad.om.m.n();
        }
    }

    private void o(boolean z) {
        this.oo = z;
    }

    public final com.thinkup.expressad.m.o.o o(String str, boolean z, boolean z2, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        HttpURLConnection httpURLConnection;
        int i;
        HttpURLConnection httpURLConnection2 = null;
        if (!URLUtil.isNetworkUrl(str)) {
            return null;
        }
        String strReplace = str.replace(" ", "%20");
        this.on = new com.thinkup.expressad.m.o.o();
        try {
            httpURLConnection = (HttpURLConnection) new URL(strReplace).openConnection();
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
            if ((!z && !z2) || o0Var == null) {
                httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, com.thinkup.core.common.ooo.no.m0());
            }
            if (z && o0Var != null && o0Var.m00() == 1) {
                httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, com.thinkup.core.common.ooo.no.m0());
            }
            if (z2 && o0Var != null && o0Var.onn() == 1) {
                httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, com.thinkup.core.common.ooo.no.m0());
            }
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
            if (this.n.ooo() && !TextUtils.isEmpty(this.o0)) {
                httpURLConnection.setRequestProperty("referer", this.o0);
            }
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.connect();
            this.on.o = httpURLConnection.getHeaderField("Location");
            this.on.o0 = httpURLConnection.getHeaderField("Referer");
            this.on.om = httpURLConnection.getResponseCode();
            this.on.m = httpURLConnection.getContentType();
            this.on.oo = httpURLConnection.getContentLength();
            this.on.n = httpURLConnection.getContentEncoding();
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(this.on.n);
            com.thinkup.expressad.m.o.o oVar = this.on;
            if (oVar.om == 200 && this.oo && (i = oVar.oo) > 0 && i < 3145728 && !TextUtils.isEmpty(strReplace)) {
                try {
                    String strO = o(httpURLConnection.getInputStream(), zEqualsIgnoreCase);
                    if (!TextUtils.isEmpty(strO)) {
                        byte[] bytes = strO.getBytes();
                        if (bytes.length > 0 && bytes.length < 3145728) {
                            this.on.on = strO.trim();
                        }
                    }
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
            this.o0 = strReplace;
            httpURLConnection.disconnect();
            return this.on;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection2 = httpURLConnection;
            try {
                this.on.m0 = th.getMessage();
                return this.on;
            } finally {
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003a A[Catch: all -> 0x000f, TryCatch #5 {all -> 0x000f, blocks: (B:4:0x0008, B:9:0x0013, B:22:0x0036, B:24:0x003a, B:25:0x0047), top: B:41:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[Catch: Exception -> 0x0031, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0031, blocks: (B:18:0x002d, B:27:0x004c), top: B:39:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String o(java.io.InputStream r4, boolean r5) throws java.lang.Throwable {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            if (r5 == 0) goto L13
            java.util.zip.GZIPInputStream r5 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r5.<init>(r4)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r4 = r5
            goto L13
        Lf:
            r4 = move-exception
            goto L54
        L11:
            r4 = move-exception
            goto L36
        L13:
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r2.<init>(r4)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
            r5.<init>(r2)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L11
        L1d:
            java.lang.String r4 = r5.readLine()     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L2a
            if (r4 == 0) goto L2d
            r0.append(r4)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L2a
            goto L1d
        L27:
            r4 = move-exception
            r1 = r5
            goto L54
        L2a:
            r4 = move-exception
            r1 = r5
            goto L36
        L2d:
            r5.close()     // Catch: java.lang.Exception -> L31
            goto L4f
        L31:
            r4 = move-exception
            r4.getMessage()
            goto L4f
        L36:
            com.thinkup.expressad.m.o.o r5 = r3.on     // Catch: java.lang.Throwable -> Lf
            if (r5 != 0) goto L47
            com.thinkup.expressad.m.o.o r5 = new com.thinkup.expressad.m.o.o     // Catch: java.lang.Throwable -> Lf
            r5.<init>()     // Catch: java.lang.Throwable -> Lf
            r3.on = r5     // Catch: java.lang.Throwable -> Lf
            java.lang.String r2 = r4.getMessage()     // Catch: java.lang.Throwable -> Lf
            r5.m0 = r2     // Catch: java.lang.Throwable -> Lf
        L47:
            r4.getMessage()     // Catch: java.lang.Throwable -> Lf
            if (r1 == 0) goto L4f
            r1.close()     // Catch: java.lang.Exception -> L31
        L4f:
            java.lang.String r4 = r0.toString()
            return r4
        L54:
            if (r1 == 0) goto L5e
            r1.close()     // Catch: java.lang.Exception -> L5a
            goto L5e
        L5a:
            r5 = move-exception
            r5.getMessage()
        L5e:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.m.om.o(java.io.InputStream, boolean):java.lang.String");
    }
}
