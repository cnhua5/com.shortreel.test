package com.kwai.network.a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public class k8 {
    public static final ExecutorService a;
    public static final Handler b;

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
        b = new Handler(Looper.getMainLooper());
    }

    public static void a(final Runnable runnable, long j) {
        b.postDelayed(new Runnable() { // from class: com.kwai.network.a.o000ơo000ࠦơ
            @Override // java.lang.Runnable
            public final void run() {
                k8.a.submit(runnable);
            }
        }, j);
    }

    public static boolean a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
