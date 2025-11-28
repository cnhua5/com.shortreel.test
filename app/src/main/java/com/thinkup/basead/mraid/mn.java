package com.thinkup.basead.mraid;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.bytedance.applog.util.WebViewJsUtil;
import com.thinkup.core.common.ooo.omm;

/* loaded from: classes7.dex */
public final class mn extends com.thinkup.core.express.web.m {
    String m;
    oo n;
    final String o = mn.class.getSimpleName();

    public mn(String str) {
        this.m = str;
    }

    private void o(oo ooVar) {
        this.n = ooVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        try {
            webView.evaluateJavascript(WebViewJsUtil.JS_URL_PREFIX + omm.o().m(), new ValueCallback<String>() { // from class: com.thinkup.basead.mraid.mn.1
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
        oo ooVar;
        try {
            if (!TextUtils.equals(str, this.m) && (ooVar = this.n) != null) {
                ooVar.open(str);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
