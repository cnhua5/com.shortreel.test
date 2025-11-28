package com.kwai.network.a;

import android.graphics.PointF;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class ug implements mg {
    public final String a;
    public final jg<PointF, PointF> b;
    public final cg c;
    public final yf d;

    public ug(String str, jg<PointF, PointF> jgVar, cg cgVar, yf yfVar) {
        this.a = str;
        this.b = jgVar;
        this.c = cgVar;
        this.d = yfVar;
    }

    @Override // com.kwai.network.a.mg
    public he a(wd wdVar, ch chVar) {
        return new se(wdVar, chVar, this);
    }

    public String b() {
        return this.a;
    }

    public jg<PointF, PointF> c() {
        return this.b;
    }

    public cg d() {
        return this.c;
    }

    public String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }

    public yf a() {
        return this.d;
    }
}
