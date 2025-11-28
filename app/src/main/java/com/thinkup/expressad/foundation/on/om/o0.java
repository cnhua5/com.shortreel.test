package com.thinkup.expressad.foundation.on.om;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public class o0 implements n {
    private final Executor m;
    private final String o = o0.class.getSimpleName();

    public class o implements Runnable {
        private final mm m;
        private final n0 n;

        public o(mm mmVar, n0 n0Var) {
            this.m = mmVar;
            this.n = n0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.m.om()) {
                this.m.n();
                this.m.no();
                return;
            }
            n0 n0Var = this.n;
            com.thinkup.expressad.foundation.on.om.o.o oVar = n0Var.m;
            if (oVar == null) {
                this.m.o(n0Var);
            } else {
                this.m.m(oVar);
            }
            this.m.n();
            this.m.nn();
        }
    }

    public o0(final Handler handler) {
        this.m = new Executor() { // from class: com.thinkup.expressad.foundation.on.om.o0.1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    @Override // com.thinkup.expressad.foundation.on.om.n
    public final void m(final mm<?> mmVar) {
        Executor executor = this.m;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.thinkup.expressad.foundation.on.om.o0.3
                @Override // java.lang.Runnable
                public final void run() {
                    mmVar.no();
                }
            });
        }
    }

    @Override // com.thinkup.expressad.foundation.on.om.n
    public final void n(final mm<?> mmVar) {
        Executor executor = this.m;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.thinkup.expressad.foundation.on.om.o0.4
                @Override // java.lang.Runnable
                public final void run() {
                    mmVar.nm();
                }
            });
        }
    }

    @Override // com.thinkup.expressad.foundation.on.om.n
    public final void o(mm<?> mmVar, n0<?> n0Var) {
        Executor executor = this.m;
        if (executor != null) {
            executor.execute(new o(mmVar, n0Var));
        }
    }

    @Override // com.thinkup.expressad.foundation.on.om.n
    public final void o0(final mm<?> mmVar) {
        Executor executor = this.m;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.thinkup.expressad.foundation.on.om.o0.5
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    @Override // com.thinkup.expressad.foundation.on.om.n
    public final void oo(final mm<?> mmVar) {
        Executor executor = this.m;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.thinkup.expressad.foundation.on.om.o0.6
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    @Override // com.thinkup.expressad.foundation.on.om.n
    public final void o(mm<?> mmVar, com.thinkup.expressad.foundation.on.om.o.o oVar) {
        if (this.m != null) {
            this.m.execute(new o(mmVar, n0.o(oVar)));
        }
    }

    @Override // com.thinkup.expressad.foundation.on.om.n
    public final void o(final mm<?> mmVar) {
        Executor executor = this.m;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.thinkup.expressad.foundation.on.om.o0.2
                @Override // java.lang.Runnable
                public final void run() {
                    mmVar.nn();
                }
            });
        }
    }

    @Override // com.thinkup.expressad.foundation.on.om.n
    public final void o(final mm<?> mmVar, final long j, final long j2) {
        Executor executor = this.m;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: com.thinkup.expressad.foundation.on.om.o0.7
                @Override // java.lang.Runnable
                public final void run() {
                    mmVar.o(j, j2);
                }
            });
        }
    }
}
