package com.kwai.network.a;

import androidx.annotation.Nullable;
import com.kwai.network.a.ah;
import java.util.List;

/* loaded from: classes6.dex */
public class pg implements mg {
    public final String a;
    public final qg b;
    public final zf c;
    public final ag d;
    public final cg e;
    public final cg f;
    public final yf g;
    public final ah.a h;
    public final ah.b i;
    public final float j;
    public final List<yf> k;

    @Nullable
    public final yf l;

    public pg(String str, qg qgVar, zf zfVar, ag agVar, cg cgVar, cg cgVar2, yf yfVar, ah.a aVar, ah.b bVar, float f, List<yf> list, @Nullable yf yfVar2) {
        this.a = str;
        this.b = qgVar;
        this.c = zfVar;
        this.d = agVar;
        this.e = cgVar;
        this.f = cgVar2;
        this.g = yfVar;
        this.h = aVar;
        this.i = bVar;
        this.j = f;
        this.k = list;
        this.l = yfVar2;
    }

    public ah.a a() {
        return this.h;
    }

    @Nullable
    public yf b() {
        return this.l;
    }

    public cg c() {
        return this.f;
    }

    public zf d() {
        return this.c;
    }

    public qg e() {
        return this.b;
    }

    public ah.b f() {
        return this.i;
    }

    public List<yf> g() {
        return this.k;
    }

    public float h() {
        return this.j;
    }

    public String i() {
        return this.a;
    }

    public ag j() {
        return this.d;
    }

    public cg k() {
        return this.e;
    }

    public yf l() {
        return this.g;
    }

    @Override // com.kwai.network.a.mg
    public he a(wd wdVar, ch chVar) {
        return new ne(wdVar, chVar, this);
    }
}
