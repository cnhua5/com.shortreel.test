package com.bytedance.sdk.component.fxn;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.bytedance.applog.util.WebViewJsUtil;

/* loaded from: classes3.dex */
public class dx extends fxn {
    static final /* synthetic */ boolean hie = true;
    protected WebView jq;
    protected String tw;

    @Override // com.bytedance.sdk.component.fxn.fxn
    public Context fxn(jq jqVar) {
        Context context = jqVar.rb;
        if (context != null) {
            return context;
        }
        WebView webView = jqVar.fxn;
        if (webView != null) {
            return webView.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @SuppressLint({"AddJavascriptInterface"})
    public void gff() {
        if (!hie && this.jq == null) {
            throw new AssertionError();
        }
        this.jq.addJavascriptInterface(this, this.tw);
    }

    public void hm() {
        this.jq.removeJavascriptInterface(this.tw);
    }

    @Override // com.bytedance.sdk.component.fxn.fxn
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @Override // com.bytedance.sdk.component.fxn.fxn
    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    public void kg(jq jqVar) {
        this.jq = jqVar.fxn;
        this.tw = jqVar.gff;
        if (jqVar.rlu) {
            return;
        }
        gff();
    }

    @Override // com.bytedance.sdk.component.fxn.fxn
    public String fxn() {
        return this.jq.getUrl();
    }

    @Override // com.bytedance.sdk.component.fxn.fxn
    public void kg() {
        super.kg();
        hm();
    }

    @Override // com.bytedance.sdk.component.fxn.fxn
    public void fxn(String str, zu zuVar) {
        if (zuVar != null && !TextUtils.isEmpty(zuVar.tw)) {
            String str2 = zuVar.tw;
            fxn(str, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
            return;
        }
        super.fxn(str, zuVar);
    }

    @Override // com.bytedance.sdk.component.fxn.fxn
    public void fxn(String str) {
        fxn(str, WebViewJsUtil.JS_URL_PREFIX + this.tw + "._handleMessageFromToutiao(" + str + ")");
    }

    private void fxn(String str, final String str2) {
        if (this.bh || TextUtils.isEmpty(str2)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.fxn.dx.1
            @Override // java.lang.Runnable
            public void run() {
                if (dx.this.bh) {
                    return;
                }
                try {
                    dx.this.jq.evaluateJavascript(str2, null);
                } catch (Throwable unused) {
                }
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.hm.post(runnable);
        } else {
            runnable.run();
        }
    }
}
