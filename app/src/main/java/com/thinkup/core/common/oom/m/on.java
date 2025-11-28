package com.thinkup.core.common.oom.m;

import java.util.List;

/* loaded from: classes7.dex */
public final class on implements o {
    private final m0 m;
    private final int n;
    private final List<n> o;
    private volatile boolean o0;

    public on(List<n> list, m0 m0Var, int i) {
        this.o = list;
        this.m = m0Var;
        this.n = i;
    }

    private void m(m0 m0Var) {
        if (this.o0 || m0Var == null || m0Var.o0 == null) {
            return;
        }
        this.o0 = true;
        m0Var.o0.o();
    }

    @Override // com.thinkup.core.common.oom.m.o
    public final m0 o() {
        return this.m;
    }

    @Override // com.thinkup.core.common.oom.m.o
    public final void o(m0 m0Var) {
        try {
            List<n> list = this.o;
            if (list == null || this.n < list.size()) {
                this.o.get(this.n).o(new on(this.o, m0Var, this.n + 1));
            } else {
                m(m0Var);
            }
        } catch (Throwable unused) {
            m(m0Var);
        }
    }
}
