package com.thinkup.core.common.no.n;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public class om0 {
    public static final om0 n = new om0() { // from class: com.thinkup.core.common.no.n.om0.1
        @Override // com.thinkup.core.common.no.n.om0
        public final om0 o(long j) {
            return this;
        }

        @Override // com.thinkup.core.common.no.n.om0
        public final void on() {
        }

        @Override // com.thinkup.core.common.no.n.om0
        public final om0 o(long j, TimeUnit timeUnit) {
            return this;
        }
    };
    private long m;
    private boolean o;
    private long o0;

    private om0 m(long j, TimeUnit timeUnit) {
        if (j <= 0) {
            throw new IllegalArgumentException("duration <= 0: ".concat(String.valueOf(j)));
        }
        if (timeUnit != null) {
            return o(System.nanoTime() + timeUnit.toNanos(j));
        }
        throw new IllegalArgumentException("unit == null");
    }

    private static long o(long j, long j2) {
        return (j != 0 && (j2 == 0 || j < j2)) ? j : j2;
    }

    public boolean h_() {
        return this.o;
    }

    public long i_() {
        if (this.o) {
            return this.m;
        }
        throw new IllegalStateException("No deadline");
    }

    public om0 j_() {
        this.o0 = 0L;
        return this;
    }

    public long k_() {
        return this.o0;
    }

    public om0 om() {
        this.o = false;
        return this;
    }

    public void on() throws InterruptedIOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.o && this.m - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public om0 o(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: ".concat(String.valueOf(j)));
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.o0 = timeUnit.toNanos(j);
        return this;
    }

    public om0 o(long j) {
        this.o = true;
        this.m = j;
        return this;
    }

    private void o(Object obj) throws InterruptedException, InterruptedIOException {
        try {
            boolean zH_ = h_();
            long jK_ = k_();
            long jNanoTime = 0;
            if (!zH_ && jK_ == 0) {
                obj.wait();
                return;
            }
            long jNanoTime2 = System.nanoTime();
            if (zH_ && jK_ != 0) {
                jK_ = Math.min(jK_, i_() - jNanoTime2);
            } else if (zH_) {
                jK_ = i_() - jNanoTime2;
            }
            if (jK_ > 0) {
                long j = jK_ / 1000000;
                obj.wait(j, (int) (jK_ - (1000000 * j)));
                jNanoTime = System.nanoTime() - jNanoTime2;
            }
            if (jNanoTime >= jK_) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }
}
