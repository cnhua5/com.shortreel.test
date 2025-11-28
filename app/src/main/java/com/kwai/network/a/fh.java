package com.kwai.network.a;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Locale;

/* loaded from: classes6.dex */
public class fh {
    public final List<mg> a;
    public final ud b;
    public final String c;
    public final long d;
    public final a e;
    public final long f;

    @Nullable
    public final String g;
    public final List<rg> h;
    public final ig i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final int o;
    public final int p;

    @Nullable
    public final gg q;

    @Nullable
    public final hg r;

    @Nullable
    public final yf s;
    public final List<fi<Float>> t;
    public final b u;

    public enum a {
        PreComp,
        Solid,
        Image,
        Null,
        Shape,
        Text,
        Unknown
    }

    public enum b {
        None,
        Add,
        Invert,
        Unknown
    }

    public fh(List<mg> list, ud udVar, String str, long j, a aVar, long j2, @Nullable String str2, List<rg> list2, ig igVar, int i, int i2, int i3, float f, float f2, int i4, int i5, @Nullable gg ggVar, @Nullable hg hgVar, List<fi<Float>> list3, b bVar, @Nullable yf yfVar) {
        this.a = list;
        this.b = udVar;
        this.c = str;
        this.d = j;
        this.e = aVar;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = igVar;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = f;
        this.n = f2;
        this.o = i4;
        this.p = i5;
        this.q = ggVar;
        this.r = hgVar;
        this.t = list3;
        this.u = bVar;
        this.s = yfVar;
    }

    public ud a() {
        return this.b;
    }

    public long b() {
        return this.d;
    }

    public List<rg> c() {
        return this.h;
    }

    public b d() {
        return this.u;
    }

    public String e() {
        return this.c;
    }

    public long f() {
        return this.f;
    }

    public List<mg> g() {
        return this.a;
    }

    public int h() {
        return this.l;
    }

    @Nullable
    public gg i() {
        return this.q;
    }

    @Nullable
    public hg j() {
        return this.r;
    }

    @Nullable
    public yf k() {
        return this.s;
    }

    public ig l() {
        return this.i;
    }

    public String toString() {
        return a("");
    }

    public String a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(this.c);
        sb.append("\n");
        fh fhVarA = this.b.a(this.f);
        if (fhVarA != null) {
            sb.append("\t\tParents: ");
            sb.append(fhVarA.c);
            ud udVar = this.b;
            while (true) {
                fhVarA = udVar.a(fhVarA.f);
                if (fhVarA == null) {
                    break;
                }
                sb.append("->");
                sb.append(fhVarA.c);
                udVar = this.b;
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!this.h.isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(this.h.size());
            sb.append("\n");
        }
        if (this.j != 0 && this.k != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(this.j), Integer.valueOf(this.k), Integer.valueOf(this.l)));
        }
        if (!this.a.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (mg mgVar : this.a) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(mgVar);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
