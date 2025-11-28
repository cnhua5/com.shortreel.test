package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class g3 extends e {
    public float a;
    public float b;
    public String c;
    public float d;

    public g3() {
        a();
    }

    public g3 a() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = "";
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
            } else if (iJ == 26) {
                this.c = aVar.i();
            } else if (iJ == 37) {
                this.d = Float.intBitsToFloat(aVar.e());
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
