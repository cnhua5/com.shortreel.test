package com.bytedance.adsdk.kg.gff.kg;

import android.graphics.Path;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class ckl implements gff {
    private final boolean bh;
    private final boolean fxn;
    private final String gff;
    private final com.bytedance.adsdk.kg.gff.fxn.fxn hm;
    private final Path.FillType kg;
    private final com.bytedance.adsdk.kg.gff.fxn.hm rb;

    public ckl(String str, boolean z, Path.FillType fillType, com.bytedance.adsdk.kg.gff.fxn.fxn fxnVar, com.bytedance.adsdk.kg.gff.fxn.hm hmVar, boolean z2) {
        this.gff = str;
        this.fxn = z;
        this.kg = fillType;
        this.hm = fxnVar;
        this.rb = hmVar;
        this.bh = z2;
    }

    public String fxn() {
        return this.gff;
    }

    public com.bytedance.adsdk.kg.gff.fxn.hm gff() {
        return this.rb;
    }

    public Path.FillType hm() {
        return this.kg;
    }

    public com.bytedance.adsdk.kg.gff.fxn.fxn kg() {
        return this.hm;
    }

    public boolean rb() {
        return this.bh;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.fxn + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // com.bytedance.adsdk.kg.gff.kg.gff
    public com.bytedance.adsdk.kg.fxn.fxn.gff fxn(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.sg sgVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar) {
        return new com.bytedance.adsdk.kg.fxn.fxn.sg(jqVar, fxnVar, this);
    }
}
