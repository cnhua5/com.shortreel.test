package com.bytedance.adsdk.kg.gff.kg;

/* loaded from: classes3.dex */
public class rlu implements gff {
    private final String fxn;
    private final com.bytedance.adsdk.kg.gff.fxn.rlu<Float, Float> kg;

    public rlu(String str, com.bytedance.adsdk.kg.gff.fxn.rlu<Float, Float> rluVar) {
        this.fxn = str;
        this.kg = rluVar;
    }

    public String fxn() {
        return this.fxn;
    }

    public com.bytedance.adsdk.kg.gff.fxn.rlu<Float, Float> kg() {
        return this.kg;
    }

    @Override // com.bytedance.adsdk.kg.gff.kg.gff
    public com.bytedance.adsdk.kg.fxn.fxn.gff fxn(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.sg sgVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar) {
        return new com.bytedance.adsdk.kg.fxn.fxn.rmu(jqVar, fxnVar, this);
    }
}
