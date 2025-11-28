package com.kwai.network.a;

/* loaded from: classes6.dex */
public final class c1 extends e {
    @Override // com.kwai.network.a.e
    public e a(a aVar) throws c {
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                aVar.i();
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
