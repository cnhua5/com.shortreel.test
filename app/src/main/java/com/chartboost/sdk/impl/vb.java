package com.chartboost.sdk.impl;

import android.content.Context;
import android.webkit.WebChromeClient;
import android.widget.RelativeLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001a\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/chartboost/sdk/impl/vb;", "Landroid/widget/RelativeLayout;", "", "a", "()V", "Lcom/chartboost/sdk/impl/p2;", "Lcom/chartboost/sdk/impl/p2;", "getWebView", "()Lcom/chartboost/sdk/impl/p2;", "setWebView", "(Lcom/chartboost/sdk/impl/p2;)V", "webView", "Landroid/webkit/WebChromeClient;", "b", "Landroid/webkit/WebChromeClient;", "getWebChromeClient", "()Landroid/webkit/WebChromeClient;", "setWebChromeClient", "(Landroid/webkit/WebChromeClient;)V", "webChromeClient", "c", "Landroid/widget/RelativeLayout;", "getWebViewContainer", "()Landroid/widget/RelativeLayout;", "setWebViewContainer", "(Landroid/widget/RelativeLayout;)V", "webViewContainer", "Lcom/chartboost/sdk/impl/a8;", "d", "Lcom/chartboost/sdk/impl/a8;", "getLastOrientation", "()Lcom/chartboost/sdk/impl/a8;", "setLastOrientation", "(Lcom/chartboost/sdk/impl/a8;)V", "lastOrientation", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public abstract class vb extends RelativeLayout {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public p2 webView;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public WebChromeClient webChromeClient;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout webViewContainer;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public a8 lastOrientation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setFocusableInTouchMode(true);
        requestFocus();
    }

    public void a() {
        Unit unit;
        p2 p2Var = this.webView;
        if (p2Var == null) {
            b7.a("Webview is null on destroyWebview", (Throwable) null, 2, (Object) null);
            return;
        }
        RelativeLayout relativeLayout = this.webViewContainer;
        if (relativeLayout != null) {
            relativeLayout.removeView(p2Var);
            removeView(relativeLayout);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            b7.a("webViewContainer is null destroyWebview", (Throwable) null, 2, (Object) null);
        }
        p2 p2Var2 = this.webView;
        if (p2Var2 != null) {
            p2Var2.loadUrl("about:blank");
            p2Var2.onPause();
            p2Var2.removeAllViews();
            p2Var2.destroy();
        }
        removeAllViews();
    }

    @Nullable
    public final a8 getLastOrientation() {
        return this.lastOrientation;
    }

    @Nullable
    public final WebChromeClient getWebChromeClient() {
        return this.webChromeClient;
    }

    @Nullable
    public final p2 getWebView() {
        return this.webView;
    }

    @Nullable
    public final RelativeLayout getWebViewContainer() {
        return this.webViewContainer;
    }

    public final void setLastOrientation(@Nullable a8 a8Var) {
        this.lastOrientation = a8Var;
    }

    public final void setWebChromeClient(@Nullable WebChromeClient webChromeClient) {
        this.webChromeClient = webChromeClient;
    }

    public final void setWebView(@Nullable p2 p2Var) {
        this.webView = p2Var;
    }

    public final void setWebViewContainer(@Nullable RelativeLayout relativeLayout) {
        this.webViewContainer = relativeLayout;
    }
}
