package com.thinkup.basead.exoplayer.mn;

import android.annotation.TargetApi;
import android.os.Trace;

/* loaded from: classes7.dex */
public final class onm {
    private onm() {
    }

    @TargetApi(18)
    private static void m(String str) {
        Trace.beginSection(str);
    }

    public static void o(String str) {
        if (m00.o >= 18) {
            Trace.beginSection(str);
        }
    }

    @TargetApi(18)
    private static void m() {
        Trace.endSection();
    }

    public static void o() {
        if (m00.o >= 18) {
            Trace.endSection();
        }
    }
}
