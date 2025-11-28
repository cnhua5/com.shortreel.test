package com.kwai.network.a;

import android.graphics.PointF;

/* loaded from: classes6.dex */
public class tg implements mg {
    public final String a;
    public final a b;
    public final yf c;
    public final jg<PointF, PointF> d;
    public final yf e;
    public final yf f;
    public final yf g;
    public final yf h;
    public final yf i;

    public enum a {
        Star(1),
        Polygon(2);

        public final int a;

        a(int i) {
            this.a = i;
        }
    }

    public tg(String str, a aVar, yf yfVar, jg<PointF, PointF> jgVar, yf yfVar2, yf yfVar3, yf yfVar4, yf yfVar5, yf yfVar6) {
        this.a = str;
        this.b = aVar;
        this.c = yfVar;
        this.d = jgVar;
        this.e = yfVar2;
        this.f = yfVar3;
        this.g = yfVar4;
        this.h = yfVar5;
        this.i = yfVar6;
    }

    @Override // com.kwai.network.a.mg
    public he a(wd wdVar, ch chVar) {
        return new re(wdVar, chVar, this);
    }

    public yf b() {
        return this.h;
    }

    public String c() {
        return this.a;
    }

    public yf d() {
        return this.g;
    }

    public yf e() {
        return this.i;
    }

    public yf f() {
        return this.c;
    }

    public jg<PointF, PointF> g() {
        return this.d;
    }

    public yf h() {
        return this.e;
    }

    public a i() {
        return this.b;
    }

    public yf a() {
        return this.f;
    }
}
