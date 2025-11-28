package p186o00o0o00o0;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: o00o0Ʃo00o0శƩ.OO0oOȶOO0oOګȶ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class OO0oOOO0oO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final int f16506O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final BlockingQueue f16507O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final ThreadFactoryC6205oOooooOooo f16508O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final RejectedExecutionHandler f16509O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final int f16510oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int f16511oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ExecutorService f16512oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final int f16513oOooooOooo;

    /* renamed from: o00o0Ʃo00o0శƩ.OO0oOȶOO0oOګȶ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            Executors.newCachedThreadPool().execute(runnable);
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.OO0oOȶOO0oOګȶ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class ThreadFactoryC6205oOooooOooo implements ThreadFactory {

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public static final AtomicInteger f16514O0O0oO0O0o = new AtomicInteger(1);

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final AtomicInteger f16515O000oO000o = new AtomicInteger(1);

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final String f16516O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final ThreadGroup f16517oOOoooOOoo;

        public ThreadFactoryC6205oOooooOooo(String str) {
            SecurityManager securityManager = System.getSecurityManager();
            this.f16517oOOoooOOoo = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.f16516O00ooO00oo = str + "-" + f16514O0O0oO0O0o.getAndIncrement() + "-Thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.f16517oOOoooOOoo, runnable, this.f16516O00ooO00oo + this.f16515O000oO000o.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f16513oOooooOooo = iAvailableProcessors;
        if (iAvailableProcessors <= 0) {
            iAvailableProcessors = 1;
        }
        f16511oOoOoOoO = iAvailableProcessors;
        int iMax = Math.max(2, Math.min(iAvailableProcessors - 1, 6));
        int i = iMax * 2;
        f16510oOOoooOOoo = i;
        int i2 = (iMax * 4) + 1;
        f16506O000oO000o = i2;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        f16507O00ooO00oo = linkedBlockingQueue;
        ThreadFactoryC6205oOooooOooo threadFactoryC6205oOooooOooo = new ThreadFactoryC6205oOooooOooo("TTDefaultExecutors");
        f16508O0O0oO0O0o = threadFactoryC6205oOooooOooo;
        oOooOoOooO oooooooooo = new oOooOoOooO();
        f16509O0OOoO0OOo = oooooooooo;
        OOOOOOOO oooooooo = new OOOOOOOO(i, i2, 30L, TimeUnit.SECONDS, linkedBlockingQueue, threadFactoryC6205oOooooOooo, oooooooooo);
        f16512oOooOoOooO = oooooooo;
        oooooooo.allowCoreThreadTimeOut(true);
    }
}
