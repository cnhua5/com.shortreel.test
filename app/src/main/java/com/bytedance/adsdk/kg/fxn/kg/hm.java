package com.bytedance.adsdk.kg.fxn.kg;

import java.util.List;

/* loaded from: classes3.dex */
public class hm extends sg<Float> {
    public hm(List<com.bytedance.adsdk.kg.sg.fxn<Float>> list) {
        super(list);
    }

    public float gff(com.bytedance.adsdk.kg.sg.fxn<Float> fxnVar, float f) {
        if (fxnVar.fxn == null || fxnVar.kg == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (this.gff == null) {
            return com.bytedance.adsdk.kg.bh.rb.fxn(fxnVar.bh(), fxnVar.sg(), f);
        }
        fxnVar.f19906sg.getClass();
        hm();
        tw();
        throw null;
    }

    public float jq() {
        return gff(gff(), rb());
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn
    /* renamed from: kg */
    public Float fxn(com.bytedance.adsdk.kg.sg.fxn<Float> fxnVar, float f) {
        return Float.valueOf(gff(fxnVar, f));
    }
}
