package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class v2 extends e {
    public d3 a;
    public d3 b;
    public d3 c;

    public v2() {
        a();
    }

    public v2 a() {
        this.a = null;
        this.b = null;
        this.c = null;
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
            } else if (!aVar.f(iJ)) {
                break;
            }
            aVar.a(d3Var);
        }
        return this;
    }
}
