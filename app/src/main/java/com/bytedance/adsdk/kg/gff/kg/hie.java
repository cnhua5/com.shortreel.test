package com.bytedance.adsdk.kg.gff.kg;

import android.graphics.PointF;

/* loaded from: classes3.dex */
public class hie implements gff {
    private final com.bytedance.adsdk.kg.gff.fxn.kg bh;
    private final boolean dgx;
    private final String fxn;
    private final com.bytedance.adsdk.kg.gff.fxn.kg gff;
    private final boolean hie;
    private final com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> hm;
    private final com.bytedance.adsdk.kg.gff.fxn.kg jq;
    private final fxn kg;
    private final com.bytedance.adsdk.kg.gff.fxn.kg rb;

    /* renamed from: sg */
    private final com.bytedance.adsdk.kg.gff.fxn.kg f19898sg;
    private final com.bytedance.adsdk.kg.gff.fxn.kg tw;

    public enum fxn {
        STAR(1),
        POLYGON(2);

        private final int gff;

        fxn(int i) {
            this.gff = i;
        }

        public static fxn fxn(int i) {
            for (fxn fxnVar : values()) {
                if (fxnVar.gff == i) {
                    return fxnVar;
                }
            }
            return null;
        }
    }

    public hie(String str, fxn fxnVar, com.bytedance.adsdk.kg.gff.fxn.kg kgVar, com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> rluVar, com.bytedance.adsdk.kg.gff.fxn.kg kgVar2, com.bytedance.adsdk.kg.gff.fxn.kg kgVar3, com.bytedance.adsdk.kg.gff.fxn.kg kgVar4, com.bytedance.adsdk.kg.gff.fxn.kg kgVar5, com.bytedance.adsdk.kg.gff.fxn.kg kgVar6, boolean z, boolean z2) {
        this.fxn = str;
        this.kg = fxnVar;
        this.gff = kgVar;
        this.hm = rluVar;
        this.rb = kgVar2;
        this.bh = kgVar3;
        this.f19898sg = kgVar4;
        this.tw = kgVar5;
        this.jq = kgVar6;
        this.hie = z;
        this.dgx = z2;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg bh() {
        return this.bh;
    }

    public boolean dgx() {
        return this.dgx;
    }

    public String fxn() {
        return this.fxn;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg gff() {
        return this.gff;
    }

    public boolean hie() {
        return this.hie;
    }

    public com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> hm() {
        return this.hm;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg jq() {
        return this.jq;
    }

    public fxn kg() {
        return this.kg;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg rb() {
        return this.rb;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg sg() {
        return this.f19898sg;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg tw() {
        return this.tw;
    }

    @Override // com.bytedance.adsdk.kg.gff.kg.gff
    public com.bytedance.adsdk.kg.fxn.fxn.gff fxn(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.sg sgVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar) {
        return new com.bytedance.adsdk.kg.fxn.fxn.zu(jqVar, fxnVar, this);
    }
}
