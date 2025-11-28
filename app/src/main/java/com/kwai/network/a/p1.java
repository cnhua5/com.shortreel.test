package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class p1 extends e {
    public static volatile p1[] e;
    public int a;
    public n1 b;
    public String c;
    public o1 d;

    public p1() {
        a();
    }

    public static p1[] b() {
        if (e == null) {
            synchronized (b.b) {
                try {
                    if (e == null) {
                        e = new p1[0];
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public p1 a() {
        this.a = 0;
        this.b = null;
        this.c = "";
        this.d = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
        e eVar;
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ != 8) {
                if (iJ == 18) {
                    if (this.b == null) {
                        this.b = new n1();
                    }
                    eVar = this.b;
                } else if (iJ == 26) {
                    this.c = aVar.i();
                } else if (iJ == 34) {
                    if (this.d == null) {
                        this.d = new o1();
                    }
                    eVar = this.d;
                } else if (!aVar.f(iJ)) {
                    break;
                }
                aVar.a(eVar);
            } else {
                this.a = aVar.g();
            }
        }
        return this;
    }
}
