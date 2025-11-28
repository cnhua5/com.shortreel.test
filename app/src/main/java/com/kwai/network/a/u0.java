package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class u0 extends e {
    public int a;
    public boolean b;

    public u0() {
        a();
    }

    public u0 a() {
        this.a = 0;
        this.b = false;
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
            } else if (iJ == 16) {
                this.b = aVar.c();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
