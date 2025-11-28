package com.thinkup.expressad.foundation.webview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.thinkup.core.common.ooo.mn;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import java.lang.reflect.Method;

/* loaded from: classes7.dex */
public class BrowserView extends LinearLayout {
    private static final String o = "BrowserView";
    private String m;
    private ProgressBar n;
    private WebView o0;
    private o om;
    private o0 on;
    private ToolBar oo;

    public interface o {
        void m();

        void n();

        void o();

        boolean o0();

        void om();

        void oo();
    }

    public BrowserView(Context context, o0 o0Var) throws Resources.NotFoundException {
        super(context);
        this.on = o0Var;
        init();
    }

    public void destroy() {
        WebView webView = this.o0;
        if (webView != null) {
            webView.stopLoading();
            this.o0.setWebViewClient(null);
            this.o0.destroy();
            this.o0 = null;
            removeAllViews();
        }
    }

    public void init() throws Resources.NotFoundException {
        setOrientation(1);
        setGravity(17);
        ProgressBar progressBar = new ProgressBar(getContext());
        this.n = progressBar;
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
        try {
            if (this.o0 == null) {
                this.o0 = m();
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            this.o0.setLayoutParams(layoutParams);
        } catch (Throwable unused) {
        }
        this.oo = new ToolBar(getContext());
        this.oo.setLayoutParams(new LinearLayout.LayoutParams(-1, oom.m(getContext(), 40.0f)));
        this.oo.setBackgroundColor(-1);
        addView(this.n);
        WebView webView = this.o0;
        if (webView != null) {
            addView(webView);
        }
        addView(this.oo);
        this.n.initResource(true);
        this.oo.getItem("backward").setEnabled(false);
        this.oo.getItem("forward").setEnabled(false);
        this.oo.setOnItemClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.foundation.webview.BrowserView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (BrowserView.this.o0 != null) {
                    BrowserView.this.o0.stopLoading();
                }
                String str = (String) view.getTag();
                boolean z = false;
                if (TextUtils.equals(str, "backward")) {
                    BrowserView.this.oo.getItem("forward").setEnabled(true);
                    if (BrowserView.this.o0 != null && BrowserView.this.o0.canGoBack()) {
                        BrowserView.this.o0.goBack();
                    }
                    View item = BrowserView.this.oo.getItem("backward");
                    if (BrowserView.this.o0 != null && BrowserView.this.o0.canGoBack()) {
                        z = true;
                    }
                    item.setEnabled(z);
                    return;
                }
                if (TextUtils.equals(str, "forward")) {
                    BrowserView.this.oo.getItem("backward").setEnabled(true);
                    if (BrowserView.this.o0 != null && BrowserView.this.o0.canGoForward()) {
                        BrowserView.this.o0.goForward();
                    }
                    View item2 = BrowserView.this.oo.getItem("forward");
                    if (BrowserView.this.o0 != null && BrowserView.this.o0.canGoForward()) {
                        z = true;
                    }
                    item2.setEnabled(z);
                    return;
                }
                if (!TextUtils.equals(str, "refresh")) {
                    if (!TextUtils.equals(str, "exits") || BrowserView.this.om == null) {
                        return;
                    }
                    o unused2 = BrowserView.this.om;
                    return;
                }
                BrowserView.this.oo.getItem("backward").setEnabled(BrowserView.this.o0 != null && BrowserView.this.o0.canGoBack());
                View item3 = BrowserView.this.oo.getItem("forward");
                if (BrowserView.this.o0 != null && BrowserView.this.o0.canGoForward()) {
                    z = true;
                }
                item3.setEnabled(z);
                if (BrowserView.this.o0 != null) {
                    BrowserView.this.o0.loadUrl(BrowserView.this.m);
                }
            }
        });
    }

    public void loadUrl(String str) {
        WebView webView = this.o0;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    public void setListener(o oVar) {
        this.om = oVar;
    }

    public void setWebView(WebView webView) {
        this.o0 = webView;
    }

    public static final class DownloadListener implements android.webkit.DownloadListener {
        private o0 campaignEx;
        private String title;

        public DownloadListener(o0 o0Var) {
            this.campaignEx = o0Var;
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public DownloadListener() {
        }
    }

    private WebView m() {
        WebView webView = new WebView(getContext());
        try {
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setCacheMode(-1);
            settings.setAllowFileAccess(true);
            settings.setBuiltInZoomControls(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setDomStorageEnabled(true);
            settings.setSupportZoom(false);
            settings.setSavePassword(false);
            settings.setDatabaseEnabled(true);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    settings.setSafeBrowsingEnabled(false);
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            settings.setMediaPlaybackRequiresUserGesture(false);
            try {
                settings.setAllowUniversalAccessFromFileURLs(false);
            } catch (Throwable th2) {
                th2.getMessage();
            }
            try {
                settings.setMixedContentMode(1);
            } catch (Exception e) {
                e.getMessage();
            }
            try {
                Method declaredMethod = WebSettings.class.getDeclaredMethod(mn.m("c2V0TWl4ZWRDb250ZW50TW9kZQ=="), Integer.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(settings, 0);
            } catch (Throwable unused) {
            }
            settings.setDatabaseEnabled(true);
            String path = getContext().getDir("database", 0).getPath();
            settings.setDatabasePath(path);
            settings.setGeolocationEnabled(true);
            settings.setGeolocationDatabasePath(path);
            try {
                Method declaredMethod2 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(settings, Boolean.FALSE);
            } catch (Exception e2) {
                e2.getMessage();
            }
            try {
                settings.setAllowFileAccessFromFileURLs(false);
                settings.setAllowUniversalAccessFromFileURLs(false);
            } catch (Throwable unused2) {
            }
        } catch (Throwable th3) {
            th3.getMessage();
        }
        webView.setDownloadListener(new DownloadListener(this.on));
        webView.setWebViewClient(new WebViewClient() { // from class: com.thinkup.expressad.foundation.webview.BrowserView.2
            @Override // android.webkit.WebViewClient
            public final void onLoadResource(WebView webView2, String str) {
                super.onLoadResource(webView2, str);
                if (BrowserView.this.om != null) {
                    o unused3 = BrowserView.this.om;
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView2, String str) {
                if (BrowserView.this.om != null) {
                    o unused3 = BrowserView.this.om;
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                BrowserView.this.m = str;
                if (BrowserView.this.om != null) {
                    o unused3 = BrowserView.this.om;
                }
                BrowserView.this.n.setVisible(true);
                BrowserView.this.n.setProgressState(5);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView2, int i, String str, String str2) {
                if (BrowserView.this.om != null) {
                    o unused3 = BrowserView.this.om;
                }
            }

            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                if (webView2 != null) {
                    try {
                        ViewGroup viewGroup = (ViewGroup) webView2.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(webView2);
                        }
                        webView2.destroy();
                    } catch (Throwable th4) {
                        th4.getMessage();
                        return true;
                    }
                }
                if (BrowserView.this.om != null) {
                    o unused3 = BrowserView.this.om;
                }
                return true;
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                BrowserView.this.oo.getItem("backward").setEnabled(true);
                BrowserView.this.oo.getItem("forward").setEnabled(false);
                if (BrowserView.this.om != null) {
                    return BrowserView.this.om.o0();
                }
                return false;
            }
        });
        webView.setWebChromeClient(nm.oo() <= 10 ? new WebChromeClient() { // from class: com.thinkup.expressad.foundation.webview.BrowserView.3
            @Override // android.webkit.WebChromeClient
            public final boolean onJsAlert(WebView webView2, String str, String str2, JsResult jsResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsConfirm(WebView webView2, String str, String str2, JsResult jsResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsPrompt(WebView webView2, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView2, int i) {
                if (i == 100) {
                    BrowserView.this.n.setProgressState(7);
                    new Handler().postDelayed(new Runnable() { // from class: com.thinkup.expressad.foundation.webview.BrowserView.3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            BrowserView.this.n.setVisible(false);
                        }
                    }, 200L);
                }
            }
        } : new WebChromeClient() { // from class: com.thinkup.expressad.foundation.webview.BrowserView.4
            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView2, int i) {
                if (i == 100) {
                    BrowserView.this.n.setProgressState(7);
                    new Handler().postDelayed(new Runnable() { // from class: com.thinkup.expressad.foundation.webview.BrowserView.4.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            BrowserView.this.n.setVisible(false);
                        }
                    }, 200L);
                }
            }
        });
        return webView;
    }

    private void o() {
        ProgressBar progressBar = new ProgressBar(getContext());
        this.n = progressBar;
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
        try {
            if (this.o0 == null) {
                this.o0 = m();
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            this.o0.setLayoutParams(layoutParams);
        } catch (Throwable unused) {
        }
        this.oo = new ToolBar(getContext());
        this.oo.setLayoutParams(new LinearLayout.LayoutParams(-1, oom.m(getContext(), 40.0f)));
        this.oo.setBackgroundColor(-1);
        addView(this.n);
        WebView webView = this.o0;
        if (webView != null) {
            addView(webView);
        }
        addView(this.oo);
    }

    public BrowserView(Context context) throws Resources.NotFoundException {
        super(context);
        init();
    }

    public BrowserView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        init();
    }
}
