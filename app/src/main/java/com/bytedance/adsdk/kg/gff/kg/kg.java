package com.bytedance.adsdk.kg.gff.kg;

import android.graphics.PointF;

/* loaded from: classes3.dex */
public class kg implements gff {
    private final String fxn;
    private final com.bytedance.adsdk.kg.gff.fxn.bh gff;
    private final boolean hm;
    private final com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> kg;
    private final boolean rb;

    public kg(String str, com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> rluVar, com.bytedance.adsdk.kg.gff.fxn.bh bhVar, boolean z, boolean z2) {
        this.fxn = str;
        this.kg = rluVar;
        this.gff = bhVar;
        this.hm = z;
        this.rb = z2;
    }

    @Override // com.bytedance.adsdk.kg.gff.kg.gff
    public com.bytedance.adsdk.kg.fxn.fxn.gff fxn(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.sg sgVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar) {
        return new com.bytedance.adsdk.kg.fxn.fxn.bh(jqVar, fxnVar, this);
    }

    public com.bytedance.adsdk.kg.gff.fxn.bh gff() {
        return this.gff;
    }

    public boolean hm() {
        return this.hm;
    }

    public com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> kg() {
        return this.kg;
    }

    public boolean rb() {
        return this.rb;
    }

    public String fxn() {
        return this.fxn;
    }
}
