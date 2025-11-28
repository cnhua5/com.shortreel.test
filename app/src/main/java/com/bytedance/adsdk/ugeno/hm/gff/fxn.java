package com.bytedance.adsdk.ugeno.hm.gff;

import android.content.res.Resources;
import com.bytedance.adsdk.ugeno.hm.bh;

/* loaded from: classes3.dex */
public class fxn extends com.bytedance.adsdk.ugeno.hm.kg.fxn {
    public fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, bh.fxn fxnVar) {
        super(gffVar, str, fxnVar);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.kg.fxn
    public void fxn() throws Resources.NotFoundException {
        com.bytedance.adsdk.ugeno.kg.gff gffVarKg;
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.gff;
        if (gffVar == null || (gffVarKg = gffVar.kg(gffVar)) == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.kg.gff gffVarRb = gffVarKg.rb("SwiperView");
        if (gffVarRb instanceof com.bytedance.adsdk.ugeno.kg) {
            ((com.bytedance.adsdk.ugeno.kg) gffVarRb).gff();
        }
    }
}
