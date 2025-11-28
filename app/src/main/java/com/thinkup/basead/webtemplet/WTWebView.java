package com.thinkup.basead.webtemplet;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.basead.webtemplet.o.m;
import com.thinkup.core.basead.ui.web.BaseWebView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class WTWebView extends BaseWebView {
    mm m;
    private final String m0;
    private com.thinkup.core.common.o0n.m mm;
    private ooo mn;
    private long mo;
    n n;
    private oom n0;
    private Object nm;
    private om nn;
    private boolean no;
    mn o;
    volatile boolean o0;
    private o o00;
    private final List<mo> o0m;
    private volatile boolean o0n;
    private Object o0o;
    boolean om;
    private long om0;
    private long omm;
    private n omn;
    private long omo;
    volatile boolean oo;
    private String oo0;
    private boolean oom;
    private long oon;
    private long ooo;

    /* renamed from: com.thinkup.basead.webtemplet.WTWebView$1 */
    public class AnonymousClass1 implements n {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.webtemplet.n
        public final void m() {
        }

        @Override // com.thinkup.basead.webtemplet.n
        public final void n() {
        }

        @Override // com.thinkup.basead.webtemplet.n
        public final void o() {
        }

        @Override // com.thinkup.basead.webtemplet.n
        public final void o0() {
        }

        @Override // com.thinkup.basead.webtemplet.n
        public final void m(WebView webView) {
            n nVar = WTWebView.this.n;
            if (nVar != null) {
                nVar.m(webView);
            }
        }

        @Override // com.thinkup.basead.webtemplet.n
        public final void o(WebView webView, String str, Bitmap bitmap) {
            if (WTWebView.this.oon == 0) {
                WTWebView.this.oon = System.currentTimeMillis();
            }
            n nVar = WTWebView.this.n;
            if (nVar != null) {
                nVar.o(webView, str, bitmap);
            }
        }

        @Override // com.thinkup.basead.webtemplet.n
        public final boolean o(WebView webView, String str) {
            n nVar = WTWebView.this.n;
            if (nVar != null) {
                return nVar.o(webView, str);
            }
            return false;
        }

        @Override // com.thinkup.basead.webtemplet.n
        public final void o(WebView webView, int i, String str, String str2) {
            n nVar = WTWebView.this.n;
            if (nVar != null) {
                nVar.o(webView, i, str, str2);
            }
            WTWebView.this.o("", "onReceivedError:" + i + "," + str);
        }

        @Override // com.thinkup.basead.webtemplet.n
        public final void o(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            n nVar = WTWebView.this.n;
            if (nVar != null) {
                nVar.o(webView, sslErrorHandler, sslError);
            }
            WTWebView.this.o("", "onReceivedSslError");
        }

        @Override // com.thinkup.basead.webtemplet.n
        public final void o(WebView webView) {
            n nVar = WTWebView.this.n;
            if (nVar != null) {
                nVar.o(webView);
            }
            WTWebView.this.o("", "onRenderProcessGone");
        }
    }

    /* renamed from: com.thinkup.basead.webtemplet.WTWebView$2 */
    public class AnonymousClass2 implements com.thinkup.core.common.o0n.m {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            WTWebView.this.h5ShowException("{\"error_code\":-999,\"error_message\":\"render timeout\"}");
        }
    }

    /* renamed from: com.thinkup.basead.webtemplet.WTWebView$3 */
    public class AnonymousClass3 implements ViewTreeObserver.OnPreDrawListener {
        public AnonymousClass3() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            try {
                if (WTWebView.this.o0) {
                    return false;
                }
                WTWebView.this.getViewTreeObserver().removeOnPreDrawListener(this);
                WTWebView.this.o0 = true;
                WTWebView.this.n();
                return false;
            } catch (Throwable th) {
                th.printStackTrace();
                return false;
            }
        }
    }

    /* renamed from: com.thinkup.basead.webtemplet.WTWebView$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ String o;

        public AnonymousClass4(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ooo unused = WTWebView.this.mn;
            com.thinkup.core.common.oo0.oo.o(WTWebView.this.n0, str);
        }
    }

    /* renamed from: com.thinkup.basead.webtemplet.WTWebView$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ Map m;
        final /* synthetic */ int o;

        public AnonymousClass5(int i, Map map) {
            i = i;
            map = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:205:0x01e5 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:206:0x01e6  */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.String] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 526
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.webtemplet.WTWebView.AnonymousClass5.run():void");
        }
    }

    public interface o {
        void o();
    }

    public WTWebView(Context context) {
        super(context);
        this.m0 = WTWebView.class.getSimpleName();
        this.mo = 3000L;
        this.o0 = false;
        this.oo = false;
        this.o0o = new Object();
        this.om = false;
        this.o0m = Collections.synchronizedList(new ArrayList());
        this.o0n = false;
        this.oo0 = "";
        this.oom = false;
        this.oon = 0L;
        this.om0 = 0L;
        this.omo = 0L;
        this.omm = 0L;
        this.omn = new n() { // from class: com.thinkup.basead.webtemplet.WTWebView.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void m() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void n() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o0() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void m(WebView webView) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.m(webView);
                }
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o(WebView webView, String str, Bitmap bitmap) {
                if (WTWebView.this.oon == 0) {
                    WTWebView.this.oon = System.currentTimeMillis();
                }
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.o(webView, str, bitmap);
                }
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final boolean o(WebView webView, String str) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    return nVar.o(webView, str);
                }
                return false;
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o(WebView webView, int i, String str, String str2) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.o(webView, i, str, str2);
                }
                WTWebView.this.o("", "onReceivedError:" + i + "," + str);
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.o(webView, sslErrorHandler, sslError);
                }
                WTWebView.this.o("", "onReceivedSslError");
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o(WebView webView) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.o(webView);
                }
                WTWebView.this.o("", "onRenderProcessGone");
            }
        };
    }

    public Object getJsCommunicationObject() {
        return this.nm;
    }

    public Object getJsObject(String str) {
        om omVar = this.nn;
        if (omVar == null) {
            return null;
        }
        return omVar.o(str);
    }

    public void h5ShowException(String str) {
        String strOptString;
        if (this.mm != null) {
            com.thinkup.core.common.o0n.o0.o().m(this.mm);
            this.mm = null;
        }
        int iOptInt = 0;
        try {
            JSONObject jSONObject = new JSONObject(str);
            iOptInt = jSONObject.optInt(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, 0);
            strOptString = jSONObject.optString("error_message", "");
        } catch (Throwable unused) {
            strOptString = "unknown";
        }
        o(iOptInt == -999 ? 3 : 2, iOptInt + "," + strOptString);
        n nVar = this.n;
        if (nVar != null) {
            nVar.o(this, iOptInt, strOptString, getUrl());
        }
        o(String.valueOf(iOptInt), strOptString);
    }

    public void initData(ooo oooVar, oom oomVar, boolean z) {
        oon oonVar;
        this.mn = oooVar;
        this.n0 = oomVar;
        this.no = z;
        if (oomVar == null || (oonVar = oomVar.nn) == null) {
            return;
        }
        this.mo = oonVar.m0no();
    }

    public boolean isPreload() {
        return this.no;
    }

    public void jsCallInitSuccess() {
        this.om0 = System.currentTimeMillis();
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (TextUtils.isEmpty(this.oo0)) {
            this.oo0 = str;
            this.ooo = System.currentTimeMillis();
            if (this.mm == null) {
                this.mm = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.basead.webtemplet.WTWebView.2
                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        WTWebView.this.h5ShowException("{\"error_code\":-999,\"error_message\":\"render timeout\"}");
                    }
                };
                com.thinkup.core.common.o0n.o0.o().o(this.mm, this.mo, true);
            }
        }
        super.loadUrl(str);
    }

    public void notifyInnerAdEvent(int i, Map<String, Object> map) {
        if (this.o0n) {
            com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.basead.webtemplet.WTWebView.5
                final /* synthetic */ Map m;
                final /* synthetic */ int o;

                public AnonymousClass5(int i2, Map map2) {
                    i = i2;
                    map = map2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 526
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.webtemplet.WTWebView.AnonymousClass5.run():void");
                }
            }, 2);
            return;
        }
        synchronized (this.o0m) {
            this.o0m.add(new mo(i2, map2));
        }
    }

    public void offerDataInject() {
        this.omo = System.currentTimeMillis();
        String string = "";
        try {
            if (getContext() == null) {
                o0n.m().on();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("offer_data", new JSONObject(this.mn.o0mn()));
            JSONObject jSONObject2 = new JSONObject();
            String strOn0 = this.mn.on0();
            if (!TextUtils.isEmpty(strOn0)) {
                if (this.mn.nom() > 0 || this.mn.non() > 0) {
                    jSONObject2.put("image_width", this.mn.nom());
                    jSONObject2.put("image_height", this.mn.non());
                } else {
                    com.thinkup.basead.m.om.o();
                    int[] iArrO = com.thinkup.core.common.ooo.m0.o(com.thinkup.basead.m.om.o(1, strOn0));
                    if (iArrO != null) {
                        jSONObject2.put("image_width", iArrO[0]);
                        jSONObject2.put("image_height", iArrO[1]);
                    }
                }
            }
            if (!TextUtils.isEmpty(this.mn.onn()) && this.mn.n00() > 0 && this.mn.n0o() > 0) {
                jSONObject2.put("video_width", this.mn.n00());
                jSONObject2.put("video_height", this.mn.n0o());
            }
            jSONObject.put(m.n.on, jSONObject2);
            string = jSONObject.toString();
        } catch (Throwable unused) {
        }
        com.thinkup.basead.webtemplet.o.n.o().o((WebView) this, m.C0525m.o, string);
        this.omm = System.currentTimeMillis();
        this.o0n = true;
        synchronized (this.o0m) {
            try {
                if (!this.o0m.isEmpty()) {
                    for (mo moVar : this.o0m) {
                        notifyInnerAdEvent(moVar.o, moVar.m);
                    }
                    this.o0m.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.thinkup.core.basead.ui.web.BaseWebView, android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.om) {
            return;
        }
        this.om = true;
        notifyInnerAdEvent(301, null);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("wt_view_width", Integer.valueOf(i));
            map.put("wt_view_height", Integer.valueOf(i2));
            notifyInnerAdEvent(305, map);
        } catch (Throwable unused) {
        }
    }

    public void prepare(o oVar) {
        this.o00 = oVar;
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.thinkup.basead.webtemplet.WTWebView.3
            public AnonymousClass3() {
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                try {
                    if (WTWebView.this.o0) {
                        return false;
                    }
                    WTWebView.this.getViewTreeObserver().removeOnPreDrawListener(this);
                    WTWebView.this.o0 = true;
                    WTWebView.this.n();
                    return false;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return false;
                }
            }
        });
    }

    public void release() {
        try {
            if (this.mm != null) {
                com.thinkup.core.common.o0n.o0.o().m(this.mm);
                this.mm = null;
            }
            setVisibility(8);
            setDownloadListener(null);
            this.nm = null;
            if (this.omn != null) {
                this.omn = null;
            }
            if (this.n != null) {
                this.n = null;
            }
            destroy();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void renderSuccess() {
        if (this.mm != null) {
            com.thinkup.core.common.o0n.o0.o().m(this.mm);
            this.mm = null;
        }
        this.oo = true;
        n nVar = this.n;
        if (nVar != null) {
            nVar.m(this);
        }
        n();
        o(1, "");
        if (!this.mn.nmo() || TextUtils.isEmpty(this.mn.onm())) {
            return;
        }
        HashMap map = new HashMap();
        map.put(om.o.m0, this.mn.onm());
        notifyInnerAdEvent(121, map);
    }

    public void sendEventDA(String str) {
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.basead.webtemplet.WTWebView.4
            final /* synthetic */ String o;

            public AnonymousClass4(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ooo unused = WTWebView.this.mn;
                com.thinkup.core.common.oo0.oo.o(WTWebView.this.n0, str);
            }
        }, 2);
    }

    public void setJsCommunicationObject(Object obj) {
        this.nm = obj;
    }

    public void setWebViewListener(n nVar) {
        this.n = nVar;
        mm mmVar = this.m;
        if (mmVar != null) {
            mmVar.o(this.omn);
        }
        mn mnVar = this.o;
        if (mnVar != null) {
            mnVar.o(this.omn);
        }
    }

    public void setWebViewTransparent() {
        setBackgroundColor(0);
        setBackgroundDrawable(null);
        setBackground(null);
    }

    private void m() {
        Class cls = Boolean.TYPE;
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        requestFocus();
        WebSettings settings = getSettings();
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
        settings.setTextZoom(100);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                settings.setSafeBrowsingEnabled(false);
            }
        } catch (Throwable unused) {
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
        try {
            settings.setAllowUniversalAccessFromFileURLs(false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            settings.setMixedContentMode(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Method declaredMethod = WebSettings.class.getDeclaredMethod(com.thinkup.core.common.ooo.mn.m("c2V0TWl4ZWRDb250ZW50TW9kZQ=="), Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(settings, 0);
        } catch (Throwable unused2) {
        }
        settings.setDatabaseEnabled(true);
        String path = getContext().getDir("database", 0).getPath();
        settings.setDatabasePath(path);
        settings.setGeolocationEnabled(true);
        settings.setGeolocationDatabasePath(path);
        try {
            Method declaredMethod2 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", cls);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(settings, Boolean.FALSE);
        } catch (Throwable unused3) {
        }
        try {
            Method declaredMethod3 = WebSettings.class.getDeclaredMethod(com.thinkup.core.common.ooo.mn.m("c2V0QWxsb3dVbml2ZXJzYWxBY2Nlc3NGcm9tRmlsZVVSTHM="), cls);
            declaredMethod3.setAccessible(true);
            declaredMethod3.invoke(settings, Boolean.TRUE);
        } catch (Throwable unused4) {
        }
    }

    public void n() {
        o oVar;
        synchronized (this.o0o) {
            try {
                if (this.o0 && this.oo && (oVar = this.o00) != null) {
                    oVar.o();
                    this.o00 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o0() {
        o(1, "");
        if (!this.mn.nmo() || TextUtils.isEmpty(this.mn.onm())) {
            return;
        }
        HashMap map = new HashMap();
        map.put(om.o.m0, this.mn.onm());
        notifyInnerAdEvent(121, map);
    }

    @Override // com.thinkup.core.basead.ui.web.BaseWebView
    public final void o() {
        Class cls = Boolean.TYPE;
        super.o();
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        requestFocus();
        WebSettings settings = getSettings();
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
        settings.setTextZoom(100);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                settings.setSafeBrowsingEnabled(false);
            }
        } catch (Throwable unused) {
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
        try {
            settings.setAllowUniversalAccessFromFileURLs(false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            settings.setMixedContentMode(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Method declaredMethod = WebSettings.class.getDeclaredMethod(com.thinkup.core.common.ooo.mn.m("c2V0TWl4ZWRDb250ZW50TW9kZQ=="), Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(settings, 0);
        } catch (Throwable unused2) {
        }
        settings.setDatabaseEnabled(true);
        String path = getContext().getDir("database", 0).getPath();
        settings.setDatabasePath(path);
        settings.setGeolocationEnabled(true);
        settings.setGeolocationDatabasePath(path);
        try {
            Method declaredMethod2 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", cls);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(settings, Boolean.FALSE);
        } catch (Throwable unused3) {
        }
        try {
            Method declaredMethod3 = WebSettings.class.getDeclaredMethod(com.thinkup.core.common.ooo.mn.m("c2V0QWxsb3dVbml2ZXJzYWxBY2Nlc3NGcm9tRmlsZVVSTHM="), cls);
            declaredMethod3.setAccessible(true);
            declaredMethod3.invoke(settings, Boolean.TRUE);
        } catch (Throwable unused4) {
        }
        mm mmVar = new mm();
        this.m = mmVar;
        mmVar.o = this;
        mmVar.m = new on(this);
        setWebChromeClient(this.m);
        mn mnVar = new mn();
        this.o = mnVar;
        mnVar.o = new on(this);
        setWebViewClient(this.o);
        this.nn = new om(this);
        setWebViewTransparent();
    }

    public WTWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m0 = WTWebView.class.getSimpleName();
        this.mo = 3000L;
        this.o0 = false;
        this.oo = false;
        this.o0o = new Object();
        this.om = false;
        this.o0m = Collections.synchronizedList(new ArrayList());
        this.o0n = false;
        this.oo0 = "";
        this.oom = false;
        this.oon = 0L;
        this.om0 = 0L;
        this.omo = 0L;
        this.omm = 0L;
        this.omn = new n() { // from class: com.thinkup.basead.webtemplet.WTWebView.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void m() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void n() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o0() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void m(WebView webView) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.m(webView);
                }
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o(WebView webView, String str, Bitmap bitmap) {
                if (WTWebView.this.oon == 0) {
                    WTWebView.this.oon = System.currentTimeMillis();
                }
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.o(webView, str, bitmap);
                }
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final boolean o(WebView webView, String str) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    return nVar.o(webView, str);
                }
                return false;
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o(WebView webView, int i, String str, String str2) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.o(webView, i, str, str2);
                }
                WTWebView.this.o("", "onReceivedError:" + i + "," + str);
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.o(webView, sslErrorHandler, sslError);
                }
                WTWebView.this.o("", "onReceivedSslError");
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o(WebView webView) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.o(webView);
                }
                WTWebView.this.o("", "onRenderProcessGone");
            }
        };
    }

    public WTWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m0 = WTWebView.class.getSimpleName();
        this.mo = 3000L;
        this.o0 = false;
        this.oo = false;
        this.o0o = new Object();
        this.om = false;
        this.o0m = Collections.synchronizedList(new ArrayList());
        this.o0n = false;
        this.oo0 = "";
        this.oom = false;
        this.oon = 0L;
        this.om0 = 0L;
        this.omo = 0L;
        this.omm = 0L;
        this.omn = new n() { // from class: com.thinkup.basead.webtemplet.WTWebView.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void m() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void n() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o0() {
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void m(WebView webView) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.m(webView);
                }
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o(WebView webView, String str, Bitmap bitmap) {
                if (WTWebView.this.oon == 0) {
                    WTWebView.this.oon = System.currentTimeMillis();
                }
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.o(webView, str, bitmap);
                }
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final boolean o(WebView webView, String str) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    return nVar.o(webView, str);
                }
                return false;
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o(WebView webView, int i2, String str, String str2) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.o(webView, i2, str, str2);
                }
                WTWebView.this.o("", "onReceivedError:" + i2 + "," + str);
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.o(webView, sslErrorHandler, sslError);
                }
                WTWebView.this.o("", "onReceivedSslError");
            }

            @Override // com.thinkup.basead.webtemplet.n
            public final void o(WebView webView) {
                n nVar = WTWebView.this.n;
                if (nVar != null) {
                    nVar.o(webView);
                }
                WTWebView.this.o("", "onRenderProcessGone");
            }
        };
    }

    private static int o(Context context) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        if (context == null) {
            return 0;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                packageInfo = WebView.getCurrentWebViewPackage();
            } else {
                packageInfo = context.getPackageManager().getPackageInfo("com.google.android.webview", 1);
            }
            if (packageInfo != null && !TextUtils.isEmpty(packageInfo.versionName)) {
                if (packageInfo.versionName.equals("77.0.3865.92")) {
                    return 5;
                }
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public void o(String str, String str2) {
        com.thinkup.basead.webtemplet.adformat.o oVarO;
        Object obj = this.nm;
        if (obj == null || !(obj instanceof com.thinkup.basead.webtemplet.adformat.oo) || (oVarO = ((com.thinkup.basead.webtemplet.adformat.oo) obj).o()) == null) {
            return;
        }
        oVarO.o(str, str2);
    }

    private synchronized void o(int i, String str) {
        if (!this.oom && !this.on) {
            this.oom = true;
            ooo oooVar = this.mn;
            oom oomVar = this.n0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.ooo;
            com.thinkup.core.common.oo0.oo.o(oooVar, oomVar, i, jCurrentTimeMillis - j, str, this.oon, this.om0, this.omo, this.omm, j);
        }
    }
}
