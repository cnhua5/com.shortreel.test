package com.thinkup.core.common.o0m.o;

import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
final class mo implements Executor {
    private Runnable m;
    private Runnable o;

    public /* synthetic */ void m(Runnable runnable) {
        try {
            runnable.run();
        } finally {
            o();
        }
    }

    private Runnable o(Runnable runnable) {
        return new oOoOoOoO(this, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        if (this.o == null) {
            this.o = new oOoOoOoO(this, runnable);
            m0.o().execute(this.o);
        } else {
            if (this.m == null) {
                this.m = new oOoOoOoO(this, runnable);
            }
        }
    }

    private synchronized void o() {
        Runnable runnable = this.m;
        this.o = runnable;
        this.m = null;
        if (runnable != null) {
            m0.o().execute(this.o);
        }
    }
}
