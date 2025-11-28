package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.activity.kg;
import com.bytedance.sdk.openadsdk.component.reward.fxn.rb;
import com.bytedance.sdk.openadsdk.component.reward.view.hie;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rlu.hm.fxn;
import com.bytedance.sdk.openadsdk.hm.kg;
import com.bytedance.sdk.openadsdk.utils.ckl;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class fxn extends tw implements mve.fxn, rb.fxn {
    private boolean bx;
    private int dx;
    protected final mve fxn;
    protected int gff;
    private boolean ggo;
    protected boolean hm;
    private int iwp;
    private boolean jz;
    private long ke;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.kg.kg kg;
    private boolean mve;
    protected boolean rb;
    private long uhw;
    private Bundle ums;
    private CountDownTimer zn;

    /* renamed from: com.bytedance.sdk.openadsdk.activity.fxn$1 */
    public class AnonymousClass1 implements fxn.InterfaceC0204fxn {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.InterfaceC0204fxn
        public void fxn(int i) {
            fxn fxnVar = fxn.this;
            kg kgVar = fxnVar.f20056sg;
            if (kgVar == null) {
                return;
            }
            kgVar.kg(fxnVar, i);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.fxn$2 */
    public class AnonymousClass2 extends CountDownTimer {
        public AnonymousClass2(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            dx.fxn("TTAD.AdScene", "onFinish: remainingTime = " + fxn.this.ke);
            kg kgVarPs = fxn.this.ps();
            fxn fxnVar = fxn.this;
            kgVarPs.fxn(fxnVar, fxnVar.fxn(8));
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            fxn.this.ke = j;
            dx.fxn("TTAD.AdScene", "onTick: remainingTime = " + fxn.this.ke);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.fxn$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float[] fArrFxn;
            if (fxn.this.f20056sg.ums()) {
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = fxn.this.jq;
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = fxn.this.jq;
                fArrFxn = new float[]{wc.gff(fxnVar.zk, fxnVar.wc.getWidth()), wc.gff(fxnVar2.zk, fxnVar2.wc.getHeight())};
            } else {
                fxn fxnVar3 = fxn.this;
                fArrFxn = fxnVar3.jq.zn.fxn(fxnVar3.dx);
            }
            if (!fxn.this.jq.ax.fxn()) {
                fxn.this.jq.ax.fxn(fArrFxn);
            } else {
                fxn fxnVar4 = fxn.this;
                fxnVar4.jq.ax.fxn(fxnVar4.bh);
            }
        }
    }

    public fxn(kg kgVar, jz jzVar, int i, int i2, boolean z) {
        super(kgVar, jzVar, i, i2, z);
        this.fxn = new mve(Looper.getMainLooper(), this);
        this.dx = 1;
        this.iwp = 0;
        this.jz = false;
        this.hm = false;
        gaw();
    }

    private void afz() {
        this.kg.ke();
        this.gff = (int) this.jq.bx.yws();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar.bfa) {
            fxn(fxnVar.ggo.rb());
            fxn(this.jq.ggo.hm());
        }
        rb();
        bfa();
    }

    private void bfa() {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar;
        if (this.bh.bh() || (kgVar = this.kg) == null) {
            return;
        }
        kgVar.fxn(this.jq.qhf.bh());
        this.kg.uhw();
    }

    private void gaw() {
        this.mve = ggo.gff(this.bh) && this.bh.itd();
        dx.fxn("TTAD.AdScene", "current scene is isOnlyPlayable -> " + this.mve);
        if (this.mve) {
            this.ke = this.bh.vrf() * 1000;
        }
    }

    private void ncz() {
        if (this.bh.bh() && !this.jz) {
            this.jz = true;
            fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.fxn.3
                public AnonymousClass3() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    float[] fArrFxn;
                    if (fxn.this.f20056sg.ums()) {
                        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = fxn.this.jq;
                        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = fxn.this.jq;
                        fArrFxn = new float[]{wc.gff(fxnVar.zk, fxnVar.wc.getWidth()), wc.gff(fxnVar2.zk, fxnVar2.wc.getHeight())};
                    } else {
                        fxn fxnVar3 = fxn.this;
                        fArrFxn = fxnVar3.jq.zn.fxn(fxnVar3.dx);
                    }
                    if (!fxn.this.jq.ax.fxn()) {
                        fxn.this.jq.ax.fxn(fArrFxn);
                    } else {
                        fxn fxnVar4 = fxn.this;
                        fxnVar4.jq.ax.fxn(fxnVar4.bh);
                    }
                }
            });
        }
    }

    private boolean rns() {
        if (this.jq.hie.get() && this.jq.f20087sg) {
            return false;
        }
        if (this.bh.bh()) {
            return this.jq.hie.get();
        }
        return true;
    }

    private void vts() {
        this.jq.wc.fxn(this.kg);
        this.kg.fxn(this, this.fxn);
        this.kg.dgx();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void ax() {
        com.bytedance.sdk.openadsdk.component.reward.view.hm hmVarFxn;
        super.ax();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar == null || (hmVarFxn = fxnVar.mve.fxn()) == null || !hmVarFxn.jz()) {
            return;
        }
        zn();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void bh() {
        dx.fxn("TTAD.AdScene", "onPlayableLoadingDismiss()---" + this.hie);
        kg kgVar = this.f20056sg;
        if (kgVar != null) {
            kgVar.fxn(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public String bx() {
        return this.jq.np;
    }

    public void ci() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar == null) {
            return;
        }
        fxnVar.bx.ckl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public final void ckl() {
        this.jq.bx.swx();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw, com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void dgx() {
        super.dgx();
        if (this.bh.bh()) {
            this.jq.mve.rlu();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void dx() {
        super.dx();
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.kg;
        if (kgVar == null) {
            return;
        }
        kgVar.kg(this.ud);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void gff() {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar;
        super.gff();
        if (this.jq == null || (kgVar = this.kg) == null) {
            return;
        }
        kgVar.rmu();
        this.jq.xtn = true;
        if (rns()) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
            fxnVar.yws.fxn(fxnVar.kg.ly());
        }
        this.jq.qhf.ckl();
        this.jq.ils.rmu();
        this.jq.ke.hm();
        if (this.kg.kg()) {
            this.jq.bx.fxn(this.kg);
            if (this.jq.bx.ps()) {
                fxn(this.jq.bx.zu(), true);
            } else if (this.jq.bx.sg() && this.f20056sg.ums()) {
                wc();
            } else {
                this.jq.bx.fxn(false, this, this.iwp != 0);
            }
        }
        this.iwp++;
        ncz();
        hie hieVar = this.jq.mve;
        if (hieVar != null) {
            hieVar.sg();
        }
        this.jq.zn.fxn(this.fxn);
        if (this.f20056sg.ums()) {
            this.jq.mve.fxn(0, false);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mve) {
            long j = this.uhw;
            if (j != 0 && jCurrentTimeMillis - j > this.ke) {
                dx.fxn("TTAD.AdScene", "onResume: Exceed playable_duration_time, switch to next ad");
                ps().fxn(this, fxn(8));
                return;
            }
            if (j != 0) {
                this.ke -= jCurrentTimeMillis - j;
            }
            dx.fxn("TTAD.AdScene", "onResume: The playable display time has not yet arrived, continue the countdown -> remainingTime = " + this.ke);
            fxn(this.ke);
        }
    }

    public void ggo() {
        ncz();
    }

    public com.bytedance.sdk.openadsdk.hm.sg hie() {
        hie hieVar;
        if (!this.bh.bh()) {
            com.bytedance.sdk.openadsdk.hm.sg sgVar = new com.bytedance.sdk.openadsdk.hm.sg();
            sgVar.fxn(System.currentTimeMillis(), 1.0f);
            return sgVar;
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar != null && (hieVar = fxnVar.mve) != null && hieVar.fxn() != null) {
            return this.jq.mve.fxn().getAdShowTime();
        }
        com.bytedance.sdk.openadsdk.hm.sg sgVar2 = new com.bytedance.sdk.openadsdk.hm.sg();
        sgVar2.fxn(System.currentTimeMillis(), 1.0f);
        return sgVar2;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void hm() {
        super.hm();
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.kg;
        if (kgVar == null) {
            return;
        }
        kgVar.dx();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public boolean ij() {
        return this.bh.bfa() == 10 && !mve();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void ils() {
        this.hm = true;
    }

    public void iwp() {
        if (this.bx) {
            dx.fxn("TTAD.AdScene", "tryPreloadNextAdVideo: Already tried preloading the video");
        } else {
            this.bx = true;
            fe();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void je() {
    }

    public Map<String, Object> jq() {
        hie hieVar;
        HashMap map = new HashMap();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar != null && (hieVar = fxnVar.mve) != null) {
            map.put("dynamic_show_type", Integer.valueOf(hieVar.dgx()));
            JSONObject jSONObjectFxn = this.jq.mve.fxn((JSONObject) null);
            if (jSONObjectFxn != null) {
                Iterator<String> itKeys = jSONObjectFxn.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        map.put(next, jSONObjectFxn.get(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return map;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public boolean jz() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        return fxnVar != null && fxnVar.bx.ci();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public com.bytedance.sdk.openadsdk.component.reward.fxn.fxn ke() {
        return this.jq;
    }

    public abstract void kg();

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void kg(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public boolean mve() {
        return this.jq.mve.jq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void mvp() {
        kg kgVar = this.f20056sg;
        if (kgVar == null) {
            return;
        }
        kgVar.kg(this, fxn(10));
    }

    public abstract void rb();

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public final void rlu() {
        super.rlu();
        if (this.jq == null || com.bytedance.sdk.component.utils.kg.fxn(deg())) {
            return;
        }
        this.jq.ils.ke();
        com.bytedance.sdk.openadsdk.utils.hm.fxn(deg(), this.jq.kg);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public final void rmu() {
        if (!this.jq.zu.getAndSet(true) || ggo.gff(this.jq.kg)) {
            this.jq.ggo.fxn();
        }
    }

    public void rz() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar != null && fxnVar.bx.jq()) {
            this.jq.bx.dx();
        }
    }

    public final void sg() {
        Message message = new Message();
        message.what = 400;
        if (this.bh.xap()) {
            kg(10000);
        }
        this.fxn.sendMessageDelayed(message, 2000L);
    }

    public abstract FrameLayout tw();

    public final void ud() {
        this.fxn.removeMessages(400);
    }

    public void uhw() {
        this.f20056sg.fxn(this, fxn(kg.C0218kg.kg));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void ums() {
        super.ums();
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.kg;
        if (kgVar != null) {
            kgVar.iwp();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public final View xdg() {
        return this.jq.bx.qhf();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public boolean yws() {
        return this.jq.mve.hie() && !mve();
    }

    public void zn() {
        this.jq.ggo.fxn();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void zu() {
        super.zu();
        if (this.mve) {
            this.uhw = System.currentTimeMillis();
            dx.fxn("TTAD.AdScene", "onPause: remainingTime = " + this.ke);
            CountDownTimer countDownTimer = this.zn;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.kg;
        if (kgVar == null) {
            return;
        }
        kgVar.ud();
        hie hieVar = this.jq.mve;
        if (hieVar != null) {
            hieVar.tw();
        }
        if (this.f20056sg.ums()) {
            this.jq.mve.fxn(8, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public final void fxn(Activity activity, Bundle bundle) {
        this.ums = bundle;
        super.fxn(activity, bundle);
        fxn(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void hm(boolean z) {
        kg kgVar = this.f20056sg;
        if (kgVar != null) {
            kgVar.fxn(this, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public final com.bytedance.sdk.openadsdk.component.reward.view.jq fxn() {
        return this.jq.wc;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void fxn(Activity activity, kg.rb rbVar) {
        try {
            this.dx = this.bh.hyg();
            fxn(activity, this.bh, this.ums);
            if (this.jq.bfa && this.bh.itd()) {
                this.jq.pjf = rbVar.hm;
            }
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
            if (fxnVar.bfa && this.hie > 0) {
                fxnVar.pjf = rbVar.hm;
            }
            vts();
            afz();
            if (com.bytedance.sdk.openadsdk.core.model.dx.rb(this.bh)) {
                qn();
            }
        } catch (Throwable th) {
            dx.fxn("TTAD.AdScene", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.ckl.gff.kg();
            np();
        }
    }

    private void fxn(Activity activity, jz jzVar, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = new com.bytedance.sdk.openadsdk.component.reward.fxn.fxn(activity, this.fxn, jzVar, this, 1, this.jq);
        this.jq = fxnVar;
        fxnVar.bfa = this.f20056sg.gff();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.jq;
        fxnVar2.bgy = this.rlu;
        fxnVar2.lz = fxnVar2.bfa && com.bytedance.sdk.openadsdk.core.model.dx.rb(jzVar);
        this.jq.ig = this.f20056sg.fxn();
        this.jq.mcr = this.f20056sg.ud();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.jq;
        fxnVar3.gs = this;
        fxnVar3.rz = this.f20056sg.rmu();
        Intent intent = activity.getIntent();
        com.bytedance.sdk.openadsdk.component.reward.fxn.kg.fxn(this.jq, intent, bundle);
        if (intent != null) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.kg.fxn(intent, this.jq);
            jzVar.fxn(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.jq.zz) {
            kg();
        }
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVarFxn = com.bytedance.sdk.openadsdk.component.reward.kg.bh.fxn(this.jq);
        this.kg = kgVarFxn;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar4 = this.jq;
        fxnVar4.afz = kgVarFxn;
        fxnVar4.swx.fxn(this);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar5 = this.jq;
        if (fxnVar5.bfa) {
            fxnVar5.bx.fxn(new fxn.InterfaceC0204fxn() { // from class: com.bytedance.sdk.openadsdk.activity.fxn.1
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.InterfaceC0204fxn
                public void fxn(int i) {
                    fxn fxnVar6 = fxn.this;
                    kg kgVar = fxnVar6.f20056sg;
                    if (kgVar == null) {
                        return;
                    }
                    kgVar.kg(fxnVar6, i);
                }
            });
            if (!this.f20056sg.ums()) {
                this.f20056sg.ud().setShowSound(jz.rb(jzVar));
            }
        }
        ckl.fxn(this.jq);
        Objects.toString(this.kg);
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.fxn$4 */
    public class AnonymousClass4 implements gff.fxn {
        public AnonymousClass4() {
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
        public void fxn(long j, int i) {
            dx.fxn("TTAD.AdScene", "onComplete() called with: totalPlayTime = [" + j + "], percent = [" + i + "], mVideoHasCompleted=" + fxn.this.rb);
            fxn fxnVar = fxn.this;
            if (fxnVar.rb) {
                return;
            }
            fxnVar.rb = true;
            boolean zBh = fxnVar.bh.bh();
            fxn.this.fxn.removeMessages(300);
            fxn.this.ud();
            fxn.this.jq.bx.fxn(j, j);
            if (zBh) {
                fxn.this.jq.mve.kg(true);
            } else {
                fxn.this.jq.ud.set(true);
            }
            if (fxn.this.jq.kg.fe() == 36) {
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = fxn.this.jq;
                if (fxnVar2.gff) {
                    fxnVar2.uhw.gff().gff(fxn.this.jq.kg);
                    ckl.kg();
                }
            }
            if (!zBh && fxn.this.jq.kg.uc()) {
                fxn.this.jq.kg.kee(1);
                fxn.this.jq.qhf.rmu();
            }
            if (fxn.this.jq.kg.fe() == 21 && !fxn.this.jq.kg.ckl()) {
                fxn.this.jq.kg.hm(true);
                fxn.this.jq.qhf.rmu();
            }
            kg.rb rbVarFxn = fxn.this.fxn(5);
            rbVarFxn.rb = true;
            fxn fxnVar3 = fxn.this;
            fxnVar3.f20056sg.fxn(fxnVar3, rbVarFxn);
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
        public void kg(long j, int i) {
            dx.fxn("TTAD.AdScene", "onError() called with: totalPlayTime = [" + j + "], percent = [" + i + "]");
            fxn.this.fxn.removeMessages(300);
            com.bytedance.sdk.openadsdk.core.model.dx dxVar = fxn.this.jq.qhf.ckl;
            if (dxVar != null) {
                dxVar.hie();
            }
            if (fxn.this.jq.bx.bh()) {
                fxn.this.sg();
                return;
            }
            fxn.this.jq.bx.ud();
            if (fxn.this.bh.bh()) {
                fxn.this.jq.mve.fxn(true);
            }
            fxn fxnVar = fxn.this;
            fxnVar.f20056sg.fxn(fxnVar, fxnVar.fxn(3));
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
        public void fxn() {
            dx.fxn("TTAD.AdScene", "onTimeOut() called with: ");
            fxn.this.fxn.removeMessages(300);
            fxn.this.ud();
            fxn fxnVar = fxn.this;
            fxnVar.f20056sg.fxn(fxnVar, fxnVar.fxn(6));
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
        public void fxn(long j, long j2) throws NumberFormatException {
            hie hieVar;
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = fxn.this.jq;
            if (!fxnVar.xtn && fxnVar.bx.bh()) {
                fxn.this.jq.bx.kg(true);
            }
            if (fxn.this.jq.hie.get()) {
                return;
            }
            fxn.this.fxn.removeMessages(300);
            if (j != fxn.this.jq.bx.rlu()) {
                fxn.this.ud();
            }
            if (fxn.this.jq.bx.bh()) {
                fxn.this.jq.bx.fxn(j, j2);
                int i = (int) (j / 1000);
                if ((fxn.this.jq.dx.get() || fxn.this.jq.dgx.get()) && fxn.this.jq.bx.bh()) {
                    fxn.this.jq.bx.ums();
                }
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = fxn.this.jq;
                if (fxnVar2.hm) {
                    fxnVar2.qhf.rb(i);
                }
                if (fxn.this.bh.bh() && (hieVar = fxn.this.jq.mve) != null && hieVar.fxn() != null) {
                    fxn.this.jq.mve.fxn().setTime(String.valueOf(fxn.this.gff), i, 0, false);
                    fxn.this.jq.mve.fxn().fxn(j, j2);
                }
                fxn.this.fxn((j * 1.0f) / j2);
                fxn.this.jq.fxn(true);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void gff(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.hie hieVar;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar == null || (hieVar = fxnVar.ggo) == null) {
            return;
        }
        hieVar.kg(z);
        this.jq.ggo.gff(z);
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.gff.kg kgVar) {
        if (kgVar != null) {
            HashMap map = new HashMap();
            try {
                int i = this.dgx + 1;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
            kgVar.fxn(map);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void fxn(Activity activity) {
        super.fxn(activity);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar == null) {
            return;
        }
        fxnVar.zn.fxn();
    }

    private void fxn(long j) {
        this.zn = new CountDownTimer(j, 1000L) { // from class: com.bytedance.sdk.openadsdk.activity.fxn.2
            public AnonymousClass2(long j2, long j22) {
                super(j2, j22);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                dx.fxn("TTAD.AdScene", "onFinish: remainingTime = " + fxn.this.ke);
                kg kgVarPs = fxn.this.ps();
                fxn fxnVar = fxn.this;
                kgVarPs.fxn(fxnVar, fxnVar.fxn(8));
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                fxn.this.ke = j2;
                dx.fxn("TTAD.AdScene", "onTick: remainingTime = " + fxn.this.ke);
            }
        }.start();
    }

    public final void fxn(boolean z, int i) {
        fxn(z, false, i);
    }

    public final void fxn(boolean z, boolean z2, int i) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        fxnVar.swx.fxn(z, z2, false, fxnVar.afz, i);
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.kg;
        if (kgVar == null) {
            return;
        }
        kgVar.fxn(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(boolean z) {
        dx.fxn("TTAD.AdScene", "onPlayableHappenInteraction()---" + this.hie + " isHappenInteraction:" + z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(String str, JSONObject jSONObject) {
        kg kgVar;
        if (str == null || !"skipToNextAd".equals(str) || (kgVar = this.f20056sg) == null) {
            return;
        }
        kgVar.kg(this, fxn(7));
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public boolean fxn(long j, boolean z) {
        com.bytedance.sdk.openadsdk.core.model.dx dxVar;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar == null) {
            return false;
        }
        fxnVar.mve.kg(false);
        this.rb = false;
        com.bytedance.sdk.openadsdk.hm.sg sgVarHie = hie();
        if (tw() == null) {
            return false;
        }
        this.jq.bx.fxn(tw(), sgVarHie);
        Map<String, Object> mapJq = this.bh.bh() ? jq() : null;
        AnonymousClass4 anonymousClass4 = new gff.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.fxn.4
            public AnonymousClass4() {
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
            public void fxn(long j2, int i) {
                dx.fxn("TTAD.AdScene", "onComplete() called with: totalPlayTime = [" + j2 + "], percent = [" + i + "], mVideoHasCompleted=" + fxn.this.rb);
                fxn fxnVar2 = fxn.this;
                if (fxnVar2.rb) {
                    return;
                }
                fxnVar2.rb = true;
                boolean zBh = fxnVar2.bh.bh();
                fxn.this.fxn.removeMessages(300);
                fxn.this.ud();
                fxn.this.jq.bx.fxn(j2, j2);
                if (zBh) {
                    fxn.this.jq.mve.kg(true);
                } else {
                    fxn.this.jq.ud.set(true);
                }
                if (fxn.this.jq.kg.fe() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar22 = fxn.this.jq;
                    if (fxnVar22.gff) {
                        fxnVar22.uhw.gff().gff(fxn.this.jq.kg);
                        ckl.kg();
                    }
                }
                if (!zBh && fxn.this.jq.kg.uc()) {
                    fxn.this.jq.kg.kee(1);
                    fxn.this.jq.qhf.rmu();
                }
                if (fxn.this.jq.kg.fe() == 21 && !fxn.this.jq.kg.ckl()) {
                    fxn.this.jq.kg.hm(true);
                    fxn.this.jq.qhf.rmu();
                }
                kg.rb rbVarFxn = fxn.this.fxn(5);
                rbVarFxn.rb = true;
                fxn fxnVar3 = fxn.this;
                fxnVar3.f20056sg.fxn(fxnVar3, rbVarFxn);
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
            public void kg(long j2, int i) {
                dx.fxn("TTAD.AdScene", "onError() called with: totalPlayTime = [" + j2 + "], percent = [" + i + "]");
                fxn.this.fxn.removeMessages(300);
                com.bytedance.sdk.openadsdk.core.model.dx dxVar2 = fxn.this.jq.qhf.ckl;
                if (dxVar2 != null) {
                    dxVar2.hie();
                }
                if (fxn.this.jq.bx.bh()) {
                    fxn.this.sg();
                    return;
                }
                fxn.this.jq.bx.ud();
                if (fxn.this.bh.bh()) {
                    fxn.this.jq.mve.fxn(true);
                }
                fxn fxnVar2 = fxn.this;
                fxnVar2.f20056sg.fxn(fxnVar2, fxnVar2.fxn(3));
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
            public void fxn() {
                dx.fxn("TTAD.AdScene", "onTimeOut() called with: ");
                fxn.this.fxn.removeMessages(300);
                fxn.this.ud();
                fxn fxnVar2 = fxn.this;
                fxnVar2.f20056sg.fxn(fxnVar2, fxnVar2.fxn(6));
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
            public void fxn(long j2, long j22) throws NumberFormatException {
                hie hieVar;
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = fxn.this.jq;
                if (!fxnVar2.xtn && fxnVar2.bx.bh()) {
                    fxn.this.jq.bx.kg(true);
                }
                if (fxn.this.jq.hie.get()) {
                    return;
                }
                fxn.this.fxn.removeMessages(300);
                if (j2 != fxn.this.jq.bx.rlu()) {
                    fxn.this.ud();
                }
                if (fxn.this.jq.bx.bh()) {
                    fxn.this.jq.bx.fxn(j2, j22);
                    int i = (int) (j2 / 1000);
                    if ((fxn.this.jq.dx.get() || fxn.this.jq.dgx.get()) && fxn.this.jq.bx.bh()) {
                        fxn.this.jq.bx.ums();
                    }
                    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar22 = fxn.this.jq;
                    if (fxnVar22.hm) {
                        fxnVar22.qhf.rb(i);
                    }
                    if (fxn.this.bh.bh() && (hieVar = fxn.this.jq.mve) != null && hieVar.fxn() != null) {
                        fxn.this.jq.mve.fxn().setTime(String.valueOf(fxn.this.gff), i, 0, false);
                        fxn.this.jq.mve.fxn().fxn(j2, j22);
                    }
                    fxn.this.fxn((j2 * 1.0f) / j22);
                    fxn.this.jq.fxn(true);
                }
            }
        };
        this.jq.bx.fxn(anonymousClass4);
        if (!this.bh.bh() && (dxVar = this.jq.qhf.ckl) != null) {
            dxVar.fxn(anonymousClass4);
        }
        return this.jq.bx.fxn(j, z, mapJq, this.kg);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.fxn.rb.fxn
    public void fxn(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar, int i) {
        fxn(z, z2, z3, i);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void fxn(tw twVar, tw twVar2, kg.rb rbVar) {
        super.fxn(twVar, twVar2, rbVar);
        if (twVar == this && (twVar2 instanceof rb)) {
            int i = rbVar.kg;
            if (i == 3) {
                com.bytedance.sdk.openadsdk.component.reward.fxn.ckl cklVar = this.jq.bx;
                cklVar.fxn(!cklVar.ij() ? 1 : 0, 2);
            } else if (i == 6) {
                com.bytedance.sdk.openadsdk.component.reward.fxn.ckl cklVar2 = this.jq.bx;
                cklVar2.fxn(!cklVar2.ij() ? 1 : 0, !this.jq.bx.ij() ? 1 : 0);
            } else if (i == 5 && !jz.rb(this.jq.kg) && rbVar.rb) {
                this.jq.bx.fxn("skip", true);
            }
            this.jq.yws.fxn(false);
            this.jq.yws.hm(false);
        }
    }

    public void fxn(float f) {
        kg kgVar = this.f20056sg;
        if (kgVar == null) {
            return;
        }
        kgVar.fxn(f);
        if (this.bx || this.bh.fe() == 43 || f < this.bh.zk() / 100.0f) {
            return;
        }
        tw twVarDx = this.f20056sg.dx();
        if (twVarDx instanceof fxn) {
            ((fxn) twVarDx).iwp();
        }
    }

    public kg.rb fxn(int i) {
        kg.rb rbVar = new kg.rb(i, this.jq);
        rbVar.hm = this.jq.pjf;
        return rbVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void fxn(Map<String, Object> map, float f, float f2) {
        super.fxn(map, f, f2);
        this.f20056sg.fxn(map, this, f, f2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void fxn(jz jzVar, int i, int i2) {
        super.fxn(jzVar, i, i2);
        gaw();
        this.jz = false;
        this.ggo = true;
    }
}
