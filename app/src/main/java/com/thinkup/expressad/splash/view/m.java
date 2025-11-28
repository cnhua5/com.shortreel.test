package com.thinkup.expressad.splash.view;

import android.graphics.Bitmap;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.applog.util.WebViewJsUtil;
import com.thinkup.core.common.ooo.omm;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.splash.js.SplashJSBridgeImpl;

/* loaded from: classes7.dex */
public final class m extends com.thinkup.core.express.web.m {
    private final String m = "SplashWebViewClient";
    com.thinkup.expressad.splash.o0.o o;

    private void o(com.thinkup.expressad.splash.o0.o oVar) {
        if (oVar != null) {
            this.o = oVar;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        try {
            webView.evaluateJavascript(WebViewJsUtil.JS_URL_PREFIX + omm.o().m(), new ValueCallback<String>() { // from class: com.thinkup.expressad.splash.view.m.1
                private static void o() {
                }

                @Override // android.webkit.ValueCallback
                public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                }
            });
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.core.express.web.m, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            WindVaneWebView windVaneWebView = (WindVaneWebView) webView;
            if (System.currentTimeMillis() - windVaneWebView.lastTouchTime > com.thinkup.expressad.m.n.o.n) {
                o0 o0Var = ((SplashJSBridgeImpl) windVaneWebView.getObject()).getmCampaignList().get(0);
                windVaneWebView.getUrl();
                com.thinkup.expressad.m.n.o.o(o0Var);
                return false;
            }
            com.thinkup.expressad.splash.o0.o oVar = this.o;
            if (oVar == null) {
                return true;
            }
            oVar.m(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
