package p139OoOoOoOo;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: OoOoƒOoOoतƒ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes3.dex */
public final class oOooOoOooO implements ExecutorService {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final long f4017O000oO000o = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static volatile int f4018O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ExecutorService f4019oOOoooOOoo;

    /* renamed from: OoOoƒOoOoतƒ.oOooOęoOooOၑę$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo implements ThreadFactory {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final String f4024O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final O000oO000o f4025O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final boolean f4026O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final AtomicInteger f4027O0OOoO0OOo = new AtomicInteger();

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final ThreadFactory f4028oOOoooOOoo;

        /* renamed from: OoOoƒOoOoतƒ.oOooOęoOooOၑę$oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public class RunnableC0055oOooOoOooO implements Runnable {

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final /* synthetic */ Runnable f4030oOOoooOOoo;

            public RunnableC0055oOooOoOooO(Runnable runnable) {
                this.f4030oOOoooOOoo = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (oOOoooOOoo.this.f4026O0O0oO0O0o) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f4030oOOoooOOoo.run();
                } catch (Throwable th) {
                    oOOoooOOoo.this.f4025O00ooO00oo.mo3370oOooOoOooO(th);
                }
            }
        }

        public oOOoooOOoo(ThreadFactory threadFactory, String str, O000oO000o o000oO000o, boolean z) {
            this.f4028oOOoooOOoo = threadFactory;
            this.f4024O000oO000o = str;
            this.f4025O00ooO00oo = o000oO000o;
            this.f4026O0O0oO0O0o = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f4028oOOoooOOoo.newThread(new RunnableC0055oOooOoOooO(runnable));
            threadNewThread.setName("glide-" + this.f4024O000oO000o + "-thread-" + this.f4027O0OOoO0OOo.getAndIncrement());
            return threadNewThread;
        }
    }

    /* renamed from: OoOoƒOoOoतƒ.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements ThreadFactory {

        /* renamed from: OoOoƒOoOoतƒ.oOooOęoOooOၑę$oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public class C0056oOooOoOooO extends Thread {
            public C0056oOooOoOooO(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        public oOoOoOoO() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0056oOooOoOooO(runnable);
        }
    }

    /* renamed from: OoOoƒOoOoतƒ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1310oOooooOooo {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public String f4033O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public long f4034O0O0oO0O0o;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f4036oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final boolean f4037oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f4038oOooooOooo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public ThreadFactory f4035oOOoooOOoo = new oOoOoOoO();

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public O000oO000o f4032O000oO000o = O000oO000o.f4020oOOoooOOoo;

        public C1310oOooooOooo(boolean z) {
            this.f4037oOooOoOooO = z;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public C1310oOooooOooo m3371oOoOoOoO(int i) {
            this.f4038oOooooOooo = i;
            this.f4036oOoOoOoO = i;
            return this;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOooOoOooO m3372oOooOoOooO() {
            if (TextUtils.isEmpty(this.f4033O00ooO00oo)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f4033O00ooO00oo);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f4038oOooooOooo, this.f4036oOoOoOoO, this.f4034O0O0oO0O0o, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new oOOoooOOoo(this.f4035oOOoooOOoo, this.f4033O00ooO00oo, this.f4032O000oO000o, this.f4037oOooOoOooO));
            if (this.f4034O0O0oO0O0o != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new oOooOoOooO(threadPoolExecutor);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public C1310oOooooOooo m3373oOooooOooo(String str) {
            this.f4033O00ooO00oo = str;
            return this;
        }
    }

    public oOooOoOooO(ExecutorService executorService) {
        this.f4019oOOoooOOoo = executorService;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static C1310oOooooOooo m3361O000oO000o() {
        return new C1310oOooooOooo(true).m3371oOoOoOoO(1).m3373oOooooOooo("disk-cache");
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static oOooOoOooO m3362O00ooO00oo() {
        return m3361O000oO000o().m3372oOooOoOooO();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static C1310oOooooOooo m3363O0O0oO0O0o() {
        return new C1310oOooooOooo(false).m3371oOoOoOoO(m3369oOooooOooo()).m3373oOooooOooo("source");
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static oOooOoOooO m3364O0OOoO0OOo() {
        return m3363O0O0oO0O0o().m3372oOooOoOooO();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static oOooOoOooO m3365O0Oo0O0Oo0() {
        return new oOooOoOooO(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f4017O000oO000o, TimeUnit.MILLISECONDS, new SynchronousQueue(), new oOOoooOOoo(new oOoOoOoO(), "source-unlimited", O000oO000o.f4020oOOoooOOoo, false)));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOooOoOooO m3366oOOoooOOoo() {
        return m3367oOoOoOoO().m3372oOooOoOooO();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static C1310oOooooOooo m3367oOoOoOoO() {
        return new C1310oOooooOooo(true).m3371oOoOoOoO(m3368oOooOoOooO()).m3373oOooooOooo("animation");
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m3368oOooOoOooO() {
        return m3369oOooooOooo() >= 4 ? 2 : 1;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m3369oOooooOooo() {
        if (f4018O00ooO00oo == 0) {
            f4018O00ooO00oo = Math.min(4, AbstractC1311oOooooOooo.m3374oOooOoOooO());
        }
        return f4018O00ooO00oo;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f4019oOOoooOOoo.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f4019oOOoooOOoo.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f4019oOOoooOOoo.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f4019oOOoooOOoo.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f4019oOOoooOOoo.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f4019oOOoooOOoo.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f4019oOOoooOOoo.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        return this.f4019oOOoooOOoo.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f4019oOOoooOOoo.submit(runnable);
    }

    public String toString() {
        return this.f4019oOOoooOOoo.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.f4019oOOoooOOoo.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.f4019oOOoooOOoo.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f4019oOOoooOOoo.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f4019oOOoooOOoo.submit(callable);
    }

    /* renamed from: OoOoƒOoOoतƒ.oOooOęoOooOၑę$O000oŠO000o͗Š, reason: invalid class name */
    public interface O000oO000o {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final O000oO000o f4020oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static final O000oO000o f4021oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final O000oO000o f4022oOooOoOooO = new C0054oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static final O000oO000o f4023oOooooOooo;

        /* renamed from: OoOoƒOoOoतƒ.oOooOęoOooOၑę$O000oŠO000o͗Š$oOoOŞoOoO๓Ş, reason: invalid class name */
        public class oOoOoOoO implements O000oO000o {
            @Override // p139OoOoOoOo.oOooOoOooO.O000oO000o
            /* renamed from: oOooOęoOooOၑę */
            public void mo3370oOooOoOooO(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        /* renamed from: OoOoƒOoOoतƒ.oOooOęoOooOၑę$O000oŠO000o͗Š$oOoooĚoOoooюĚ, reason: invalid class name */
        public class oOooooOooo implements O000oO000o {
            @Override // p139OoOoOoOo.oOooOoOooO.O000oO000o
            /* renamed from: oOooOęoOooOၑę */
            public void mo3370oOooOoOooO(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        static {
            oOooooOooo oooooooooo = new oOooooOooo();
            f4023oOooooOooo = oooooooooo;
            f4021oOoOoOoO = new oOoOoOoO();
            f4020oOOoooOOoo = oooooooooo;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo3370oOooOoOooO(Throwable th);

        /* renamed from: OoOoƒOoOoतƒ.oOooOęoOooOၑę$O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public class C0054oOooOoOooO implements O000oO000o {
            @Override // p139OoOoOoOo.oOooOoOooO.O000oO000o
            /* renamed from: oOooOęoOooOၑę */
            public void mo3370oOooOoOooO(Throwable th) {
            }
        }
    }
}
