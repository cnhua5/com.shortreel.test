package com.thinkup.core.basead.ui.web;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.thinkup.core.common.on.oo0o;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public final class o extends WebViewClient {
    private m o;

    public o(m mVar) {
        this.o = mVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        m mVar = this.o;
        if (mVar != null) {
            mVar.onWebPageFinish(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        m mVar = this.o;
        if (mVar != null) {
            mVar.onWebPageStart(webView, str);
            WebProgressBarView webProgressBarView = this.o.getWebProgressBarView();
            if (webProgressBarView != null) {
                webProgressBarView.setVisibility(0);
                webProgressBarView.setProgress(0);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        m mVar = this.o;
        if (mVar != null) {
            mVar.onWebPageLoadError(webView, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(26)
    public final boolean onRenderProcessGone(@Nullable WebView webView, @Nullable RenderProcessGoneDetail renderProcessGoneDetail) {
        m mVar = this.o;
        if (mVar == null) {
            return true;
        }
        mVar.onWebFinish();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!TextUtils.isEmpty(str) && !"about:blank".equals(str)) {
            m mVar = this.o;
            if (mVar != null) {
                mVar.recordRedirectUrl(str);
            }
            m mVar2 = this.o;
            if (mVar2 != null && mVar2.supportDeeplinkJump()) {
                oo0o oo0oVarO = com.thinkup.core.basead.o.n.o(webView.getContext(), str, this.o.getBaseAdContent());
                if (oo0oVarO.no) {
                    m mVar3 = this.o;
                    if (mVar3 != null) {
                        mVar3.callbackClickResult(oo0oVarO);
                    }
                    return true;
                }
                m mVar4 = this.o;
                if (mVar4 != null) {
                    mVar4.callbackClickResult(oo0oVarO);
                }
                oo0o oo0oVarO2 = com.thinkup.core.basead.o.n.o(str);
                m mVar5 = this.o;
                if (mVar5 != null) {
                    mVar5.callbackClickResult(oo0oVarO2);
                }
                if (!TextUtils.equals(oo0oVarO2.nn, str)) {
                    webView.loadUrl(oo0oVarO2.nn);
                    return true;
                }
            }
            if (!o0o.o0(str)) {
                return true;
            }
        }
        return false;
    }
}
