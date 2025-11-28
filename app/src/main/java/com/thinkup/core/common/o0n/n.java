package com.thinkup.core.common.o0n;

import android.os.SystemClock;
import com.thinkup.core.common.n.o0n;

/* loaded from: classes7.dex */
public final class n {
    long m;
    Runnable n;
    long o;
    boolean o0;
    m om;
    private final o on;
    boolean oo;

    public n(long j, Runnable runnable) {
        this.o0 = false;
        this.oo = true;
        this.on = o0.o();
        this.om = new m() { // from class: com.thinkup.core.common.o0n.n.1
            @Override // java.lang.Runnable
            public final void run() {
                n nVar = n.this;
                nVar.o0 = false;
                nVar.m = -1L;
                if (nVar.oo) {
                    o0n.m().m(n.this.n);
                } else {
                    o0n.m();
                    o0n.n(n.this.n);
                }
            }
        };
        this.m = j;
        this.n = runnable;
    }

    public final synchronized void m() {
        if (this.o0) {
            this.o0 = false;
            this.m -= SystemClock.elapsedRealtime() - this.o;
            this.on.m(this.om);
        }
    }

    public final synchronized void n() {
        this.o0 = false;
        this.on.m(this.om);
        this.m = -1L;
    }

    public final synchronized void o() {
        if (this.m >= 0 && !this.o0) {
            this.o0 = true;
            this.o = SystemClock.elapsedRealtime();
            this.on.o(this.om, this.m, false);
        }
    }

    public n(long j, Runnable runnable, boolean z) {
        this(j, runnable);
        this.oo = z;
    }
}
