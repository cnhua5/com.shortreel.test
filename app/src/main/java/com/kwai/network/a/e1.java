package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class e1 extends e {
    public static volatile e1[] c;
    public l1 a;
    public o0 b;

    public e1() {
        a();
    }

    public static e1[] b() {
        if (c == null) {
            synchronized (b.b) {
                try {
                    if (c == null) {
                        c = new e1[0];
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public e1 a() {
        this.a = null;
        this.b = null;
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
            if (iJ == 10) {
                if (this.a == null) {
                    this.a = new l1();
                }
                eVar = this.a;
            } else if (iJ == 18) {
                if (this.b == null) {
                    this.b = new o0();
                }
                eVar = this.b;
            } else if (!aVar.f(iJ)) {
                break;
            }
            aVar.a(eVar);
        }
        return this;
    }
}
