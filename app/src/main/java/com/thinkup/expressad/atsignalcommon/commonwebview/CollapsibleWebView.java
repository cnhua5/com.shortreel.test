package com.thinkup.expressad.atsignalcommon.commonwebview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView;
import com.thinkup.expressad.atsignalcommon.commonwebview.ToolBar;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public class CollapsibleWebView extends CommonWebView {
    private static final String oo = "CollapsibleWebView";
    private CopyOnWriteArrayList<o> m0;
    private String mm;
    private String mo;
    private CopyOnWriteArrayList<CommonWebView.o> om;
    private CopyOnWriteArrayList<CommonWebView.o> on;

    /* renamed from: com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView$1, reason: invalid class name */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CollapsibleWebView.this.hideToolBarButton("doCollapse");
            CollapsibleWebView.this.showToolBarButton("doSpand");
            CollapsibleWebView.o(CollapsibleWebView.this);
        }
    }

    /* renamed from: com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView$2, reason: invalid class name */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CollapsibleWebView.this.hideToolBarButton("doSpand");
            CollapsibleWebView.this.showToolBarButton("doCollapse");
            CollapsibleWebView.m(CollapsibleWebView.this);
        }
    }

    public interface o {
        void m();

        void n();

        void o();

        void o(Map<String, String> map);
    }

    public CollapsibleWebView(Context context) {
        super(context);
    }

    private ToolBar.m m() {
        ToolBar.m mVar = new ToolBar.m("doSpand");
        mVar.n = "arrow_up_black";
        mVar.oo = new AnonymousClass2();
        return mVar;
    }

    private void n() {
        Iterator<o> it = this.m0.iterator();
        while (it.hasNext()) {
            it.next().o();
        }
    }

    private ToolBar.m o() {
        ToolBar.m mVar = new ToolBar.m("doCollapse");
        mVar.o0 = false;
        mVar.n = "arrow_down_white_blackbg";
        mVar.oo = new AnonymousClass1();
        return mVar;
    }

    private void o0() {
        Iterator<o> it = this.m0.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private void om() {
        Iterator<CommonWebView.o> it = this.om.iterator();
        while (it.hasNext()) {
            it.next().o();
        }
    }

    private void on() {
        Iterator<CommonWebView.o> it = this.on.iterator();
        while (it.hasNext()) {
            it.next().o();
        }
    }

    private void oo() {
        Iterator<o> it = this.m0.iterator();
        while (it.hasNext()) {
            it.next().n();
        }
    }

    public String getCollapseIconName() {
        return this.mo;
    }

    public String getExpandIconName() {
        return this.mm;
    }

    @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView
    public void init() throws Resources.NotFoundException {
        super.init();
        this.om = new CopyOnWriteArrayList<>();
        this.on = new CopyOnWriteArrayList<>();
        this.m0 = new CopyOnWriteArrayList<>();
        this.mo = "arrow_down_white_blackbg";
        this.mm = "arrow_up_white";
        useDeeplink();
        initWebViewListener();
        useProgressBar();
        ArrayList<ToolBar.m> arrayList = new ArrayList<>();
        ToolBar.m mVar = new ToolBar.m("doCollapse");
        mVar.o0 = false;
        mVar.n = "arrow_down_white_blackbg";
        mVar.oo = new AnonymousClass1();
        arrayList.add(mVar);
        ToolBar.m mVar2 = new ToolBar.m("doSpand");
        mVar2.n = "arrow_up_black";
        mVar2.oo = new AnonymousClass2();
        arrayList.add(mVar2);
        useDefaultToolBar();
        useCustomizedToolBar(arrayList, true);
    }

    public void initWebViewListener() {
        setPageLoadTimtoutListener(new CommonWebView.m() { // from class: com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView.3
            @Override // com.thinkup.expressad.atsignalcommon.commonwebview.CommonWebView.m
            public final void o() {
                CollapsibleWebView.n(CollapsibleWebView.this);
            }
        });
        setPageLoadTimtout(CommonWebView.DEFAULT_JUMP_TIMEOUT);
        addWebViewClient(new WebViewClient() { // from class: com.thinkup.expressad.atsignalcommon.commonwebview.CollapsibleWebView.4
            Boolean o = Boolean.FALSE;
            String m = "";

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                if (this.o.booleanValue()) {
                    return;
                }
                CollapsibleWebView.o0(CollapsibleWebView.this);
                this.o = Boolean.FALSE;
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                this.m = str;
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                HashMap map = new HashMap();
                map.put("type", "error");
                map.put("url", str2);
                map.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, str);
                if (!this.o.booleanValue() && this.m.equals(str2)) {
                    this.o = Boolean.TRUE;
                    CollapsibleWebView.o(CollapsibleWebView.this, map);
                }
                CollapsibleWebView.oo(CollapsibleWebView.this);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                HashMap map = new HashMap();
                map.put("type", ProxyConfig.MATCH_HTTP);
                StringBuilder sb = new StringBuilder();
                sb.append(webResourceRequest.getUrl());
                String string = sb.toString();
                map.put("url", string);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(webResourceResponse.getStatusCode());
                map.put("statusCode", sb2.toString());
                map.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "http error");
                if (!this.o.booleanValue() && (this.m.equals(string) || TextUtils.isEmpty(this.m))) {
                    this.o = Boolean.TRUE;
                    CollapsibleWebView.o(CollapsibleWebView.this, map);
                }
                CollapsibleWebView.oo(CollapsibleWebView.this);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                HashMap map = new HashMap();
                map.put("type", TTVideoEngineInterface.PLAY_API_KEY_SSL);
                map.put("url", sslError.getUrl());
                map.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "ssl error");
                if (!this.o.booleanValue()) {
                    if (this.m.equals(sslError.getUrl())) {
                        this.o = Boolean.TRUE;
                        CollapsibleWebView.o(CollapsibleWebView.this, map);
                    }
                }
                CollapsibleWebView.oo(CollapsibleWebView.this);
            }

            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                return true;
            }
        });
    }

    public void setCollapseIconName(String str) {
        this.mo = str;
    }

    public void setCollapseListener(CommonWebView.o oVar) {
        this.om.add(oVar);
    }

    public void setCustomizedToolBarMarginWidthPixel(int i, int i2, int i3, int i4) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.o.getLayoutParams();
        layoutParams.setMargins(i, i2, i3, i4);
        this.o.setLayoutParams(layoutParams);
    }

    public void setExpandIconName(String str) {
        this.mm = str;
    }

    public void setExpandListener(CommonWebView.o oVar) {
        this.on.add(oVar);
    }

    public void setPageLoadListener(o oVar) {
        this.m0.add(oVar);
    }

    public CollapsibleWebView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public static /* synthetic */ void o0(CollapsibleWebView collapsibleWebView) {
        Iterator<o> it = collapsibleWebView.m0.iterator();
        while (it.hasNext()) {
            it.next().o();
        }
    }

    public CollapsibleWebView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static /* synthetic */ void n(CollapsibleWebView collapsibleWebView) {
        Iterator<o> it = collapsibleWebView.m0.iterator();
        while (it.hasNext()) {
            it.next().n();
        }
    }

    public static /* synthetic */ void oo(CollapsibleWebView collapsibleWebView) {
        Iterator<o> it = collapsibleWebView.m0.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public static /* synthetic */ void m(CollapsibleWebView collapsibleWebView) {
        Iterator<CommonWebView.o> it = collapsibleWebView.on.iterator();
        while (it.hasNext()) {
            it.next().o();
        }
    }

    private void o(Map<String, String> map) {
        Iterator<o> it = this.m0.iterator();
        while (it.hasNext()) {
            it.next().o(map);
        }
    }

    public static /* synthetic */ void o(CollapsibleWebView collapsibleWebView) {
        Iterator<CommonWebView.o> it = collapsibleWebView.om.iterator();
        while (it.hasNext()) {
            it.next().o();
        }
    }

    public static /* synthetic */ void o(CollapsibleWebView collapsibleWebView, Map map) {
        Iterator<o> it = collapsibleWebView.m0.iterator();
        while (it.hasNext()) {
            it.next().o(map);
        }
    }
}
