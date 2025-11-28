package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class j2 extends e {
    public o2 a;
    public j3 b;
    public w2 c;
    public z2 d;
    public f3 e;
    public n2 f;
    public k3 g;
    public i2 h;

    public j2() {
        a();
    }

    public j2 a() {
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
                    this.a = new o2();
                }
                eVar = this.a;
            } else if (iJ == 18) {
                if (this.b == null) {
                    this.b = new j3();
                }
                eVar = this.b;
            } else if (iJ == 26) {
                if (this.c == null) {
                    this.c = new w2();
                }
                eVar = this.c;
            } else if (iJ == 34) {
                if (this.d == null) {
                    this.d = new z2();
                }
                eVar = this.d;
            } else if (iJ == 42) {
                if (this.e == null) {
                    this.e = new f3();
                }
                eVar = this.e;
            } else if (iJ == 50) {
                if (this.f == null) {
                    this.f = new n2();
                }
                eVar = this.f;
            } else if (iJ == 58) {
                if (this.g == null) {
                    this.g = new k3();
                }
                eVar = this.g;
            } else if (iJ == 66) {
                if (this.h == null) {
                    this.h = new i2();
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
