package com.thinkup.basead.ui.animplayerview;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.TranslateAnimation;
import android.webkit.CookieSyncManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.luck.picture.lib.config.SelectMimeType;
import com.thinkup.basead.mm.oo;
import com.thinkup.core.api.IOfferClickHandler;
import com.thinkup.core.basead.ui.web.BaseWebView;
import com.thinkup.core.basead.ui.web.WebProgressBarView;
import com.thinkup.core.common.on.oo0o;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.image.RecycleImageView;
import com.thinkup.expressad.foundation.m0.mn;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class WebLandpagePlayerView extends BaseAnimPlayerView implements com.thinkup.core.basead.ui.web.m {
    LinearLayout m0;
    boolean m00;
    private final int m0m;
    private final int m0n;
    private final int m0o;
    private WebView mm0;
    private ValueCallback<Uri[]> mmm;
    private final int mmn;
    private com.thinkup.core.basead.ui.web.n mmo;
    private String mn0;
    private Map<String, JSONArray> mnm;
    private boolean mnn;
    private int mno;
    private final int mo0;
    private TranslateAnimation mom;
    private TranslateAnimation mon;
    private TranslateAnimation moo;
    int omn;
    int on0;
    int onm;
    String onn;
    IOfferClickHandler ono;

    /* renamed from: com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context o;

        public AnonymousClass1(Context context) {
            this.o = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WebLandpagePlayerView.o(WebLandpagePlayerView.this, this.o);
            WebLandpagePlayerView.o(WebLandpagePlayerView.this);
        }
    }

    /* renamed from: com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView$2, reason: invalid class name */
    public class AnonymousClass2 implements Animation.AnimationListener {
        public AnonymousClass2() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            if (WebLandpagePlayerView.this.mm0 != null) {
                WebLandpagePlayerView.this.mm0.setVisibility(0);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView$3, reason: invalid class name */
    public class AnonymousClass3 implements DownloadListener {
        final /* synthetic */ Context o;

        public AnonymousClass3(Context context) {
            this.o = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
        @Override // android.webkit.DownloadListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onDownloadStart(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, long r5) {
            /*
                r0 = this;
                com.thinkup.core.common.n.o0n.m()
                com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView r2 = com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.this
                com.thinkup.core.common.on.oom r2 = r2.omo
                r3 = 2
                if (r2 == 0) goto L3a
                com.thinkup.core.common.on.oon r2 = r2.nn
                if (r2 == 0) goto L3a
                int r2 = r2.ono0()
                if (r2 == r3) goto L3a
                com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView r1 = com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.this
                com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.n(r1)
                com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Throwable -> L39
                android.content.Context r1 = r1.on()     // Catch: java.lang.Throwable -> L39
                com.thinkup.core.common.n.o0n r2 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Throwable -> L39
                android.content.Context r2 = r2.on()     // Catch: java.lang.Throwable -> L39
                java.lang.String r3 = "myoffer_intercept_web_file_download"
                java.lang.String r4 = "string"
                int r2 = com.thinkup.core.common.ooo.o0o.o(r2, r3, r4)     // Catch: java.lang.Throwable -> L39
                r3 = 0
                android.widget.Toast r1 = android.widget.Toast.makeText(r1, r2, r3)     // Catch: java.lang.Throwable -> L39
                r1.show()     // Catch: java.lang.Throwable -> L39
            L39:
                return
            L3a:
                com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView r2 = com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.this
                com.thinkup.core.common.on.ooo r4 = r2.om0
                if (r4 == 0) goto L7d
                com.thinkup.core.common.on.oom r2 = r2.omo
                if (r2 == 0) goto L7d
                java.lang.String r2 = r4.m0n()
                boolean r2 = android.text.TextUtils.isEmpty(r2)
                if (r2 != 0) goto L7d
                com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView r2 = com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.this
                com.thinkup.core.api.IOfferClickHandler r2 = r2.ono
                if (r2 == 0) goto L70
                if (r2 == 0) goto L70
                com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView r2 = com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.this
                com.thinkup.core.api.IOfferClickHandler r4 = r2.ono
                android.content.Context r5 = r0.o
                com.thinkup.core.common.on.ooo r6 = r2.om0
                com.thinkup.core.common.on.oom r2 = r2.omo
                boolean r2 = r4.startDataFetchApp(r5, r6, r2, r1)
                if (r2 != 0) goto L67
                goto L70
            L67:
                com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView r1 = com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.this
                r2 = 6
                r1.omn = r2
                r2 = 1
                r1.on0 = r2
                goto L86
            L70:
                com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView r2 = com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.this
                r2.on0 = r3
                com.thinkup.core.common.ooo.omo.o(r1)
                com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView r1 = com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.this
                r2 = 7
                r1.omn = r2
                goto L86
            L7d:
                com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView r2 = com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.this
                r3 = 11
                r2.omn = r3
                com.thinkup.core.common.ooo.omo.o(r1)
            L86:
                com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView r1 = com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.this
                com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.o0(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.AnonymousClass3.onDownloadStart(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long):void");
        }
    }

    public WebLandpagePlayerView(Context context) {
        super(context, null);
        this.m0o = 1;
        this.m0m = 2;
        this.m0n = 3;
        this.mo0 = 0;
        this.omn = 8;
        this.on0 = 0;
        this.mmm = null;
        this.mmn = 512;
        this.onm = 0;
        this.m00 = false;
        this.mn0 = "";
        this.mno = 0;
        this.mnn = false;
    }

    private void mo() {
        if (this.mom == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -getMeasuredHeight());
            this.mom = translateAnimation;
            translateAnimation.setFillAfter(true);
            this.mom.setDuration(1200L);
        }
        if (this.mon == null) {
            TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, getMeasuredHeight(), 0.0f);
            this.mon = translateAnimation2;
            translateAnimation2.setFillAfter(true);
            this.mon.setDuration(1200L);
            this.mon.setAnimationListener(new AnonymousClass2());
        }
    }

    @Override // com.thinkup.core.basead.ui.web.m
    public void callbackClickResult(oo0o oo0oVar) {
        this.omn = oo0oVar.n0;
        if (oo0oVar.nm) {
            if (!oo0oVar.no) {
                this.onm = 2;
            } else {
                this.onm = 1;
                this.mno = 2;
            }
        }
    }

    @Override // com.thinkup.core.basead.ui.web.m
    public ooo getBaseAdContent() {
        return this.om0;
    }

    @Override // com.thinkup.core.basead.ui.web.m
    public WebProgressBarView getWebProgressBarView() {
        return null;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView, com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void init(ooo oooVar, oom oomVar, boolean z, List<Bitmap> list, oo ooVar) {
        super.init(oooVar, oomVar, z, list, ooVar);
        Context context = getContext();
        o(getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels - o0o.o(context, 40.0f));
        this.mnm = new LinkedHashMap();
        LinearLayout linearLayout = new LinearLayout(context);
        this.m0 = linearLayout;
        linearLayout.setGravity(1);
        this.m0.setOrientation(1);
        this.m0.setBackgroundColor(-1);
        RecycleImageView recycleImageView = new RecycleImageView(context);
        recycleImageView.setImageResource(o0o.o(getContext(), "myoffer_arrow_up", mn.n));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(o0o.o(context, 9.0f), o0o.o(context, 9.0f));
        layoutParams.topMargin = o0o.o(context, 3.0f);
        this.m0.addView(recycleImageView, layoutParams);
        TextView textView = new TextView(context);
        textView.setText(o0o.o(getContext(), "myoffer_slide_hint", "string"));
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(Color.parseColor("#000000"));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = o0o.o(context, 1.0f);
        this.m0.addView(textView, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, o0o.o(context, 54.0f));
        layoutParams3.addRule(12);
        layoutParams3.setMargins(0, 0, 0, 0);
        addView(this.m0, layoutParams3);
        if (this.moo == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, o0o.o(context, 18.0f), 0.0f);
            this.moo = translateAnimation;
            translateAnimation.setFillAfter(true);
            this.moo.setRepeatMode(2);
            this.moo.setRepeatCount(-1);
            this.moo.setInterpolator(new AnticipateInterpolator());
            this.moo.setDuration(600L);
        }
        this.m0.startAnimation(this.moo);
        post(new AnonymousClass1(context));
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView
    public final void m() {
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView
    public final void n() {
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView
    public final void o() {
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView
    public final void o0() {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        Uri[] uriArr;
        ClipData clipData;
        if (i == 512) {
            try {
                if (this.mmm == null) {
                    return;
                }
                if (i2 != -1 || intent == null) {
                    uriArr = null;
                } else {
                    String dataString = intent.getDataString();
                    try {
                        clipData = intent.getClipData();
                    } catch (Throwable unused) {
                    }
                    if (clipData != null) {
                        uriArr = new Uri[clipData.getItemCount()];
                        for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
                            try {
                                uriArr[i3] = clipData.getItemAt(i3).getUri();
                            } catch (Throwable unused2) {
                            }
                        }
                    } else {
                        uriArr = null;
                    }
                    if (dataString != null) {
                        uriArr = new Uri[]{Uri.parse(dataString)};
                    }
                }
                this.mmm.onReceiveValue(uriArr);
                this.mmm = null;
            } catch (Throwable unused3) {
            }
        }
    }

    @Override // com.thinkup.core.basead.ui.web.m
    public void onWebFinish() {
    }

    @Override // com.thinkup.core.basead.ui.web.m
    public void onWebPageFinish(WebView webView, String str) throws JSONException {
        if (!TextUtils.isEmpty(str) && this.mno != 3) {
            this.mno = 2;
            JSONArray jSONArray = this.mnm.get(str);
            if (jSONArray != null) {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    jSONArray.put(1, sb.toString());
                    this.mnm.put(str, jSONArray);
                } catch (JSONException unused) {
                }
            }
        }
        com.thinkup.core.basead.ui.web.n nVar = this.mmo;
        if (nVar != null) {
            nVar.o(webView, str);
        }
    }

    @Override // com.thinkup.core.basead.ui.web.m
    public void onWebPageLoadError(WebView webView, String str) {
        this.mno = 3;
    }

    @Override // com.thinkup.core.basead.ui.web.m
    public void onWebPageStart(WebView webView, String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mno = 1;
        JSONArray jSONArray = this.mnm.get(str);
        if (jSONArray != null) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                jSONArray.put(0, sb.toString());
                jSONArray.put(1, "");
                this.mnm.put(str, jSONArray);
            } catch (JSONException unused) {
            }
        }
    }

    public synchronized boolean openInternalWebView(String str, IOfferClickHandler iOfferClickHandler) {
        try {
            if (TextUtils.isEmpty(this.onn)) {
                this.onn = str;
                this.ono = iOfferClickHandler;
                post(new Runnable() { // from class: com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (WebLandpagePlayerView.this.mm0 != null) {
                            oo0o oo0oVarO = com.thinkup.core.basead.o.n.o(WebLandpagePlayerView.this.onn);
                            WebLandpagePlayerView webLandpagePlayerView = WebLandpagePlayerView.this;
                            webLandpagePlayerView.omn = oo0oVarO.n0;
                            webLandpagePlayerView.mm0.loadUrl(oo0oVarO.nn);
                            WebLandpagePlayerView webLandpagePlayerView2 = WebLandpagePlayerView.this;
                            webLandpagePlayerView2.recordRedirectUrl(webLandpagePlayerView2.mm0.getUrl());
                            if (WebLandpagePlayerView.this.m0.getAnimation() != null) {
                                WebLandpagePlayerView.this.m0.getAnimation().cancel();
                            }
                            WebLandpagePlayerView webLandpagePlayerView3 = WebLandpagePlayerView.this;
                            webLandpagePlayerView3.m0.startAnimation(webLandpagePlayerView3.mom);
                            WebLandpagePlayerView.this.mm0.startAnimation(WebLandpagePlayerView.this.mon);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.m00;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView, com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void pause() {
        super.pause();
        if (this.mm0 != null) {
            CookieSyncManager.getInstance().stopSync();
            this.mm0.setWebChromeClient(null);
            com.thinkup.core.basead.ui.o.o.o(this.mm0, getContext() instanceof Activity ? ((Activity) getContext()).isFinishing() : false);
        }
    }

    @Override // com.thinkup.core.basead.ui.web.m
    public void recordRedirectUrl(String str) {
        if (this.mnm.size() > 0) {
            JSONArray jSONArray = this.mnm.get(this.mn0);
            try {
                if (this.mno == 0 && jSONArray != null) {
                    if (TextUtils.isEmpty(jSONArray.getString(1))) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        jSONArray.put(1, sb.toString());
                    }
                    this.mnm.put(this.mn0, jSONArray);
                }
            } catch (Throwable unused) {
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(System.currentTimeMillis());
        jSONArray2.put(sb2.toString());
        jSONArray2.put("");
        this.mnm.put(str, jSONArray2);
        this.mn0 = str;
        this.mno = 0;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView, com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void release(int i) {
        oom oomVar;
        super.release(i);
        WebView webView = this.mm0;
        if (webView != null) {
            webView.setDownloadListener(null);
            this.mm0.destroy();
        }
        this.mm0 = null;
        ooo oooVar = this.om0;
        if (oooVar == null || (oomVar = this.omo) == null) {
            return;
        }
        int iM = oooVar.m();
        String strOom = this.om0.oom();
        Map<String, JSONArray> map = this.mnm;
        int i2 = this.onm;
        int i3 = this.on0;
        int i4 = this.omn;
        String str = this.onn;
        int i5 = this.omo.mm;
        String str2 = this.mn0;
        int i6 = this.mno;
        if (i6 == 0) {
            i6 = 1;
        }
        com.thinkup.core.common.oo0.oo.o(oomVar, iM, strOom, map, i2, i3, i4, str, i5, 1, 0L, str2, i6, this.mnn);
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView, com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void start() {
        super.start();
        if (this.mm0 != null) {
            CookieSyncManager.getInstance().startSync();
            this.mm0.setWebChromeClient(new WebChromeClient() { // from class: com.thinkup.basead.ui.animplayerview.WebLandpagePlayerView.4
                @Override // android.webkit.WebChromeClient
                public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
                    com.thinkup.core.basead.ui.o.o.o(WebLandpagePlayerView.this.getContext(), str, callback);
                    super.onGeolocationPermissionsShowPrompt(str, callback);
                }

                @Override // android.webkit.WebChromeClient
                public final boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                    try {
                        WebLandpagePlayerView.this.mmm = valueCallback;
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{SelectMimeType.SYSTEM_IMAGE, SelectMimeType.SYSTEM_VIDEO, SelectMimeType.SYSTEM_AUDIO});
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("image/* video/* audio/*");
                        if (!(WebLandpagePlayerView.this.getContext() instanceof Activity)) {
                            return true;
                        }
                        ((Activity) WebLandpagePlayerView.this.getContext()).startActivityForResult(Intent.createChooser(intent, "File Chooser"), 512);
                        return true;
                    } catch (Throwable unused) {
                        return false;
                    }
                }
            });
            this.mm0.onResume();
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView, com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void stop() {
        super.stop();
    }

    @Override // com.thinkup.core.basead.ui.web.m
    public boolean supportDeeplinkJump() {
        return true;
    }

    public static /* synthetic */ boolean n(WebLandpagePlayerView webLandpagePlayerView) {
        webLandpagePlayerView.mnn = true;
        return true;
    }

    public static /* synthetic */ int o0(WebLandpagePlayerView webLandpagePlayerView) {
        webLandpagePlayerView.mno = 2;
        return 2;
    }

    private void m(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        this.m0 = linearLayout;
        linearLayout.setGravity(1);
        this.m0.setOrientation(1);
        this.m0.setBackgroundColor(-1);
        RecycleImageView recycleImageView = new RecycleImageView(context);
        recycleImageView.setImageResource(o0o.o(getContext(), "myoffer_arrow_up", mn.n));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(o0o.o(context, 9.0f), o0o.o(context, 9.0f));
        layoutParams.topMargin = o0o.o(context, 3.0f);
        this.m0.addView(recycleImageView, layoutParams);
        TextView textView = new TextView(context);
        textView.setText(o0o.o(getContext(), "myoffer_slide_hint", "string"));
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(Color.parseColor("#000000"));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = o0o.o(context, 1.0f);
        this.m0.addView(textView, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, o0o.o(context, 54.0f));
        layoutParams3.addRule(12);
        layoutParams3.setMargins(0, 0, 0, 0);
        addView(this.m0, layoutParams3);
        if (this.moo == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, o0o.o(context, 18.0f), 0.0f);
            this.moo = translateAnimation;
            translateAnimation.setFillAfter(true);
            this.moo.setRepeatMode(2);
            this.moo.setRepeatCount(-1);
            this.moo.setInterpolator(new AnticipateInterpolator());
            this.moo.setDuration(600L);
        }
        this.m0.startAnimation(this.moo);
    }

    private void n(Context context) {
        try {
            this.mm0 = new BaseWebView(context);
            this.mmo = new com.thinkup.core.basead.ui.web.n(this.om0);
            this.mm0.setBackgroundColor(-1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, getMeasuredHeight());
            this.mm0.setVisibility(8);
            addView(this.mm0, layoutParams);
            com.thinkup.core.basead.ui.o.o.o(context);
            com.thinkup.core.basead.ui.o.o.o(this.mm0, context, this);
            this.mm0.setDownloadListener(new AnonymousClass3(context));
            this.m00 = true;
        } catch (Throwable unused) {
            this.m00 = false;
        }
    }

    private void o(Context context) {
        o(getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels - o0o.o(context, 40.0f));
        this.mnm = new LinkedHashMap();
        LinearLayout linearLayout = new LinearLayout(context);
        this.m0 = linearLayout;
        linearLayout.setGravity(1);
        this.m0.setOrientation(1);
        this.m0.setBackgroundColor(-1);
        RecycleImageView recycleImageView = new RecycleImageView(context);
        recycleImageView.setImageResource(o0o.o(getContext(), "myoffer_arrow_up", mn.n));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(o0o.o(context, 9.0f), o0o.o(context, 9.0f));
        layoutParams.topMargin = o0o.o(context, 3.0f);
        this.m0.addView(recycleImageView, layoutParams);
        TextView textView = new TextView(context);
        textView.setText(o0o.o(getContext(), "myoffer_slide_hint", "string"));
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(Color.parseColor("#000000"));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = o0o.o(context, 1.0f);
        this.m0.addView(textView, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, o0o.o(context, 54.0f));
        layoutParams3.addRule(12);
        layoutParams3.setMargins(0, 0, 0, 0);
        addView(this.m0, layoutParams3);
        if (this.moo == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, o0o.o(context, 18.0f), 0.0f);
            this.moo = translateAnimation;
            translateAnimation.setFillAfter(true);
            this.moo.setRepeatMode(2);
            this.moo.setRepeatCount(-1);
            this.moo.setInterpolator(new AnticipateInterpolator());
            this.moo.setDuration(600L);
        }
        this.m0.startAnimation(this.moo);
        post(new AnonymousClass1(context));
    }

    private void o0(Context context) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        com.thinkup.core.basead.ui.o.o.o(this.mm0, context, this);
        this.mm0.setDownloadListener(new AnonymousClass3(context));
    }

    public WebLandpagePlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.m0o = 1;
        this.m0m = 2;
        this.m0n = 3;
        this.mo0 = 0;
        this.omn = 8;
        this.on0 = 0;
        this.mmm = null;
        this.mmn = 512;
        this.onm = 0;
        this.m00 = false;
        this.mn0 = "";
        this.mno = 0;
        this.mnn = false;
    }

    public WebLandpagePlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m0o = 1;
        this.m0m = 2;
        this.m0n = 3;
        this.mo0 = 0;
        this.omn = 8;
        this.on0 = 0;
        this.mmm = null;
        this.mmn = 512;
        this.onm = 0;
        this.m00 = false;
        this.mn0 = "";
        this.mno = 0;
        this.mnn = false;
    }

    public static /* synthetic */ void o(WebLandpagePlayerView webLandpagePlayerView, Context context) {
        try {
            webLandpagePlayerView.mm0 = new BaseWebView(context);
            webLandpagePlayerView.mmo = new com.thinkup.core.basead.ui.web.n(webLandpagePlayerView.om0);
            webLandpagePlayerView.mm0.setBackgroundColor(-1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, webLandpagePlayerView.getMeasuredHeight());
            webLandpagePlayerView.mm0.setVisibility(8);
            webLandpagePlayerView.addView(webLandpagePlayerView.mm0, layoutParams);
            com.thinkup.core.basead.ui.o.o.o(context);
            com.thinkup.core.basead.ui.o.o.o(webLandpagePlayerView.mm0, context, webLandpagePlayerView);
            webLandpagePlayerView.mm0.setDownloadListener(webLandpagePlayerView.new AnonymousClass3(context));
            webLandpagePlayerView.m00 = true;
        } catch (Throwable unused) {
            webLandpagePlayerView.m00 = false;
        }
    }

    public static /* synthetic */ void o(WebLandpagePlayerView webLandpagePlayerView) {
        if (webLandpagePlayerView.mom == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -webLandpagePlayerView.getMeasuredHeight());
            webLandpagePlayerView.mom = translateAnimation;
            translateAnimation.setFillAfter(true);
            webLandpagePlayerView.mom.setDuration(1200L);
        }
        if (webLandpagePlayerView.mon == null) {
            TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, webLandpagePlayerView.getMeasuredHeight(), 0.0f);
            webLandpagePlayerView.mon = translateAnimation2;
            translateAnimation2.setFillAfter(true);
            webLandpagePlayerView.mon.setDuration(1200L);
            webLandpagePlayerView.mon.setAnimationListener(webLandpagePlayerView.new AnonymousClass2());
        }
    }
}
