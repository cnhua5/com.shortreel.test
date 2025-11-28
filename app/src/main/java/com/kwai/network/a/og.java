package com.kwai.network.a;

import android.graphics.Path;

/* loaded from: classes6.dex */
public class og implements mg {
    public final qg a;
    public final Path.FillType b;
    public final zf c;
    public final ag d;
    public final cg e;
    public final cg f;
    public final String g;

    public og(String str, qg qgVar, Path.FillType fillType, zf zfVar, ag agVar, cg cgVar, cg cgVar2, yf yfVar, yf yfVar2) {
        this.a = qgVar;
        this.b = fillType;
        this.c = zfVar;
        this.d = agVar;
        this.e = cgVar;
        this.f = cgVar2;
        this.g = str;
    }

    public cg a() {
        return this.f;
    }

    public Path.FillType b() {
        return this.b;
    }

    public zf c() {
        return this.c;
    }

    public qg d() {
        return this.a;
    }

    public String e() {
        return this.g;
    }

    public ag f() {
        return this.d;
    }

    public cg g() {
        return this.e;
    }

    @Override // com.kwai.network.a.mg
    public he a(wd wdVar, ch chVar) {
        return new me(wdVar, chVar, this);
    }
}
