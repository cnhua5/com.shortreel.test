package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class v1 extends e {
    public x2 a;

    public v1() {
        a();
    }

    public v1 a() {
        this.a = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                aVar.i();
            } else if (iJ == 16) {
                aVar.g();
            } else if (iJ == 26) {
                if (this.a == null) {
                    this.a = new x2();
                }
                aVar.a(this.a);
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
