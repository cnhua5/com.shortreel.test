package com.thinkup.expressad.atsignalcommon.windvane;

import android.text.TextUtils;
import android.webkit.WebView;

/* loaded from: classes7.dex */
public abstract class o implements com.thinkup.core.express.o0.m {
    @Override // com.thinkup.core.express.o0.m
    public final void m(Object obj, String str) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (TextUtils.isEmpty(str)) {
                String.format("javascript:window.MvBridge.onFailure(%s,'');", mVar.on);
            } else {
                str = com.thinkup.core.express.o0.o0.n(str);
            }
            String str2 = String.format("javascript:window.MvBridge.onFailure(%s,'%s');", mVar.on, str);
            WindVaneWebView windVaneWebView = mVar.o;
            if (windVaneWebView != null) {
                try {
                    windVaneWebView.loadUrl(str2);
                } catch (Exception e) {
                    e.printStackTrace();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    @Override // com.thinkup.core.express.o0.m
    public final void o(Object obj, String str, String str2) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            String str3 = TextUtils.isEmpty(str2) ? String.format("javascript:window.MvBridge.fireEvent('%s', '');", str) : String.format("javascript:window.MvBridge.fireEvent('%s','%s');", str, com.thinkup.core.express.o0.o0.n(str2));
            WindVaneWebView windVaneWebView = mVar.o;
            if (windVaneWebView != null) {
                try {
                    windVaneWebView.loadUrl(str3);
                } catch (Exception e) {
                    e.printStackTrace();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    private static void o(WebView webView, String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str2)) {
            str3 = String.format("javascript:window.MvBridge.fireEvent('%s', '');", str);
        } else {
            str3 = String.format("javascript:window.MvBridge.fireEvent('%s','%s');", str, com.thinkup.core.express.o0.o0.n(str2));
        }
        if (webView != null) {
            try {
                webView.loadUrl(str3);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
