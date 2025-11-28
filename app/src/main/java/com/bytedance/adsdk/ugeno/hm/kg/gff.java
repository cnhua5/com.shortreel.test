package com.bytedance.adsdk.ugeno.hm.kg;

import com.bytedance.adsdk.ugeno.core.ckl;
import com.bytedance.adsdk.ugeno.hm.bh;

/* loaded from: classes3.dex */
public class gff extends fxn {
    private ckl jq;

    public gff(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, bh.fxn fxnVar) {
        super(gffVar, str, fxnVar);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.kg.fxn
    public void fxn() {
        ckl cklVarBx = this.gff.bx();
        this.jq = cklVarBx;
        if (cklVarBx != null) {
            cklVarBx.fxn(this.gff, this.f19929sg, this.kg);
        }
    }
}
