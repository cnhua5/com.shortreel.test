package com.thinkup.expressad.foundation.on.n;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class o {
    private String m;
    private o n;
    private n o;
    private List<o> o0;

    public final String m() {
        return this.m;
    }

    public final o n() {
        return this.n;
    }

    public final n o() {
        return this.o;
    }

    public final List<o> o0() {
        return this.o0;
    }

    private void m(o oVar) {
        if (this.o0 == null) {
            this.o0 = new ArrayList();
        }
        oVar.n = this;
        this.o0.add(oVar);
    }

    public final void o(n nVar) {
        this.o = nVar;
    }

    public final void o(String str) {
        this.m = str;
    }

    private void o(o oVar) {
        this.n = oVar;
    }

    public final void o(n nVar, String str) {
        o oVar = new o();
        oVar.o = nVar;
        oVar.m = str;
        m(oVar);
    }

    public final void o(List<o> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<o> it = list.iterator();
        while (it.hasNext()) {
            m(it.next());
        }
    }
}
