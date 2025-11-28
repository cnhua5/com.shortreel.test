package com.kwai.network.a;

import com.kwai.network.a.d;
import java.util.Map;

/* loaded from: classes6.dex */
public final class z0 extends e {
    public String a;
    public String b;
    public Map<String, String> c;

    public z0() {
        a();
    }

    public z0 a() {
        this.a = "";
        this.b = "";
        this.c = null;
        return this;
    }

    @Override // com.kwai.network.a.e
    public e a(a aVar) {
        a aVar2;
        d.b bVar = d.a;
        while (true) {
            int iJ = aVar.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 10) {
                aVar2 = aVar;
                this.a = aVar2.i();
            } else if (iJ == 18) {
                aVar2 = aVar;
                this.b = aVar2.i();
            } else if (iJ == 26) {
                aVar2 = aVar;
                this.c = b.a(aVar2, this.c, bVar, 9, 9, null, 10, 18);
            } else if (!aVar.f(iJ)) {
                break;
            }
            aVar = aVar2;
        }
        return this;
    }
}
