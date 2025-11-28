package com.thinkup.core.common.o0m.o;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes7.dex */
public final class m0 {
    static volatile Executor m;
    static com.thinkup.core.common.o0m.o.o.n o = new o0();
    static int n = 4096;

    private m0() {
    }

    private static void o(int i) {
        if (i < 2048 || i > 65535) {
            return;
        }
        n = i;
    }

    public static void o(com.thinkup.core.common.o0m.o.o.n nVar) {
        o = nVar;
    }

    public static void o(Executor executor) {
        if (executor != null) {
            m = executor;
        }
    }

    public static Executor o() {
        if (m == null) {
            synchronized (m0.class) {
                try {
                    if (m == null) {
                        m = Executors.newCachedThreadPool();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }
}
