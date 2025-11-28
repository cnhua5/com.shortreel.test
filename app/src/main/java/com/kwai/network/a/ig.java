package com.kwai.network.a;

import android.graphics.PointF;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class ig implements mg {
    public final bg a;
    public final jg<PointF, PointF> b;
    public final dg c;
    public final yf d;
    public final ag e;

    @Nullable
    public final yf f;

    @Nullable
    public final yf g;

    public ig() {
        this(new bg(), new bg(), new dg(), new yf(), new ag(), new yf(), new yf());
    }

    @Override // com.kwai.network.a.mg
    @Nullable
    public he a(wd wdVar, ch chVar) {
        return null;
    }

    public bg b() {
        return this.a;
    }

    @Nullable
    public yf c() {
        return this.g;
    }

    public ag d() {
        return this.e;
    }

    public jg<PointF, PointF> e() {
        return this.b;
    }

    public yf f() {
        return this.d;
    }

    public dg g() {
        return this.c;
    }

    @Nullable
    public yf h() {
        return this.f;
    }

    public ig(bg bgVar, jg<PointF, PointF> jgVar, dg dgVar, yf yfVar, ag agVar, @Nullable yf yfVar2, @Nullable yf yfVar3) {
        this.a = bgVar;
        this.b = jgVar;
        this.c = dgVar;
        this.d = yfVar;
        this.e = agVar;
        this.f = yfVar2;
        this.g = yfVar3;
    }

    public lf a() {
        return new lf(this);
    }
}
