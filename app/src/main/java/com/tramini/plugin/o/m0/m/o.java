package com.tramini.plugin.o.m0.m;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class o {
    private static o o;
    private final ExecutorService m = new ThreadPoolExecutor(0, 50, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.tramini.plugin.o.m0.m.o.1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName("tramini_plugin");
            return threadNewThread;
        }
    });

    public static o o() {
        if (o == null) {
            o = new o();
        }
        return o;
    }

    public final void o(m mVar) {
        ExecutorService executorService = this.m;
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        this.m.execute(mVar);
    }

    public final void o(Runnable runnable) {
        o(runnable, 0L);
    }

    public final void o(final Runnable runnable, final long j) {
        if (runnable != null) {
            m mVar = new m() { // from class: com.tramini.plugin.o.m0.m.o.2
                @Override // com.tramini.plugin.o.m0.m.m
                public final void o() throws InterruptedException {
                    try {
                        long j2 = j;
                        if (j2 > 0) {
                            Thread.sleep(j2);
                        }
                    } catch (InterruptedException unused) {
                    }
                    runnable.run();
                }
            };
            mVar.o(Long.valueOf(System.currentTimeMillis() / 1000).intValue());
            o(mVar);
        }
    }
}
