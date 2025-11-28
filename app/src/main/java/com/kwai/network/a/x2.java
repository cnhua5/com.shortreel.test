package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class x2 extends e {
    public int a;

    public x2() {
        a();
    }

    public x2 a() {
        this.a = 0;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 8) {
                this.a = aVar.g();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
