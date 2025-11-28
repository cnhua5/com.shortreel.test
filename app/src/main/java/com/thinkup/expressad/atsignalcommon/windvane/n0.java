package com.thinkup.expressad.atsignalcommon.windvane;

import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* loaded from: classes7.dex */
public class n0 extends WebChromeClient {
    private static final String m = "H5_ENTRY";
    private com.thinkup.core.express.web.n n;
    WindVaneWebView o;

    public n0(WindVaneWebView windVaneWebView) {
        this.o = windVaneWebView;
    }

    public final void o(com.thinkup.core.express.web.n nVar) {
        this.n = nVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage.messageLevel() != ConsoleMessage.MessageLevel.LOG) {
            return super.onConsoleMessage(consoleMessage);
        }
        o0 signalCommunication = this.o.getSignalCommunication();
        if (signalCommunication != null) {
            String strMessage = consoleMessage.message();
            if (TextUtils.isEmpty(strMessage) || !strMessage.startsWith("mv://")) {
                return false;
            }
            if (strMessage.contains("wv_hybrid:") && signalCommunication.o("wv_hybrid:")) {
                signalCommunication.n(strMessage.substring(0, strMessage.lastIndexOf(" ") + 1));
                return true;
            }
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        o0 signalCommunication = this.o.getSignalCommunication();
        if (signalCommunication == null || str3 == null || !signalCommunication.o(str3)) {
            return false;
        }
        signalCommunication.n(str2);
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
