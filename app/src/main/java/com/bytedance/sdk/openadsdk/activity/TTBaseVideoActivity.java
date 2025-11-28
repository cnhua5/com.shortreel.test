package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.component.reward.fxn.ckl;
import com.bytedance.sdk.openadsdk.component.reward.fxn.dgx;
import com.bytedance.sdk.openadsdk.component.reward.rlu;
import com.bytedance.sdk.openadsdk.component.reward.view.hie;
import com.bytedance.sdk.openadsdk.component.reward.view.mvp;
import com.bytedance.sdk.openadsdk.core.model.ax;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.swx;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.hm.kg;
import com.bytedance.sdk.openadsdk.utils.ci;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public abstract class TTBaseVideoActivity extends TTBaseActivity implements mve.fxn, com.bytedance.sdk.openadsdk.core.rlu.hm.kg {
    int bh;
    private final dgx.kg ckl;
    protected boolean dgx;
    public final String fxn;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.kg.kg gff;
    int hie;
    final mve hm;
    protected ci jq;
    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn kg;
    private final AtomicBoolean mvp;
    protected IListenerManager rb;
    private boolean rlu;

    /* renamed from: sg */
    boolean f20044sg;
    private final AtomicBoolean xdg;
    private int zu;

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = tTBaseVideoActivity.kg;
            fxnVar.ax.fxn(fxnVar.zn.fxn(tTBaseVideoActivity.hie));
            TTBaseVideoActivity.this.hie();
        }
    }

    public static class fxn implements Runnable {
        boolean fxn;
        AdSlot kg;

        public fxn(boolean z, AdSlot adSlot) {
            this.fxn = z;
            this.kg = adSlot;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.fxn) {
                rlu.fxn(rmu.fxn()).fxn(this.kg);
            } else {
                com.bytedance.sdk.openadsdk.component.reward.rb.fxn(rmu.fxn()).fxn(this.kg);
            }
        }
    }

    public TTBaseVideoActivity() {
        this.fxn = dx() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.mvp = new AtomicBoolean(false);
        this.hm = new mve(Looper.getMainLooper(), this);
        this.rlu = false;
        this.zu = 0;
        this.hie = 1;
        this.ckl = new dgx.kg();
        this.dgx = false;
        this.xdg = new AtomicBoolean(false);
    }

    private void ax() {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar;
        if (this.kg == null || (kgVar = this.gff) == null) {
            super.onBackPressed();
        } else {
            kgVar.iwp();
        }
    }

    private boolean ci() {
        if (this.kg.hie.get() && this.kg.f20087sg) {
            return false;
        }
        if ((this instanceof TTFullScreenExpressVideoActivity) || (this instanceof TTRewardExpressVideoActivity)) {
            return this.kg.hie.get();
        }
        return true;
    }

    private void ggo() {
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
        this.gff.ke();
        this.bh = (int) this.kg.bx.yws();
        ud();
        sg();
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = this.kg.kg.tz();
        if (hmVarTz == null || (hmVarFxn = hmVarTz.fxn()) == null) {
            return;
        }
        hmVarFxn.fxn(0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void bh() {
    }

    public void bx() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void ckl() {
        this.kg.bx.swx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public final void dgx() {
        if (this.xdg.compareAndSet(false, true)) {
            dx.fxn("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            tw();
        }
    }

    public abstract boolean dx();

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.kg == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.utils.mve.rb()) {
            wc.kg((Activity) this);
        }
        if (!ggo.rb(this.kg.kg) || this.kg.ke.rb(com.bytedance.sdk.openadsdk.component.reward.fxn.tw.kg)) {
            return;
        }
        ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
    }

    public abstract void fxn(long j, long j2);

    public void fxn(@NonNull Intent intent) {
    }

    public void gff() {
        setContentView(this.kg.wc);
        this.kg.wc.fxn(this.gff);
        this.gff.fxn(this, this.hm);
        this.gff.dgx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void hb() {
    }

    public void hie() {
    }

    public abstract void hm();

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void hm(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void ils() {
        this.dgx = true;
    }

    public boolean iwp() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void je() {
    }

    public void jq() {
        if (iwp() && !this.rlu) {
            this.rlu = true;
            getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = tTBaseVideoActivity.kg;
                    fxnVar.ax.fxn(fxnVar.zn.fxn(tTBaseVideoActivity.hie));
                    TTBaseVideoActivity.this.hie();
                }
            });
        }
    }

    public void jz() {
        jz jzVar;
        ax axVarMsi;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null || (jzVar = fxnVar.kg) == null || (axVarMsi = jzVar.msi()) == null) {
            return;
        }
        if (axVarMsi.kg() == 1 || axVarMsi.kg() == 2) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.kg;
            ci ciVar = new ci(fxnVar2, fxnVar2.kg);
            this.jq = ciVar;
            ckl cklVar = this.kg.bx;
            if (cklVar != null) {
                cklVar.fxn(ciVar);
            }
        }
    }

    public abstract FrameLayout ke();

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void kg() {
        ax();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public List<jz> kwn() {
        return this.kg.kg.qm();
    }

    public void mve() {
        if (!this.kg.kg.deg()) {
            if (!jz.rb(this.kg.kg)) {
                this.kg.bx.fxn("skip", true);
            }
            finish();
        } else if (!this.kg.kg.bh()) {
            this.kg.yws.gff();
        } else if (this.kg.mve.dgx() == 1) {
            this.kg.yws.gff();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void mvp() {
        rb();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null) {
            return;
        }
        fxnVar.zn.fxn();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        ax();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar;
        super.onCreate(bundle);
        dx.fxn("BVA", "onCreate ".concat(String.valueOf(this)));
        rmu.kg(getApplicationContext());
        if (!zu.rb()) {
            finish();
            return;
        }
        jz jzVarFxn = com.bytedance.sdk.openadsdk.component.reward.fxn.kg.fxn(getIntent(), bundle, this);
        if (jzVarFxn == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.utils.kg.fxn(jzVarFxn);
        jzVarFxn.yws(String.valueOf(hashCode()));
        this.hie = jzVarFxn.hyg();
        fxn(jzVarFxn, bundle);
        if (bundle != null) {
            if (jzVarFxn.ils()) {
                this.xdg.set(true);
            }
            if (jzVarFxn.qhf() && (fxnVar = this.kg) != null) {
                fxnVar.rlu.set(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.kg;
            if (fxnVar2 != null) {
                fxnVar2.ggo.sg();
            }
        }
        try {
            gff();
            ggo();
        } catch (Throwable th) {
            dx.fxn("TTAD.BVA", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.ckl.gff.kg();
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        dx.fxn("BVA", "onDestroy ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null || this.gff == null) {
            return;
        }
        if (fxnVar.qn > 0 && fxnVar.rlu.get()) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.kg.qn);
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.kg;
            com.bytedance.sdk.openadsdk.hm.gff.fxn(strValueOf, fxnVar2.kg, this.fxn, fxnVar2.bx.rb());
            this.kg.qn = 0L;
        }
        this.kg.ci.kg();
        this.hm.removeCallbacksAndMessages(null);
        this.gff.ums();
        com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(this.kg.kg);
        com.bytedance.sdk.openadsdk.bx.fxn.gff.kg(this.kg.kg);
        AdSlot adSlotRrd = this.kg.kg.rrd();
        if (!this.kg.bx.ci() && adSlotRrd != null && TextUtils.isEmpty(adSlotRrd.getBidAdm()) && !this.kg.kg.xir()) {
            zu.kg().post(new fxn(dx(), adSlotRrd));
        }
        com.bytedance.sdk.openadsdk.utils.ckl.fxn();
        ci ciVar = this.jq;
        if (ciVar != null) {
            ciVar.rb();
            this.jq = null;
        }
        this.ckl.fxn(this);
        swx.fxn().fxn(String.valueOf(hashCode()));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onPause();
        dx.fxn("BVA", "onPause ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        if (kgVar == null) {
            return;
        }
        kgVar.ud();
    }

    @Override // android.app.Activity
    public void onRestart() {
        jz jzVar;
        super.onRestart();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null || (jzVar = fxnVar.kg) == null) {
            return;
        }
        if (this.tw && !jzVar.dn() && !TextUtils.isEmpty(jz.fxn(this, jzVar))) {
            finish();
        }
        if (jzVar.dn()) {
            jzVar.dgx(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar;
        super.onResume();
        dx.fxn("BVA", "onResume ".concat(String.valueOf(this)));
        if (this.kg == null || (kgVar = this.gff) == null) {
            return;
        }
        kgVar.rmu();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        fxnVar.xtn = true;
        this.ckl.fxn(this, fxnVar.fqt, fxnVar.fe);
        if (ci()) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.kg;
            fxnVar2.yws.fxn(fxnVar2.kg.ly());
        }
        this.kg.qhf.ckl();
        this.kg.ils.rmu();
        this.kg.ke.hm();
        if (this.gff.kg()) {
            this.kg.bx.fxn(this.gff);
            this.kg.bx.fxn(false, this, this.zu != 0);
        }
        this.zu++;
        jq();
        hie hieVar = this.kg.mve;
        if (hieVar != null) {
            hieVar.sg();
        }
        this.kg.zn.fxn(this.hm);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        if (fxnVar.rlu.get()) {
            this.kg.kg.sg(true);
        }
        if (this.xdg.get()) {
            this.kg.kg.rz();
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.kg.fxn(this.kg, bundle);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        dx.fxn("BVA", "onStart ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null) {
            return;
        }
        fxnVar.ils.ke();
        com.bytedance.sdk.openadsdk.utils.hm.fxn(this, this.kg.kg);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        dx.fxn("BVA", "onStop ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        if (kgVar == null) {
            return;
        }
        kgVar.dx();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.hie hieVar;
        super.onWindowFocusChanged(z);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null || (hieVar = fxnVar.ggo) == null) {
            return;
        }
        hieVar.kg(z);
        this.kg.ggo.gff(z);
    }

    public void rb() {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        if (kgVar == null) {
            return;
        }
        kgVar.rlu();
    }

    public void rlu() {
        Message message = new Message();
        message.what = 400;
        if (dx()) {
            kg(10000);
        }
        this.hm.sendMessageDelayed(message, 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void rmu() {
        if (!this.kg.zu.getAndSet(true) || ggo.gff(this.kg.kg)) {
            this.kg.ggo.fxn();
        }
    }

    public void sg() {
        if (ggo.gff(this.kg.kg)) {
            fxn(false, kg.C0218kg.gff);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        if (kgVar != null) {
            kgVar.fxn(this.kg.qhf.bh());
            this.gff.uhw();
        }
    }

    public abstract void tw();

    public abstract void ud();

    public void uhw() {
    }

    public abstract boolean ums();

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public View xdg() {
        return this.kg.bx.qhf();
    }

    public Map<String, Object> zn() {
        return null;
    }

    public void zu() {
        this.hm.removeMessages(400);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(boolean z) {
    }

    public void fxn(boolean z, boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean fxn() {
        return true;
    }

    private void fxn(jz jzVar, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = new com.bytedance.sdk.openadsdk.component.reward.fxn.fxn(this, this.hm, jzVar, this, 0);
        this.kg = fxnVar;
        com.bytedance.sdk.openadsdk.component.reward.fxn.kg.fxn(fxnVar, getIntent(), bundle);
        Intent intent = getIntent();
        if (intent != null) {
            fxn(intent);
            jzVar.fxn(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.kg.zz) {
            hm();
        }
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVarFxn = com.bytedance.sdk.openadsdk.component.reward.kg.bh.fxn(this.kg);
        this.gff = kgVarFxn;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.kg;
        fxnVar2.afz = kgVarFxn;
        com.bytedance.sdk.openadsdk.utils.ckl.fxn(fxnVar2);
        Objects.toString(this.gff);
    }

    public void fxn(boolean z, int i) {
        fxn(z, false, i);
    }

    public void fxn(boolean z, boolean z2, int i) {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        if (kgVar == null) {
            return;
        }
        kgVar.fxn(z, z2, false, i);
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        if (kgVar == null) {
            return;
        }
        kgVar.fxn(message);
    }

    public IListenerManager fxn(int i) {
        if (this.rb == null) {
            this.rb = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.fxn.fxn().fxn(i));
        }
        return this.rb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public boolean fxn(long j, boolean z) {
        mvp mvpVar;
        com.bytedance.sdk.openadsdk.core.model.dx dxVar;
        if (this.kg == null) {
            return false;
        }
        this.mvp.set(false);
        com.bytedance.sdk.openadsdk.hm.sg sgVarRb = this.kg.rb();
        FrameLayout frameLayoutKe = ke();
        if (frameLayoutKe == null) {
            return false;
        }
        this.kg.bx.fxn(frameLayoutKe, sgVarRb);
        Map<String, Object> mapZn = zn();
        AnonymousClass2 anonymousClass2 = new gff.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.2
            public AnonymousClass2() {
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
            public void fxn(long j2, int i) {
                com.bytedance.sdk.openadsdk.utils.zu zuVar;
                dx.fxn("TTAD.BVA", "onComplete() called with: totalPlayTime = [" + j2 + "], percent = [" + i + "], mVideoHasCompleted=" + TTBaseVideoActivity.this.mvp.get());
                if (TTBaseVideoActivity.this.mvp.getAndSet(true)) {
                    return;
                }
                TTBaseVideoActivity.this.mvp.set(true);
                TTBaseVideoActivity.this.hm.removeMessages(300);
                TTBaseVideoActivity.this.zu();
                TTBaseVideoActivity.this.bx();
                TTBaseVideoActivity.this.kg.bx.fxn(j2, j2);
                boolean zBh = TTBaseVideoActivity.this.kg.kg.bh();
                if (zBh) {
                    TTBaseVideoActivity.this.kg.mve.kg(true);
                } else {
                    TTBaseVideoActivity.this.kg.ud.set(true);
                }
                TTBaseVideoActivity.this.uhw();
                if (TTBaseVideoActivity.this.kg.kg.fe() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = TTBaseVideoActivity.this.kg;
                    if (fxnVar.gff) {
                        fxnVar.uhw.gff().gff(TTBaseVideoActivity.this.kg.kg);
                        com.bytedance.sdk.openadsdk.utils.ckl.kg();
                    }
                }
                if (zBh && TTBaseVideoActivity.this.kg.kg.uc()) {
                    TTBaseVideoActivity.this.kg.kg.kee(1);
                    TTBaseVideoActivity.this.kg.qhf.rmu();
                }
                if (TTBaseVideoActivity.this.kg.kg.fe() == 21 && !TTBaseVideoActivity.this.kg.kg.ckl()) {
                    TTBaseVideoActivity.this.kg.kg.hm(true);
                    TTBaseVideoActivity.this.kg.qhf.rmu();
                }
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (tTBaseVideoActivity.dgx && tTBaseVideoActivity.kg.mve.mvp()) {
                    return;
                }
                TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = tTBaseVideoActivity2.kg;
                if (!fxnVar2.gff) {
                    tTBaseVideoActivity2.mve();
                    return;
                }
                if (fxnVar2.kg.deg()) {
                    if (!zBh) {
                        TTBaseVideoActivity.this.kg.yws.gff();
                        return;
                    } else {
                        if (TTBaseVideoActivity.this.kg.mve.dgx() == 1) {
                            TTBaseVideoActivity.this.kg.yws.gff();
                            return;
                        }
                        return;
                    }
                }
                TTBaseVideoActivity.this.fxn(false, 5);
                if (!zBh && com.bytedance.sdk.openadsdk.core.model.dx.kg(TTBaseVideoActivity.this.kg.kg) && (zuVar = TTBaseVideoActivity.this.kg.ncz) != null) {
                    zuVar.fxn(0L);
                }
                if (jz.rb(TTBaseVideoActivity.this.kg.kg)) {
                    return;
                }
                TTBaseVideoActivity.this.kg.bx.fxn("skip", true);
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
            public void kg(long j2, int i) {
                com.bytedance.sdk.openadsdk.core.model.dx dxVar2;
                TTBaseVideoActivity.this.hm.removeMessages(300);
                mvp mvpVar2 = TTBaseVideoActivity.this.kg.qhf;
                if (mvpVar2 != null && (dxVar2 = mvpVar2.ckl) != null) {
                    dxVar2.hie();
                }
                if (TTBaseVideoActivity.this.kg.bx.bh()) {
                    TTBaseVideoActivity.this.rlu();
                    return;
                }
                TTBaseVideoActivity.this.kg.bx.ud();
                TTBaseVideoActivity.this.bx();
                if (TTBaseVideoActivity.this.kg.kg.bh()) {
                    TTBaseVideoActivity.this.kg.mve.fxn(true);
                }
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (!tTBaseVideoActivity.kg.gff) {
                    tTBaseVideoActivity.finish();
                    return;
                }
                tTBaseVideoActivity.fxn(false, true, 3);
                ckl cklVar = TTBaseVideoActivity.this.kg.bx;
                cklVar.fxn(1 ^ (cklVar.ij() ? 1 : 0), 2);
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
            public void fxn() {
                TTBaseVideoActivity.this.hm.removeMessages(300);
                TTBaseVideoActivity.this.zu();
                TTBaseVideoActivity.this.bx();
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (tTBaseVideoActivity.kg.gff) {
                    tTBaseVideoActivity.fxn(false, true, 6);
                } else {
                    tTBaseVideoActivity.finish();
                }
                ckl cklVar = TTBaseVideoActivity.this.kg.bx;
                cklVar.fxn(!cklVar.ij() ? 1 : 0, 1 ^ (TTBaseVideoActivity.this.kg.bx.ij() ? 1 : 0));
                TTBaseVideoActivity.this.kg.bx.ud();
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
            public void fxn(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = TTBaseVideoActivity.this.kg;
                if (!fxnVar.xtn && fxnVar.bx.bh()) {
                    TTBaseVideoActivity.this.kg.bx.ums();
                }
                if (TTBaseVideoActivity.this.kg.hie.get()) {
                    return;
                }
                TTBaseVideoActivity.this.hm.removeMessages(300);
                if (j2 != TTBaseVideoActivity.this.kg.bx.rlu()) {
                    TTBaseVideoActivity.this.zu();
                }
                if (!TTBaseVideoActivity.this.iwp() || TTBaseVideoActivity.this.kg.bx.bh()) {
                    TTBaseVideoActivity.this.kg.bx.fxn(j2, j3);
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    long j4 = j2 / 1000;
                    tTBaseVideoActivity.bh = (int) (tTBaseVideoActivity.kg.bx.yws() - j4);
                    int i = (int) j4;
                    if ((TTBaseVideoActivity.this.kg.dx.get() || TTBaseVideoActivity.this.kg.dgx.get()) && TTBaseVideoActivity.this.kg.bx.bh()) {
                        TTBaseVideoActivity.this.kg.bx.ums();
                    }
                    if (TTBaseVideoActivity.this.dx()) {
                        TTBaseVideoActivity.this.kg.qhf.rb(i);
                    }
                    if (TTBaseVideoActivity.this.ums()) {
                        if (TTBaseVideoActivity.this.kg.bx.hm()) {
                            ci ciVar = TTBaseVideoActivity.this.jq;
                            if (ciVar != null) {
                                ciVar.fxn(j2);
                                return;
                            }
                            return;
                        }
                        ci ciVar2 = TTBaseVideoActivity.this.jq;
                        if (ciVar2 == null || !ciVar2.fxn()) {
                            TTBaseVideoActivity.this.fxn(j2, j3);
                            return;
                        }
                        return;
                    }
                    TTBaseVideoActivity.this.fxn(j2, j3);
                }
            }
        };
        this.kg.bx.fxn(anonymousClass2);
        if (!this.kg.kg.bh() && (mvpVar = this.kg.qhf) != null && (dxVar = mvpVar.ckl) != null) {
            dxVar.fxn(anonymousClass2);
        }
        boolean zFxn = this.kg.bx.fxn(j, z, mapZn, this.gff);
        fxn(zFxn, z);
        return zFxn;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity$2 */
    public class AnonymousClass2 implements gff.fxn {
        public AnonymousClass2() {
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
        public void fxn(long j2, int i) {
            com.bytedance.sdk.openadsdk.utils.zu zuVar;
            dx.fxn("TTAD.BVA", "onComplete() called with: totalPlayTime = [" + j2 + "], percent = [" + i + "], mVideoHasCompleted=" + TTBaseVideoActivity.this.mvp.get());
            if (TTBaseVideoActivity.this.mvp.getAndSet(true)) {
                return;
            }
            TTBaseVideoActivity.this.mvp.set(true);
            TTBaseVideoActivity.this.hm.removeMessages(300);
            TTBaseVideoActivity.this.zu();
            TTBaseVideoActivity.this.bx();
            TTBaseVideoActivity.this.kg.bx.fxn(j2, j2);
            boolean zBh = TTBaseVideoActivity.this.kg.kg.bh();
            if (zBh) {
                TTBaseVideoActivity.this.kg.mve.kg(true);
            } else {
                TTBaseVideoActivity.this.kg.ud.set(true);
            }
            TTBaseVideoActivity.this.uhw();
            if (TTBaseVideoActivity.this.kg.kg.fe() == 36) {
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = TTBaseVideoActivity.this.kg;
                if (fxnVar.gff) {
                    fxnVar.uhw.gff().gff(TTBaseVideoActivity.this.kg.kg);
                    com.bytedance.sdk.openadsdk.utils.ckl.kg();
                }
            }
            if (zBh && TTBaseVideoActivity.this.kg.kg.uc()) {
                TTBaseVideoActivity.this.kg.kg.kee(1);
                TTBaseVideoActivity.this.kg.qhf.rmu();
            }
            if (TTBaseVideoActivity.this.kg.kg.fe() == 21 && !TTBaseVideoActivity.this.kg.kg.ckl()) {
                TTBaseVideoActivity.this.kg.kg.hm(true);
                TTBaseVideoActivity.this.kg.qhf.rmu();
            }
            TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
            if (tTBaseVideoActivity.dgx && tTBaseVideoActivity.kg.mve.mvp()) {
                return;
            }
            TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = tTBaseVideoActivity2.kg;
            if (!fxnVar2.gff) {
                tTBaseVideoActivity2.mve();
                return;
            }
            if (fxnVar2.kg.deg()) {
                if (!zBh) {
                    TTBaseVideoActivity.this.kg.yws.gff();
                    return;
                } else {
                    if (TTBaseVideoActivity.this.kg.mve.dgx() == 1) {
                        TTBaseVideoActivity.this.kg.yws.gff();
                        return;
                    }
                    return;
                }
            }
            TTBaseVideoActivity.this.fxn(false, 5);
            if (!zBh && com.bytedance.sdk.openadsdk.core.model.dx.kg(TTBaseVideoActivity.this.kg.kg) && (zuVar = TTBaseVideoActivity.this.kg.ncz) != null) {
                zuVar.fxn(0L);
            }
            if (jz.rb(TTBaseVideoActivity.this.kg.kg)) {
                return;
            }
            TTBaseVideoActivity.this.kg.bx.fxn("skip", true);
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
        public void kg(long j2, int i) {
            com.bytedance.sdk.openadsdk.core.model.dx dxVar2;
            TTBaseVideoActivity.this.hm.removeMessages(300);
            mvp mvpVar2 = TTBaseVideoActivity.this.kg.qhf;
            if (mvpVar2 != null && (dxVar2 = mvpVar2.ckl) != null) {
                dxVar2.hie();
            }
            if (TTBaseVideoActivity.this.kg.bx.bh()) {
                TTBaseVideoActivity.this.rlu();
                return;
            }
            TTBaseVideoActivity.this.kg.bx.ud();
            TTBaseVideoActivity.this.bx();
            if (TTBaseVideoActivity.this.kg.kg.bh()) {
                TTBaseVideoActivity.this.kg.mve.fxn(true);
            }
            TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
            if (!tTBaseVideoActivity.kg.gff) {
                tTBaseVideoActivity.finish();
                return;
            }
            tTBaseVideoActivity.fxn(false, true, 3);
            ckl cklVar = TTBaseVideoActivity.this.kg.bx;
            cklVar.fxn(1 ^ (cklVar.ij() ? 1 : 0), 2);
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
        public void fxn() {
            TTBaseVideoActivity.this.hm.removeMessages(300);
            TTBaseVideoActivity.this.zu();
            TTBaseVideoActivity.this.bx();
            TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
            if (tTBaseVideoActivity.kg.gff) {
                tTBaseVideoActivity.fxn(false, true, 6);
            } else {
                tTBaseVideoActivity.finish();
            }
            ckl cklVar = TTBaseVideoActivity.this.kg.bx;
            cklVar.fxn(!cklVar.ij() ? 1 : 0, 1 ^ (TTBaseVideoActivity.this.kg.bx.ij() ? 1 : 0));
            TTBaseVideoActivity.this.kg.bx.ud();
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
        public void fxn(long j2, long j3) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = TTBaseVideoActivity.this.kg;
            if (!fxnVar.xtn && fxnVar.bx.bh()) {
                TTBaseVideoActivity.this.kg.bx.ums();
            }
            if (TTBaseVideoActivity.this.kg.hie.get()) {
                return;
            }
            TTBaseVideoActivity.this.hm.removeMessages(300);
            if (j2 != TTBaseVideoActivity.this.kg.bx.rlu()) {
                TTBaseVideoActivity.this.zu();
            }
            if (!TTBaseVideoActivity.this.iwp() || TTBaseVideoActivity.this.kg.bx.bh()) {
                TTBaseVideoActivity.this.kg.bx.fxn(j2, j3);
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                long j4 = j2 / 1000;
                tTBaseVideoActivity.bh = (int) (tTBaseVideoActivity.kg.bx.yws() - j4);
                int i = (int) j4;
                if ((TTBaseVideoActivity.this.kg.dx.get() || TTBaseVideoActivity.this.kg.dgx.get()) && TTBaseVideoActivity.this.kg.bx.bh()) {
                    TTBaseVideoActivity.this.kg.bx.ums();
                }
                if (TTBaseVideoActivity.this.dx()) {
                    TTBaseVideoActivity.this.kg.qhf.rb(i);
                }
                if (TTBaseVideoActivity.this.ums()) {
                    if (TTBaseVideoActivity.this.kg.bx.hm()) {
                        ci ciVar = TTBaseVideoActivity.this.jq;
                        if (ciVar != null) {
                            ciVar.fxn(j2);
                            return;
                        }
                        return;
                    }
                    ci ciVar2 = TTBaseVideoActivity.this.jq;
                    if (ciVar2 == null || !ciVar2.fxn()) {
                        TTBaseVideoActivity.this.fxn(j2, j3);
                        return;
                    }
                    return;
                }
                TTBaseVideoActivity.this.fxn(j2, j3);
            }
        }
    }
}
