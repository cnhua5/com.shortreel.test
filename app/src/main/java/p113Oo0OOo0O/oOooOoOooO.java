package p113Oo0OOo0O;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Oo0O̩Oo0Oാ̩.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes6.dex */
public final class oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final int f3122O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final BlockingQueue f3123O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final ThreadFactory f3124O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final ThreadPoolExecutor f3125O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final int f3126oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int f3127oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static volatile Handler f3128oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean f3129oOooooOooo;

    /* renamed from: Oo0O̩Oo0Oാ̩.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final oOooOoOooO f3130oOooOoOooO = new oOooOoOooO();
    }

    /* renamed from: Oo0O̩Oo0Oാ̩.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public class ThreadFactoryC0032oOooOoOooO implements ThreadFactory {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final AtomicInteger f3131oOOoooOOoo = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new oOooooOooo(runnable, "base_thread_pool_" + this.f3131oOOoooOOoo.getAndIncrement());
        }
    }

    /* renamed from: Oo0O̩Oo0Oാ̩.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static class oOooooOooo extends Thread {
        public oOooooOooo(Runnable runnable, String str) throws SecurityException, IllegalArgumentException {
            super(runnable, str);
            if (oOooOoOooO.f3129oOooooOooo) {
                setPriority(5);
            } else {
                Process.setThreadPriority(10);
            }
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f3127oOoOoOoO = iAvailableProcessors;
        int iMax = Math.max(iAvailableProcessors * 2, 8);
        f3126oOOoooOOoo = iMax;
        int iMax2 = Math.max((iAvailableProcessors * 4) + 1, 16);
        f3122O000oO000o = iMax2;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(128);
        f3123O00ooO00oo = linkedBlockingQueue;
        ThreadFactoryC0032oOooOoOooO threadFactoryC0032oOooOoOooO = new ThreadFactoryC0032oOooOoOooO();
        f3124O0O0oO0O0o = threadFactoryC0032oOooOoOooO;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iMax, iMax2, 30L, TimeUnit.SECONDS, linkedBlockingQueue, threadFactoryC0032oOooOoOooO, new ThreadPoolExecutor.CallerRunsPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f3125O0OOoO0OOo = threadPoolExecutor;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Handler m2534oOoOoOoO() {
        if (f3128oOooOoOooO == null) {
            f3128oOooOoOooO = new Handler(Looper.getMainLooper());
        }
        return f3128oOooOoOooO;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static oOooOoOooO m2535oOooooOooo() {
        return oOoOoOoO.f3130oOooOoOooO;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m2536oOOoooOOoo(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            m2534oOoOoOoO().post(runnable);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m2537oOooOoOooO(Runnable runnable) {
        f3125O0OOoO0OOo.execute(runnable);
    }

    public oOooOoOooO() {
    }
}
