package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.kg;
import com.bytedance.sdk.openadsdk.component.reward.dgx;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.core.jz;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.je;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.uhw;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class tw implements com.bytedance.sdk.openadsdk.core.rlu.hm.kg {
    protected jz bh;
    public String ckl;
    public int dgx;
    private boolean fxn;
    private je gff;
    public int hie;
    protected IListenerManager je;
    protected com.bytedance.sdk.openadsdk.component.reward.fxn.fxn jq;
    private boolean kg;
    public boolean mvp;
    public boolean rlu;
    public boolean rmu;

    /* renamed from: sg */
    protected final kg f20056sg;
    protected boolean ud;
    public String zu;
    protected final AtomicBoolean tw = new AtomicBoolean(false);
    public boolean xdg = false;

    /* renamed from: com.bytedance.sdk.openadsdk.activity.tw$1 */
    public class AnonymousClass1 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ String bh;
        final /* synthetic */ String fxn;
        final /* synthetic */ int gff;
        final /* synthetic */ String hm;
        final /* synthetic */ boolean kg;
        final /* synthetic */ int rb;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, boolean z, int i, String str3, int i2, String str4) {
            super(str);
            str = str2;
            z = z;
            i = i;
            str = str3;
            i = i2;
            str = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                tw.this.gff(0).executeRewardVideoCallback(tw.this.bx(), str, z, i, str, i, str);
            } catch (Throwable th) {
                dx.gff("Scene", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.tw$2 */
    public class AnonymousClass2 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ String fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2) {
            super(str);
            str = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                tw.this.gff(1).executeFullVideoCallback(tw.this.bx(), str);
            } catch (Throwable th) {
                dx.gff("Scene", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.tw$3 */
    public class AnonymousClass3 implements iwp.kg {
        final /* synthetic */ int fxn;

        public AnonymousClass3(int i) {
            i = i;
        }

        @Override // com.bytedance.sdk.openadsdk.core.iwp.kg
        public void fxn(int i, String str) {
            tw.this.fxn(false, 0, "", i, str, i);
        }

        @Override // com.bytedance.sdk.openadsdk.core.iwp.kg
        public void fxn(jz.kg kgVar) {
            tw.this.fxn(kgVar.kg, kgVar.gff.fxn(), kgVar.gff.kg(), 0, "", i);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.tw$4 */
    public class AnonymousClass4 extends com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg {
        public AnonymousClass4() {
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.tw$5 */
    public class AnonymousClass5 implements je.fxn {
        public AnonymousClass5() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
        public void bh() {
            tw.this.rb(1);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
        public void fxn() {
            tw twVar = tw.this;
            twVar.kg(twVar.ke());
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
        public void gff() {
            kg kgVar = tw.this.f20056sg;
            if (kgVar != null) {
                kgVar.ke();
            }
            tw.this.rb(2);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
        public int hm() {
            kg kgVar = tw.this.f20056sg;
            if (kgVar != null) {
                return kgVar.mve();
            }
            return 0;
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
        public void kg() {
            kg kgVar = tw.this.f20056sg;
            if (kgVar != null) {
                kgVar.uhw();
            }
            tw.this.rb(1);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
        public void rb() {
            tw.this.rb(2);
        }
    }

    public tw(kg kgVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i, int i2, boolean z) {
        this.f20056sg = kgVar;
        this.bh = jzVar;
        this.hie = i;
        this.dgx = i2;
        this.rmu = z;
    }

    public abstract boolean a_();

    public void ax() {
    }

    public abstract String b_();

    public void bh(boolean z) {
        this.ud = z;
    }

    public abstract String bx();

    public abstract void c_();

    public abstract boolean d_();

    public Activity deg() {
        return this.f20056sg.rb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void dgx() {
        if (this.tw.compareAndSet(false, true)) {
            dx.fxn("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            xtn();
        }
    }

    public void dx() {
        je jeVar = this.gff;
        if (jeVar != null) {
            jeVar.jq();
            this.gff = null;
        }
        this.fxn = false;
    }

    public boolean ei() {
        return this.rmu;
    }

    public void fe() {
        dx.fxn("Scene", "tryPreloadVideo scene = " + this + ",index =" + this.hie);
        com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = com.bytedance.sdk.openadsdk.core.model.jz.fxn(CacheDirFactory.getICacheDir(this.bh.yhx()).fxn(), this.bh);
        kgVarFxn.fxn("material_meta", this.bh);
        kgVarFxn.fxn("ad_slot", this.bh.rrd());
        com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.fxn(kgVarFxn, new com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg() { // from class: com.bytedance.sdk.openadsdk.activity.tw.4
            public AnonymousClass4() {
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
            }
        });
    }

    public JSONObject fqt() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("media_extra", this.ckl);
            jSONObject.put("play_start_ts", 0);
            jSONObject.put("play_end_ts", 0);
            jSONObject.put("user_id", this.zu);
            jSONObject.put("trans_id", uhw.fxn().replace("-", ""));
            if (ke() != null) {
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVarKe = ke();
                jSONObject.put("duration", (int) fxnVarKe.bx.ke());
                jSONObject.put("reward_name", fxnVarKe.kg.zz());
                jSONObject.put("reward_amount", fxnVarKe.kg.uws());
                jSONObject.put("network", com.bytedance.sdk.component.utils.je.gff(fxnVarKe.kee));
                JSONObject jSONObjectWj = fxnVarKe.kg.wj();
                jSONObjectWj.put("gaid", com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().kg());
                jSONObject.put("extra", jSONObjectWj);
                jSONObject.put("video_duration", fxnVarKe.kg.zc().bh());
                String strHm = "unKnow";
                int iFqm = fxnVarKe.kg.fqm();
                if (iFqm == 2) {
                    strHm = qhf.kg();
                } else if (iFqm == 1) {
                    strHm = qhf.hm();
                }
                jSONObject.put("user_agent", strHm);
            }
            return jSONObject;
        } catch (Throwable th) {
            dx.fxn("Scene", "", th);
            return null;
        }
    }

    public final void fsb() {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            kg("onAdVideoBarClick");
        } else {
            this.f20056sg.hie();
        }
    }

    public abstract com.bytedance.sdk.openadsdk.component.reward.view.jq fxn();

    public void fxn(Activity activity) {
    }

    public abstract void fxn(Activity activity, kg.rb rbVar);

    public abstract void fxn(String str);

    public void gff() {
    }

    public abstract void gff(boolean z);

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void hb() {
        kg kgVar = this.f20056sg;
        if (kgVar != null) {
            kgVar.fxn(this, true);
        }
    }

    public void hm() {
    }

    public boolean ij() {
        return false;
    }

    public abstract boolean jz();

    public abstract com.bytedance.sdk.openadsdk.component.reward.fxn.fxn ke();

    public int kee() {
        return this.dgx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void kg(int i) {
    }

    public void kwc() {
        hm(0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public List<com.bytedance.sdk.openadsdk.core.model.jz> kwn() {
        return this.f20056sg.jz();
    }

    public boolean ln() {
        return this.kg;
    }

    public boolean mve() {
        return false;
    }

    public void np() {
        if (this.bh != null) {
            com.bytedance.sdk.openadsdk.bh.kg.fxn().fxn("videoForceBreak", this.bh);
        }
        this.f20056sg.hm();
    }

    public void pjf() {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            kg("onAdClose");
        } else {
            this.f20056sg.dgx();
        }
    }

    public kg ps() {
        return this.f20056sg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void qhf() {
        hm(2);
    }

    public void qn() {
        if (ei() || ke() == null || ke().wc == null || !ke().kg.vak()) {
            return;
        }
        je jeVar = new je(ke(), new je.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.tw.5
            public AnonymousClass5() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
            public void bh() {
                tw.this.rb(1);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
            public void fxn() {
                tw twVar = tw.this;
                twVar.kg(twVar.ke());
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
            public void gff() {
                kg kgVar = tw.this.f20056sg;
                if (kgVar != null) {
                    kgVar.ke();
                }
                tw.this.rb(2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
            public int hm() {
                kg kgVar = tw.this.f20056sg;
                if (kgVar != null) {
                    return kgVar.mve();
                }
                return 0;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
            public void kg() {
                kg kgVar = tw.this.f20056sg;
                if (kgVar != null) {
                    kgVar.uhw();
                }
                tw.this.rb(1);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
            public void rb() {
                tw.this.rb(2);
            }
        });
        this.gff = jeVar;
        jeVar.fxn(ke().wc);
    }

    public void rb(boolean z) {
        this.kg = z;
    }

    public void rlu() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void swx() {
        fsb();
    }

    public void ums() {
    }

    public boolean uws() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVarKe;
        je jeVar;
        if (ei() || (fxnVarKe = ke()) == null || !fxnVarKe.kg.vak() || (jeVar = this.gff) == null) {
            return false;
        }
        return jeVar.fxn(fxnVarKe.zk);
    }

    public void wc() {
    }

    public void xtn() {
        kg kgVar = this.f20056sg;
        if (kgVar == null || kgVar.ckl()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            kg("onAdShow");
        } else {
            this.f20056sg.mvp();
        }
        this.f20056sg.xdg();
    }

    public boolean yws() {
        return false;
    }

    public boolean zk() {
        kg kgVar = this.f20056sg;
        return kgVar != null && kgVar.fxn(this, this.hie);
    }

    public void zu() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public final void zz() {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar;
        fsb();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar == null || (jzVar = fxnVar.kg) == null) {
            return;
        }
        jzVar.pq();
        this.jq.kg.gff(true);
        if (com.bytedance.sdk.openadsdk.core.model.jz.rb(this.jq.kg)) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.jq;
            com.bytedance.sdk.openadsdk.core.model.jz jzVar2 = fxnVar2.kg;
            com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar2, fxnVar2.rb, jzVar2.cxi());
        }
    }

    private void gff(String str) {
        yws.gff(new com.bytedance.sdk.component.tw.tw("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.tw.2
            final /* synthetic */ String fxn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(String str2, String str3) {
                super(str2);
                str = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    tw.this.gff(1).executeFullVideoCallback(tw.this.bx(), str);
                } catch (Throwable th) {
                    dx.gff("Scene", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void fxn(Activity activity, Bundle bundle) {
    }

    public void hm(int i) {
        if (!this.f20056sg.jq().getBoolean("reward_verify", false) && !this.f20056sg.rlu() && !this.f20056sg.jq().getBoolean("user_has_give_up_reward", false)) {
            this.f20056sg.jq().putBoolean("reward_verify", true);
            if (ke() != null) {
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVarKe = ke();
                if (rmu.hm().ckl(String.valueOf(fxnVarKe.bh))) {
                    fxn(true, fxnVarKe.kg.uws(), fxnVarKe.kg.zz(), 0, "", i);
                } else {
                    rmu.gff().fxn(fqt(), new iwp.kg() { // from class: com.bytedance.sdk.openadsdk.activity.tw.3
                        final /* synthetic */ int fxn;

                        public AnonymousClass3(int i2) {
                            i = i2;
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.iwp.kg
                        public void fxn(int i2, String str) {
                            tw.this.fxn(false, 0, "", i2, str, i);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.iwp.kg
                        public void fxn(jz.kg kgVar) {
                            tw.this.fxn(kgVar.kg, kgVar.gff.fxn(), kgVar.gff.kg(), 0, "", i);
                        }
                    });
                }
            }
        }
    }

    public final void kg(Activity activity, kg.rb rbVar) {
        if (this.fxn) {
            return;
        }
        this.fxn = true;
        fxn(activity, rbVar);
    }

    public void rb(int i) {
        kg kgVar = this.f20056sg;
        if (kgVar != null) {
            kgVar.fxn(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(Bundle bundle) {
    }

    public final IListenerManager gff(int i) {
        if (this.je == null) {
            this.je = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.fxn.fxn().fxn(i));
        }
        return this.je;
    }

    public void fxn(tw twVar, tw twVar2, kg.rb rbVar) {
    }

    public void fxn(Map<String, Object> map, float f, float f2) {
    }

    public void kg(String str) {
        if (a_()) {
            fxn(str, false, 0, "", 0, "");
        } else {
            gff(str);
        }
    }

    public void fxn(boolean z, boolean z2, boolean z3, int i) {
        this.f20056sg.fxn(this, z, z2, z3, i);
    }

    private void fxn(String str, boolean z, int i, String str2, int i2, String str3) {
        yws.gff(new com.bytedance.sdk.component.tw.tw("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.tw.1
            final /* synthetic */ String bh;
            final /* synthetic */ String fxn;
            final /* synthetic */ int gff;
            final /* synthetic */ String hm;
            final /* synthetic */ boolean kg;
            final /* synthetic */ int rb;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str4, String str5, boolean z2, int i3, String str22, int i22, String str32) {
                super(str4);
                str = str5;
                z = z2;
                i = i3;
                str = str22;
                i = i22;
                str = str32;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    tw.this.gff(0).executeRewardVideoCallback(tw.this.bx(), str, z, i, str, i, str);
                } catch (Throwable th) {
                    dx.gff("Scene", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public final void fxn(boolean z, int i, String str, int i2, String str2, int i3) {
        if (this.f20056sg.rlu()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("onRewardVerify", z, i, str, i2, str2);
        } else {
            this.f20056sg.fxn(this, z, i, str, i2, str2);
        }
        dgx.fxn(this.bh, z, i3);
    }

    public void kg(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        if (zk()) {
            return;
        }
        kg.rb rbVar = new kg.rb(8, fxnVar);
        rbVar.hm = fxnVar.pjf;
        kg kgVar = this.f20056sg;
        if (kgVar != null) {
            kgVar.kg(this, rbVar);
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i, int i2) {
        this.bh = jzVar;
        this.hie = i;
        this.dgx = i2;
    }

    public void fxn(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        if (fxnVar == null) {
            return;
        }
        try {
            int iMve = this.f20056sg.mve();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_countdown_remaining", Math.max(iMve, 0));
            com.bytedance.sdk.openadsdk.hm.gff.rb(this.bh, fxnVar.rb, jSONObject);
        } catch (Throwable unused) {
        }
        kg(fxnVar);
    }
}
