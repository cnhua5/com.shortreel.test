package com.thinkup.core.basead.ui.web;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.thinkup.core.common.n.oom;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o00;

/* loaded from: classes7.dex */
public class BaseWebView extends WebView {
    private static boolean o = false;
    protected boolean on;

    public BaseWebView(Context context) {
        super(context);
        o();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void m() {
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setCacheMode(-1);
    }

    private void n() {
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        getSettings().setAllowFileAccessFromFileURLs(false);
        getSettings().setAllowUniversalAccessFromFileURLs(false);
    }

    private static void o(Context context) {
    }

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.on) {
            return;
        }
        this.on = true;
        mon.o((View) this);
        stopLoading();
        setWebChromeClient(null);
        setWebViewClient(null);
        clearHistory();
        clearCache(true);
        getSettings().setJavaScriptEnabled(false);
        loadUrl("about:blank");
        removeAllViews();
        super.destroy();
    }

    public boolean isDestroyed() {
        return this.on;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, oom.o(getContext()).m());
    }

    public void o() {
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        getSettings().setAllowFileAccessFromFileURLs(false);
        getSettings().setAllowUniversalAccessFromFileURLs(false);
        com.thinkup.core.basead.ui.o.o.o(this);
        o00.o(this);
        if (o) {
            return;
        }
        getContext();
        o = true;
    }

    public BaseWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o();
    }

    public BaseWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        o();
    }
}
