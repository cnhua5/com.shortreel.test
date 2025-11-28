package com.bytedance.adsdk.kg.fxn.kg;

import java.util.List;

/* loaded from: classes3.dex */
public class mvp extends sg<com.bytedance.adsdk.kg.sg.gff> {
    private final com.bytedance.adsdk.kg.sg.gff hm;

    public mvp(List<com.bytedance.adsdk.kg.sg.fxn<com.bytedance.adsdk.kg.sg.gff>> list) {
        super(list);
        this.hm = new com.bytedance.adsdk.kg.sg.gff();
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn
    /* renamed from: kg, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.kg.sg.gff fxn(com.bytedance.adsdk.kg.sg.fxn<com.bytedance.adsdk.kg.sg.gff> fxnVar, float f) {
        com.bytedance.adsdk.kg.sg.gff gffVar;
        com.bytedance.adsdk.kg.sg.gff gffVar2 = fxnVar.fxn;
        if (gffVar2 == null || (gffVar = fxnVar.kg) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.bytedance.adsdk.kg.sg.gff gffVar3 = gffVar2;
        com.bytedance.adsdk.kg.sg.gff gffVar4 = gffVar;
        if (this.gff == null) {
            this.hm.fxn(com.bytedance.adsdk.kg.bh.rb.fxn(gffVar3.fxn(), gffVar4.fxn(), f), com.bytedance.adsdk.kg.bh.rb.fxn(gffVar3.kg(), gffVar4.kg(), f));
            return this.hm;
        }
        fxnVar.f19906sg.getClass();
        hm();
        tw();
        throw null;
    }
}
