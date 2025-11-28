package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class m0 extends e {
    public static volatile m0[] t;
    public x1 a;
    public w1 b;
    public f2 c;
    public c2 d;
    public v0 e;
    public t0 f;
    public a1 g;
    public a2 h;
    public z0 i;
    public s1 j;
    public d2 k;
    public s0 l;
    public e2 m;
    public p0 n;
    public j1 o;
    public u0 p;
    public v1 q;
    public d1 r;
    public c1 s;

    public m0() {
        a();
    }

    public static m0[] b() {
        if (t == null) {
            synchronized (b.b) {
                try {
                    if (t == null) {
                        t = new m0[0];
                    }
                } finally {
                }
            }
        }
        return t;
    }

    public m0 a() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
        e eVar;
        while (true) {
            int iJ = aVar.j();
            switch (iJ) {
                case 0:
                    break;
                case 10:
                    if (this.a == null) {
                        this.a = new x1();
                    }
                    eVar = this.a;
                    break;
                case 18:
                    if (this.b == null) {
                        this.b = new w1();
                    }
                    eVar = this.b;
                    break;
                case 26:
                    if (this.c == null) {
                        this.c = new f2();
                    }
                    eVar = this.c;
                    break;
                case 34:
                    if (this.d == null) {
                        this.d = new c2();
                    }
                    eVar = this.d;
                    break;
                case 42:
                    if (this.e == null) {
                        this.e = new v0();
                    }
                    eVar = this.e;
                    break;
                case 50:
                    if (this.f == null) {
                        this.f = new t0();
                    }
                    eVar = this.f;
                    break;
                case 58:
                    if (this.g == null) {
                        this.g = new a1();
                    }
                    eVar = this.g;
                    break;
                case 66:
                    if (this.h == null) {
                        this.h = new a2();
                    }
                    eVar = this.h;
                    break;
                case 74:
                    if (this.i == null) {
                        this.i = new z0();
                    }
                    eVar = this.i;
                    break;
                case 82:
                    if (this.j == null) {
                        this.j = new s1();
                    }
                    eVar = this.j;
                    break;
                case 90:
                    if (this.k == null) {
                        this.k = new d2();
                    }
                    eVar = this.k;
                    break;
                case 98:
                    if (this.l == null) {
                        this.l = new s0();
                    }
                    eVar = this.l;
                    break;
                case 106:
                    if (this.m == null) {
                        this.m = new e2();
                    }
                    eVar = this.m;
                    break;
                case 114:
                    if (this.n == null) {
                        this.n = new p0();
                    }
                    eVar = this.n;
                    break;
                case 122:
                    if (this.o == null) {
                        this.o = new j1();
                    }
                    eVar = this.o;
                    break;
                case 130:
                    if (this.p == null) {
                        this.p = new u0();
                    }
                    eVar = this.p;
                    break;
                case 138:
                    if (this.q == null) {
                        this.q = new v1();
                    }
                    eVar = this.q;
                    break;
                case 146:
                    if (this.r == null) {
                        this.r = new d1();
                    }
                    eVar = this.r;
                    break;
                case 154:
                    if (this.s == null) {
                        this.s = new c1();
                    }
                    eVar = this.s;
                    break;
                default:
                    if (!aVar.f(iJ)) {
                        break;
                    } else {
                        continue;
                    }
            }
            aVar.a(eVar);
        }
        return this;
    }
}
