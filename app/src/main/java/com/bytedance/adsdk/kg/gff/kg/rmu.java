package com.bytedance.adsdk.kg.gff.kg;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class rmu implements gff {
    private final String fxn;
    private final com.bytedance.adsdk.kg.gff.fxn.tw gff;
    private final boolean hm;
    private final int kg;

    public rmu(String str, int i, com.bytedance.adsdk.kg.gff.fxn.tw twVar, boolean z) {
        this.fxn = str;
        this.kg = i;
        this.gff = twVar;
        this.hm = z;
    }

    public String fxn() {
        return this.fxn;
    }

    public boolean gff() {
        return this.hm;
    }

    public com.bytedance.adsdk.kg.gff.fxn.tw kg() {
        return this.gff;
    }

    public String toString() {
        return "ShapePath{name=" + this.fxn + ", index=" + this.kg + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // com.bytedance.adsdk.kg.gff.kg.gff
    public com.bytedance.adsdk.kg.fxn.fxn.gff fxn(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.sg sgVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar) {
        return new com.bytedance.adsdk.kg.fxn.fxn.je(jqVar, fxnVar, this);
    }
}
