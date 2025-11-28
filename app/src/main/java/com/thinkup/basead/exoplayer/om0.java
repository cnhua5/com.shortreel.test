package com.thinkup.basead.exoplayer;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeoutException;

/* loaded from: classes7.dex */
public final class om0 {
    private final o m;
    private boolean mm;
    private boolean mn;
    private final onn n;
    private boolean n0;
    private boolean no;
    private final m o;
    private int o0;
    private Handler om;
    private int on;
    private Object oo;
    private long m0 = -9223372036854775807L;
    private boolean mo = true;

    public interface m {
        void o(int i, Object obj);
    }

    public interface o {
        void o(om0 om0Var);
    }

    public om0(o oVar, m mVar, onn onnVar, int i, Handler handler) {
        this.m = oVar;
        this.o = mVar;
        this.n = onnVar;
        this.om = handler;
        this.on = i;
    }

    private synchronized om0 n0() {
        com.thinkup.basead.exoplayer.mn.o.m(this.mm);
        this.no = true;
        o(false);
        return this;
    }

    public final m m() {
        return this.o;
    }

    public final boolean m0() {
        return this.mo;
    }

    public final synchronized boolean mm() {
        return this.no;
    }

    public final synchronized boolean mn() {
        boolean z;
        try {
            com.thinkup.basead.exoplayer.mn.o.m(this.mm);
            com.thinkup.basead.exoplayer.mn.o.m(this.om.getLooper().getThread() != Thread.currentThread());
            long jElapsedRealtime = 500;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() + 500;
            while (true) {
                z = this.n0;
                if (z || jElapsedRealtime <= 0) {
                    break;
                }
                wait(jElapsedRealtime);
                jElapsedRealtime = jElapsedRealtime2 - SystemClock.elapsedRealtime();
            }
            if (!z) {
                throw new TimeoutException("Message delivery time out");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mn;
    }

    public final om0 mo() {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mm);
        if (this.m0 == -9223372036854775807L) {
            com.thinkup.basead.exoplayer.mn.o.o(this.mo);
        }
        this.mm = true;
        this.m.o(this);
        return this;
    }

    public final int n() {
        return this.o0;
    }

    public final onn o() {
        return this.n;
    }

    public final Object o0() {
        return this.oo;
    }

    public final long om() {
        return this.m0;
    }

    public final int on() {
        return this.on;
    }

    public final Handler oo() {
        return this.om;
    }

    private om0 m(boolean z) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mm);
        this.mo = z;
        return this;
    }

    public final om0 o(int i) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mm);
        this.o0 = i;
        return this;
    }

    public final om0 o(@Nullable Object obj) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mm);
        this.oo = obj;
        return this;
    }

    private om0 o(Handler handler) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mm);
        this.om = handler;
        return this;
    }

    private om0 o(long j) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mm);
        this.m0 = j;
        return this;
    }

    private om0 o(int i, long j) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mm);
        com.thinkup.basead.exoplayer.mn.o.o(j != -9223372036854775807L);
        if (i >= 0 && (this.n.o() || i < this.n.m())) {
            this.on = i;
            this.m0 = j;
            return this;
        }
        throw new nn(this.n, i, j);
    }

    public final synchronized void o(boolean z) {
        this.mn = z | this.mn;
        this.n0 = true;
        notifyAll();
    }
}
