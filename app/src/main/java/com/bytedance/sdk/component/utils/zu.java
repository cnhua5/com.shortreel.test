package com.bytedance.sdk.component.utils;

import android.annotation.TargetApi;
import android.webkit.WebView;
import com.bytedance.applog.util.WebViewJsUtil;

/* loaded from: classes3.dex */
public class zu {
    private static final fxn fxn = new kg();

    public static class fxn {
        private fxn() {
        }

        public void fxn(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    @TargetApi(19)
    public static class kg extends fxn {
        private kg() {
            super();
        }

        @Override // com.bytedance.sdk.component.utils.zu.fxn
        public void fxn(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            if (str != null && str.startsWith(WebViewJsUtil.JS_URL_PREFIX)) {
                try {
                    webView.evaluateJavascript(str, null);
                    return;
                } catch (Throwable th) {
                    boolean z = th instanceof IllegalStateException;
                }
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    public static void fxn(WebView webView, String str) {
        fxn.fxn(webView, str);
    }
}
