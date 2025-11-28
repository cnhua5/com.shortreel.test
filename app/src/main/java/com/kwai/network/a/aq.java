package com.kwai.network.a;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public class aq {
    public static final ExecutorService a;

    static {
        ExecutorService executorServiceNewFixedThreadPool;
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 5L, TimeUnit.MINUTES, new LinkedBlockingQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            executorServiceNewFixedThreadPool = threadPoolExecutor;
        } catch (Throwable unused) {
            executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(4);
        }
        a = executorServiceNewFixedThreadPool;
    }
}
