package com.bytedance.adsdk.kg.gff.kg;

import android.graphics.Path;

/* loaded from: classes3.dex */
public class rb implements gff {
    private final com.bytedance.adsdk.kg.gff.fxn.bh bh;
    private final sg fxn;
    private final com.bytedance.adsdk.kg.gff.fxn.gff gff;
    private final boolean hie;
    private final com.bytedance.adsdk.kg.gff.fxn.hm hm;
    private final com.bytedance.adsdk.kg.gff.fxn.kg jq;
    private final Path.FillType kg;
    private final com.bytedance.adsdk.kg.gff.fxn.bh rb;

    /* renamed from: sg */
    private final String f19900sg;
    private final com.bytedance.adsdk.kg.gff.fxn.kg tw;

    public rb(String str, sg sgVar, Path.FillType fillType, com.bytedance.adsdk.kg.gff.fxn.gff gffVar, com.bytedance.adsdk.kg.gff.fxn.hm hmVar, com.bytedance.adsdk.kg.gff.fxn.bh bhVar, com.bytedance.adsdk.kg.gff.fxn.bh bhVar2, com.bytedance.adsdk.kg.gff.fxn.kg kgVar, com.bytedance.adsdk.kg.gff.fxn.kg kgVar2, boolean z) {
        this.fxn = sgVar;
        this.kg = fillType;
        this.gff = gffVar;
        this.hm = hmVar;
        this.rb = bhVar;
        this.bh = bhVar2;
        this.f19900sg = str;
        this.tw = kgVar;
        this.jq = kgVar2;
        this.hie = z;
    }

    public com.bytedance.adsdk.kg.gff.fxn.bh bh() {
        return this.rb;
    }

    public String fxn() {
        return this.f19900sg;
    }

    public Path.FillType gff() {
        return this.kg;
    }

    public com.bytedance.adsdk.kg.gff.fxn.gff hm() {
        return this.gff;
    }

    public sg kg() {
        return this.fxn;
    }

    public com.bytedance.adsdk.kg.gff.fxn.hm rb() {
        return this.hm;
    }

    public com.bytedance.adsdk.kg.gff.fxn.bh sg() {
        return this.bh;
    }

    public boolean tw() {
        return this.hie;
    }

    @Override // com.bytedance.adsdk.kg.gff.kg.gff
    public com.bytedance.adsdk.kg.fxn.fxn.gff fxn(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.sg sgVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar) {
        return new com.bytedance.adsdk.kg.fxn.fxn.tw(jqVar, sgVar, fxnVar, this);
    }
}
