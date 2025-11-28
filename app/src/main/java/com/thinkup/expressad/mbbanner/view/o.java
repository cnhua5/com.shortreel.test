package com.thinkup.expressad.mbbanner.view;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.bytedance.applog.util.WebViewJsUtil;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.omm;
import com.thinkup.core.express.web.BaseWebView;
import com.thinkup.core.express.web.m;
import com.thinkup.expressad.foundation.o0.o0;
import java.util.List;

/* loaded from: classes7.dex */
public final class o extends m {
    List<o0> m;
    com.thinkup.expressad.mbbanner.o.n.o n;
    String o;
    private final String o0 = "BannerWebViewClient";

    public o(String str, List<o0> list, com.thinkup.expressad.mbbanner.o.n.o oVar) {
        this.o = str;
        this.m = list;
        this.n = oVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        try {
            webView.evaluateJavascript(WebViewJsUtil.JS_URL_PREFIX + omm.o().m(), new ValueCallback<String>() { // from class: com.thinkup.expressad.mbbanner.view.o.1
                private static void o() {
                }

                @Override // android.webkit.ValueCallback
                public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                }
            });
        } catch (Throwable unused) {
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // com.thinkup.core.express.web.m, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            BaseWebView baseWebView = (BaseWebView) webView;
            if (System.currentTimeMillis() - baseWebView.lastTouchTime > com.thinkup.expressad.m.n.o.n) {
                o0 o0Var = this.m.get(0);
                baseWebView.getUrl();
                com.thinkup.expressad.m.n.o.o(o0Var);
                return false;
            }
            if (this.m.size() > 1) {
                o0n.m().on().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                str = null;
            }
            com.thinkup.expressad.mbbanner.o.n.o oVar = this.n;
            if (oVar != null) {
                oVar.o(false, str);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
