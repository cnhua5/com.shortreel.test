package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class v0 extends e {
    public x0 a;

    public v0() {
        a();
    }

    public v0 a() {
        this.a = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                if (this.a == null) {
                    this.a = new x0();
                }
                aVar.a(this.a);
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
