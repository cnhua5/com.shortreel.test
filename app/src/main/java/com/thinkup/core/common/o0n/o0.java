package com.thinkup.core.common.o0n;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes7.dex */
public class o0 implements o {
    private static volatile o0 m = null;
    private static final String o = "TimeOutHandlerImpl";
    private final Handler o0 = com.thinkup.core.common.ooo.m.m.o().o(12);
    private final Handler n = new Handler(Looper.getMainLooper());

    private o0() {
    }

    public static o o() {
        if (m == null) {
            synchronized (o0.class) {
                try {
                    if (m == null) {
                        m = new o0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    @Override // com.thinkup.core.common.o0n.o
    public final void m(m mVar) {
        Handler handler = this.n;
        if (handler != null && mVar != null) {
            handler.removeCallbacks(mVar);
        }
        Handler handler2 = this.o0;
        if (handler2 == null || mVar == null) {
            return;
        }
        handler2.removeCallbacks(mVar);
    }

    private Handler o(boolean z) {
        return z ? this.n : this.o0;
    }

    @Override // com.thinkup.core.common.o0n.o
    public final void o(m mVar) {
        o(mVar, 3000L, true);
    }

    @Override // com.thinkup.core.common.o0n.o
    public final void o(m mVar, long j, boolean z) {
        Handler handlerO = o(z);
        if (handlerO == null) {
            return;
        }
        handlerO.postDelayed(mVar, j);
    }
}
