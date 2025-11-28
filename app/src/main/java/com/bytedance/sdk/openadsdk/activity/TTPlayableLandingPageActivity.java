package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.ggo;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.qhf;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.hie;
import com.bytedance.sdk.openadsdk.core.zn;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.dx.sg;
import com.bytedance.sdk.openadsdk.hm.gff;
import com.bytedance.sdk.openadsdk.hm.mvp;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.dgx;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TTPlayableLandingPageActivity extends TTBaseLandingPageActivity implements mve.fxn, com.bytedance.sdk.openadsdk.core.gff.hm, com.bytedance.sdk.openadsdk.core.rlu.hm.kg {
    private static final sg.fxn zk = new sg.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.1
    };
    private String ax;
    private com.bytedance.sdk.component.jq.bh bh;
    private jz bx;
    private hie ckl;
    private com.bytedance.sdk.openadsdk.core.bh.hm dgx;
    private int dx;
    ggo fxn;
    private com.bytedance.sdk.openadsdk.dx.tw ij;
    private String iwp;
    private ils je;
    private boolean ke;
    private boolean kee;
    TTAdDislikeToast kg;
    private boolean mve;
    private com.bytedance.sdk.openadsdk.core.bh.hm mvp;
    private com.bytedance.sdk.openadsdk.dx.fxn.fxn ps;
    private com.bytedance.sdk.openadsdk.hm.hm.rb qhf;
    private com.bytedance.sdk.openadsdk.core.bh.hm rlu;
    private String rmu;
    private ils ud;
    private String ums;
    private mvp wc;
    private String xdg;
    private ILoader yws;
    private com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh zn;
    private Context zu;

    /* renamed from: sg, reason: collision with root package name */
    private boolean f20047sg = true;
    private boolean jq = false;
    private boolean hie = true;
    final AtomicBoolean gff = new AtomicBoolean(false);
    private final String jz = "embeded_ad";
    private final mve uhw = new mve(Looper.getMainLooper(), this);
    private final AtomicBoolean ggo = new AtomicBoolean(false);
    private final AtomicInteger ci = new AtomicInteger(0);
    private final AtomicInteger rz = new AtomicInteger(0);
    private final AtomicInteger ils = new AtomicInteger(0);
    private boolean swx = false;
    int hm = -1;
    protected com.bytedance.sdk.openadsdk.mvp.rb rb = new com.bytedance.sdk.openadsdk.mvp.rb() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.8
        @Override // com.bytedance.sdk.openadsdk.mvp.rb
        public void fxn() {
            if (!TTPlayableLandingPageActivity.this.isFinishing() && com.bytedance.sdk.openadsdk.core.model.ggo.mvp(TTPlayableLandingPageActivity.this.bx) && com.bytedance.sdk.openadsdk.core.model.ggo.rlu(TTPlayableLandingPageActivity.this.bx)) {
                TTPlayableLandingPageActivity.this.uhw.removeMessages(2);
                TTPlayableLandingPageActivity.this.uhw.sendMessage(TTPlayableLandingPageActivity.this.fxn(1, 0));
            }
        }
    };
    private int ei = 1;

    private void dx() {
        com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.gff.fxn(this, this.bx, "embeded_ad", this.dx) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.gff.fxn, com.bytedance.sdk.openadsdk.core.gff.kg, com.bytedance.sdk.openadsdk.core.gff.gff
            public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) throws JSONException {
                jz jzVar = ((com.bytedance.sdk.openadsdk.core.gff.kg) this).bh;
                if (jzVar == null || jzVar.hb() != 1 || z) {
                    super.fxn(view, f, f2, f3, f4, sparseArray, z);
                    TTPlayableLandingPageActivity.this.ums();
                    TTPlayableLandingPageActivity.this.ke = true;
                    TTPlayableLandingPageActivity.this.mve = true;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.ums);
                    } catch (JSONException e) {
                        dx.fxn("TTPWPActivity", "onClick JSON ERROR", e);
                    }
                    com.bytedance.sdk.openadsdk.hm.gff.kg(TTPlayableLandingPageActivity.this.bx, ((com.bytedance.sdk.openadsdk.core.gff.kg) this).f20110sg, "click_playable_download_button_loading", jSONObject);
                }
            }
        };
        fxnVar.fxn(this.zn);
        com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar2 = this.ps;
        if (fxnVar2 != null) {
            fxnVar2.fxn(fxnVar);
        }
    }

    private void hie() {
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = this.dgx;
        if (hmVar != null) {
            hmVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTPlayableLandingPageActivity.this.qhf != null) {
                        TTPlayableLandingPageActivity.this.qhf.tw();
                    }
                    TTPlayableLandingPageActivity.this.uhw.sendMessage(TTPlayableLandingPageActivity.this.fxn(4, 0));
                    TTPlayableLandingPageActivity.this.fxn("playable_close");
                    TTPlayableLandingPageActivity.this.finish();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar2 = this.mvp;
        if (hmVar2 != null) {
            hmVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.gff();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar3 = this.rlu;
        if (hmVar3 != null) {
            hmVar3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.swx = !r2.swx;
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity.bh(tTPlayableLandingPageActivity.swx);
                    if (TTPlayableLandingPageActivity.this.ij != null) {
                        TTPlayableLandingPageActivity.this.ij.fxn(TTPlayableLandingPageActivity.this.swx);
                    }
                }
            });
        }
    }

    private void jq() {
        int i = rmu.hm().uhw(String.valueOf(this.bx.xs())).rmu;
        if (i >= 0) {
            this.uhw.sendEmptyMessageDelayed(1, i * 1000);
        } else {
            wc.fxn((View) this.dgx, 0);
        }
    }

    private void rlu() {
        super.onBackPressed();
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.qhf;
        if (rbVar != null) {
            rbVar.tw();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ud() {
        TTAdDislikeToast tTAdDislikeToast = this.kg;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ums() {
        zn.fxn().kg(this.bx);
    }

    private void zu() {
        TTAdDislikeToast tTAdDislikeToast = this.kg;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void bh() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void ckl() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void dgx() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void hb() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void hm(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void ils() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void je() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void kg(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public List<jz> kwn() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void mvp() {
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        rlu();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onCreate(@Nullable Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        if (!zu.rb()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(16777216);
            rmu.kg(this);
            rb();
        } catch (Throwable unused) {
        }
        kg(bundle);
        jz jzVar = this.bx;
        if (jzVar == null) {
            return;
        }
        this.kee = jzVar.hz();
        int iZu = com.bytedance.sdk.openadsdk.core.model.ggo.zu(this.bx);
        if (iZu == 0) {
            setRequestedOrientation(14);
        } else if (iZu == 1) {
            setRequestedOrientation(1);
        } else if (iZu == 2) {
            setRequestedOrientation(0);
            this.ei = 2;
        }
        this.zu = this;
        try {
            setContentView(sg());
            hie();
            tw();
            dx();
            this.ps.fxn(this);
            this.ps.fxn(false, (com.bytedance.sdk.openadsdk.mvp.bh) null);
            jq();
            gff.fxn.fxn(SystemClock.elapsedRealtime() - jElapsedRealtime, this.bx, "embeded_ad", this.yws, this.ax);
            com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.ps;
            if (fxnVar != null) {
                fxnVar.fxn();
            }
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        zn.fxn().gff(this.bx);
        com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.ps;
        if (fxnVar != null) {
            fxnVar.hm();
        }
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.qhf;
        if (rbVar != null) {
            rbVar.fxn(true);
            this.qhf.mvp();
        }
        this.uhw.removeCallbacksAndMessages(null);
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(this.ax)) {
            gff.fxn.fxn(this.rz.get(), this.ci.get(), this.bx);
        }
        com.bytedance.sdk.openadsdk.sg.kg.fxn().fxn(this.yws);
        com.bytedance.sdk.component.jq.bh bhVar = this.bh;
        if (bhVar != null) {
            qhf.fxn(bhVar.getWebView());
            this.bh.xdg();
        }
        this.bh = null;
        ils ilsVar = this.je;
        if (ilsVar != null) {
            ilsVar.mvp();
        }
        ils ilsVar2 = this.ud;
        if (ilsVar2 != null) {
            ilsVar2.mvp();
        }
        com.bytedance.sdk.openadsdk.dx.tw twVar = this.ij;
        if (twVar != null) {
            twVar.yws();
        }
        mvp mvpVar = this.wc;
        if (mvpVar != null) {
            mvpVar.hm(true);
        }
        ggo ggoVar = this.fxn;
        if (ggoVar != null) {
            ggoVar.kg();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() throws IllegalAccessException, JSONException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onPause();
        ils ilsVar = this.je;
        if (ilsVar != null) {
            ilsVar.fxn(false);
        }
        com.bytedance.sdk.openadsdk.dx.tw twVar = this.ij;
        if (twVar != null) {
            twVar.fxn(true);
            this.ij.gff(false);
        }
        com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.ps;
        if (fxnVar != null) {
            fxnVar.gff();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, JSONException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onResume();
        ils ilsVar = this.je;
        if (ilsVar != null) {
            ilsVar.dgx();
            com.bytedance.sdk.component.jq.bh bhVar = this.bh;
            if (bhVar != null) {
                this.je.fxn(bhVar.getVisibility() == 0);
            }
        }
        ils ilsVar2 = this.ud;
        if (ilsVar2 != null) {
            ilsVar2.dgx();
        }
        com.bytedance.sdk.openadsdk.dx.tw twVar = this.ij;
        if (twVar != null) {
            twVar.gff(true);
        }
        mvp mvpVar = this.wc;
        if (mvpVar != null) {
            mvpVar.sg();
        }
        if (DeviceUtils.sg() == 0) {
            this.swx = true;
        }
        bh(this.swx);
        com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.ps;
        if (fxnVar != null) {
            fxnVar.kg();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int iFxn = this.bx != null ? zn.fxn().fxn(this.bx) : -1;
            this.hm = iFxn;
            bundle.putInt("meta_index", iFxn);
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.hm >= 0) {
            zn.fxn().gff(this.hm);
            this.hm = -1;
        }
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.qhf;
        if (rbVar != null) {
            rbVar.hie();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.hm.hm.rb rbVar = this.qhf;
        if (rbVar != null) {
            rbVar.jq();
        }
        mvp mvpVar = this.wc;
        if (mvpVar != null) {
            mvpVar.tw();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void qhf() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void rmu() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void swx() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public View xdg() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void zz() {
        ums();
    }

    private View sg() {
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(this);
        gffVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.ps = new com.bytedance.sdk.openadsdk.dx.fxn.fxn(this.zu, this.bx, this.ei, this.swx, gffVar, true);
        int iKg = wc.kg(this, 5.0f);
        this.rlu = new com.bytedance.sdk.openadsdk.core.bh.hm(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(wc.kg(this, 28.0f), wc.kg(this, 28.0f));
        layoutParams.rightMargin = wc.kg(this, 56.0f);
        layoutParams.topMargin = wc.kg(this, 20.0f);
        layoutParams.gravity = 8388661;
        this.rlu.setLayoutParams(layoutParams);
        this.rlu.setPadding(iKg, iKg, iKg, iKg);
        this.rlu.setBackground(com.bytedance.sdk.openadsdk.core.widget.hm.fxn());
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = this.rlu;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        hmVar.setScaleType(scaleType);
        this.rlu.setImageDrawable(dgx.fxn(this, "tt_unmute_wrapper"));
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar2 = new com.bytedance.sdk.openadsdk.core.bh.hm(this);
        this.mvp = hmVar2;
        hmVar2.setPadding(iKg, iKg, iKg, iKg);
        this.mvp.setScaleType(scaleType);
        this.mvp.setBackground(com.bytedance.sdk.openadsdk.core.widget.hm.fxn());
        this.mvp.setImageResource(com.bytedance.sdk.component.utils.jz.hm(rmu.fxn(), "tt_reward_full_feedback"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(wc.kg(this, 28.0f), wc.kg(this, 28.0f));
        layoutParams2.gravity = 8388661;
        layoutParams2.rightMargin = wc.kg(this, 16.0f);
        layoutParams2.topMargin = wc.kg(this, 20.0f);
        this.mvp.setLayoutParams(layoutParams2);
        this.dgx = new com.bytedance.sdk.openadsdk.core.bh.hm(this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(wc.kg(this, 28.0f), wc.kg(this, 28.0f));
        layoutParams3.gravity = 8388659;
        layoutParams3.topMargin = wc.kg(this, 20.0f);
        layoutParams3.leftMargin = wc.kg(this, 16.0f);
        this.dgx.setLayoutParams(layoutParams3);
        this.dgx.setPadding(iKg, iKg, iKg, iKg);
        this.dgx.setScaleType(ImageView.ScaleType.FIT_XY);
        this.dgx.setBackground(com.bytedance.sdk.openadsdk.core.widget.hm.fxn());
        this.dgx.setImageDrawable(com.bytedance.sdk.component.utils.jz.gff(this, "tt_white_lefterbackicon_titlebar"));
        this.dgx.setVisibility(0);
        gffVar.addView(this.rlu);
        gffVar.addView(this.mvp);
        gffVar.addView(this.dgx);
        return gffVar;
    }

    private void tw() {
        if (this.bx.lu() == 4) {
            this.zn = com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(this.zu, "interaction");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void kg(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.gff.hm
    public void rb(boolean z) {
        com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh bhVar;
        this.ke = true;
        this.mve = z;
        if (!z) {
            try {
                Toast.makeText(this.zu, "Download later", 0).show();
            } catch (Throwable unused) {
            }
        }
        if (!this.mve || (bhVar = this.zn) == null) {
            return;
        }
        bhVar.gff(this.bx);
    }

    public void bh(boolean z) {
        Drawable drawableFxn;
        try {
            this.swx = z;
            if (z) {
                drawableFxn = dgx.fxn(this.zu, "tt_mute_wrapper");
            } else {
                drawableFxn = dgx.fxn(this.zu, "tt_unmute_wrapper");
            }
            this.rlu.setImageDrawable(drawableFxn);
            com.bytedance.sdk.openadsdk.dx.tw twVar = this.ij;
            if (twVar != null) {
                twVar.fxn(z);
            }
            com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.ps;
            if (fxnVar != null) {
                fxnVar.fxn(z);
            }
        } catch (Exception e) {
            dx.gff("TTPWPActivity", e.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(boolean z) {
    }

    public void gff() {
        if (this.bx == null || isFinishing()) {
            return;
        }
        if (this.gff.get()) {
            zu();
            return;
        }
        if (this.fxn == null) {
            hm();
        }
        this.fxn.fxn(new ggo.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.ggo.fxn
            public void fxn() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ggo.fxn
            public void fxn(int i, String str) {
                if (TTPlayableLandingPageActivity.this.gff.get() || TextUtils.isEmpty(str)) {
                    return;
                }
                TTPlayableLandingPageActivity.this.gff.set(true);
                TTPlayableLandingPageActivity.this.ud();
            }
        });
        ggo ggoVar = this.fxn;
        if (ggoVar != null) {
            ggoVar.fxn();
        }
    }

    public void hm() {
        TTPlayableLandingPageActivity tTPlayableLandingPageActivity;
        jz jzVar = this.bx;
        if (jzVar != null) {
            tTPlayableLandingPageActivity = this;
            tTPlayableLandingPageActivity.fxn = new com.bytedance.sdk.openadsdk.gff.gff(tTPlayableLandingPageActivity, jzVar.yup(), this.bx.au(), "", this.bx);
        } else {
            tTPlayableLandingPageActivity = this;
        }
        if (tTPlayableLandingPageActivity.kg == null) {
            tTPlayableLandingPageActivity.kg = new TTAdDislikeToast(this);
            ((FrameLayout) findViewById(R.id.content)).addView(tTPlayableLandingPageActivity.kg);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean fxn() {
        return true;
    }

    private void kg(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                this.ums = intent.getStringExtra("url");
                this.dx = intent.getIntExtra("source", -1);
                this.ke = intent.getBooleanExtra("ad_pending_download", false);
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.bx = com.bytedance.sdk.openadsdk.core.kg.fxn(new JSONObject(stringExtra));
                    } catch (Exception e) {
                        dx.fxn("TTPWPActivity", "TTPlayableLandingPageActivity - onCreate MultiGlobalInfo : ", e);
                    }
                }
                this.xdg = intent.getStringExtra("adid");
                this.rmu = intent.getStringExtra("log_extra");
                this.ax = intent.getStringExtra("gecko_id");
                this.iwp = intent.getStringExtra("web_title");
            } else {
                jz jzVarFxn = zn.fxn().fxn(zn.fxn(intent));
                this.bx = jzVarFxn;
                if (jzVarFxn != null) {
                    this.ums = jzVarFxn.jq();
                    this.dx = this.bx.dgx();
                    this.ke = this.bx.rlu();
                    this.xdg = this.bx.gq();
                    this.rmu = this.bx.yup();
                    this.ax = this.bx.wh();
                    this.iwp = this.bx.ta();
                }
            }
        }
        if (bundle != null) {
            try {
                jz jzVarFxn2 = zn.fxn().fxn(bundle.getInt("meta_index", -1));
                this.bx = jzVarFxn2;
                if (jzVarFxn2 != null) {
                    this.xdg = jzVarFxn2.gq();
                    this.rmu = this.bx.yup();
                    this.ax = this.bx.wh();
                    this.iwp = this.bx.ta();
                    this.ums = this.bx.jq();
                    this.dx = this.bx.dgx();
                    this.ke = this.bx.rlu();
                }
            } catch (Throwable unused) {
            }
        }
        if (this.bx == null) {
            finish();
            return;
        }
        try {
            this.swx = rmu.hm().xdg(this.bx.rrd().getCodeId());
        } catch (Throwable th) {
            dx.gff("TTPWPActivity", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public boolean fxn(long j, boolean z) {
        return false;
    }

    public void rb() {
        wc.fxn((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (TTPlayableLandingPageActivity.this.isFinishing()) {
                            return;
                        }
                        TTPlayableLandingPageActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                wc.fxn((Activity) TTPlayableLandingPageActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        dx.gff("TTPWPActivity", e.getMessage());
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message fxn(int i, int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.arg1 = i;
        if (i == 3) {
            messageObtain.arg2 = i2;
        }
        return messageObtain;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(String str) {
        com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), this.bx, "embeded_ad", str);
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) throws JSONException {
        int i = message.what;
        if (i == 1) {
            wc.fxn((View) this.dgx, 0);
            return;
        }
        if (i != 2) {
            return;
        }
        hie hieVar = this.ckl;
        if (hieVar == null || !hieVar.hm()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                int i2 = message.arg2;
                if (i2 != 0) {
                    jSONObject.put("remove_loading_page_reason", i2);
                }
                jSONObject.put("playable_url", this.ums);
                hie hieVar2 = this.ckl;
                jSONObject.put("duration", hieVar2 != null ? hieVar2.getDisplayDuration() : 0L);
            } catch (JSONException e) {
                dx.fxn("TTPWPActivity", "handleMsg json error", e);
            }
            com.bytedance.sdk.openadsdk.hm.gff.kg(this.bx, "embeded_ad", "remove_loading_page", jSONObject);
            this.uhw.removeMessages(2);
            hie hieVar3 = this.ckl;
            if (hieVar3 != null) {
                hieVar3.gff();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void kg() {
        rlu();
    }
}
