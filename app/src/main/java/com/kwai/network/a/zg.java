package com.kwai.network.a;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class zg implements mg {
    public final String a;
    public final int b;
    public final eg c;

    public zg(String str, int i, eg egVar) {
        this.a = str;
        this.b = i;
        this.c = egVar;
    }

    @Override // com.kwai.network.a.mg
    public he a(wd wdVar, ch chVar) {
        return new ue(wdVar, chVar, this);
    }

    public eg b() {
        return this.c;
    }

    public String toString() {
        return "ShapePath{name=" + this.a + ", index=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }

    public String a() {
        return this.a;
    }
}
