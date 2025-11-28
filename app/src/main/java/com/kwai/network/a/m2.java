package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class m2 extends e {
    public boolean a;

    public m2() {
        a();
    }

    public m2 a() {
        this.a = false;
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
                this.a = aVar.c();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
