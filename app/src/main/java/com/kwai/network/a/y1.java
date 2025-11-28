package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class y1 extends e {
    public static volatile y1[] i;
    public h2 a;
    public t1 b;
    public z1 c;
    public h1 d;
    public r1 e;
    public k1 f;
    public m1 g;
    public q0 h;

    public y1() {
        a();
    }

    public static y1[] b() {
        if (i == null) {
            synchronized (b.b) {
                try {
                    if (i == null) {
                        i = new y1[0];
                    }
                } finally {
                }
            }
        }
        return i;
    }

    public y1 a() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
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
                    this.a = new h2();
                }
                eVar = this.a;
            } else if (iJ == 18) {
                if (this.b == null) {
                    this.b = new t1();
                }
                eVar = this.b;
            } else if (iJ == 26) {
                if (this.c == null) {
                    this.c = new z1();
                }
                eVar = this.c;
            } else if (iJ == 34) {
                if (this.d == null) {
                    this.d = new h1();
                }
                eVar = this.d;
            } else if (iJ == 42) {
                if (this.e == null) {
                    this.e = new r1();
                }
                eVar = this.e;
            } else if (iJ == 50) {
                if (this.f == null) {
                    this.f = new k1();
                }
                eVar = this.f;
            } else if (iJ == 58) {
                if (this.g == null) {
                    this.g = new m1();
                }
                eVar = this.g;
            } else if (iJ == 66) {
                if (this.h == null) {
                    this.h = new q0();
                }
                eVar = this.h;
            } else if (!aVar.f(iJ)) {
                break;
            }
            aVar.a(eVar);
        }
        return this;
    }
}
