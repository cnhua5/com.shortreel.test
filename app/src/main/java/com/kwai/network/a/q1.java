package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class q1 extends e {
    public static volatile q1[] f;
    public int a;
    public int b;
    public float c;
    public int d;
    public int e;

    public q1() {
        a();
    }

    public static q1[] b() {
        if (f == null) {
            synchronized (b.b) {
                try {
                    if (f == null) {
                        f = new q1[0];
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public q1 a() {
        this.a = 0;
        this.b = 0;
        this.c = 0.0f;
        this.d = 0;
        this.e = 0;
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
                this.b = aVar.g();
            } else if (iJ == 29) {
                this.c = Float.intBitsToFloat(aVar.e());
            } else if (iJ == 32) {
                int iG = aVar.g();
                if (iG == 0 || iG == 1 || iG == 2 || iG == 3 || iG == 4) {
                    this.d = iG;
                }
            } else if (iJ == 40) {
                int iG2 = aVar.g();
                if (iG2 == 0 || iG2 == 1 || iG2 == 2 || iG2 == 3 || iG2 == 4) {
                    this.e = iG2;
                }
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
