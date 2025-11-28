package com.thinkup.basead.mraid;

import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* loaded from: classes7.dex */
public class mm extends WebChromeClient {
    private static final String m = "H5_ENTRY";
    private com.thinkup.core.express.web.n n;
    MraidBaseWebView o;

    public mm(MraidBaseWebView mraidBaseWebView) {
        this.o = mraidBaseWebView;
    }

    public final void o(com.thinkup.core.express.web.n nVar) {
        this.n = nVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        o signalCommunication = this.o.getSignalCommunication();
        if (signalCommunication == null || str3 == null || !signalCommunication.o(str3)) {
            return false;
        }
        signalCommunication.m(str2);
        jsPromptResult.confirm("");
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        com.thinkup.core.express.web.n nVar = this.n;
        if (nVar != null) {
            nVar.onProgressChanged(webView, i);
        }
    }
}
