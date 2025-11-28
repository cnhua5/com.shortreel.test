package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class s2 extends e {
    public float a;

    public s2() {
        a();
    }

    public s2 a() {
        this.a = 0.0f;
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
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
