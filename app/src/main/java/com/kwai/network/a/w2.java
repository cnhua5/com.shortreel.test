package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class w2 extends e {
    public String a;
    public String b;
    public int c;
    public String d;
    public String e;
    public String f;

    public w2() {
        a();
    }

    public w2 a() {
        this.a = "";
        this.b = "";
        this.c = 0;
        this.d = "";
        this.e = "";
        this.f = "";
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        while (true) {
            int iJ = aVar.j();
            if (iJ != 0) {
                if (iJ == 10) {
                    this.a = aVar.i();
                } else if (iJ == 18) {
                    this.b = aVar.i();
                } else if (iJ == 24) {
                    int iG = aVar.g();
                    switch (iG) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.c = iG;
                            break;
                    }
                } else if (iJ == 34) {
                    this.d = aVar.i();
                } else if (iJ == 42) {
                    this.e = aVar.i();
                } else if (iJ == 50) {
                    this.f = aVar.i();
                } else if (!aVar.f(iJ)) {
                }
            }
        }
        return this;
    }
}
