package com.bytedance.sdk.openadsdk.component.reward.kg;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.component.reward.fxn.ckl;
import com.bytedance.sdk.openadsdk.component.reward.fxn.xdg;
import com.bytedance.sdk.openadsdk.component.reward.view.mvp;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* loaded from: classes4.dex */
public class fxn {
    protected final mvp bh;
    protected com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxn;
    protected int gff;
    protected mve hie;
    protected int hm;
    protected com.bytedance.sdk.openadsdk.core.rlu.hm.kg jq;
    protected jz kg;
    protected final ckl rb;

    /* renamed from: sg */
    protected final xdg f20095sg;
    protected final com.bytedance.sdk.openadsdk.component.reward.fxn.mvp tw;

    public fxn(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        this.fxn = fxnVar;
        this.kg = fxnVar.kg;
        this.gff = fxnVar.ln;
        this.hm = fxnVar.kwn;
        this.rb = fxnVar.bx;
        this.bh = fxnVar.qhf;
        this.f20095sg = fxnVar.ils;
        this.tw = fxnVar.yws;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar, mve mveVar) {
        this.jq = kgVar;
        this.hie = mveVar;
    }

    public void gff() {
        if (ggo.kg(this.fxn.kg) && DeviceUtils.sg() == 0) {
            this.fxn.pjf = true;
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        fxnVar.yws.kg(fxnVar.pjf);
    }

    public boolean kg() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        if (fxnVar.gs == null && fxnVar.bx.sg() && (dx.gff(this.fxn.kg) || !jz.rb(this.fxn.kg))) {
            return false;
        }
        if (!dx.kg(this.fxn.kg) || !this.fxn.ud.get()) {
            return (this.fxn.hie.get() || this.fxn.dgx.get()) ? false : true;
        }
        FrameLayout frameLayoutBh = this.fxn.qhf.bh();
        frameLayoutBh.setVisibility(4);
        frameLayoutBh.setVisibility(0);
        return false;
    }

    public boolean fxn() {
        return this.fxn.kg.ew() || this.fxn.kg.pfi() == 15 || this.fxn.kg.pfi() == 5 || this.fxn.kg.pfi() == 50;
    }

    public void fxn(boolean z) {
        if (this.fxn.hie.get()) {
            return;
        }
        jz jzVar = this.kg;
        if (jzVar != null && jzVar.obr()) {
            this.tw.gff(false);
            this.tw.fxn(true);
            this.fxn.qhf.kg(8);
            this.fxn.qhf.hm(8);
            return;
        }
        if (!z) {
            this.tw.gff(false);
            this.tw.fxn(false);
            this.tw.hm(false);
            this.fxn.qhf.bh(8);
        } else {
            this.tw.fxn(this.fxn.kg.ly());
            if (fxn()) {
                this.tw.gff(true);
            }
            if (!fxn() && (!(this instanceof sg) || !this.fxn.kg.bh())) {
                this.tw.rb();
                this.fxn.qhf.bh(0);
            } else {
                this.tw.hm(true);
            }
        }
        if (z) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
            if (fxnVar.fe != com.bytedance.sdk.openadsdk.component.reward.view.hm.fxn) {
                fxnVar.qhf.kg(8);
                this.fxn.qhf.hm(8);
                return;
            } else {
                fxnVar.qhf.kg(0);
                this.fxn.qhf.gff(0);
                this.fxn.qhf.hm(0);
                return;
            }
        }
        this.fxn.qhf.kg(4);
        this.fxn.qhf.gff(8);
        this.fxn.qhf.hm(8);
    }
}
