package com.thinkup.basead.webtemplet;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;

/* loaded from: classes7.dex */
public interface n {
    void m();

    void m(WebView webView);

    void n();

    void o();

    void o(WebView webView);

    void o(WebView webView, int i, String str, String str2);

    void o(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError);

    void o(WebView webView, String str, Bitmap bitmap);

    boolean o(WebView webView, String str);

    void o0();
}
