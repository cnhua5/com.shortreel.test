package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class f2 extends e {
    public int a;
    public int b;

    public f2() {
        a();
    }

    public f2 a() {
        this.a = 0;
        this.b = 0;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        while (true) {
            int iJ = aVar.j();
            if (iJ != 0) {
                if (iJ == 8) {
                    int iG = aVar.g();
                    switch (iG) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.a = iG;
                            break;
                    }
                } else if (iJ == 16) {
                    this.b = aVar.g();
                } else if (!aVar.f(iJ)) {
                }
            }
        }
        return this;
    }
}
