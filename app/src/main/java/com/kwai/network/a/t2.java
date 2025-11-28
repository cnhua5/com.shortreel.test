package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class t2 extends e {
    public static volatile t2[] b;
    public i3 a;

    public t2() {
        a();
    }

    public static t2[] b() {
        if (b == null) {
            synchronized (b.b) {
                try {
                    if (b == null) {
                        b = new t2[0];
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public t2 a() {
        this.a = null;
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
                if (this.a == null) {
                    this.a = new i3();
                }
                aVar.a(this.a);
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
