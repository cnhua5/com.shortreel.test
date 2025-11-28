package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class r1 extends e {
    public int a;
    public int b;
    public long c;

    public r1() {
        a();
    }

    public r1 a() {
        this.a = 0;
        this.b = 0;
        this.c = 0L;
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
                this.b = aVar.g();
            } else if (iJ == 24) {
                this.c = aVar.h();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
