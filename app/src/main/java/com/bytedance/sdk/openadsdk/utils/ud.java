package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;

/* loaded from: classes4.dex */
public class ud {
    public static void fxn(Uri uri, com.bytedance.sdk.openadsdk.core.ils ilsVar) {
        if (ilsVar == null || !ilsVar.fxn(uri)) {
            return;
        }
        try {
            ilsVar.kg(uri);
        } catch (Exception e) {
            e.toString();
        }
    }

    public static String fxn(WebView webView, int i) {
        if (webView == null) {
            return "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return "";
        }
        return userAgentString + " open_news open_news_u_s/" + i;
    }
}
