package com.thinkup.core.common.no.n;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class mm extends om0 {
    private om0 o;

    public mm(om0 om0Var) {
        if (om0Var == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.o = om0Var;
    }

    @Override // com.thinkup.core.common.no.n.om0
    public final boolean h_() {
        return this.o.h_();
    }

    @Override // com.thinkup.core.common.no.n.om0
    public final long i_() {
        return this.o.i_();
    }

    @Override // com.thinkup.core.common.no.n.om0
    public final om0 j_() {
        return this.o.j_();
    }

    @Override // com.thinkup.core.common.no.n.om0
    public final long k_() {
        return this.o.k_();
    }

    public final om0 o() {
        return this.o;
    }

    @Override // com.thinkup.core.common.no.n.om0
    public final om0 om() {
        return this.o.om();
    }

    @Override // com.thinkup.core.common.no.n.om0
    public final void on() throws InterruptedIOException {
        this.o.on();
    }

    public final mm o(om0 om0Var) {
        if (om0Var == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.o = om0Var;
        return this;
    }

    @Override // com.thinkup.core.common.no.n.om0
    public final om0 o(long j, TimeUnit timeUnit) {
        return this.o.o(j, timeUnit);
    }

    @Override // com.thinkup.core.common.no.n.om0
    public final om0 o(long j) {
        return this.o.o(j);
    }
}
