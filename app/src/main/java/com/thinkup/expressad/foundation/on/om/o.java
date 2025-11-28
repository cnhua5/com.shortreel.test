package com.thinkup.expressad.foundation.on.om;

import android.net.TrafficStats;
import android.os.SystemClock;

/* loaded from: classes7.dex */
public final class o {
    private static long m;
    private static long n;
    private static long o;

    /* renamed from: com.thinkup.expressad.foundation.on.om.o$o, reason: collision with other inner class name */
    public static class C0574o {
        private static o o = new o(0);

        private C0574o() {
        }
    }

    private o() {
    }

    public static long m() {
        return m;
    }

    private synchronized void n() {
        if (o == 0) {
            o = SystemClock.elapsedRealtime();
            n = TrafficStats.getTotalRxBytes();
        }
    }

    public static o o() {
        return C0574o.o;
    }

    private synchronized void o0() {
        try {
            if (o != 0 && n != 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - o;
                if (jElapsedRealtime != 0) {
                    try {
                        if (TrafficStats.getTotalRxBytes() != -1) {
                            long totalRxBytes = ((TrafficStats.getTotalRxBytes() - n) * 1000) / jElapsedRealtime;
                            if (totalRxBytes == 0) {
                                m = 1L;
                            } else {
                                m = totalRxBytes;
                            }
                        } else {
                            m = 0L;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                oo();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void oo() {
        n = 0L;
        o = 0L;
    }

    public /* synthetic */ o(byte b) {
        this();
    }
}
