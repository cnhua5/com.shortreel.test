package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class l3 extends e {
    public d3 a;
    public d3 b;
    public d3 c;
    public d3 d;
    public d3 e;

    public l3() {
        a();
    }

    public l3 a() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
        d3 d3Var;
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                if (this.a == null) {
                    this.a = new d3();
                }
                d3Var = this.a;
            } else if (iJ == 18) {
                if (this.b == null) {
                    this.b = new d3();
                }
                d3Var = this.b;
            } else if (iJ == 26) {
                if (this.c == null) {
                    this.c = new d3();
                }
                d3Var = this.c;
            } else if (iJ == 34) {
                if (this.d == null) {
                    this.d = new d3();
                }
                d3Var = this.d;
            } else if (iJ == 42) {
                if (this.e == null) {
                    this.e = new d3();
                }
                d3Var = this.e;
            } else if (!aVar.f(iJ)) {
                break;
            }
            aVar.a(d3Var);
        }
        return this;
    }
}
