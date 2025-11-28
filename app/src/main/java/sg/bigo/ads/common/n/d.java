package sg.bigo.ads.common.n;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import sg.bigo.ads.common.utils.t;

/* loaded from: classes8.dex */
public final class d {
    public static List<sg.bigo.ads.common.n.a> a;
    private static HandlerThread b;
    private static b c;
    private static HandlerThread d;
    private static b e;
    private static HandlerThread f;
    private static b g;
    private static b h;
    private static b i;
    private static final WeakHashMap<Object, a> j = new WeakHashMap<>();
    private static boolean k = false;

    /* renamed from: sg.bigo.ads.common.n.d$1 */
    public static class AnonymousClass1 implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ Runnable b = null;
        final /* synthetic */ boolean c = false;
        final /* synthetic */ Looper d;

        /* renamed from: sg.bigo.ads.common.n.d$1$1 */
        public class RunnableC08081 implements Runnable {

            /* renamed from: sg.bigo.ads.common.n.d$1$1$1 */
            public class RunnableC08091 implements Runnable {
                public RunnableC08091() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    sg.bigo.ads.common.t.a.a(0, "ThreadManager", "这里使用了ThreadManager.post函数运行了一个超过30s的任务");
                }
            }

            public RunnableC08081() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                d.h.post(new Runnable() { // from class: sg.bigo.ads.common.n.d.1.1.1
                    public RunnableC08091() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        sg.bigo.ads.common.t.a.a(0, "ThreadManager", "这里使用了ThreadManager.post函数运行了一个超过30s的任务");
                    }
                });
            }
        }

        public AnonymousClass1(Runnable runnable, Looper looper) {
            runnable = runnable;
            looper = looper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RunnableC08081 runnableC08081 = d.i != null ? new Runnable() { // from class: sg.bigo.ads.common.n.d.1.1

                /* renamed from: sg.bigo.ads.common.n.d$1$1$1 */
                public class RunnableC08091 implements Runnable {
                    public RunnableC08091() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        sg.bigo.ads.common.t.a.a(0, "ThreadManager", "这里使用了ThreadManager.post函数运行了一个超过30s的任务");
                    }
                }

                public RunnableC08081() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    d.h.post(new Runnable() { // from class: sg.bigo.ads.common.n.d.1.1.1
                        public RunnableC08091() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            sg.bigo.ads.common.t.a.a(0, "ThreadManager", "这里使用了ThreadManager.post函数运行了一个超过30s的任务");
                        }
                    });
                }
            } : null;
            if (d.i != null) {
                d.i.postDelayed(runnableC08081, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            }
            synchronized (d.j) {
                d.j.remove(runnable);
            }
            if (d.k) {
                runnable.run();
            } else {
                try {
                    runnable.run();
                } catch (Throwable th) {
                    sg.bigo.ads.common.t.a.a(2, "ThreadManager", "An error occurred while running a task: \n" + Log.getStackTraceString(th));
                    List<sg.bigo.ads.common.n.a> list = d.a;
                    if (list != null) {
                        Iterator<sg.bigo.ads.common.n.a> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().a(th);
                        }
                    }
                }
            }
            if (d.i != null) {
                d.i.removeCallbacks(runnableC08081);
            }
            if (this.b != null) {
                if (this.c || looper == d.h.getLooper()) {
                    d.h.post(this.b);
                } else {
                    new Handler(looper).post(this.b);
                }
            }
        }
    }

    /* renamed from: sg.bigo.ads.common.n.d$2 */
    public static class AnonymousClass2 implements Runnable {
        final /* synthetic */ Runnable a = null;
        final /* synthetic */ boolean b = false;
        final /* synthetic */ Looper c;
        final /* synthetic */ Handler d;
        final /* synthetic */ Runnable e;

        /* renamed from: sg.bigo.ads.common.n.d$2$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass2.this.a.run();
                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                handler.post(runnable);
            }
        }

        /* renamed from: sg.bigo.ads.common.n.d$2$2 */
        public class RunnableC08102 implements Runnable {
            public RunnableC08102() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass2.this.a.run();
                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                handler.post(runnable);
            }
        }

        public AnonymousClass2(Looper looper, Handler handler, Runnable runnable) {
            looper = looper;
            handler = handler;
            runnable = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a == null) {
                runnable.run();
            } else if (this.b || looper == d.h.getLooper()) {
                d.h.post(new Runnable() { // from class: sg.bigo.ads.common.n.d.2.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass2.this.a.run();
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        handler.post(runnable);
                    }
                });
            } else {
                new Handler(looper).post(new Runnable() { // from class: sg.bigo.ads.common.n.d.2.2
                    public RunnableC08102() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass2.this.a.run();
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        handler.post(runnable);
                    }
                });
            }
        }
    }

    public static class a {
        final Runnable a;
        final Integer b;

        public a(Runnable runnable, Integer num) {
            this.a = runnable;
            this.b = num;
        }
    }

    static {
        t.a();
    }

    public static void a(int i2, Runnable runnable) {
        b(i2, runnable, 0L);
    }

    private static synchronized void b(int i2, Runnable runnable, long j2) {
        b bVar;
        if (runnable == null) {
            return;
        }
        try {
            if (h == null) {
                j();
            }
            if (i2 == 0) {
                if (b == null) {
                    g();
                }
                bVar = c;
            } else if (i2 == 1) {
                if (d == null) {
                    h();
                }
                bVar = e;
            } else if (i2 != 3) {
                bVar = h;
            } else {
                if (f == null) {
                    i();
                }
                bVar = g;
            }
            if (bVar == null) {
                return;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = h.getLooper();
            }
            AnonymousClass2 anonymousClass2 = new Runnable() { // from class: sg.bigo.ads.common.n.d.2
                final /* synthetic */ Runnable a = null;
                final /* synthetic */ boolean b = false;
                final /* synthetic */ Looper c;
                final /* synthetic */ Handler d;
                final /* synthetic */ Runnable e;

                /* renamed from: sg.bigo.ads.common.n.d$2$1 */
                public class AnonymousClass1 implements Runnable {
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass2.this.a.run();
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        handler.post(runnable);
                    }
                }

                /* renamed from: sg.bigo.ads.common.n.d$2$2 */
                public class RunnableC08102 implements Runnable {
                    public RunnableC08102() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass2.this.a.run();
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        handler.post(runnable);
                    }
                }

                public AnonymousClass2(Looper looperMyLooper2, Handler bVar2, Runnable runnable2) {
                    looper = looperMyLooper2;
                    handler = bVar2;
                    runnable = runnable2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a == null) {
                        runnable.run();
                    } else if (this.b || looper == d.h.getLooper()) {
                        d.h.post(new Runnable() { // from class: sg.bigo.ads.common.n.d.2.1
                            public AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass2.this.a.run();
                                AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                handler.post(runnable);
                            }
                        });
                    } else {
                        new Handler(looper).post(new Runnable() { // from class: sg.bigo.ads.common.n.d.2.2
                            public RunnableC08102() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass2.this.a.run();
                                AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                handler.post(runnable);
                            }
                        });
                    }
                }
            };
            WeakHashMap<Object, a> weakHashMap = j;
            synchronized (weakHashMap) {
                weakHashMap.put(runnable, new a(anonymousClass2, Integer.valueOf(i2)));
            }
            bVar2.postDelayed(anonymousClass2, j2);
        } catch (Throwable th) {
            throw th;
        }
    }

    private static synchronized void g() {
        if (b == null) {
            HandlerThread handlerThread = new HandlerThread("BGAd-Background", 10);
            b = handlerThread;
            handlerThread.start();
            c = new b("BGAd-Background", b.getLooper());
        }
    }

    private static synchronized void h() {
        if (d == null) {
            HandlerThread handlerThread = new HandlerThread("BGAd-Work", 5);
            d = handlerThread;
            handlerThread.start();
            e = new b("BGAd-Work", d.getLooper());
        }
    }

    private static synchronized void i() {
        if (f == null) {
            HandlerThread handlerThread = new HandlerThread("BGAd-Normal", 0);
            f = handlerThread;
            handlerThread.start();
            g = new b("BGAd-Normal", f.getLooper());
        }
    }

    private static synchronized void j() {
        if (h == null) {
            h = new b("BGAd-Background.Main + 38", Looper.getMainLooper());
        }
    }

    public static void a(int i2, Runnable runnable, long j2) {
        b(i2, runnable, j2);
    }

    public static void b(Runnable runnable) {
        if (b()) {
            runnable.run();
        } else {
            b(2, runnable, 0L);
        }
    }

    public static synchronized void a(Runnable runnable) {
        b bVar;
        if (runnable == null) {
            return;
        }
        try {
            WeakHashMap<Object, a> weakHashMap = j;
            a aVar = weakHashMap.get(runnable);
            if (aVar == null) {
                return;
            }
            Runnable runnable2 = aVar.a;
            if (runnable2 != null) {
                int iIntValue = aVar.b.intValue();
                if (iIntValue == 0) {
                    bVar = c;
                    if (bVar != null) {
                        bVar.removeCallbacks(runnable2);
                    }
                } else if (iIntValue == 1) {
                    bVar = e;
                    if (bVar != null) {
                        bVar.removeCallbacks(runnable2);
                    }
                } else if (iIntValue == 2) {
                    bVar = h;
                    if (bVar != null) {
                        bVar.removeCallbacks(runnable2);
                    }
                } else if (iIntValue == 3) {
                    bVar = g;
                    if (bVar != null) {
                        bVar.removeCallbacks(runnable2);
                    }
                } else if (iIntValue == 1024) {
                    runnable2.run();
                }
                synchronized (weakHashMap) {
                    weakHashMap.remove(runnable);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean b() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static synchronized void a(@NonNull sg.bigo.ads.common.n.a aVar) {
        try {
            if (a == null) {
                a = new ArrayList();
            }
            a.add(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean a() {
        return d == Thread.currentThread();
    }
}
