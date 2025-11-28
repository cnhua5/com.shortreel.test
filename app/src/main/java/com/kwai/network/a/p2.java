package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class p2 extends e {
    public float a;
    public float b;
    public float c;
    public float d;

    public p2() {
        a();
    }

    public p2 a() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 13) {
                this.a = Float.intBitsToFloat(aVar.e());
            } else if (iJ == 21) {
                this.b = Float.intBitsToFloat(aVar.e());
            } else if (iJ == 29) {
                this.c = Float.intBitsToFloat(aVar.e());
            } else if (iJ == 37) {
                this.d = Float.intBitsToFloat(aVar.e());
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
