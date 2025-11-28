package com.thinkup.expressad.atsignalcommon.m;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.applovin.impl.sdk.utils.JsonUtils;

/* loaded from: classes7.dex */
public class o implements com.thinkup.expressad.atsignalcommon.windvane.n {
    protected static final String o = "RVWindVaneWebView";

    @Override // com.thinkup.core.express.web.n
    public void loadingResourceStatus(WebView webView, int i) {
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.n
    public void o(Object obj) {
    }

    @Override // com.thinkup.core.express.web.n
    public void onPageFinished(WebView webView, String str) {
    }

    @Override // com.thinkup.core.express.web.n
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
    }

    @Override // com.thinkup.core.express.web.n
    public void onProgressChanged(WebView webView, int i) {
    }

    @Override // com.thinkup.core.express.web.n
    public void onReceivedError(WebView webView, int i, String str, String str2) {
    }

    @Override // com.thinkup.core.express.web.n
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
    }

    @Override // com.thinkup.core.express.web.n
    public void onRenderProcessGone(WebView webView) {
    }

    @Override // com.thinkup.core.express.web.n
    public void readyState(WebView webView, int i) {
    }

    @Override // com.thinkup.core.express.web.n
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return true;
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.n
    public void o(Object obj, String str) {
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.n
    public void o(String str, int i, int i2) {
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.n
    public String o(String str) {
        return JsonUtils.EMPTY_JSON;
    }
}
