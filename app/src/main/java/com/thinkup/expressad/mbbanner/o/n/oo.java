package com.thinkup.expressad.mbbanner.o.n;

import java.util.List;
import java.util.Random;

/* loaded from: classes7.dex */
public class oo implements n {
    private static final String o = "oo";
    private n m;
    private com.thinkup.expressad.om.n n;
    private boolean o0 = false;

    public oo(n nVar, com.thinkup.expressad.om.n nVar2) {
        this.n = nVar2;
        this.m = nVar;
    }

    @Override // com.thinkup.expressad.mbbanner.o.n.n
    public final void m() {
        n nVar = this.m;
        if (nVar != null) {
            nVar.m();
        }
    }

    @Override // com.thinkup.expressad.mbbanner.o.n.n
    public final void n() {
        n nVar = this.m;
        if (nVar != null) {
            nVar.n();
        }
    }

    @Override // com.thinkup.expressad.mbbanner.o.n.n
    public final void o(List<com.thinkup.expressad.foundation.o0.o0> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    com.thinkup.expressad.om.n nVar = this.n;
                    boolean z = false;
                    if (!list.get(0).on0() && nVar != null && nVar.o() != 1.0d) {
                        if (new Random().nextDouble() > nVar.o()) {
                            z = true;
                        }
                    }
                    this.o0 = z;
                }
            } catch (Exception unused) {
            }
        }
        n nVar2 = this.m;
        if (nVar2 != null) {
            nVar2.o(list);
        }
    }

    @Override // com.thinkup.expressad.mbbanner.o.n.n
    public final void o0() {
        n nVar = this.m;
        if (nVar != null) {
            nVar.o0();
        }
    }

    @Override // com.thinkup.expressad.mbbanner.o.n.n
    public final void o(String str) {
        n nVar = this.m;
        if (nVar != null) {
            nVar.o(str);
        }
    }

    @Override // com.thinkup.expressad.mbbanner.o.n.n
    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        n nVar = this.m;
        if (nVar == null || this.o0) {
            return;
        }
        nVar.o(o0Var);
    }

    @Override // com.thinkup.expressad.mbbanner.o.n.n
    public final void o() {
        n nVar = this.m;
        if (nVar != null) {
            nVar.o();
        }
    }

    @Override // com.thinkup.expressad.mbbanner.o.n.n
    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z) {
        n nVar = this.m;
        if (nVar != null) {
            nVar.o(o0Var, this.o0);
        }
    }

    private static boolean o(com.thinkup.expressad.om.n nVar, boolean z) {
        if (z || nVar == null || nVar.o() == 1.0d) {
            return false;
        }
        return new Random().nextDouble() > nVar.o();
    }

    @Override // com.thinkup.expressad.mbbanner.o.n.n
    public final void o(boolean z) {
        n nVar = this.m;
        if (nVar != null) {
            nVar.o(z);
        }
    }
}
