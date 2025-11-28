package com.thinkup.core.basead.ui.web;

import android.webkit.WebView;
import com.thinkup.core.common.on.oo0o;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public interface m {
    void callbackClickResult(oo0o oo0oVar);

    ooo getBaseAdContent();

    WebProgressBarView getWebProgressBarView();

    void onWebFinish();

    void onWebPageFinish(WebView webView, String str);

    void onWebPageLoadError(WebView webView, String str);

    void onWebPageStart(WebView webView, String str);

    void recordRedirectUrl(String str);

    boolean supportDeeplinkJump();
}
