package com.bytedance.sdk.openadsdk.core.widget.fxn;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.hm.mvp;
import com.bytedance.sdk.openadsdk.utils.ud;

/* loaded from: classes4.dex */
public class hm extends WebChromeClient {
    private static final String fxn = WebChromeClient.class.getSimpleName();
    private mvp gff;
    private com.bytedance.sdk.openadsdk.common.hm hm;
    private final ils kg;

    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.fxn.hm$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ String fxn;

        public AnonymousClass1(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ud.fxn(Uri.parse(str), hm.this.kg);
        }
    }

    public hm(ils ilsVar) {
        this.kg = ilsVar;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i, String str2) {
        if (!TextUtils.isEmpty(str)) {
            fxn(str);
        }
        super.onConsoleMessage(str, i, str2);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        mvp mvpVar = this.gff;
        if (mvpVar != null) {
            mvpVar.fxn(webView, i);
        }
        com.bytedance.sdk.openadsdk.common.hm hmVar = this.hm;
        if (hmVar != null) {
            hmVar.fxn(webView, i);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }

    private boolean fxn(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (str.regionMatches(true, 0, "bytedance:", 0, 10)) {
                zu.gff().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.fxn.hm.1
                    final /* synthetic */ String fxn;

                    public AnonymousClass1(String str2) {
                        str = str2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ud.fxn(Uri.parse(str), hm.this.kg);
                    }
                });
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public hm(ils ilsVar, mvp mvpVar, com.bytedance.sdk.openadsdk.common.hm hmVar) {
        this(ilsVar, mvpVar);
        this.hm = hmVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage == null || TextUtils.isEmpty(consoleMessage.message()) || !fxn(consoleMessage.message())) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    public hm(ils ilsVar, mvp mvpVar) {
        this.kg = ilsVar;
        this.gff = mvpVar;
    }
}
