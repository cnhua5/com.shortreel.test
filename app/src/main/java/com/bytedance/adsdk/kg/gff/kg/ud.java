package com.bytedance.adsdk.kg.gff.kg;

import com.bytedance.adsdk.kg.fxn.fxn.ums;

/* loaded from: classes3.dex */
public class ud implements gff {
    private final boolean bh;
    private final String fxn;
    private final com.bytedance.adsdk.kg.gff.fxn.kg gff;
    private final com.bytedance.adsdk.kg.gff.fxn.kg hm;
    private final fxn kg;
    private final com.bytedance.adsdk.kg.gff.fxn.kg rb;

    public enum fxn {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static fxn fxn(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type ".concat(String.valueOf(i)));
        }
    }

    public ud(String str, fxn fxnVar, com.bytedance.adsdk.kg.gff.fxn.kg kgVar, com.bytedance.adsdk.kg.gff.fxn.kg kgVar2, com.bytedance.adsdk.kg.gff.fxn.kg kgVar3, boolean z) {
        this.fxn = str;
        this.kg = fxnVar;
        this.gff = kgVar;
        this.hm = kgVar2;
        this.rb = kgVar3;
        this.bh = z;
    }

    public boolean bh() {
        return this.bh;
    }

    public String fxn() {
        return this.fxn;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg gff() {
        return this.hm;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg hm() {
        return this.gff;
    }

    public fxn kg() {
        return this.kg;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg rb() {
        return this.rb;
    }

    public String toString() {
        return "Trim Path: {start: " + this.gff + ", end: " + this.hm + ", offset: " + this.rb + "}";
    }

    @Override // com.bytedance.adsdk.kg.gff.kg.gff
    public com.bytedance.adsdk.kg.fxn.fxn.gff fxn(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.sg sgVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar) {
        return new ums(fxnVar, this);
    }
}
