package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class b2 extends e {
    public static volatile b2[] g;
    public u1 a;
    public g1 b;
    public f1 c;
    public y0 d;
    public g2 e;
    public b1 f;

    public b2() {
        a();
    }

    public static b2[] b() {
        if (g == null) {
            synchronized (b.b) {
                try {
                    if (g == null) {
                        g = new b2[0];
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public b2 a() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
        e eVar;
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                if (this.a == null) {
                    this.a = new u1();
                }
                eVar = this.a;
            } else if (iJ == 18) {
                if (this.b == null) {
                    this.b = new g1();
                }
                eVar = this.b;
            } else if (iJ == 26) {
                if (this.c == null) {
                    this.c = new f1();
                }
                eVar = this.c;
            } else if (iJ == 34) {
                if (this.d == null) {
                    this.d = new y0();
                }
                eVar = this.d;
            } else if (iJ == 42) {
                if (this.e == null) {
                    this.e = new g2();
                }
                eVar = this.e;
            } else if (iJ == 50) {
                if (this.f == null) {
                    this.f = new b1();
                }
                eVar = this.f;
            } else if (!aVar.f(iJ)) {
                break;
            }
            aVar.a(eVar);
        }
        return this;
    }
}
