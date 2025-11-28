package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class t1 extends e {
    public int a;
    public long b;
    public int c;

    public t1() {
        a();
    }

    public t1 a() {
        this.a = 0;
        this.b = 0L;
        this.c = 0;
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
                this.a = aVar.g();
            } else if (iJ == 16) {
                this.b = aVar.h();
            } else if (iJ == 24) {
                int iG = aVar.g();
                if (iG == 0 || iG == 1 || iG == 2) {
                    this.c = iG;
                }
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
