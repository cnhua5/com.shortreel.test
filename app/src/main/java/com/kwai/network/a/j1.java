package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class j1 extends e {
    public int a;
    public int b;

    public j1() {
        a();
    }

    public j1 a() {
        this.a = 0;
        this.b = 0;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 8) {
                int iG = aVar.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3 || iG == 4) {
                    this.a = iG;
                }
            } else if (iJ == 16) {
                this.b = aVar.g();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
