package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class p0 extends e {
    public String a;

    public p0() {
        a();
    }

    public p0 a() {
        this.a = "";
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
                this.a = aVar.i();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
