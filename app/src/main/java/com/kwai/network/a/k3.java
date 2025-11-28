package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class k3 extends e {
    public m2 a;
    public m2 b;
    public long c;
    public m2 d;
    public String e;
    public String f;
    public String g;
    public int h;
    public m2 i;

    public k3() {
        a();
    }

    public k3 a() {
        this.a = null;
        this.b = null;
        this.c = 0L;
        this.d = null;
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = 0;
        this.i = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        m2 m2Var;
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                if (this.a == null) {
                    this.a = new m2();
                }
                m2Var = this.a;
            } else if (iJ == 18) {
                if (this.b == null) {
                    this.b = new m2();
                }
                m2Var = this.b;
            } else if (iJ == 24) {
                this.c = aVar.h();
            } else if (iJ == 34) {
                if (this.d == null) {
                    this.d = new m2();
                }
                aVar.a(this.d);
            } else if (iJ == 42) {
                this.e = aVar.i();
            } else if (iJ == 50) {
                this.f = aVar.i();
            } else if (iJ == 58) {
                this.g = aVar.i();
            } else if (iJ == 64) {
                int iG = aVar.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3) {
                    this.h = iG;
                }
            } else if (iJ == 74) {
                if (this.i == null) {
                    this.i = new m2();
                }
                aVar.a(this.i);
            } else if (!aVar.f(iJ)) {
                break;
            }
            aVar.a(m2Var);
        }
        return this;
    }
}
