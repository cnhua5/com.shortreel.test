package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.activity.hm;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.ke;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.widget.je;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class jq {
    protected boolean ckl;
    protected final fxn dgx;
    private je fxn;
    private boolean gff;
    protected final String hie;
    protected AtomicBoolean je = new AtomicBoolean(false);

    @NonNull
    protected final jz jq;
    private hm.bh kg;
    protected boolean mvp;
    protected boolean rlu;
    protected com.bytedance.sdk.openadsdk.dx.fxn.fxn rmu;

    /* renamed from: sg */
    protected volatile boolean f20088sg;
    protected final Activity tw;
    protected FrameLayout xdg;
    protected boolean zu;

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.jq$1 */
    public class AnonymousClass1 implements je.fxn {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
        public void bh() {
            jq.this.hm(false);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
        public void fxn() {
            jq.this.dgx.ei.fxn("skipToNextAd", (JSONObject) null);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
        public void gff() {
            com.bytedance.sdk.openadsdk.activity.tw twVar;
            com.bytedance.sdk.openadsdk.activity.kg kgVarPs;
            ils ilsVarSg = jq.this.rmu.sg();
            if (ilsVarSg != null) {
                ilsVarSg.fxn("popupDidShow", (JSONObject) null);
            }
            fxn fxnVar = jq.this.dgx;
            if (!fxnVar.bfa || (twVar = fxnVar.gs) == null || (kgVarPs = twVar.ps()) == null) {
                return;
            }
            kgVarPs.ke();
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
        public int hm() {
            jq jqVar = jq.this;
            return jqVar.dgx.bfa ? jqVar.mvp() : jqVar.tw();
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
        public void kg() {
            ils ilsVarSg = jq.this.rmu.sg();
            if (ilsVarSg != null) {
                ilsVarSg.fxn("popupDidDismiss", (JSONObject) null);
            }
            jq.this.hm(true);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
        public void rb() {
            jq.this.rmu();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.jq$2 */
    public class AnonymousClass2 implements ke {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.ke
        public void k_() {
            if (jq.this.fxn != null) {
                jq.this.fxn.fxn(jq.this.dgx.zk);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.ke
        public void l_() {
            if (jq.this.fxn != null) {
                jq.this.fxn.l_();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.ke
        public int m_() {
            jq jqVar = jq.this;
            return jqVar.dgx.bfa ? jqVar.mvp() : jqVar.tw();
        }

        @Override // com.bytedance.sdk.openadsdk.core.ke
        public void n_() {
            jq.this.rmu();
        }

        @Override // com.bytedance.sdk.openadsdk.core.ke
        public void o_() {
            jq.this.hm(false);
        }

        @Override // com.bytedance.sdk.openadsdk.core.ke
        public void p_() {
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.jq$3 */
    public class AnonymousClass3 implements com.bytedance.sdk.openadsdk.mvp.bh {
        public AnonymousClass3() {
        }

        @Override // com.bytedance.sdk.openadsdk.mvp.bh
        public void fxn() {
            jq.this.dgx.ei.kg(false);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.jq$4 */
    public class AnonymousClass4 extends hm.bh {
        public AnonymousClass4(long j) {
            super(j);
        }

        @Override // com.bytedance.sdk.openadsdk.activity.hm.bh
        public void fxn() {
            jq.this.dgx.ps.sendEmptyMessage(600);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.jq$5 */
    public class AnonymousClass5 extends hm.bh {
        public AnonymousClass5(long j) {
            super(j);
        }

        @Override // com.bytedance.sdk.openadsdk.activity.hm.bh
        public void fxn() {
            jq.this.dgx.ps.sendEmptyMessage(1);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.jq$6 */
    public class AnonymousClass6 extends hm.bh {
        public AnonymousClass6(long j) {
            super(j);
        }

        @Override // com.bytedance.sdk.openadsdk.activity.hm.bh
        public void fxn() {
            jq.this.dgx.ps.sendEmptyMessage(600);
        }
    }

    public jq(fxn fxnVar) {
        this.dgx = fxnVar;
        this.tw = fxnVar.zk;
        this.hie = fxnVar.rb;
        jz jzVar = fxnVar.kg;
        this.jq = jzVar;
        this.rlu = ggo.rb(jzVar);
    }

    public void hm(boolean z) {
        com.bytedance.sdk.openadsdk.activity.kg kgVarPs;
        fxn fxnVar = this.dgx;
        if (!fxnVar.bfa) {
            if (this instanceof sg) {
                fxn(0L);
            } else {
                hm.bh bhVar = this.kg;
                if (bhVar != null) {
                    bhVar.gff();
                }
            }
            this.gff = false;
            return;
        }
        com.bytedance.sdk.openadsdk.activity.tw twVar = fxnVar.gs;
        if (twVar == null || (kgVarPs = twVar.ps()) == null) {
            return;
        }
        if (z) {
            kgVarPs.uhw();
        }
        kgVarPs.fxn(1);
    }

    private void je() {
        int iYnc = this.jq.ync();
        if (iYnc == -1) {
            if (ggo.sg(this.jq)) {
                com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.rmu;
                if (fxnVar == null || !fxnVar.rb()) {
                    this.dgx.afz.jz();
                    return;
                } else {
                    this.dgx.ud.set(true);
                    this.dgx.afz.ckl();
                }
            } else {
                this.dgx.ud.set(true);
                this.dgx.afz.ckl();
            }
        } else {
            if (iYnc < 0) {
                return;
            }
            this.dgx.yws.hm(false);
            if (ggo.sg(this.jq)) {
                com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar2 = this.rmu;
                if (fxnVar2 == null || !fxnVar2.rb()) {
                    AnonymousClass5 anonymousClass5 = new hm.bh(iYnc) { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.jq.5
                        public AnonymousClass5(long iYnc2) {
                            super(iYnc2);
                        }

                        @Override // com.bytedance.sdk.openadsdk.activity.hm.bh
                        public void fxn() {
                            jq.this.dgx.ps.sendEmptyMessage(1);
                        }
                    };
                    this.kg = anonymousClass5;
                    anonymousClass5.rb();
                    return;
                } else {
                    AnonymousClass4 anonymousClass4 = new hm.bh(iYnc2) { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.jq.4
                        public AnonymousClass4(long iYnc2) {
                            super(iYnc2);
                        }

                        @Override // com.bytedance.sdk.openadsdk.activity.hm.bh
                        public void fxn() {
                            jq.this.dgx.ps.sendEmptyMessage(600);
                        }
                    };
                    this.kg = anonymousClass4;
                    anonymousClass4.rb();
                }
            } else {
                AnonymousClass6 anonymousClass6 = new hm.bh(iYnc2) { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.jq.6
                    public AnonymousClass6(long iYnc2) {
                        super(iYnc2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.activity.hm.bh
                    public void fxn() {
                        jq.this.dgx.ps.sendEmptyMessage(600);
                    }
                };
                this.kg = anonymousClass6;
                anonymousClass6.rb();
            }
        }
        fxn fxnVar3 = this.dgx;
        if (fxnVar3.ncz == null || !fxnVar3.hm()) {
            return;
        }
        this.dgx.ncz.fxn(iYnc2);
    }

    public void rmu() {
        com.bytedance.sdk.openadsdk.activity.kg kgVarPs;
        fxn fxnVar = this.dgx;
        if (fxnVar.bfa) {
            com.bytedance.sdk.openadsdk.activity.tw twVar = fxnVar.gs;
            if (twVar == null || (kgVarPs = twVar.ps()) == null) {
                return;
            }
            kgVarPs.fxn(2);
            return;
        }
        if (this instanceof sg) {
            jq();
        } else {
            hm.bh bhVar = this.kg;
            if (bhVar != null) {
                bhVar.kg();
            }
        }
        this.gff = true;
    }

    private void xdg() {
        if (this.dgx.kg.vak()) {
            je jeVar = new je(this.dgx, new je.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.jq.1
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
                public void bh() {
                    jq.this.hm(false);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
                public void fxn() {
                    jq.this.dgx.ei.fxn("skipToNextAd", (JSONObject) null);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
                public void gff() {
                    com.bytedance.sdk.openadsdk.activity.tw twVar;
                    com.bytedance.sdk.openadsdk.activity.kg kgVarPs;
                    ils ilsVarSg = jq.this.rmu.sg();
                    if (ilsVarSg != null) {
                        ilsVarSg.fxn("popupDidShow", (JSONObject) null);
                    }
                    fxn fxnVar = jq.this.dgx;
                    if (!fxnVar.bfa || (twVar = fxnVar.gs) == null || (kgVarPs = twVar.ps()) == null) {
                        return;
                    }
                    kgVarPs.ke();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
                public int hm() {
                    jq jqVar = jq.this;
                    return jqVar.dgx.bfa ? jqVar.mvp() : jqVar.tw();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
                public void kg() {
                    ils ilsVarSg = jq.this.rmu.sg();
                    if (ilsVarSg != null) {
                        ilsVarSg.fxn("popupDidDismiss", (JSONObject) null);
                    }
                    jq.this.hm(true);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.je.fxn
                public void rb() {
                    jq.this.rmu();
                }
            });
            this.fxn = jeVar;
            jeVar.fxn(this.dgx.wc);
            ils ilsVarSg = this.rmu.sg();
            if (ilsVarSg != null) {
                ilsVarSg.fxn(new ke() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.jq.2
                    public AnonymousClass2() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ke
                    public void k_() {
                        if (jq.this.fxn != null) {
                            jq.this.fxn.fxn(jq.this.dgx.zk);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ke
                    public void l_() {
                        if (jq.this.fxn != null) {
                            jq.this.fxn.l_();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ke
                    public int m_() {
                        jq jqVar = jq.this;
                        return jqVar.dgx.bfa ? jqVar.mvp() : jqVar.tw();
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ke
                    public void n_() {
                        jq.this.rmu();
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ke
                    public void o_() {
                        jq.this.hm(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ke
                    public void p_() {
                    }
                });
            }
        }
    }

    public void bh() {
        if (this.rlu && !this.ckl) {
            this.ckl = true;
            com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.rmu;
            if (fxnVar != null) {
                fxnVar.hm();
            }
            FrameLayout frameLayout = this.xdg;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            je jeVar = this.fxn;
            if (jeVar != null) {
                jeVar.jq();
                this.fxn = null;
            }
            hm.bh bhVar = this.kg;
            if (bhVar != null) {
                bhVar.hm();
                this.kg = null;
            }
        }
    }

    public boolean ckl() {
        je jeVar = this.fxn;
        if (jeVar != null) {
            return jeVar.hie();
        }
        return false;
    }

    public boolean dgx() {
        return !this.gff;
    }

    public void fxn(int i) {
    }

    public void gff() throws JSONException {
        if (this.rlu) {
            this.f20088sg = true;
            gff(this.dgx.pjf);
            this.rmu.fxn();
            je();
            if (ggo.tw(this.jq)) {
                this.dgx.ils.bh();
            }
        }
    }

    public boolean hie() {
        return false;
    }

    public void jq() {
        hm.bh bhVar = this.kg;
        if (bhVar != null) {
            bhVar.kg();
        }
    }

    public int mvp() {
        com.bytedance.sdk.openadsdk.activity.kg kgVarPs;
        com.bytedance.sdk.openadsdk.activity.tw twVar = this.dgx.gs;
        if (twVar == null || (kgVarPs = twVar.ps()) == null) {
            return 0;
        }
        return kgVarPs.mve();
    }

    public void rb() throws JSONException {
        if (!this.rlu || this.je.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.rmu;
        if (fxnVar != null) {
            fxnVar.gff();
        }
        hm.bh bhVar = this.kg;
        if (bhVar != null) {
            bhVar.kg();
        }
    }

    public boolean rlu() {
        return this.f20088sg;
    }

    public int sg() {
        return 0;
    }

    public int tw() {
        hm.bh bhVar = this.kg;
        if (bhVar != null) {
            return (int) (bhVar.bh() / 1000);
        }
        return 0;
    }

    public void zu() {
        if (!this.je.compareAndSet(false, true)) {
            this.dgx.ils.sg();
            return;
        }
        com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.rmu;
        if (fxnVar != null) {
            fxnVar.fxn(true);
        }
        this.dgx.ils.sg(true);
        fxn fxnVar2 = this.dgx;
        fxnVar2.swx.fxn(true, fxnVar2.afz);
        if (this.dgx.swx.rb()) {
            this.dgx.ncz.fxn(r0.tw);
            return;
        }
        fxn fxnVar3 = this.dgx;
        fxnVar3.ils.fxn(fxnVar3.pjf, true);
        this.dgx.ils.gff(true);
        this.dgx.ils.kg(true);
        this.dgx.ps.removeMessages(600);
    }

    public void kg(boolean z) {
        if (this.rlu) {
            fxn fxnVar = this.dgx;
            if (fxnVar.deg) {
                this.xdg = (FrameLayout) fxnVar.wc.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.jpi);
                fxn(z);
                xdg();
            }
        }
    }

    public void fxn() {
        if (this.rlu && !this.mvp) {
            this.mvp = true;
        }
    }

    public com.bytedance.sdk.openadsdk.mvp.bh kg() {
        return new com.bytedance.sdk.openadsdk.mvp.bh() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.jq.3
            public AnonymousClass3() {
            }

            @Override // com.bytedance.sdk.openadsdk.mvp.bh
            public void fxn() {
                jq.this.dgx.ei.kg(false);
            }
        };
    }

    public void fxn(boolean z) {
        FrameLayout frameLayout = this.xdg;
        if (frameLayout != null) {
            fxn fxnVar = this.dgx;
            Context context = fxnVar.kee;
            jz jzVar = this.jq;
            int i = fxnVar.fqt;
            com.bytedance.sdk.openadsdk.activity.tw twVar = fxnVar.gs;
            com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar2 = new com.bytedance.sdk.openadsdk.dx.fxn.fxn(context, jzVar, i, z, frameLayout, false, twVar != null ? twVar.kee() : 0);
            this.rmu = fxnVar2;
            fxnVar2.fxn(this.dgx.ei);
            this.rmu.fxn(true, kg());
        }
    }

    public void gff(boolean z) {
        if (this.rlu && this.rmu != null && this.f20088sg) {
            this.rmu.fxn(z);
        }
    }

    public void fxn(long j) {
        hm.bh bhVar = this.kg;
        if (bhVar != null) {
            bhVar.gff();
        }
    }

    public void hm() throws JSONException {
        if (!this.rlu || this.je.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar = this.rmu;
        if (fxnVar != null) {
            fxnVar.kg();
        }
        if (this.kg == null || !dgx()) {
            return;
        }
        this.kg.gff();
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.gff.rb rbVar) {
        com.bytedance.sdk.openadsdk.dx.fxn.fxn fxnVar;
        if (this.rlu && (fxnVar = this.rmu) != null) {
            fxnVar.fxn(rbVar);
        }
    }
}
