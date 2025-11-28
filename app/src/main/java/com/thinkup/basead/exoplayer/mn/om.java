package com.thinkup.basead.exoplayer.mn;

import android.os.SystemClock;

/* loaded from: classes7.dex */
public final class om {
    private boolean o;

    public final synchronized boolean m() {
        boolean z;
        z = this.o;
        this.o = false;
        return z;
    }

    public final synchronized void n() {
        while (!this.o) {
            wait();
        }
    }

    public final synchronized boolean o() {
        if (this.o) {
            return false;
        }
        this.o = true;
        notifyAll();
        return true;
    }

    private synchronized boolean o(long j) {
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = j + jElapsedRealtime;
        while (true) {
            z = this.o;
            if (z || jElapsedRealtime >= j2) {
                break;
            }
            wait(j2 - jElapsedRealtime);
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        return z;
    }
}
