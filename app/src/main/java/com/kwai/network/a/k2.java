package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class k2 extends e {
    public static volatile k2[] c;
    public int a;
    public l2 b;

    public k2() {
        a();
    }

    public static k2[] b() {
        if (c == null) {
            synchronized (b.b) {
                try {
                    if (c == null) {
                        c = new k2[0];
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public k2 a() {
        this.a = 0;
        this.b = null;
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
            } else if (iJ == 18) {
                aVar.i();
            } else if (iJ == 26) {
                if (this.b == null) {
                    this.b = new l2();
                }
                aVar.a(this.b);
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
