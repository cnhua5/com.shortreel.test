package com.thinkup.expressad.foundation.on.n;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class m {
    protected o o;

    public m(String str) {
        o oVar = new o();
        oVar.o(str);
        oVar.o(n.AD_ROOT);
        List<o> listM = m();
        if (listM.size() > 0) {
            oVar.o(listM);
        }
        this.o = oVar;
    }

    public abstract List<o> m();

    public final o o() {
        return this.o;
    }

    public static o o(ArrayList<o> arrayList, n nVar, String str) {
        o oVar = new o();
        oVar.o(nVar);
        oVar.o(str);
        arrayList.add(oVar);
        return oVar;
    }
}
