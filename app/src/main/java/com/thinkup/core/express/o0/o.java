package com.thinkup.core.express.o0;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.thinkup.core.express.web.BaseWebView;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class o implements m {
    public static void o(WebView webView, String str, String str2) {
        String str3 = TextUtils.isEmpty(str2) ? String.format("javascript:window.WindVane.fireEvent('%s', '');", str) : String.format("javascript:window.WindVane.fireEvent('%s','%s');", str, o0.n(str2));
        if (webView != null) {
            if ((webView instanceof BaseWebView) && ((BaseWebView) webView).isDestroyed()) {
                return;
            }
            try {
                webView.loadUrl(str3);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void o(WebView webView) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("api_version", "1.0.0");
            o(webView, com.thinkup.core.express.o.n.m, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception unused) {
            o(webView, com.thinkup.core.express.o.n.m, "");
        } catch (Throwable unused2) {
            o(webView, com.thinkup.core.express.o.n.m, "");
        }
    }
}
