package com.thinkup.core.common.o0o;

/* loaded from: classes7.dex */
public final class om implements Runnable {
    private final m0 m;
    private final o n;
    private final int o = 16;

    public om(m0 m0Var, o oVar) {
        this.m = m0Var;
        this.n = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.n;
        if (oVar != null) {
            oVar.o(this.o, this.m);
        }
    }
}
