package com.kwai.network.a;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public class i8 {
    public static volatile Executor a;
    public static volatile ScheduledExecutorService b;

    public static void a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (b == null) {
            synchronized (i8.class) {
                try {
                    if (b == null) {
                        b = b8.a();
                    }
                } finally {
                }
            }
        }
        b.schedule(runnable, j, timeUnit);
    }

    public static void a(Runnable runnable) {
        if (a == null) {
            synchronized (i8.class) {
                try {
                    if (a == null) {
                        nd.a(b8.c, "forAsync");
                        a = b8.a("async", new a8());
                    }
                } finally {
                }
            }
        }
        a.execute(runnable);
    }
}
