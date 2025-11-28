package com.thinkup.basead.exoplayer.mn;

/* loaded from: classes7.dex */
public final class ono {
    private static final long m = 8589934592L;
    public static final long o = Long.MAX_VALUE;
    private long n;
    private long o0;
    private volatile long oo = -9223372036854775807L;

    public ono(long j) {
        n(j);
    }

    private long m() {
        return this.n;
    }

    private synchronized void n(long j) {
        o.m(this.oo == -9223372036854775807L);
        this.n = j;
    }

    private void o0() {
        this.oo = -9223372036854775807L;
    }

    private synchronized void oo() {
        while (this.oo == -9223372036854775807L) {
            wait();
        }
    }

    public final long o() {
        if (this.n == Long.MAX_VALUE) {
            return 0L;
        }
        if (this.oo == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.o0;
    }

    private static long o0(long j) {
        return (j * 1000000) / 90000;
    }

    public final long m(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.oo != -9223372036854775807L) {
            this.oo = j;
        } else {
            long j2 = this.n;
            if (j2 != Long.MAX_VALUE) {
                this.o0 = j2 - j;
            }
            synchronized (this) {
                this.oo = j;
                notifyAll();
            }
        }
        return j + this.o0;
    }

    public final long o(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.oo != -9223372036854775807L) {
            long j2 = (this.oo * 90000) / 1000000;
            long j3 = (4294967296L + j2) / m;
            long j4 = ((j3 - 1) * m) + j;
            j += j3 * m;
            if (Math.abs(j4 - j2) < Math.abs(j - j2)) {
                j = j4;
            }
        }
        return m((j * 1000000) / 90000);
    }

    private long n() {
        if (this.oo != -9223372036854775807L) {
            return this.oo + this.o0;
        }
        long j = this.n;
        if (j != Long.MAX_VALUE) {
            return j;
        }
        return -9223372036854775807L;
    }

    private static long oo(long j) {
        return (j * 90000) / 1000000;
    }
}
