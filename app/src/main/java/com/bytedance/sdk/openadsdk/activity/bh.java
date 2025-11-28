package com.bytedance.sdk.openadsdk.activity;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.hie;
import com.bytedance.sdk.openadsdk.component.reward.view.mvp;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mve;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.hm.rb.kg.ckl;

/* loaded from: classes4.dex */
public class bh extends fxn {
    private boolean dx;

    public bh(kg kgVar, jz jzVar, int i, int i2, boolean z) {
        super(kgVar, jzVar, i, i2, z);
    }

    private boolean fxn(jz jzVar) {
        return jzVar == null || jzVar.tj() == 100.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public boolean a_() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public String b_() {
        return "fullscreen_interstitial_ad";
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void c_() {
        this.jq.ci.fxn(((fxn) this).kg);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public boolean d_() {
        return this.jq.pjf;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.fxn, com.bytedance.sdk.openadsdk.activity.tw
    public void hm() {
        super.hm();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar == null || !kg(fxnVar.kg) || fxn(this.jq.kg)) {
            return;
        }
        if (this.dx) {
            this.dx = false;
            np();
        } else if (this.jq.ils.mve()) {
            np();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.fxn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void kg() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.jq
            com.bytedance.sdk.openadsdk.core.model.jz r0 = r0.kg
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.jz.rb(r0)
            r1 = 0
            if (r0 != 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.jq
            boolean r2 = r0.gff
            if (r2 != 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.fxn.mvp r0 = r0.yws
            java.lang.String r2 = "X"
            r0.fxn(r1, r2)
            goto L24
        L19:
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.mvp r0 = r0.yws
            java.lang.String r2 = com.bytedance.sdk.openadsdk.common.TTAdDislikeToast.getSkipText()
            r0.fxn(r1, r2)
        L24:
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.mvp r0 = r0.yws
            r1 = 1
            r0.rb(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.bh.kg():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw, com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void qhf() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.fxn
    public void rb() {
        final View viewHie = this.jq.qhf.hie();
        if (viewHie != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.bh.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (bh.this.jq.ils.dx() && bh.this.jq.hie.get()) {
                        boolean zRlu = bh.this.jq.ij.rlu();
                        bh.this.jq.ils.bh(zRlu);
                        bh.this.jq.qhf.bh(8);
                        bh.this.jq.ps.sendEmptyMessageDelayed(600, 5000L);
                        if (!jz.gff(bh.this.jq.kg)) {
                            return;
                        }
                        if (jz.gff(bh.this.jq.kg) && zRlu) {
                            return;
                        }
                    }
                    bh.this.jq.ils.ums();
                    bh.this.jq.ij.dgx();
                    bh.this.jq.ggo.bh();
                    bh.this.np();
                }
            };
            viewHie.setOnClickListener(onClickListener);
            viewHie.setTag(viewHie.getId(), onClickListener);
        }
        this.jq.yws.fxn(new com.bytedance.sdk.openadsdk.component.reward.top.kg() { // from class: com.bytedance.sdk.openadsdk.activity.bh.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void fxn(View view) {
                com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
                if (dx.fxn(bh.this.jq.kg) && !bh.this.jq.xdg.get()) {
                    bh.this.np();
                    return;
                }
                bh.this.jq.bx.ax();
                ckl.fxn fxnVar = new ckl.fxn();
                fxnVar.kg(bh.this.jq.bx.mvp());
                fxnVar.hm(bh.this.jq.bx.uhw());
                fxnVar.gff(bh.this.jq.bx.xdg());
                fxnVar.gff(3);
                fxnVar.hm(bh.this.jq.bx.bx());
                fxnVar.fxn(bh.this.jq.bx.kg());
                com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(bh.this.jq.bx.tw(), fxnVar, bh.this.jq.bx.rb());
                mve.gff(bh.this.jq.bh);
                bh.this.jq.bx.fxn("skip", false);
                bh.this.jq.yws.hm(false);
                bh bhVar = bh.this;
                if (bhVar.jq.gff) {
                    bhVar.fxn(true, 4);
                } else {
                    bhVar.np();
                }
                jz jzVar = bh.this.jq.kg;
                if (jzVar != null && jzVar.tz() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = bh.this.jq;
                    if (fxnVar2.bx != null && (hmVarFxn = fxnVar2.kg.tz().fxn()) != null) {
                        hmVarFxn.bh(bh.this.jq.bx.mvp());
                        hmVarFxn.rb(bh.this.jq.bx.mvp());
                    }
                }
                com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(bh.this.jq.kg, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void gff(View view) {
                View view2 = viewHie;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void hm(View view) {
                bh bhVar = bh.this;
                bhVar.fxn(bhVar.jq);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void kg(View view) {
                bh.this.c_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void fxn(View view, String str) {
                bh.this.fxn(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw, com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void swx() {
        if (this.jq.kg.tj() != 100.0f) {
            this.dx = true;
        }
        super.swx();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.fxn
    public FrameLayout tw() {
        mvp mvpVar;
        hie hieVar;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar;
        if (!this.bh.bh()) {
            com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = ((fxn) this).kg;
            if (kgVar != null && (kgVar instanceof com.bytedance.sdk.openadsdk.component.reward.kg.tw)) {
                return ((com.bytedance.sdk.openadsdk.component.reward.kg.tw) kgVar).ggo();
            }
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.jq;
            if (fxnVar2 == null || (mvpVar = fxnVar2.qhf) == null) {
                return null;
            }
            return mvpVar.bh();
        }
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar2 = ((fxn) this).kg;
        if (kgVar2 != null && (kgVar2 instanceof com.bytedance.sdk.openadsdk.component.reward.kg.tw) && (fxnVar = this.jq) != null && !fxnVar.kwc) {
            return ((com.bytedance.sdk.openadsdk.component.reward.kg.tw) kgVar2).ggo();
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.jq;
        if (fxnVar3 == null || (hieVar = fxnVar3.mve) == null) {
            return null;
        }
        return hieVar.kg();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void wc() {
        super.wc();
        this.rb = false;
        this.jq.mve.kg(false);
        this.jq.bx.ei();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void fxn(String str) {
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        fxnVar.pjf = !fxnVar.pjf;
        hie hieVar = fxnVar.mve;
        if (hieVar != null && hieVar.fxn() != null) {
            this.jq.mve.fxn().setSoundMute(this.jq.pjf);
        }
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = ((fxn) this).kg;
        if (kgVar != null && kgVar.hm() != null) {
            ((fxn) this).kg.hm().fxn(this.jq.pjf);
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.jq;
        fxnVar2.bx.fxn(fxnVar2.pjf, str);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.jq;
        fxnVar3.ils.rb(fxnVar3.pjf);
        jz jzVar = this.jq.kg;
        if (jzVar == null || (hmVarTz = jzVar.tz()) == null || (hmVarFxn = hmVarTz.fxn()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar4 = this.jq;
        if (fxnVar4.pjf) {
            hmVarFxn.tw(fxnVar4.bx.mvp());
        } else {
            hmVarFxn.jq(fxnVar4.bx.mvp());
        }
    }

    private boolean kg(jz jzVar) {
        if (jzVar == null) {
            return false;
        }
        return rmu.hm().ud(String.valueOf(this.jq.bh));
    }
}
