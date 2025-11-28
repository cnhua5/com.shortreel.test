package com.kwai.network.a;

import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class yg implements mg {
    public final String a;
    public final List<mg> b;

    public yg(String str, List<mg> list) {
        this.a = str;
        this.b = list;
    }

    @Override // com.kwai.network.a.mg
    public he a(wd wdVar, ch chVar) {
        return new ie(wdVar, chVar, this);
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.a + "' Shapes: " + Arrays.toString(this.b.toArray()) + AbstractJsonLexerKt.END_OBJ;
    }

    public List<mg> a() {
        return this.b;
    }
}
