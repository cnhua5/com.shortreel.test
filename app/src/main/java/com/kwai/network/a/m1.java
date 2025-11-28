package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class m1 extends e {
    public int a;
    public j2 b;

    public m1() {
        a();
    }

    public m1 a() {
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
                aVar.g();
            } else if (iJ == 16) {
                this.a = aVar.g();
            } else if (iJ == 26) {
                if (this.b == null) {
                    this.b = new j2();
                }
                aVar.a(this.b);
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
