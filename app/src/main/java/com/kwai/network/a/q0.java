package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class q0 extends e {
    public int a;
    public int b;
    public c3 c;
    public c3 d;
    public c3 e;
    public long f;

    public q0() {
        a();
    }

    public q0 a() {
        this.a = 0;
        this.b = 0;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = 0L;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
        c3 c3Var;
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 8) {
                this.a = aVar.g();
            } else if (iJ != 16) {
                if (iJ == 26) {
                    if (this.c == null) {
                        this.c = new c3();
                    }
                    c3Var = this.c;
                } else if (iJ == 34) {
                    if (this.d == null) {
                        this.d = new c3();
                    }
                    c3Var = this.d;
                } else if (iJ == 42) {
                    if (this.e == null) {
                        this.e = new c3();
                    }
                    c3Var = this.e;
                } else if (iJ == 48) {
                    this.f = aVar.h();
                } else if (!aVar.f(iJ)) {
                    break;
                }
                aVar.a(c3Var);
            } else {
                this.b = aVar.g();
            }
        }
        return this;
    }
}
