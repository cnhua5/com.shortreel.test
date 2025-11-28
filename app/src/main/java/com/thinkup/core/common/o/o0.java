package com.thinkup.core.common.o;

import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.o00;
import java.util.List;

/* loaded from: classes7.dex */
public class o0 {
    private static volatile o0 m;
    private com.thinkup.core.common.o0.mo n;
    final String o = o0.class.getName();
    private com.thinkup.core.common.o0.m0 o0;

    private o0() {
        if (o0n.m().on() != null) {
            this.n = com.thinkup.core.common.o0.mo.o(com.thinkup.core.common.o0.oo.o(o0n.m().on()));
            this.o0 = com.thinkup.core.common.o0.m0.o(com.thinkup.core.common.o0.oo.o(o0n.m().on()));
        }
    }

    public final void n(final o00 o00Var) {
        if (o00Var.oooo() != 1) {
            o00Var.oooo();
        } else if (o00Var.moo() != 1 && o00Var.moo() != 4) {
            o00Var.moo();
        } else {
            o0n.m();
            o0n.n(new Runnable() { // from class: com.thinkup.core.common.o.o0.4
                @Override // java.lang.Runnable
                public final void run() {
                    o00Var.oo0n();
                    mn mnVar = new mn();
                    mnVar.o = o00Var.oo0m();
                    mnVar.m = o00Var.oo0n();
                    mnVar.n = o00Var.m0n();
                    o0.this.o0.o(mnVar);
                }
            });
        }
    }

    public static o0 o() {
        if (m == null) {
            synchronized (o0.class) {
                try {
                    if (m == null) {
                        m = new o0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final void m(final o00 o00Var) {
        o00Var.oo0n();
        o0n.m();
        o0n.n(new Runnable() { // from class: com.thinkup.core.common.o.o0.2
            @Override // java.lang.Runnable
            public final void run() {
                n0 n0Var = new n0();
                n0Var.o = o00Var.oo0m();
                n0Var.m = o00Var.oo0n();
                n0Var.n = o00Var.ooo0();
                n0Var.o0 = 1;
                o0.this.n.m(n0Var);
            }
        });
    }

    public final void m() {
        o0n.m();
        o0n.n(new Runnable() { // from class: com.thinkup.core.common.o.o0.3
            @Override // java.lang.Runnable
            public final void run() {
                o0.this.n.o();
            }
        });
    }

    public final List<mm> m(int i) {
        return this.o0.o(i);
    }

    public final void o(final o00 o00Var) {
        o00Var.oo0n();
        o0n.m();
        o0n.n(new Runnable() { // from class: com.thinkup.core.common.o.o0.1
            @Override // java.lang.Runnable
            public final void run() {
                n0 n0Var = new n0();
                n0Var.o = o00Var.oo0m();
                n0Var.m = o00Var.oo0n();
                n0Var.n = o00Var.ooo0();
                n0Var.o0 = 0;
                o0.this.n.o(n0Var);
            }
        });
    }

    public final List<mm> o(int i) {
        return this.n.o(i);
    }
}
