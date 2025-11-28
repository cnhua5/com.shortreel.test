package com.kwai.network.a;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public class w5 {
    public static long a = 0;
    public static long b = 0;
    public static long c = 0;
    public static long d = 0;
    public static long e = 0;
    public static long f = 0;
    public static boolean g = false;
    public static boolean h = false;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            a = iArr;
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Lifecycle.Event.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static /* synthetic */ void a(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        StringBuilder sb;
        long j;
        int i = a.a[event.ordinal()];
        if (i == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            a = jCurrentTimeMillis;
            long j2 = b;
            if (j2 <= 0) {
                return;
            }
            long j3 = jCurrentTimeMillis - j2;
            d = j3;
            f += j3;
            sb = new StringBuilder();
            sb.append("后台停留 ");
            j = d;
        } else {
            if (i != 2) {
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j4 = jCurrentTimeMillis2 - a;
            c = j4;
            e += j4;
            b = jCurrentTimeMillis2;
            sb = new StringBuilder();
            sb.append("前台停留 ");
            j = c;
        }
        sb.append(j);
        sb.append("ms, 累计前台 ");
        sb.append(e);
        sb.append("ms, 累计后台 ");
        sb.append(f);
        sb.append("ms");
        nd.a("AppUsageTracker", sb.toString());
    }

    public static void a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        if (!g) {
            try {
                ProcessLifecycleOwner.Companion companion = ProcessLifecycleOwner.INSTANCE;
                ProcessLifecycleOwner.class.getDeclaredMethod("get", null).invoke(null, null);
                z = true;
            } catch (Exception e2) {
                nd.b("AppUsageTracker", "ProcessLifecycleOwner not found", e2);
                z = false;
            }
            h = z;
            nd.a("AppUsageTracker", "androidx.lifecycle 库是否存在: " + h);
        }
        if (!h || g) {
            return;
        }
        try {
            ProcessLifecycleOwner.get().getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.kwai.network.a.o00ooƬo00ooญƬ
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    w5.a(lifecycleOwner, event);
                }
            });
            g = true;
            if (a == 0) {
                a = System.currentTimeMillis();
                nd.a("AppUsageTracker", "该app不是在启动时初始化我们的SDK，手动初始化进入前台时间");
            }
        } catch (Exception e3) {
            nd.b("AppUsageTracker", "init error", e3);
        }
    }
}
