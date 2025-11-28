package com.kwai.network.a;

import android.graphics.Paint;
import androidx.annotation.Nullable;
import java.util.List;

/* loaded from: classes6.dex */
public class ah implements mg {
    public final String a;

    @Nullable
    public final yf b;
    public final List<yf> c;
    public final xf d;
    public final ag e;
    public final yf f;
    public final a g;
    public final b h;
    public final float i;

    public enum a {
        Butt,
        Round,
        Unknown;

        public Paint.Cap a() {
            int iOrdinal = ordinal();
            return iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public enum b {
        Miter,
        Round,
        Bevel;

        public Paint.Join a() {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                return Paint.Join.MITER;
            }
            if (iOrdinal == 1) {
                return Paint.Join.ROUND;
            }
            if (iOrdinal != 2) {
                return null;
            }
            return Paint.Join.BEVEL;
        }
    }

    public ah(String str, @Nullable yf yfVar, List<yf> list, xf xfVar, ag agVar, yf yfVar2, a aVar, b bVar, float f) {
        this.a = str;
        this.b = yfVar;
        this.c = list;
        this.d = xfVar;
        this.e = agVar;
        this.f = yfVar2;
        this.g = aVar;
        this.h = bVar;
        this.i = f;
    }

    public a a() {
        return this.g;
    }

    public xf b() {
        return this.d;
    }

    public yf c() {
        return this.b;
    }

    public b d() {
        return this.h;
    }

    public List<yf> e() {
        return this.c;
    }

    public float f() {
        return this.i;
    }

    public String g() {
        return this.a;
    }

    public ag h() {
        return this.e;
    }

    public yf i() {
        return this.f;
    }

    @Override // com.kwai.network.a.mg
    public he a(wd wdVar, ch chVar) {
        return new ve(wdVar, chVar, this);
    }
}
