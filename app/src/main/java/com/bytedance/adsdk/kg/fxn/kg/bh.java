package com.bytedance.adsdk.kg.fxn.kg;

import java.util.List;

/* loaded from: classes3.dex */
public class bh extends sg<Integer> {
    public bh(List<com.bytedance.adsdk.kg.sg.fxn<Integer>> list) {
        super(list);
    }

    public int gff(com.bytedance.adsdk.kg.sg.fxn<Integer> fxnVar, float f) {
        if (fxnVar.fxn == null || fxnVar.kg == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (this.gff == null) {
            return com.bytedance.adsdk.kg.bh.rb.fxn(fxnVar.tw(), fxnVar.jq(), f);
        }
        fxnVar.f19906sg.getClass();
        hm();
        tw();
        throw null;
    }

    public int jq() {
        return gff(gff(), rb());
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn
    /* renamed from: kg */
    public Integer fxn(com.bytedance.adsdk.kg.sg.fxn<Integer> fxnVar, float f) {
        return Integer.valueOf(gff(fxnVar, f));
    }
}
