package com.thinkup.expressad.atsignalcommon.windvane;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* loaded from: classes7.dex */
public final class no extends com.thinkup.core.express.web.m {
    public static final int n = 0;
    public static final String o = "WindVaneWebViewClient";
    public static final int o0 = 1;
    public static final String om = "1";
    public static boolean on = true;
    public static final String oo = "mmusdk_cache";
    protected String m;
    private int m0;
    private com.thinkup.core.express.web.n mo;

    public no() {
        this.m = null;
        this.m0 = 0;
    }

    private void m(com.thinkup.core.express.web.n nVar) {
        this.mo = nVar;
    }

    private static String o(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line + "\n");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return sb.toString();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.m = str;
        com.thinkup.core.express.web.n nVar = this.mo;
        if (nVar != null) {
            nVar.onPageStarted(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse webResourceResponseO = o(str);
        return webResourceResponseO != null ? webResourceResponseO : super.shouldInterceptRequest(webView, str);
    }

    private no(int i) {
        this.m = null;
        this.m0 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.webkit.WebResourceResponse o(java.lang.String r5) {
        /*
            r0 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto L5d
            boolean r1 = com.thinkup.core.express.o0.o0.o0(r5)     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L5d
            com.thinkup.expressad.foundation.m.m r1 = com.thinkup.expressad.foundation.m.m.n()     // Catch: java.lang.Throwable -> L5d
            android.content.Context r1 = r1.oo()     // Catch: java.lang.Throwable -> L5d
            com.thinkup.expressad.foundation.on.o0.m r1 = com.thinkup.expressad.foundation.on.o0.m.o(r1)     // Catch: java.lang.Throwable -> L5d
            boolean r2 = com.thinkup.expressad.foundation.m0.oom.o(r5)     // Catch: java.lang.Throwable -> L5d
            if (r2 != 0) goto L44
            java.lang.String r2 = com.thinkup.expressad.foundation.m0.ooo.o(r5)     // Catch: java.lang.Throwable -> L5d
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L5d
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L5d
            android.graphics.Bitmap r4 = r1.o(r5)     // Catch: java.lang.Throwable -> L5d
            if (r4 == 0) goto L33
            android.graphics.Bitmap r1 = r1.o(r5)     // Catch: java.lang.Throwable -> L5d
            goto L45
        L33:
            boolean r3 = r3.exists()     // Catch: java.lang.Throwable -> L5d
            if (r3 == 0) goto L44
            android.graphics.Bitmap r2 = com.thinkup.expressad.foundation.on.o0.o.o(r2)     // Catch: java.lang.Throwable -> L5d
            if (r2 == 0) goto L44
            r1.o(r5, r2)     // Catch: java.lang.Throwable -> L5d
            r1 = r2
            goto L45
        L44:
            r1 = r0
        L45:
            if (r1 == 0) goto L5d
            boolean r2 = r1.isRecycled()     // Catch: java.lang.Throwable -> L5d
            if (r2 != 0) goto L5d
            android.webkit.WebResourceResponse r2 = new android.webkit.WebResourceResponse     // Catch: java.lang.Throwable -> L5d
            java.lang.String r5 = com.thinkup.core.express.o0.o0.oo(r5)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r3 = "utf-8"
            java.io.InputStream r1 = com.thinkup.core.common.ooo.m0.o(r1)     // Catch: java.lang.Throwable -> L5d
            r2.<init>(r5, r3, r1)     // Catch: java.lang.Throwable -> L5d
            return r2
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.atsignalcommon.windvane.no.o(java.lang.String):android.webkit.WebResourceResponse");
    }
}
