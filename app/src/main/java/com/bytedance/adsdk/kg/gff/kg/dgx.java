package com.bytedance.adsdk.kg.gff.kg;

import android.graphics.PointF;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class dgx implements gff {
    private final String fxn;
    private final com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> gff;
    private final com.bytedance.adsdk.kg.gff.fxn.kg hm;
    private final com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> kg;
    private final boolean rb;

    public dgx(String str, com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> rluVar, com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> rluVar2, com.bytedance.adsdk.kg.gff.fxn.kg kgVar, boolean z) {
        this.fxn = str;
        this.kg = rluVar;
        this.gff = rluVar2;
        this.hm = kgVar;
        this.rb = z;
    }

    public String fxn() {
        return this.fxn;
    }

    public com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> gff() {
        return this.gff;
    }

    public com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> hm() {
        return this.kg;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg kg() {
        return this.hm;
    }

    public boolean rb() {
        return this.rb;
    }

    public String toString() {
        return "RectangleShape{position=" + this.kg + ", size=" + this.gff + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // com.bytedance.adsdk.kg.gff.kg.gff
    public com.bytedance.adsdk.kg.fxn.fxn.gff fxn(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.sg sgVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar) {
        return new com.bytedance.adsdk.kg.fxn.fxn.ckl(jqVar, fxnVar, this);
    }
}
