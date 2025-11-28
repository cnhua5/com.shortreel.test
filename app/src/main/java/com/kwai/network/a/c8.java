package com.kwai.network.a;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes6.dex */
public class c8 extends ScheduledThreadPoolExecutor {
    public final ConcurrentHashMap<Runnable, Long> a;
    public long b;
    public int c;

    public c8(int i, ThreadFactory threadFactory) {
        super(i, threadFactory);
        this.a = new ConcurrentHashMap<>();
        this.b = 0L;
        this.c = 0;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        super.execute(runnable);
    }
}
