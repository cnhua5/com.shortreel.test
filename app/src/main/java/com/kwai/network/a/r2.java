package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class r2 extends e {
    public static volatile r2[] d;
    public int a;
    public float b;
    public int c;

    public r2() {
        a();
    }

    public static r2[] b() {
        if (d == null) {
            synchronized (b.b) {
                try {
                    if (d == null) {
                        d = new r2[0];
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public r2 a() {
        this.a = 0;
        this.b = 0.0f;
        this.c = 0;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        while (true) {
            int iJ = aVar.j();
            if (iJ != 0) {
                if (iJ == 8) {
                    int iG = aVar.g();
                    if (iG == 0 || iG == 1 || iG == 2 || iG == 3) {
                        this.a = iG;
                    }
                } else if (iJ == 21) {
                    this.b = Float.intBitsToFloat(aVar.e());
                } else if (iJ == 24) {
                    int iG2 = aVar.g();
                    switch (iG2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.c = iG2;
                            break;
                    }
                } else if (!aVar.f(iJ)) {
                }
            }
        }
        return this;
    }
}
