package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.component.utils.ke;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.zu;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.qhf;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.fxn.bh;
import com.bytedance.sdk.openadsdk.core.zn;
import com.bytedance.sdk.openadsdk.hm.dgx;
import com.bytedance.sdk.openadsdk.hm.gff;
import com.bytedance.sdk.openadsdk.hm.mvp;
import com.bytedance.sdk.openadsdk.utils.ud;
import com.bytedance.sdk.openadsdk.utils.ums;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class TTVideoLandingPageActivity extends TTBaseLandingPageActivity implements com.bytedance.sdk.openadsdk.hie.hm {
    protected String ax;
    protected String bh;
    protected TextView bx;
    protected jz ckl;
    protected FrameLayout dgx;
    protected String ei;
    private int fqt;
    protected com.bytedance.sdk.component.jq.bh fxn;
    protected ImageView gff;
    protected int hie;
    protected TextView hm;
    protected TextView iwp;
    protected ils jq;
    protected com.bytedance.sdk.openadsdk.core.widget.fxn jz;
    protected zu ke;
    protected bh.fxn kee;
    protected ImageView kg;
    private int kwc;
    protected Button mve;
    private ILoader np;
    protected mvp qhf;
    protected Context rb;
    protected com.bytedance.sdk.openadsdk.core.rlu.kg.bh rlu;

    /* renamed from: sg, reason: collision with root package name */
    protected String f20050sg;
    protected com.bytedance.sdk.openadsdk.multipro.kg.fxn swx;
    protected TextView uhw;
    protected RelativeLayout ums;
    protected int yws;
    protected com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh zn;
    protected long zu;
    protected int mvp = -1;
    protected int xdg = 0;
    protected int rmu = 0;
    protected int je = 0;
    protected int ud = 0;
    protected String dx = "ダウンロード";
    protected boolean ggo = false;
    protected boolean ci = false;
    protected boolean rz = true;
    protected boolean ils = false;
    protected String ij = null;
    protected AtomicBoolean wc = new AtomicBoolean(true);
    protected JSONArray zk = null;
    private final AtomicInteger pjf = new AtomicInteger(0);
    private final AtomicInteger xtn = new AtomicInteger(0);
    private final AtomicInteger fsb = new AtomicInteger(0);
    int ps = -1;
    protected com.bytedance.sdk.openadsdk.core.gff.fxn deg = null;
    private final gff.kg fe = new gff.kg() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.11
        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.kg
        public void fxn(boolean z) {
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity.ggo = z;
            if (tTVideoLandingPageActivity.isFinishing()) {
                return;
            }
            if (!z) {
                wc.fxn((View) TTVideoLandingPageActivity.this.fxn, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.dgx.getLayoutParams();
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                marginLayoutParams.width = tTVideoLandingPageActivity2.je;
                marginLayoutParams.height = tTVideoLandingPageActivity2.ud;
                marginLayoutParams.leftMargin = tTVideoLandingPageActivity2.rmu;
                marginLayoutParams.topMargin = tTVideoLandingPageActivity2.xdg;
                tTVideoLandingPageActivity2.dgx.setLayoutParams(marginLayoutParams);
                return;
            }
            wc.fxn((View) TTVideoLandingPageActivity.this.fxn, 8);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.dgx.getLayoutParams();
            TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity3.rmu = marginLayoutParams2.leftMargin;
            tTVideoLandingPageActivity3.xdg = marginLayoutParams2.topMargin;
            tTVideoLandingPageActivity3.je = marginLayoutParams2.width;
            tTVideoLandingPageActivity3.ud = marginLayoutParams2.height;
            marginLayoutParams2.width = -1;
            marginLayoutParams2.height = -1;
            marginLayoutParams2.topMargin = 0;
            marginLayoutParams2.leftMargin = 0;
            tTVideoLandingPageActivity3.dgx.setLayoutParams(marginLayoutParams2);
        }
    };
    private final ke.fxn ln = new ke.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
        @Override // com.bytedance.sdk.component.utils.ke.fxn
        public void fxn(Context context, Intent intent, boolean z, final int i) {
            yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2.1
                @Override // java.lang.Runnable
                public void run() {
                    fxn(i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fxn(int i) {
            com.bytedance.sdk.component.jq.bh bhVar;
            String str;
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            if (tTVideoLandingPageActivity.yws == 0 && i != 0 && (bhVar = tTVideoLandingPageActivity.fxn) != null && (str = tTVideoLandingPageActivity.ij) != null) {
                bhVar.a_(str);
            }
            com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar2 = TTVideoLandingPageActivity.this.rlu;
            if (bhVar2 != null && bhVar2.getNativeVideoController() != null) {
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                if (!tTVideoLandingPageActivity2.ci && tTVideoLandingPageActivity2.yws != i) {
                    tTVideoLandingPageActivity2.rlu.getNativeVideoController().gff(i);
                }
            }
            TTVideoLandingPageActivity.this.yws = i;
        }
    };

    @SuppressLint({"StaticFieldLeak"})
    public static class fxn extends AsyncTask<Void, Void, Drawable> {
        private final Bitmap fxn;
        private final WeakReference<com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg> kg;

        @Override // android.os.AsyncTask
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public Drawable doInBackground(Void... voidArr) {
            try {
                Bitmap bitmapFxn = com.bytedance.sdk.component.adexpress.hm.fxn.fxn(rmu.fxn(), this.fxn, 25);
                if (bitmapFxn == null) {
                    return null;
                }
                return new BitmapDrawable(rmu.fxn().getResources(), bitmapFxn);
            } catch (Throwable th) {
                dx.gff("TTVideoLandingPage", th.getMessage());
                return null;
            }
        }

        private fxn(Bitmap bitmap, com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar) {
            this.fxn = bitmap;
            this.kg = new WeakReference<>(kgVar);
        }

        @Override // android.os.AsyncTask
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Drawable drawable) {
            WeakReference<com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg> weakReference;
            if (drawable == null || (weakReference = this.kg) == null || weakReference.get() == null) {
                return;
            }
            this.kg.get().fxn(drawable);
        }
    }

    private void ckl() {
        ils ilsVar = new ils(this);
        this.jq = ilsVar;
        ilsVar.kg(this.fxn).gff(this.bh).hm(this.f20050sg).kg(this.hie).fxn(this.ckl).fxn(this.ckl.fqm()).fxn(this.fxn).kg("landingpage_split_screen").rb(this.ckl.mvk());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean dx() {
        return !TextUtils.isEmpty(this.ij) && this.ij.contains("__luban_sdk");
    }

    private void je() {
        if (this.rlu == null || ud()) {
            return;
        }
        this.rlu.zu();
    }

    private void rmu() {
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = this.rlu;
        if (bhVar == null || bhVar.getNativeVideoController() == null || ud()) {
            return;
        }
        this.rlu.zu();
    }

    private boolean ud() {
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = this.rlu;
        if (bhVar == null || bhVar.getNativeVideoController() == null) {
            return true;
        }
        return this.rlu.getNativeVideoController().rlu();
    }

    private void ums() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.jq.fxn("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    private void xdg() throws JSONException {
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar;
        if (this.ggo && (bhVar = this.rlu) != null && bhVar.getNativeVideoController() != null) {
            this.rlu.getNativeVideoController().rb(null, null);
            this.ggo = false;
        } else if (!dx() || this.wc.getAndSet(true)) {
            super.onBackPressed();
        } else {
            ums();
            fxn(0);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void zu() {
        jz jzVar = this.ckl;
        if (jzVar == null || jzVar.lu() != 4) {
            return;
        }
        this.ke.setVisibility(0);
        Button button = (Button) findViewById(xdg.gs);
        this.mve = button;
        if (button != null) {
            fxn(hm());
            this.mve.setOnClickListener(this.deg);
            this.mve.setOnTouchListener(this.deg);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void dgx() {
        if (this.ckl == null) {
            return;
        }
        this.zn = com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(this, this.ax);
        com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.gff.fxn(this, this.ckl, this.ax, this.hie);
        this.deg = fxnVar;
        fxnVar.fxn(false);
        this.deg.gff(true);
        this.uhw.setOnClickListener(this.deg);
        this.uhw.setOnTouchListener(this.deg);
        this.deg.fxn(this.zn);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean fxn() {
        return true;
    }

    public abstract View gff();

    public void hie() {
        jz jzVar = this.ckl;
        if (jzVar == null || jzVar.lu() != 4) {
            return;
        }
        wc.fxn((View) this.ums, 0);
        String strTa = !TextUtils.isEmpty(this.ckl.ta()) ? this.ckl.ta() : !TextUtils.isEmpty(this.ckl.ctw()) ? this.ckl.ctw() : !TextUtils.isEmpty(this.ckl.qx()) ? this.ckl.qx() : "";
        if (this.ckl.ib() != null && this.ckl.ib().fxn() != null) {
            wc.fxn((View) this.jz, 0);
            wc.fxn((View) this.iwp, 4);
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.ckl.ib(), this.jz, this.ckl);
        } else if (!TextUtils.isEmpty(strTa)) {
            wc.fxn((View) this.jz, 4);
            wc.fxn((View) this.iwp, 0);
            this.iwp.setText(strTa.substring(0, 1));
        }
        if (!TextUtils.isEmpty(this.ckl.rp())) {
            this.uhw.setText(this.ckl.rp());
        }
        if (!TextUtils.isEmpty(strTa)) {
            this.bx.setText(strTa);
        }
        wc.fxn((View) this.bx, 0);
        wc.fxn((View) this.uhw, 0);
    }

    public int jq() {
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = this.rlu;
        if (bhVar == null || bhVar.getNativeVideoController() == null) {
            return 0;
        }
        return this.rlu.getNativeVideoController().hie();
    }

    public void mvp() {
        ke.fxn(this.ln, this.rb);
    }

    @Override // android.app.Activity
    public void onBackPressed() throws JSONException {
        xdg();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        zu();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        String strTa;
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.zu.rb()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        try {
            rmu.kg(this);
        } catch (Throwable unused2) {
        }
        this.yws = je.gff(getApplicationContext());
        try {
            setContentView(gff());
            this.rb = this;
            Intent intent = getIntent();
            this.ils = intent.getBooleanExtra("video_is_auto_play", true);
            if (bundle != null && bundle.getLong("video_play_position") > 0) {
                this.zu = bundle.getLong("video_play_position", 0L);
            }
            String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
            if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra2 != null) {
                    try {
                        this.ckl = com.bytedance.sdk.openadsdk.core.kg.fxn(new JSONObject(stringExtra2));
                    } catch (Exception unused3) {
                    }
                }
                jz jzVar = this.ckl;
                if (jzVar != null) {
                    this.mvp = jzVar.pfi();
                }
                this.bh = intent.getStringExtra("adid");
                this.f20050sg = intent.getStringExtra("log_extra");
                strTa = intent.getStringExtra("web_title");
                this.ei = intent.getStringExtra("gecko_id");
                this.ax = intent.getStringExtra("event_tag");
                this.hie = intent.getIntExtra("source", -1);
                this.ij = intent.getStringExtra("url");
            } else {
                jz jzVarFxn = zn.fxn().fxn(zn.fxn(intent));
                this.ckl = jzVarFxn;
                if (jzVarFxn != null) {
                    this.mvp = jzVarFxn.pfi();
                    this.bh = this.ckl.gq();
                    this.f20050sg = this.ckl.yup();
                    strTa = this.ckl.ta();
                    this.ei = this.ckl.wh();
                    this.ij = this.ckl.jq();
                    this.hie = this.ckl.dgx();
                    this.ax = this.ckl.hie();
                } else {
                    strTa = null;
                }
            }
            if (this.ckl == null) {
                finish();
                return;
            }
            if (!TextUtils.isEmpty(this.ei)) {
                this.np = com.bytedance.sdk.openadsdk.sg.kg.fxn().kg();
                int iFxn = com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(this.np, this.ei);
                this.kwc = iFxn;
                this.fqt = iFxn > 0 ? 2 : 0;
            }
            if (stringExtra != null) {
                try {
                    this.swx = com.bytedance.sdk.openadsdk.multipro.kg.fxn.fxn(new JSONObject(stringExtra));
                } catch (Exception unused4) {
                }
                com.bytedance.sdk.openadsdk.multipro.kg.fxn fxnVar = this.swx;
                if (fxnVar != null) {
                    this.zu = fxnVar.f20205sg;
                }
            }
            if (bundle != null) {
                this.ckl = zn.fxn().fxn(bundle.getInt("meta_index", -1));
                long j = bundle.getLong("video_play_position");
                if (j > 0) {
                    this.zu = j;
                }
            }
            rb();
            dgx();
            ckl();
            fxn(4);
            if (this.fxn != null) {
                com.bytedance.sdk.openadsdk.core.widget.fxn.gff.fxn(this.rb).fxn(true).kg(false).fxn(this.fxn.getWebView());
                mvp mvpVarKg = new mvp(this.ckl, this.fxn.getWebView(), new dgx() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.1
                    @Override // com.bytedance.sdk.openadsdk.hm.dgx
                    public void fxn(int i) {
                        gff.fxn.fxn(TTVideoLandingPageActivity.this.kwc, TTVideoLandingPageActivity.this.fsb.get(), TTVideoLandingPageActivity.this.xtn.get(), TTVideoLandingPageActivity.this.pjf.get() - TTVideoLandingPageActivity.this.xtn.get(), TTVideoLandingPageActivity.this.ckl, "landingpage_split_screen", i);
                    }
                }, this.fqt).kg(true);
                this.qhf = mvpVarKg;
                this.kee = mvpVarKg.fxn;
                mvpVarKg.fxn("landingpage_split_screen");
            }
            com.bytedance.sdk.component.jq.bh bhVar = this.fxn;
            if (bhVar != null) {
                bhVar.setLandingPage(true);
                this.fxn.setTag("landingpage_split_screen");
                this.fxn.setMaterialMeta(this.ckl.rvq());
                this.fxn.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.fxn.rb(this.rb, this.jq, this.bh, this.qhf, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                        try {
                            if (TextUtils.isEmpty(TTVideoLandingPageActivity.this.ei)) {
                                return super.shouldInterceptRequest(webView, str);
                            }
                            TTVideoLandingPageActivity.this.pjf.incrementAndGet();
                            WebResourceResponseModel webResourceResponseModelFxn = com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(TTVideoLandingPageActivity.this.np, TTVideoLandingPageActivity.this.ei, str);
                            if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getWebResourceResponse() != null) {
                                TTVideoLandingPageActivity.this.xtn.incrementAndGet();
                                return webResourceResponseModelFxn.getWebResourceResponse();
                            }
                            if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getMsg() == 2) {
                                TTVideoLandingPageActivity.this.fsb.incrementAndGet();
                            }
                            return super.shouldInterceptRequest(webView, str);
                        } catch (Throwable th) {
                            dx.fxn("TTVideoLandingPage", "shouldInterceptRequest url error", th);
                            return super.shouldInterceptRequest(webView, str);
                        }
                    }
                });
                com.bytedance.sdk.component.jq.bh bhVar2 = this.fxn;
                bhVar2.setUserAgentString(ud.fxn(bhVar2.getWebView(), BuildConfig.VERSION_CODE));
            }
            com.bytedance.sdk.component.jq.bh bhVar3 = this.fxn;
            if (bhVar3 != null) {
                bhVar3.setMixedContentMode(0);
            }
            com.bytedance.sdk.openadsdk.hm.gff.fxn(this.ckl, "landingpage_split_screen", this.fqt);
            ums.fxn(this.fxn, this.ij);
            this.fxn.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.fxn.hm(this.jq, this.qhf) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.hm, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                }
            });
            this.fxn.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh bhVar4 = tTVideoLandingPageActivity.zn;
                    if (bhVar4 != null) {
                        bhVar4.gff(tTVideoLandingPageActivity.ckl);
                    }
                }
            });
            TextView textView = this.hm;
            if (textView != null) {
                if (TextUtils.isEmpty(strTa)) {
                    strTa = com.bytedance.sdk.component.utils.jz.fxn(this, "tt_web_title_default");
                }
                textView.setText(strTa);
            }
            mvp();
            bh();
            zu();
            gff.fxn.fxn(SystemClock.elapsedRealtime() - jElapsedRealtime, this.ckl, "landingpage_split_screen", this.np, this.ei);
        } catch (Throwable unused5) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rlu();
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
            this.ckl.hie(false);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.jq.bh bhVar = this.fxn;
        if (bhVar != null) {
            qhf.fxn(bhVar.getWebView());
        }
        this.fxn = null;
        ils ilsVar = this.jq;
        if (ilsVar != null) {
            ilsVar.mvp();
        }
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar2 = this.rlu;
        if (bhVar2 != null && bhVar2.getNativeVideoController() != null) {
            this.rlu.getNativeVideoController().rb();
        }
        this.rlu = null;
        this.ckl = null;
        mvp mvpVar = this.qhf;
        if (mvpVar != null) {
            mvpVar.hm(true);
        }
        if (!TextUtils.isEmpty(this.ei)) {
            gff.fxn.fxn(this.xtn.get(), this.pjf.get(), this.ckl);
        }
        com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(this.np);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onPause();
        je();
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = this.rlu;
        if (bhVar == null || bhVar.getNativeVideoController() == null) {
            return;
        }
        fxn(this.rlu.getNativeVideoController());
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onResume();
        if (!this.rz) {
            rmu();
        }
        this.rz = false;
        ils ilsVar = this.jq;
        if (ilsVar != null) {
            ilsVar.dgx();
        }
        mvp mvpVar = this.qhf;
        if (mvpVar != null) {
            mvpVar.sg();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        int iFxn = this.ckl != null ? zn.fxn().fxn(this.ckl) : -1;
        this.ps = iFxn;
        bundle.putInt("meta_index", iFxn);
        bundle.putLong("video_play_position", this.zu);
        bundle.putBoolean("is_complete", this.ci);
        long jBh = this.zu;
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = this.rlu;
        if (bhVar != null && bhVar.getNativeVideoController() != null) {
            jBh = this.rlu.getNativeVideoController().bh();
        }
        bundle.putLong("video_play_position", jBh);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.ps >= 0) {
            zn.fxn().gff(this.ps);
            this.ps = -1;
        }
        com.bytedance.sdk.openadsdk.utils.hm.fxn(this, this.ckl);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        mvp mvpVar = this.qhf;
        if (mvpVar != null) {
            mvpVar.tw();
        }
    }

    public void rlu() {
        try {
            ke.fxn(this.ln);
        } catch (Exception unused) {
        }
    }

    public abstract boolean sg();

    public long tw() {
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = this.rlu;
        if (bhVar == null || bhVar.getNativeVideoController() == null) {
            return 0L;
        }
        return this.rlu.getNativeVideoController().jq();
    }

    public void bh() {
        if (sg()) {
            try {
                com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = new com.bytedance.sdk.openadsdk.core.rlu.kg.bh(this.rb, this.ckl, true, null);
                this.rlu = bhVar;
                if (bhVar.getNativeVideoController() != null) {
                    this.rlu.getNativeVideoController().fxn(false);
                }
                if (this.ci) {
                    this.dgx.setVisibility(0);
                    this.dgx.removeAllViews();
                    this.dgx.addView(this.rlu);
                    this.rlu.kg(true);
                } else {
                    if (!this.ils) {
                        this.zu = 0L;
                    }
                    if (this.swx != null && this.rlu.getNativeVideoController() != null) {
                        this.rlu.getNativeVideoController().gff(this.swx.f20205sg);
                        this.rlu.getNativeVideoController().hm(this.swx.rb);
                        this.rlu.fxn(rmu.hm().kg(String.valueOf(this.ckl.xs())), "landingPageInit");
                    }
                    if (this.rlu.fxn(this.zu, this.rz, this.ci)) {
                        this.dgx.setVisibility(0);
                        this.dgx.removeAllViews();
                        this.dgx.addView(this.rlu);
                    }
                    if (this.rlu.getNativeVideoController() != null) {
                        this.rlu.getNativeVideoController().fxn(false);
                        this.rlu.getNativeVideoController().fxn(this.fe);
                    }
                }
                String strFxn = this.ckl.mq().get(0).fxn();
                com.bytedance.sdk.openadsdk.jq.hm.fxn().fxn(strFxn).fxn(this.ckl.mq().get(0).kg()).kg(this.ckl.mq().get(0).gff()).rb(wc.rb(rmu.fxn())).hm(wc.gff(rmu.fxn())).gff(2).fxn(new com.bytedance.sdk.openadsdk.jq.kg(this.ckl, strFxn, new com.bytedance.sdk.component.rb.xdg() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.10
                    @Override // com.bytedance.sdk.component.rb.xdg
                    public void fxn(int i, String str, @Nullable Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.rb.xdg
                    public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
                        try {
                            Object objKg = dgxVar.kg();
                            if (objKg instanceof Bitmap) {
                                new fxn((Bitmap) objKg, TTVideoLandingPageActivity.this.rlu.getNativeVideoController().mvp()).execute(new Void[0]);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }), 4);
                this.rlu.findViewById(520093726).setOnTouchListener(null);
                this.rlu.findViewById(520093726).setOnClickListener(null);
            } catch (Exception e) {
                dx.gff("TTVideoLandingPage", e.getMessage());
                if (this.rlu == null) {
                    ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e);
                }
            }
            if (this.yws == 0) {
                try {
                    Toast.makeText(this, com.bytedance.sdk.component.utils.jz.fxn(this, "tt_no_network"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public String hm() {
        jz jzVar = this.ckl;
        if (jzVar != null && !TextUtils.isEmpty(jzVar.rp())) {
            this.dx = this.ckl.rp();
        }
        return this.dx;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void kg() throws JSONException {
        xdg();
    }

    public void rb() {
        this.ke = (zu) findViewById(xdg.fe);
        this.fxn = (com.bytedance.sdk.component.jq.bh) findViewById(xdg.ps);
        ImageView imageView = (ImageView) findViewById(520093720);
        this.kg = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) throws JSONException {
                    JSONObject jSONObjectFxn;
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    if (tTVideoLandingPageActivity.fxn != null) {
                        bh.fxn fxnVar = tTVideoLandingPageActivity.kee;
                        if (fxnVar != null) {
                            fxnVar.fxn();
                        }
                        if (TTVideoLandingPageActivity.this.fxn.jq()) {
                            TTVideoLandingPageActivity.this.fxn.hie();
                            return;
                        }
                        if (TTVideoLandingPageActivity.this.dx()) {
                            TTVideoLandingPageActivity.this.onBackPressed();
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = TTVideoLandingPageActivity.this.rlu;
                        if (bhVar == null || bhVar.getNativeVideoController() == null) {
                            jSONObjectFxn = null;
                        } else {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                            jSONObjectFxn = com.bytedance.sdk.openadsdk.utils.qhf.fxn(tTVideoLandingPageActivity2.ckl, tTVideoLandingPageActivity2.rlu.getNativeVideoController().sg(), TTVideoLandingPageActivity.this.rlu.getNativeVideoController().dgx());
                        }
                        JSONObject jSONObject = jSONObjectFxn;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(tTVideoLandingPageActivity3.ckl, "embeded_ad", "detail_back", tTVideoLandingPageActivity3.tw(), TTVideoLandingPageActivity.this.jq(), jSONObject, (com.bytedance.sdk.openadsdk.hm.sg) null);
                        TTVideoLandingPageActivity.this.finish();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar = this.rlu;
        if (bhVar != null) {
            bhVar.setIsAutoPlay(this.ils);
        }
        ImageView imageView2 = (ImageView) findViewById(xdg.swx);
        this.gff = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) throws JSONException {
                    JSONObject jSONObjectFxn;
                    com.bytedance.sdk.openadsdk.core.rlu.kg.bh bhVar2 = TTVideoLandingPageActivity.this.rlu;
                    if (bhVar2 != null) {
                        if (bhVar2.getNativeVideoController() != null) {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                            jSONObjectFxn = com.bytedance.sdk.openadsdk.utils.qhf.fxn(tTVideoLandingPageActivity.ckl, tTVideoLandingPageActivity.rlu.getNativeVideoController().sg(), TTVideoLandingPageActivity.this.rlu.getNativeVideoController().dgx());
                        } else {
                            jSONObjectFxn = null;
                        }
                        JSONObject jSONObject = jSONObjectFxn;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(tTVideoLandingPageActivity2.ckl, "embeded_ad", "detail_skip", tTVideoLandingPageActivity2.tw(), TTVideoLandingPageActivity.this.jq(), jSONObject, (com.bytedance.sdk.openadsdk.hm.sg) null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.hm = (TextView) findViewById(xdg.ibh);
        this.dgx = (FrameLayout) findViewById(xdg.yws);
        this.ums = (RelativeLayout) findViewById(xdg.qhf);
        this.iwp = (TextView) findViewById(xdg.zk);
        this.bx = (TextView) findViewById(xdg.ei);
        this.uhw = (TextView) findViewById(xdg.kee);
        this.jz = (com.bytedance.sdk.openadsdk.core.widget.fxn) findViewById(xdg.wc);
        hie();
    }

    private void fxn(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.mve) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                if (tTVideoLandingPageActivity.mve == null || tTVideoLandingPageActivity.isFinishing()) {
                    return;
                }
                TTVideoLandingPageActivity.this.mve.setText(str);
            }
        });
    }

    private void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar) {
        this.ci = this.ci || gffVar.rlu();
        Boolean bool = Boolean.TRUE;
        com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_is_update_flag", bool);
        com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.ci));
        com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(gffVar.bh()));
        com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(gffVar.jq() + gffVar.sg()));
        com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_duration", Long.valueOf(gffVar.jq()));
    }

    private void fxn(final int i) {
        if (this.gff == null || !dx()) {
            return;
        }
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                wc.fxn((View) TTVideoLandingPageActivity.this.gff, i);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.hie.hm
    public void fxn(boolean z, JSONArray jSONArray) {
        if (!z || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.zk = jSONArray;
    }
}
