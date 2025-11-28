package com.bytedance.adsdk.kg.gff.kg;

/* loaded from: classes3.dex */
public class mvp implements gff {
    private final String fxn;
    private final com.bytedance.adsdk.kg.gff.fxn.kg gff;
    private final com.bytedance.adsdk.kg.gff.fxn.mvp hm;
    private final com.bytedance.adsdk.kg.gff.fxn.kg kg;
    private final boolean rb;

    public mvp(String str, com.bytedance.adsdk.kg.gff.fxn.kg kgVar, com.bytedance.adsdk.kg.gff.fxn.kg kgVar2, com.bytedance.adsdk.kg.gff.fxn.mvp mvpVar, boolean z) {
        this.fxn = str;
        this.kg = kgVar;
        this.gff = kgVar2;
        this.hm = mvpVar;
        this.rb = z;
    }

    public String fxn() {
        return this.fxn;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg gff() {
        return this.gff;
    }

    public com.bytedance.adsdk.kg.gff.fxn.mvp hm() {
        return this.hm;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg kg() {
        return this.kg;
    }

    public boolean rb() {
        return this.rb;
    }

    @Override // com.bytedance.adsdk.kg.gff.kg.gff
    public com.bytedance.adsdk.kg.fxn.fxn.gff fxn(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.sg sgVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar) {
        return new com.bytedance.adsdk.kg.fxn.fxn.xdg(jqVar, fxnVar, this);
    }
}
