package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class x0 extends e {
    public static volatile x0[] c;
    public String a;
    public String b;

    public x0() {
        a();
    }

    public static x0[] b() {
        if (c == null) {
            synchronized (b.b) {
                try {
                    if (c == null) {
                        c = new x0[0];
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public x0 a() {
        this.a = "";
        this.b = "";
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                this.a = aVar.i();
            } else if (iJ == 18) {
                this.b = aVar.i();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
