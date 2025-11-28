package com.bytedance.adsdk.kg.fxn.kg;

import android.graphics.Path;
import com.bytedance.adsdk.kg.fxn.fxn.ud;
import java.util.List;

/* loaded from: classes3.dex */
public class rlu extends fxn<com.bytedance.adsdk.kg.gff.kg.zu, Path> {
    private List<ud> bh;
    private final com.bytedance.adsdk.kg.gff.kg.zu hm;
    private final Path rb;

    public rlu(List<com.bytedance.adsdk.kg.sg.fxn<com.bytedance.adsdk.kg.gff.kg.zu>> list) {
        super(list);
        this.hm = new com.bytedance.adsdk.kg.gff.kg.zu();
        this.rb = new Path();
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn
    /* renamed from: kg */
    public Path fxn(com.bytedance.adsdk.kg.sg.fxn<com.bytedance.adsdk.kg.gff.kg.zu> fxnVar, float f) {
        this.hm.fxn(fxnVar.fxn, fxnVar.kg, f);
        com.bytedance.adsdk.kg.gff.kg.zu zuVarFxn = this.hm;
        List<ud> list = this.bh;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                zuVarFxn = this.bh.get(size).fxn(zuVarFxn);
            }
        }
        com.bytedance.adsdk.kg.bh.rb.fxn(zuVarFxn, this.rb);
        return this.rb;
    }

    public void fxn(List<ud> list) {
        this.bh = list;
    }
}
