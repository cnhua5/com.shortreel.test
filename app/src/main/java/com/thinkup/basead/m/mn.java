package com.thinkup.basead.m;

import android.content.Context;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.o.om;

/* loaded from: classes7.dex */
public final class mn {
    private static volatile mn o;
    private Context m = o0n.m().on();
    private com.thinkup.core.common.ooo.o.n n = new com.thinkup.core.common.ooo.o.n(1, 50);
    private om.m o0 = new om.m(1);

    private mn() {
    }

    public static mn o() {
        if (o == null) {
            synchronized (m0.class) {
                try {
                    if (o == null) {
                        o = new mn();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    public final com.thinkup.core.common.ooo.o.n m() {
        return this.n;
    }

    public final om.m n() {
        return this.o0;
    }
}
