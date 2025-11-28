package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@Deprecated
/* loaded from: classes6.dex */
public class b8 {
    public static final int a;
    public static final int b;
    public static String c;
    public static Map<String, WeakReference<ExecutorService>> d;
    public static Map<String, Integer> e;

    public interface a {
        @NonNull
        ExecutorService a();
    }

    public static class b implements a {
        @Override // com.kwai.network.a.b8.a
        @NonNull
        public ExecutorService a() {
            return new d8(b8.a("imageLoaderDistributor", e.CORE, 0), b8.a("imageLoaderDistributor", e.MAX, 10), b8.a("imageLoaderDistributor", e.KEEP_ALIVE, 60), TimeUnit.SECONDS, new SynchronousQueue(), new c(5, "uil-pool-d-"), new ThreadPoolExecutor.DiscardPolicy());
        }
    }

    public static class c implements ThreadFactory {
        public static final AtomicInteger e = new AtomicInteger(1);
        public final String c;
        public final int d;
        public final AtomicInteger b = new AtomicInteger(1);
        public final ThreadGroup a = Thread.currentThread().getThreadGroup();

        public c(int i, String str) {
            this.d = i;
            this.c = "ksad-" + str + e.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.a, runnable, this.c + this.b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            thread.setPriority(this.d);
            return thread;
        }
    }

    public static class d implements a {
        @Override // com.kwai.network.a.b8.a
        @NonNull
        public ExecutorService a() {
            return new d8(b8.a("ksImageLoaderTask", e.CORE, 3), b8.a("ksImageLoaderTask", e.MAX, 3), b8.a("ksImageLoaderTask", e.KEEP_ALIVE, 60), TimeUnit.SECONDS, new LinkedBlockingQueue(), new c(5, "uil-pool-"));
        }
    }

    public enum e {
        CORE,
        MAX,
        KEEP_ALIVE
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        a = iAvailableProcessors;
        b = iAvailableProcessors > 0 ? iAvailableProcessors + 4 : 9;
        c = "GlobalThreadPools";
        d = new ConcurrentHashMap();
        e = new ConcurrentHashMap();
    }

    @NonNull
    public static ExecutorService a(String str, @NonNull a aVar) {
        if (str == null) {
            return aVar.a();
        }
        WeakReference<ExecutorService> weakReference = d.get(str);
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get();
        }
        ExecutorService executorServiceA = aVar.a();
        d.put(str, new WeakReference<>(executorServiceA));
        return executorServiceA;
    }

    public static synchronized ExecutorService b() {
        nd.a(c, "forKsImageLoaderCachedImages");
        return a("ksImageLoaderTask", new d());
    }

    public static synchronized ExecutorService c() {
        nd.a(c, "forKsImageLoaderTask");
        return a("ksImageLoaderTask", new d());
    }

    public static /* synthetic */ int a(String str, e eVar, int i) {
        StringBuilder sb;
        String str2;
        int iOrdinal = eVar.ordinal();
        if (iOrdinal == 0) {
            sb = new StringBuilder();
            sb.append(str);
            str2 = "_core";
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    sb = new StringBuilder();
                    sb.append(str);
                    str2 = "_keep_alive";
                }
                return i;
            }
            sb = new StringBuilder();
            sb.append(str);
            str2 = "_max";
        }
        sb.append(str2);
        String string = sb.toString();
        if (e.containsKey(string) && e.get(string) != null) {
            return e.get(string).intValue();
        }
        return i;
    }

    public static ScheduledExecutorService a() {
        ExecutorService executorService;
        nd.a(c, "forAsyncSchedule");
        WeakReference<ExecutorService> weakReference = d.get("async-schedule");
        if (weakReference == null || weakReference.get() == null) {
            c8 c8Var = new c8(1, new c(5, "async-schedule"));
            d.put("async-schedule", new WeakReference<>(c8Var));
            executorService = c8Var;
        } else {
            executorService = weakReference.get();
        }
        return executorService instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorService : new c8(1, new c(5, "async-schedule"));
    }
}
