package com.thinkup.basead.m.o;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public abstract class o<R, E> implements oo<R, E> {
    private o0<R, E> o0;
    private final AtomicBoolean o = new AtomicBoolean(false);
    private final AtomicInteger m = new AtomicInteger(1);
    private final CopyOnWriteArrayList<Integer> n = new CopyOnWriteArrayList<>();

    @Override // com.thinkup.basead.m.o.oo
    public final void m(int i) {
        this.m.set(i);
    }

    @Override // com.thinkup.basead.m.o.oo
    public final void o(int i) {
        if (this.o.get() || this.n.contains(Integer.valueOf(i))) {
            return;
        }
        this.n.add(Integer.valueOf(i));
        if (this.m.decrementAndGet() == 0) {
            this.o.set(true);
            o0<R, E> o0Var = this.o0;
            if (o0Var != null) {
                o0Var.o();
            }
        }
    }

    @Override // com.thinkup.basead.m.o.oo
    public final void o(E e) {
        if (this.o.get()) {
            return;
        }
        this.o.set(true);
        o0<R, E> o0Var = this.o0;
        if (o0Var != null) {
            o0Var.o(e);
        }
    }

    @Override // com.thinkup.basead.m.o.oo
    public final void o(o0<R, E> o0Var) {
        this.o0 = o0Var;
    }
}
