package com.kwai.network.a;

import com.kwai.network.a.d;
import java.util.Map;

/* loaded from: classes6.dex */
public final class w1 extends e {
    public Map<String, String> a;
    public c1 b;

    public w1() {
        a();
    }

    public w1 a() {
        this.a = null;
        this.b = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
        d.b bVar = d.a;
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                a aVar2 = aVar;
                this.a = b.a(aVar2, this.a, bVar, 9, 9, null, 10, 18);
                aVar = aVar2;
            } else if (iJ == 18) {
                if (this.b == null) {
                    this.b = new c1();
                }
                aVar.a(this.b);
            } else if (!aVar.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
