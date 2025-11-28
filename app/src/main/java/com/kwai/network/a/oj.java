package com.kwai.network.a;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class oj {
    public static final ConcurrentHashMap<String, b> a = new ConcurrentHashMap<>();

    public static class a {
        public static final Handler a = new Handler(Looper.getMainLooper());
        public static long b = Long.MAX_VALUE;
        public static final Runnable c = new RunnableC0336a();

        /* renamed from: com.kwai.network.a.oj$a$a, reason: collision with other inner class name */
        public static class RunnableC0336a implements Runnable {
            @Override // java.lang.Runnable
            public void run() {
                Iterator<Map.Entry<String, b>> it = oj.a.entrySet().iterator();
                long jUptimeMillis = SystemClock.uptimeMillis();
                long jMin = Long.MAX_VALUE;
                while (it.hasNext()) {
                    b value = it.next().getValue();
                    if (value != null) {
                        long j = value.b;
                        if (j != 0) {
                            if (j > jUptimeMillis) {
                                jMin = Math.min(jMin, j);
                            } else {
                                it.remove();
                            }
                        }
                    }
                }
                if (jMin != Long.MAX_VALUE) {
                    a.a.postAtTime(this, jMin);
                } else {
                    a.b = Long.MAX_VALUE;
                }
            }
        }

        public static void a(String str, long j) {
            b bVar = oj.a.get(str);
            if (bVar != null) {
                if (j < 0) {
                    bVar.b = 0L;
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis() + j + 1;
                bVar.b = jUptimeMillis;
                if (jUptimeMillis < b) {
                    Handler handler = a;
                    Runnable runnable = c;
                    handler.removeCallbacks(runnable);
                    long j2 = bVar.b;
                    b = j2;
                    handler.postAtTime(runnable, j2);
                }
            }
        }
    }

    public static class b {
        public final Object a;
        public long b;

        public b(Object obj) {
            this.a = obj;
        }
    }

    public static Object a(String str) {
        b bVar = a.get(str);
        if (bVar == null) {
            return null;
        }
        if (bVar.b == 0 || SystemClock.uptimeMillis() < bVar.b) {
            return bVar.a;
        }
        return null;
    }

    public static void a(String str, long j) {
        a.a(str, j);
    }

    public static void a(String str, Object obj) {
        a.put(str, new b(obj));
    }
}
