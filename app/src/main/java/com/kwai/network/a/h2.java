package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class h2 extends e {
    public int a;
    public long b;
    public float c;
    public float d;
    public boolean e;

    public h2() {
        a();
    }

    public h2 a() {
        this.a = 0;
        this.b = 0L;
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = false;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 8) {
                this.a = aVar.g();
            } else if (iJ == 16) {
                this.b = aVar.h();
            } else if (iJ == 29) {
                this.c = Float.intBitsToFloat(aVar.e());
            } else if (iJ == 37) {
                this.d = Float.intBitsToFloat(aVar.e());
            } else if (iJ == 40) {
                this.e = aVar.c();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
