package com.thinkup.basead.webtemplet;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.mom;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import java.io.FileInputStream;

/* loaded from: classes7.dex */
public class mn extends WebViewClient {
    private final String m = mn.class.getSimpleName();
    private n n;
    on o;
    private String o0;

    private void o(WTWebView wTWebView) {
        this.o = new on(wTWebView);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.o0 = str;
        n nVar = this.n;
        if (nVar != null) {
            nVar.o(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        n nVar = this.n;
        if (nVar != null) {
            nVar.o(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        sslError.toString();
        n nVar = this.n;
        if (nVar != null) {
            nVar.o(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        "onRenderProcessGone:".concat(String.valueOf(renderProcessGoneDetail));
        if (webView != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                if (webView instanceof WTWebView) {
                    ((WTWebView) webView).release();
                } else {
                    webView.destroy();
                }
            } catch (Throwable unused) {
            }
        }
        n nVar = this.n;
        if (nVar != null) {
            nVar.o(webView);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (str.startsWith("file:")) {
            String str2 = "";
            String strReplace = str.replace(AdPayload.FILE_SCHEME, "");
            if (!mom.o(strReplace, com.thinkup.core.common.res.o0.o(o0n.m().on()).o(6))) {
                return null;
            }
            if (str.endsWith(".js")) {
                str2 = "application/javascript";
            } else if (str.endsWith(".html")) {
                str2 = "text/html";
            } else if (str.endsWith(".css")) {
                str2 = "text/css";
            }
            if (!TextUtils.isEmpty(str2)) {
                try {
                    File file = new File(strReplace);
                    if (file.exists()) {
                        return new WebResourceResponse(str2, "UTF-8", new FileInputStream(file));
                    }
                } catch (Throwable unused) {
                }
            }
        }
        WebResourceResponse webResourceResponseO = o(str);
        return webResourceResponseO != null ? webResourceResponseO : super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith(m0.o)) {
            n nVar = this.n;
            if (nVar != null) {
                nVar.o(webView, str);
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
        if (!TextUtils.isEmpty(str) && str.startsWith(m0.o) && this.o.o(m0.o)) {
            this.o.n(str);
        }
        return true;
    }

    @RequiresApi(api = 11)
    private static WebResourceResponse o(String str) {
        Bitmap bitmapM;
        try {
            if (TextUtils.isEmpty(str) || !m0.n(str) || (bitmapM = com.thinkup.core.common.res.m.o(o0n.m().on()).m(new com.thinkup.core.common.res.oo(1, str), 0, 0)) == null || bitmapM.isRecycled()) {
                return null;
            }
            return new WebResourceResponse(m0.o0(str), com.thinkup.expressad.foundation.on.o.moo0, com.thinkup.core.common.ooo.m0.o(bitmapM));
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public final void o(n nVar) {
        this.n = nVar;
    }
}
