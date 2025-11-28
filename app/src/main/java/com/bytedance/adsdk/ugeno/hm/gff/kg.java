package com.bytedance.adsdk.ugeno.hm.gff;

import android.content.res.Resources;
import com.bytedance.adsdk.ugeno.hm.bh;
import com.thinkup.expressad.foundation.on.on.o.m;

/* loaded from: classes3.dex */
public class kg extends com.bytedance.adsdk.ugeno.hm.kg.fxn {
    public kg(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, bh.fxn fxnVar) {
        super(gffVar, str, fxnVar);
    }

    @Override // com.bytedance.adsdk.ugeno.hm.kg.fxn
    public void fxn() throws Resources.NotFoundException {
        if (this.gff == null) {
            return;
        }
        int iFxn = com.bytedance.adsdk.ugeno.sg.gff.fxn(this.bh.get(m.nom), 0);
        com.bytedance.adsdk.ugeno.kg.gff gffVar = this.gff;
        com.bytedance.adsdk.ugeno.kg.gff gffVarKg = gffVar.kg(gffVar);
        if (gffVarKg == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.kg.gff gffVarRb = gffVarKg.rb("SwiperView");
        if (gffVarRb instanceof com.bytedance.adsdk.ugeno.kg) {
            ((com.bytedance.adsdk.ugeno.kg) gffVarRb).fxn(iFxn);
        }
    }
}
