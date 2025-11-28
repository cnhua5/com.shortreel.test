package com.kwai.network.a;

import android.graphics.PointF;

/* loaded from: classes6.dex */
public class lg implements mg {
    public final String a;
    public final jg<PointF, PointF> b;
    public final cg c;
    public final boolean d;

    public lg(String str, jg<PointF, PointF> jgVar, cg cgVar, boolean z) {
        this.a = str;
        this.b = jgVar;
        this.c = cgVar;
        this.d = z;
    }

    @Override // com.kwai.network.a.mg
    public he a(wd wdVar, ch chVar) {
        return new ke(wdVar, chVar, this);
    }

    public jg<PointF, PointF> b() {
        return this.b;
    }

    public cg c() {
        return this.c;
    }

    public String a() {
        return this.a;
    }
}
