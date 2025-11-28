package com.thinkup.expressad.foundation.m0;

import android.os.SystemClock;

/* loaded from: classes7.dex */
public final class no {
    private static final int o = 10;

    private no() {
    }

    public static final long o() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
            if (jCurrentTimeMillis > 0) {
                return (jCurrentTimeMillis / 10) * 10;
            }
        } catch (Exception unused) {
        }
        return 0L;
    }
}
