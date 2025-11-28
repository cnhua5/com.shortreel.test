package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class h3 extends e {
    public float a;
    public String b;
    public float c;
    public float d;

    public h3() {
        a();
    }

    public h3 a() {
        this.a = 0.0f;
        this.b = "";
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
            } else if (iJ == 18) {
                this.b = aVar.i();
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
