package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class i1 extends e {
    public static volatile i1[] d;
    public x0 a;
    public int b;
    public k2 c;

    public i1() {
        a();
    }

    public static i1[] b() {
        if (d == null) {
            synchronized (b.b) {
                try {
                    if (d == null) {
                        d = new i1[0];
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public i1 a() {
        this.a = null;
        this.b = 0;
        this.c = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        while (true) {
            int iJ = aVar.j();
            if (iJ != 0) {
                if (iJ == 10) {
                    if (this.a == null) {
                        this.a = new x0();
                    }
                    aVar.a(this.a);
                } else if (iJ == 16) {
                    int iG = aVar.g();
                    switch (iG) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.b = iG;
                            break;
                    }
                } else if (iJ == 26) {
                    if (this.c == null) {
                        this.c = new k2();
                    }
                    aVar.a(this.c);
                } else if (!aVar.f(iJ)) {
                }
            }
        }
        return this;
    }
}
