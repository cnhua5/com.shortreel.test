package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class o2 extends e {
    public int a;
    public p2 b;
    public String c;
    public u2 d;
    public h3 e;
    public g3 f;
    public s2 g;
    public m2 h;

    public o2() {
        a();
    }

    public o2 a() {
        this.a = 0;
        this.b = null;
        this.c = "";
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        e eVar;
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ != 8) {
                if (iJ == 18) {
                    if (this.b == null) {
                        this.b = new p2();
                    }
                    eVar = this.b;
                } else if (iJ == 26) {
                    this.c = aVar.i();
                } else if (iJ == 34) {
                    if (this.d == null) {
                        this.d = new u2();
                    }
                    eVar = this.d;
                } else if (iJ == 42) {
                    if (this.e == null) {
                        this.e = new h3();
                    }
                    eVar = this.e;
                } else if (iJ == 50) {
                    if (this.f == null) {
                        this.f = new g3();
                    }
                    eVar = this.f;
                } else if (iJ == 58) {
                    if (this.g == null) {
                        this.g = new s2();
                    }
                    eVar = this.g;
                } else if (iJ == 66) {
                    if (this.h == null) {
                        this.h = new m2();
                    }
                    eVar = this.h;
                } else if (!aVar.f(iJ)) {
                    break;
                }
                aVar.a(eVar);
            } else {
                int iG = aVar.g();
                if (iG == 0 || iG == 1) {
                    this.a = iG;
                }
            }
        }
        return this;
    }
}
