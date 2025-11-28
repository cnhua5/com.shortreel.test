package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.ckl;
import com.bytedance.sdk.openadsdk.common.hie;
import com.bytedance.sdk.openadsdk.common.mvp;
import com.bytedance.sdk.openadsdk.common.zu;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.fxn.bh;
import com.bytedance.sdk.openadsdk.core.zn;
import com.bytedance.sdk.openadsdk.hm.dgx;
import com.bytedance.sdk.openadsdk.hm.gff;
import com.bytedance.sdk.openadsdk.utils.jq;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.ud;
import com.bytedance.sdk.openadsdk.utils.ums;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TTLandingPageActivity extends TTBaseLandingPageActivity {
    private mvp ax;
    private com.bytedance.sdk.component.jq.bh bh;
    private ILoader bx;
    private boolean ci;
    private String ckl;
    private zu dgx;
    private com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh dx;
    com.bytedance.sdk.openadsdk.hm.mvp fxn;
    TTAdDislikeToast gff;
    private Context hie;
    private com.bytedance.sdk.openadsdk.common.hm ij;
    private bh.fxn ils;
    private String je;
    private TextView jq;
    private String jz;
    ckl kg;
    private int mve;
    private Button mvp;
    private com.bytedance.sdk.openadsdk.core.bh.bh rlu;
    private int rmu;
    private com.bytedance.sdk.openadsdk.utils.zu rz;

    /* renamed from: sg, reason: collision with root package name */
    private ImageView f20046sg;
    private boolean swx;
    private jz ud;
    private String ums;
    private ils xdg;
    private com.bytedance.sdk.openadsdk.core.widget.fxn.rb yws;
    private int zn;
    private String zu;
    private final AtomicBoolean iwp = new AtomicBoolean(true);
    private final AtomicInteger uhw = new AtomicInteger(0);
    private final AtomicInteger ke = new AtomicInteger(0);
    private final AtomicInteger ggo = new AtomicInteger(0);
    final AtomicBoolean hm = new AtomicBoolean(false);
    final AtomicBoolean rb = new AtomicBoolean(false);
    private String qhf = "ダウンロード";

    public static class fxn implements dgx {
        private final int fxn;
        private final String gff;
        private final WeakReference<TTLandingPageActivity> hm;
        private final jz kg;

        public fxn(int i, jz jzVar, String str, TTLandingPageActivity tTLandingPageActivity) {
            this.fxn = i;
            this.kg = jzVar;
            this.gff = str;
            this.hm = new WeakReference<>(tTLandingPageActivity);
        }

        @Override // com.bytedance.sdk.openadsdk.hm.dgx
        public void fxn(int i) {
            TTLandingPageActivity tTLandingPageActivity = this.hm.get();
            if (tTLandingPageActivity != null) {
                gff.fxn.fxn(this.fxn, tTLandingPageActivity.ke.get(), tTLandingPageActivity.ggo.get(), tTLandingPageActivity.uhw.get() - tTLandingPageActivity.ggo.get(), this.kg, this.gff, i);
            }
        }
    }

    public static class gff implements View.OnTouchListener {
        private final WeakReference<com.bytedance.sdk.openadsdk.hm.mvp> fxn;
        private final WeakReference<com.bytedance.sdk.openadsdk.common.hm> kg;

        public gff(com.bytedance.sdk.openadsdk.hm.mvp mvpVar, com.bytedance.sdk.openadsdk.common.hm hmVar) {
            this.fxn = new WeakReference<>(mvpVar);
            this.kg = new WeakReference<>(hmVar);
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.fxn.get();
            if (mvpVar != null) {
                mvpVar.fxn(motionEvent);
            }
            com.bytedance.sdk.openadsdk.common.hm hmVar = this.kg.get();
            if (hmVar == null) {
                return false;
            }
            hmVar.fxn(motionEvent);
            return false;
        }
    }

    public static class kg implements View.OnScrollChangeListener {
        private final WeakReference<com.bytedance.sdk.openadsdk.hm.mvp> fxn;

        public kg(com.bytedance.sdk.openadsdk.hm.mvp mvpVar) {
            this.fxn = new WeakReference<>(mvpVar);
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i, int i2, int i3, int i4) {
            com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.fxn.get();
            if (mvpVar != null) {
                mvpVar.kg(i2);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean fxn() {
        return true;
    }

    @Override // android.app.Activity
    public void onBackPressed() throws JSONException {
        jq();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
        } catch (Throwable unused) {
        }
        rb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    @SuppressLint({"ClickableViewAccessibility"})
    public void onCreate(@Nullable Bundle bundle) {
        fxn(3);
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.zu.rb()) {
            finish();
            return;
        }
        try {
            rmu.kg(this);
        } catch (Throwable unused) {
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intent intent = getIntent();
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            this.swx = intent.getBooleanExtra("only_loading", false);
        } else {
            jz jzVarFxn = zn.fxn().fxn(zn.fxn(intent));
            this.ud = jzVarFxn;
            if (jzVarFxn != null) {
                this.swx = jzVarFxn.mvp();
            }
        }
        try {
            setContentView(hm());
            this.ums = "";
            kg(4);
            if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.ud = com.bytedance.sdk.openadsdk.core.kg.fxn(new JSONObject(stringExtra));
                    } catch (Exception e) {
                        dx.fxn("TTAD.LandingPageAct", "TTLandingPageActivity - onCreate MultiGlobalInfo : ", e);
                    }
                }
                this.ums = intent.getStringExtra("url");
                this.je = intent.getStringExtra("event_tag");
                this.rmu = intent.getIntExtra("source", -1);
                this.zu = intent.getStringExtra("adid");
                this.ckl = intent.getStringExtra("log_extra");
                this.jz = intent.getStringExtra("gecko_id");
            } else {
                jz jzVar = this.ud;
                if (jzVar != null) {
                    this.zu = jzVar.gq();
                    this.ckl = this.ud.yup();
                    this.jz = this.ud.wh();
                    this.ums = this.ud.jq();
                    this.rmu = this.ud.dgx();
                    this.je = this.ud.hie();
                }
            }
            if (this.ud == null) {
                finish();
                return;
            }
            sg();
            if (!TextUtils.isEmpty(this.jz)) {
                this.bx = com.bytedance.sdk.openadsdk.sg.kg.fxn().kg();
                int iFxn = com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(this.bx, this.jz);
                this.mve = iFxn;
                this.zn = iFxn > 0 ? 2 : 0;
            }
            this.hie = this;
            if (this.bh != null) {
                com.bytedance.sdk.openadsdk.core.widget.fxn.gff.fxn(this).fxn(false).kg(false).fxn(this.bh.getWebView());
            }
            com.bytedance.sdk.component.jq.bh bhVar = this.bh;
            if (bhVar != null && bhVar.getWebView() != null) {
                com.bytedance.sdk.openadsdk.hm.mvp mvpVarKg = new com.bytedance.sdk.openadsdk.hm.mvp(this.ud, this.bh.getWebView(), new fxn(this.mve, this.ud, "landingpage", this), this.zn).kg(true);
                this.fxn = mvpVarKg;
                this.ils = mvpVarKg.fxn;
                this.ij = qhf.fxn(this.ud, this.bh, this.hie, this.je);
            }
            tw();
            com.bytedance.sdk.component.jq.bh bhVar2 = this.bh;
            if (bhVar2 != null) {
                bhVar2.setLandingPage(true);
                this.bh.setTag("landingpage");
                this.bh.setMaterialMeta(this.ud.rvq());
            }
            com.bytedance.sdk.openadsdk.core.widget.fxn.rb rbVar = new com.bytedance.sdk.openadsdk.core.widget.fxn.rb(this.hie, this.xdg, this.zu, this.ij, this.fxn, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    try {
                        if (TTLandingPageActivity.this.rlu != null && !TTLandingPageActivity.this.isFinishing()) {
                            TTLandingPageActivity.this.rlu.setVisibility(8);
                        }
                    } catch (Throwable unused2) {
                    }
                    if (TTLandingPageActivity.this.ax != null) {
                        TTLandingPageActivity.this.ax.kg();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(TTLandingPageActivity.this.jz)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        TTLandingPageActivity.this.uhw.incrementAndGet();
                        WebResourceResponseModel webResourceResponseModelFxn = com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(TTLandingPageActivity.this.bx, TTLandingPageActivity.this.jz, str);
                        if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getWebResourceResponse() != null) {
                            TTLandingPageActivity.this.ggo.incrementAndGet();
                            return webResourceResponseModelFxn.getWebResourceResponse();
                        }
                        if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getMsg() == 2) {
                            TTLandingPageActivity.this.ke.incrementAndGet();
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        dx.fxn("TTAD.LandingPageAct", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            };
            this.yws = rbVar;
            rbVar.fxn(this.ud);
            this.yws.fxn("landingpage");
            com.bytedance.sdk.component.jq.bh bhVar3 = this.bh;
            if (bhVar3 != null) {
                bhVar3.setWebViewClient(this.yws);
                com.bytedance.sdk.component.jq.bh bhVar4 = this.bh;
                if (bhVar4 != null) {
                    bhVar4.setUserAgentString(ud.fxn(bhVar4.getWebView(), BuildConfig.VERSION_CODE));
                }
                com.bytedance.sdk.component.jq.bh bhVar5 = this.bh;
                if (bhVar5 != null) {
                    bhVar5.setMixedContentMode(0);
                }
            }
            com.bytedance.sdk.openadsdk.hm.gff.fxn(this.ud, "landingpage", this.zn);
            com.bytedance.sdk.component.jq.bh bhVar6 = this.bh;
            if (bhVar6 != null) {
                ums.fxn(bhVar6, this.ums);
                this.bh.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.fxn.hm(this.xdg, this.fxn, this.ij) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.5
                    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.hm, android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i) {
                        super.onProgressChanged(webView, i);
                        if (TTLandingPageActivity.this.ax != null) {
                            TTLandingPageActivity.this.ax.fxn(i);
                        }
                        if (TTLandingPageActivity.this.rlu == null || TTLandingPageActivity.this.isFinishing()) {
                            return;
                        }
                        if (i == 100 && TTLandingPageActivity.this.rlu.isShown()) {
                            TTLandingPageActivity.this.rlu.setVisibility(8);
                        } else {
                            TTLandingPageActivity.this.rlu.setProgress(i);
                        }
                    }

                    @Override // android.webkit.WebChromeClient
                    public void onReceivedTitle(WebView webView, String str) {
                        super.onReceivedTitle(webView, str);
                        if (TTLandingPageActivity.this.jq != null) {
                            TextView textView = TTLandingPageActivity.this.jq;
                            if (TextUtils.isEmpty(str)) {
                                str = com.bytedance.sdk.component.utils.jz.fxn(TTLandingPageActivity.this, "tt_web_title_default");
                            }
                            textView.setText(str);
                        }
                    }
                });
                if (this.bh.getWebView() != null) {
                    this.bh.getWebView().setOnScrollChangeListener(new kg(this.fxn));
                    this.bh.getWebView().setOnTouchListener(new gff(this.fxn, this.ij));
                }
                this.bh.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.6
                    @Override // android.webkit.DownloadListener
                    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                        if (TTLandingPageActivity.this.dx != null) {
                            TTLandingPageActivity.this.dx.gff(TTLandingPageActivity.this.ud);
                        }
                    }
                });
            }
            rb();
            com.bytedance.sdk.openadsdk.utils.zu zuVarFxn = com.bytedance.sdk.openadsdk.utils.jq.fxn(this, new jq.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.7
                @Override // com.bytedance.sdk.openadsdk.utils.jq.fxn
                public View fxn() {
                    return TTLandingPageActivity.this.f20046sg;
                }

                @Override // com.bytedance.sdk.openadsdk.utils.jq.fxn
                public void kg() {
                }
            });
            this.rz = zuVarFxn;
            zuVarFxn.fxn(0L);
            gff.fxn.fxn(SystemClock.elapsedRealtime() - jElapsedRealtime, this.ud, "landingpage", this.bx, this.jz);
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        com.bytedance.sdk.component.jq.bh bhVar;
        super.onDestroy();
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.fxn;
        if (mvpVar != null && (bhVar = this.bh) != null) {
            mvpVar.fxn(bhVar);
        }
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.jq.bh bhVar2 = this.bh;
        if (bhVar2 != null) {
            com.bytedance.sdk.openadsdk.core.qhf.fxn(bhVar2.getWebView());
        }
        this.bh = null;
        ils ilsVar = this.xdg;
        if (ilsVar != null) {
            ilsVar.mvp();
        }
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar2 = this.fxn;
        if (mvpVar2 != null) {
            mvpVar2.hm(true);
        }
        if (!TextUtils.isEmpty(this.jz)) {
            gff.fxn.fxn(this.ggo.get(), this.uhw.get(), this.ud);
        }
        com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(this.bx);
        com.bytedance.sdk.openadsdk.utils.zu zuVar = this.rz;
        if (zuVar != null) {
            zuVar.gff();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onPause();
        com.bytedance.sdk.openadsdk.utils.zu zuVar = this.rz;
        if (zuVar != null) {
            zuVar.kg();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onResume();
        ils ilsVar = this.xdg;
        if (ilsVar != null) {
            ilsVar.dgx();
        }
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.fxn;
        if (mvpVar != null) {
            mvpVar.sg();
        }
        if (!this.ci) {
            this.ci = true;
            fxn(4);
        }
        com.bytedance.sdk.openadsdk.utils.zu zuVar = this.rz;
        if (zuVar != null) {
            zuVar.fxn();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.hm.fxn(this, this.ud);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.hm.mvp mvpVar = this.fxn;
        if (mvpVar != null) {
            mvpVar.tw();
        }
    }

    private String bh() {
        jz jzVar = this.ud;
        if (jzVar != null && !TextUtils.isEmpty(jzVar.rp())) {
            this.qhf = this.ud.rp();
        }
        return this.qhf;
    }

    private void dgx() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.xdg.fxn("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hie() {
        return !TextUtils.isEmpty(this.ums) && this.ums.contains("__luban_sdk");
    }

    private View hm() {
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(this);
        if (Build.VERSION.SDK_INT >= 35) {
            gffVar.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(this);
        rbVar.setOrientation(1);
        gffVar.addView(rbVar, new FrameLayout.LayoutParams(-1, -1));
        View zuVar = new zu(this, new zu.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.8
            @Override // com.bytedance.sdk.openadsdk.common.zu.fxn
            public View fxn(Context context) {
                return new hie(context);
            }
        });
        zuVar.setId(xdg.kwn);
        rbVar.addView(zuVar, new LinearLayout.LayoutParams(-1, wc.kg(this, 44.0f)));
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar2 = new com.bytedance.sdk.openadsdk.core.bh.gff(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        rbVar.addView(gffVar2, layoutParams);
        com.bytedance.sdk.component.jq.bh bhVar = new com.bytedance.sdk.component.jq.bh(this);
        bhVar.setId(xdg.ps);
        gffVar2.addView(bhVar, new FrameLayout.LayoutParams(-1, -1));
        zu zuVar2 = new zu(this, new zu.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.9
            @Override // com.bytedance.sdk.openadsdk.common.zu.fxn
            public View fxn(Context context) {
                return new com.bytedance.sdk.openadsdk.common.sg(context);
            }
        });
        zuVar2.setId(xdg.fe);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 81;
        gffVar2.addView(zuVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.bh.bh bhVar2 = new com.bytedance.sdk.openadsdk.core.bh.bh(this, null, R.style.Widget.ProgressBar.Horizontal);
        bhVar2.setId(xdg.uws);
        bhVar2.setProgress(1);
        bhVar2.setVisibility(8);
        bhVar2.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.dgx.fxn(this, "tt_browser_progress_style"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, wc.kg(this, 3.0f));
        layoutParams3.gravity = 49;
        gffVar2.addView(bhVar2, layoutParams3);
        mvp mvpVar = new mvp(this);
        mvpVar.setOnlyLoading(this.swx);
        mvpVar.setId(520093721);
        gffVar.addView(mvpVar, new FrameLayout.LayoutParams(-1, -1));
        return gffVar;
    }

    private void jq() throws JSONException {
        if (hie() && !this.iwp.getAndSet(true)) {
            dgx();
            kg(0);
        } else {
            try {
                super.onBackPressed();
            } catch (Throwable th) {
                dx.gff("TTAD.LandingPageAct", "onBackPressed: ", th.getMessage());
            }
        }
    }

    private void mvp() {
        try {
            if (this.kg == null) {
                ckl cklVar = new ckl(this.hie, this.ud);
                this.kg = cklVar;
                cklVar.setDislikeSource("landing_page");
                this.kg.setCallback(new ckl.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                    public void fxn(View view) {
                        TTLandingPageActivity.this.hm.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                    public void kg(View view) {
                        TTLandingPageActivity.this.hm.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                    public void fxn(FilterWord filterWord) {
                        if (TTLandingPageActivity.this.rb.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTLandingPageActivity.this.rb.set(true);
                        TTLandingPageActivity.this.zu();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.kg);
            if (this.gff == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.hie);
                this.gff = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "LandingPageActivity", th);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void rb() {
        jz jzVar = this.ud;
        if (jzVar == null || jzVar.lu() != 4) {
            return;
        }
        zu zuVar = this.dgx;
        if (zuVar != null) {
            zuVar.setVisibility(0);
        }
        Button button = (Button) findViewById(xdg.gs);
        this.mvp = button;
        if (button != null) {
            fxn(bh());
            if (this.dx == null) {
                this.dx = com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(this, TextUtils.isEmpty(this.je) ? qhf.kg(this.rmu) : this.je);
            }
            com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.gff.fxn(this, this.ud, this.je, this.rmu);
            fxnVar.fxn(false);
            this.mvp.setOnClickListener(fxnVar);
            this.mvp.setOnTouchListener(fxnVar);
            fxnVar.gff(true);
            fxnVar.fxn(this.dx);
        }
    }

    private void rlu() {
        TTAdDislikeToast tTAdDislikeToast = this.gff;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    private void sg() {
        com.bytedance.sdk.component.jq.bh bhVar = (com.bytedance.sdk.component.jq.bh) findViewById(xdg.ps);
        this.bh = bhVar;
        qhf.fxn(this.ud, bhVar);
        this.dgx = (zu) findViewById(xdg.fe);
        zu zuVar = (zu) findViewById(xdg.kwn);
        mvp mvpVar = (mvp) findViewById(520093721);
        this.ax = mvpVar;
        if (mvpVar != null) {
            mvpVar.fxn(this.ud);
            this.ax.fxn();
        }
        if (zuVar != null) {
            zuVar.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(520093720);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) throws JSONException {
                    if (TTLandingPageActivity.this.bh != null) {
                        if (TTLandingPageActivity.this.ils != null) {
                            TTLandingPageActivity.this.ils.fxn();
                        }
                        if (TTLandingPageActivity.this.bh.jq()) {
                            TTLandingPageActivity.this.bh.hie();
                        } else if (TTLandingPageActivity.this.hie()) {
                            TTLandingPageActivity.this.onBackPressed();
                        } else {
                            TTLandingPageActivity.this.finish();
                        }
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(520093716);
        this.f20046sg = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
        }
        this.jq = (TextView) findViewById(xdg.ibh);
        com.bytedance.sdk.openadsdk.core.bh.bh bhVar2 = (com.bytedance.sdk.openadsdk.core.bh.bh) findViewById(xdg.uws);
        this.rlu = bhVar2;
        if (bhVar2 != null) {
            bhVar2.setVisibility(0);
        }
        View viewFindViewById = findViewById(xdg.fa);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.gff();
                }
            });
        }
    }

    private void tw() {
        ils ilsVar = new ils(this);
        this.xdg = ilsVar;
        ilsVar.kg(this.bh).gff(this.zu).hm(this.ckl).fxn(this.ud).kg(this.rmu).fxn(this.ud.fqm()).rb(this.ud.mvk()).fxn(this.bh).kg("landingpage");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zu() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.gff) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    public void gff() {
        if (isFinishing()) {
            return;
        }
        if (this.rb.get()) {
            rlu();
            return;
        }
        if (this.kg == null) {
            mvp();
        }
        ckl cklVar = this.kg;
        if (cklVar != null) {
            cklVar.fxn();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void kg() throws JSONException {
        jq();
    }

    private void fxn(int i) {
        int i2;
        if (i == 1 || (i2 = Build.VERSION.SDK_INT) == 26) {
            return;
        }
        if (i2 == 27) {
            try {
                setRequestedOrientation(i);
            } catch (Throwable unused) {
            }
        } else {
            setRequestedOrientation(i);
        }
    }

    private void kg(final int i) {
        if (this.f20046sg == null || !hie()) {
            return;
        }
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                wc.fxn((View) TTLandingPageActivity.this.f20046sg, i);
            }
        });
    }

    private void fxn(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.mvp) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.10
            @Override // java.lang.Runnable
            public void run() {
                if (TTLandingPageActivity.this.mvp == null || TTLandingPageActivity.this.isFinishing()) {
                    return;
                }
                TTLandingPageActivity.this.mvp.setText(str);
            }
        });
    }
}
