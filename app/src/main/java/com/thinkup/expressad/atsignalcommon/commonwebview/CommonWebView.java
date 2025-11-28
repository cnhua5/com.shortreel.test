package com.thinkup.expressad.atsignalcommon.commonwebview;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import com.thinkup.core.basead.o.n;
import com.thinkup.core.express.web.BaseWebView;
import com.thinkup.expressad.atsignalcommon.commonwebview.ToolBar;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.m0.ooo;
import com.thinkup.expressad.foundation.webview.ProgressBar;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class CommonWebView extends LinearLayout {
    public static int DEFAULT_JUMP_TIMEOUT = 10000;
    private static final String oo = "CommonWebView";
    protected ToolBar m;
    private int m0;
    private View.OnClickListener mm;
    private com.thinkup.expressad.atsignalcommon.commonwebview.m mn;
    private RelativeLayout mo;
    protected ProgressBar n;
    private com.thinkup.expressad.atsignalcommon.commonwebview.o n0;
    private View.OnClickListener nm;
    private View.OnClickListener nn;
    private View.OnClickListener no;
    protected ToolBar o;
    protected BaseWebView o0;
    private View.OnClickListener o00;
    private int o0m;
    private WebViewClient o0n;
    private Handler o0o;
    private ProgressBar om;
    private int on;
    private String oo0;
    private boolean oom;
    private final Runnable oon;
    private m ooo;

    /* renamed from: com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView$4, reason: invalid class name */
    public class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseWebView baseWebView = CommonWebView.this.o0;
            if (baseWebView != null) {
                baseWebView.stopLoading();
                String str = (String) view.getTag();
                if (TextUtils.equals(str, "backward")) {
                    CommonWebView.this.m.getItem("forward").setEnabled(true);
                    if (CommonWebView.this.o0.canGoBack()) {
                        CommonWebView.this.o0.goBack();
                    }
                    CommonWebView.this.m.getItem("backward").setEnabled(CommonWebView.this.o0.canGoBack());
                    if (CommonWebView.this.no != null) {
                        CommonWebView.this.no.onClick(view);
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(str, "forward")) {
                    CommonWebView.this.m.getItem("backward").setEnabled(true);
                    if (CommonWebView.this.o0.canGoForward()) {
                        CommonWebView.this.o0.goForward();
                    }
                    CommonWebView.this.m.getItem("forward").setEnabled(CommonWebView.this.o0.canGoForward());
                    if (CommonWebView.this.nm != null) {
                        CommonWebView.this.nm.onClick(view);
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(str, "refresh")) {
                    CommonWebView.this.m.getItem("backward").setEnabled(CommonWebView.this.o0.canGoBack());
                    CommonWebView.this.m.getItem("forward").setEnabled(CommonWebView.this.o0.canGoForward());
                    CommonWebView.this.o0.reload();
                    if (CommonWebView.this.nn != null) {
                        CommonWebView.this.nn.onClick(view);
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(str, "exits")) {
                    if (CommonWebView.this.mm != null) {
                        CommonWebView.this.mm.onClick(view);
                    }
                } else if (TextUtils.equals(str, "open_by_browser")) {
                    if (CommonWebView.this.o00 != null) {
                        CommonWebView.this.o00.onClick(view);
                    }
                    n.o(CommonWebView.this.getContext(), CommonWebView.this.o0.getUrl());
                }
            }
        }
    }

    /* renamed from: com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView$5, reason: invalid class name */
    public class AnonymousClass5 extends WebViewClient {
        public AnonymousClass5() {
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            CommonWebView.this.m.getItem("backward").setEnabled(true);
            CommonWebView.this.m.getItem("forward").setEnabled(false);
            return false;
        }
    }

    public interface m {
        void o();
    }

    public interface o {
        void o();
    }

    public CommonWebView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.oon = new Runnable() { // from class: com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.1
            @Override // java.lang.Runnable
            public final void run() {
                int unused = CommonWebView.this.o0m;
                if (CommonWebView.this.ooo != null) {
                    CommonWebView.this.oom = false;
                    m mVar = CommonWebView.this.ooo;
                    String unused2 = CommonWebView.this.oo0;
                    mVar.o();
                }
            }
        };
        init();
    }

    public static /* synthetic */ void mn(CommonWebView commonWebView) {
        commonWebView.o0o.removeCallbacks(commonWebView.oon);
    }

    public void addWebChromeClient(WebChromeClient webChromeClient) {
        this.n0.o(webChromeClient);
    }

    public void addWebViewClient(WebViewClient webViewClient) {
        this.mn.o(webViewClient);
    }

    public View findToolBarButton(String str) {
        ToolBar toolBar;
        ToolBar toolBar2 = this.o;
        View item = toolBar2 != null ? toolBar2.getItem(str) : null;
        return (item != null || (toolBar = this.m) == null) ? item : toolBar.getItem(str);
    }

    public String getUrl() {
        BaseWebView baseWebView = this.o0;
        return baseWebView == null ? "" : baseWebView.getUrl();
    }

    public WebView getWebView() {
        return this.o0;
    }

    public void hideCustomizedToolBar() {
        ToolBar toolBar = this.o;
        if (toolBar != null) {
            toolBar.setVisibility(8);
        }
    }

    public void hideDefaultToolBar() {
        ToolBar toolBar = this.m;
        if (toolBar != null) {
            toolBar.setVisibility(8);
        }
    }

    public void hideToolBarButton(String str) {
        View viewFindToolBarButton = findToolBarButton(str);
        if (viewFindToolBarButton != null) {
            viewFindToolBarButton.setVisibility(8);
        }
    }

    public void hideToolBarTitle() {
        this.o.hideTitle();
    }

    public void init() {
        setOrientation(1);
        setGravity(17);
        this.mo = new RelativeLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        addView(this.mo, layoutParams);
        this.on = oom.m(getContext(), 40.0f);
        this.m0 = oom.m(getContext(), 40.0f);
        this.mn = new com.thinkup.expressad.atsignalcommon.commonwebview.m();
        this.n0 = new com.thinkup.expressad.atsignalcommon.commonwebview.o();
        initWebview();
    }

    public void initWebview() {
        try {
            if (this.o0 == null) {
                this.o0 = new BaseWebView(getContext());
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(10);
            this.o0.setLayoutParams(layoutParams);
            BaseWebView baseWebView = this.o0;
            com.thinkup.core.express.web.m mVar = baseWebView.mWebViewClient;
            baseWebView.setWebViewClient(this.mn);
            this.o0.setWebChromeClient(this.n0);
            addWebViewClient(mVar);
        } catch (Throwable unused) {
        }
        this.mo.addView(this.o0);
    }

    public void loadUrl(String str) {
        this.o0.loadUrl(str);
        if (this.o0n != null) {
            n();
        }
    }

    public void onBackwardClicked(View.OnClickListener onClickListener) {
        this.no = onClickListener;
    }

    public void onForwardClicked(View.OnClickListener onClickListener) {
        this.nm = onClickListener;
    }

    public void onOpenByBrowserClicked(View.OnClickListener onClickListener) {
        this.o00 = onClickListener;
    }

    public void onRefreshClicked(View.OnClickListener onClickListener) {
        this.nn = onClickListener;
    }

    public void removeWebChromeClient(WebChromeClient webChromeClient) {
        this.n0.m(webChromeClient);
    }

    public void removeWebViewClient(WebViewClient webViewClient) {
        this.mn.m(webViewClient);
    }

    public void setCustomizedToolBarFloating() {
        ((ViewGroup) this.o.getParent()).removeView(this.o);
        this.mo.addView(this.o);
    }

    public void setCustomizedToolBarUnfloating() {
        ((ViewGroup) this.o.getParent()).removeView(this.o);
        addView(this.o, 0);
    }

    public void setExitsClickListener(View.OnClickListener onClickListener) {
        this.mm = onClickListener;
    }

    public void setPageLoadTimtout(int i) {
        this.o0m = i;
        if (this.o0o == null) {
            this.o0o = new Handler(Looper.getMainLooper());
        }
        if (this.o0n == null) {
            WebViewClient webViewClient = new WebViewClient() { // from class: com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.7
                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str) {
                    CommonWebView.this.oom = false;
                    CommonWebView.mn(CommonWebView.this);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    CommonWebView.this.oo0 = str;
                    if (CommonWebView.this.oom) {
                        return;
                    }
                    CommonWebView.this.oom = true;
                    CommonWebView.this.n();
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, int i2, String str, String str2) {
                    CommonWebView.this.oom = false;
                    CommonWebView.mn(CommonWebView.this);
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    CommonWebView.this.oo0 = str;
                    if (CommonWebView.this.oom) {
                        CommonWebView.mn(CommonWebView.this);
                    }
                    CommonWebView.this.oom = true;
                    CommonWebView.this.n();
                    return false;
                }
            };
            this.o0n = webViewClient;
            addWebViewClient(webViewClient);
        }
    }

    public void setPageLoadTimtoutListener(m mVar) {
        this.ooo = mVar;
    }

    public void setToolBarTitle(String str, int i) {
        this.o.setTitle(str, i);
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        addWebChromeClient(webChromeClient);
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        addWebViewClient(webViewClient);
    }

    public void showCustomizedToolBar() {
        ToolBar toolBar = this.o;
        if (toolBar != null) {
            toolBar.setVisibility(0);
        }
    }

    public void showDefaultToolBar() {
        ToolBar toolBar = this.m;
        if (toolBar != null) {
            toolBar.setVisibility(0);
        }
    }

    public void showToolBarButton(String str) {
        View viewFindToolBarButton = findToolBarButton(str);
        if (viewFindToolBarButton != null) {
            viewFindToolBarButton.setVisibility(0);
        }
    }

    public void showToolBarTitle() {
        this.o.showTitle();
    }

    public void useCustomizedToolBar(ArrayList<ToolBar.m> arrayList, boolean z) {
        o(arrayList, z);
    }

    public void useDeeplink() {
        addWebViewClient(new WebViewClient() { // from class: com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.6
            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (ooo.o.o(str) && n.o(webView.getContext(), str, (com.thinkup.core.common.on.ooo) null).no) {
                    return true;
                }
                return CommonWebView.this.o(webView, str);
            }
        });
    }

    public void useDefaultToolBar() {
        if (this.m == null) {
            this.m = new ToolBar(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.m0);
            layoutParams.bottomMargin = 0;
            this.m.setLayoutParams(layoutParams);
            this.m.setBackgroundColor(-1);
            this.m.setOnItemClickListener(new AnonymousClass4());
            addWebViewClient(new AnonymousClass5());
            addView(this.m);
        }
    }

    public void useProgressBar() throws Resources.NotFoundException {
        ProgressBar progressBar = new ProgressBar(getContext());
        this.n = progressBar;
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
        addWebViewClient(new WebViewClient() { // from class: com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.2
            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                CommonWebView.this.n.setVisible(true);
                CommonWebView.this.n.setProgressState(5);
            }
        });
        addWebChromeClient(new WebChromeClient() { // from class: com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.3
            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView, int i) {
                if (i == 100) {
                    CommonWebView.this.n.setProgressState(7);
                    new Handler().postDelayed(new Runnable() { // from class: com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            CommonWebView.this.n.setVisible(false);
                        }
                    }, 200L);
                }
            }
        });
        addView(this.n);
        this.n.initResource(true);
    }

    private void m() {
        this.o0o.removeCallbacks(this.oon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        this.o0o.postDelayed(this.oon, this.o0m);
    }

    public void setToolBarTitle(String str) {
        this.o.setTitle(str);
    }

    public void useCustomizedToolBar(ArrayList<ToolBar.m> arrayList) {
        o(arrayList, false);
    }

    public CommonWebView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.oon = new Runnable() { // from class: com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.1
            @Override // java.lang.Runnable
            public final void run() {
                int unused = CommonWebView.this.o0m;
                if (CommonWebView.this.ooo != null) {
                    CommonWebView.this.oom = false;
                    m mVar = CommonWebView.this.ooo;
                    String unused2 = CommonWebView.this.oo0;
                    mVar.o();
                }
            }
        };
        init();
    }

    private void o() {
        if (this.m != null) {
            return;
        }
        this.m = new ToolBar(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.m0);
        layoutParams.bottomMargin = 0;
        this.m.setLayoutParams(layoutParams);
        this.m.setBackgroundColor(-1);
        this.m.setOnItemClickListener(new AnonymousClass4());
        addWebViewClient(new AnonymousClass5());
        addView(this.m);
    }

    public CommonWebView(Context context) {
        super(context);
        this.oon = new Runnable() { // from class: com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.1
            @Override // java.lang.Runnable
            public final void run() {
                int unused = CommonWebView.this.o0m;
                if (CommonWebView.this.ooo != null) {
                    CommonWebView.this.oom = false;
                    m mVar = CommonWebView.this.ooo;
                    String unused2 = CommonWebView.this.oo0;
                    mVar.o();
                }
            }
        };
        init();
    }

    private void o(ArrayList<ToolBar.m> arrayList, boolean z) {
        if (this.o != null) {
            return;
        }
        ToolBar.o oVar = new ToolBar.o();
        oVar.m = 40;
        ToolBar.o.n = 80;
        ToolBar toolBar = new ToolBar(getContext(), oVar, arrayList);
        this.o = toolBar;
        toolBar.setBackgroundColor(Color.argb(153, 255, 255, 255));
        if (z) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.on);
            layoutParams.addRule(10);
            this.o.setLayoutParams(layoutParams);
            this.mo.addView(this.o);
            return;
        }
        this.o.setLayoutParams(new LinearLayout.LayoutParams(-1, this.on));
        addView(this.o, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(WebView webView, String str) {
        String str2;
        try {
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (!uri.getScheme().equals(ProxyConfig.MATCH_HTTP) && !uri.getScheme().equals("https")) {
            if (uri.getScheme().equals("intent")) {
                Intent uri2 = Intent.parseUri(str, 1);
                try {
                    str2 = uri2.getPackage();
                } catch (Throwable th2) {
                    th2.getMessage();
                }
                if (!TextUtils.isEmpty(str2) && getContext().getPackageManager().getLaunchIntentForPackage(str2) != null) {
                    uri2.addCategory("android.intent.category.BROWSABLE");
                    uri2.setComponent(null);
                    uri2.setSelector(null);
                    uri2.setFlags(268435456);
                    getContext().startActivity(uri2);
                    return true;
                }
                try {
                    String stringExtra = uri2.getStringExtra("browser_fallback_url");
                    if (!TextUtils.isEmpty(stringExtra)) {
                        Uri uri3 = Uri.parse(str);
                        if (!uri3.getScheme().equals(ProxyConfig.MATCH_HTTP) && !uri3.getScheme().equals("https")) {
                            str = stringExtra;
                        }
                        webView.loadUrl(stringExtra);
                        return false;
                    }
                } catch (Throwable th3) {
                    th3.getMessage();
                }
                th.getMessage();
                return false;
            }
            if (n.o(getContext(), str, "")) {
                return true;
            }
            if (!TextUtils.isEmpty(str) && !str.startsWith(ProxyConfig.MATCH_HTTP)) {
                if (!str.startsWith("https")) {
                    return true;
                }
            }
        }
        return false;
    }
}
