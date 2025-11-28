package p153OooOOOooOO;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: OooOOɲOooOOҍɲ.OoOoOƓOoOoOಢƓ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class OoOoOOoOoO {

    /* renamed from: OooOOɲOooOOҍɲ.OoOoOƓOoOoOಢƓ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements ThreadFactory {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ AtomicLong f4550O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ String f4551oOOoooOOoo;

        /* renamed from: OooOOɲOooOOҍɲ.OoOoOƓOoOoOಢƓ$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public class C0062oOooOoOooO extends AbstractRunnableC1413oOOoooOOoo {

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final /* synthetic */ Runnable f4553oOOoooOOoo;

            public C0062oOooOoOooO(Runnable runnable) {
                this.f4553oOOoooOOoo = runnable;
            }

            @Override // p153OooOOOooOO.AbstractRunnableC1413oOOoooOOoo
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public void mo3904oOooOoOooO() {
                this.f4553oOOoooOOoo.run();
            }
        }

        public oOooOoOooO(String str, AtomicLong atomicLong) {
            this.f4551oOOoooOOoo = str;
            this.f4550O000oO000o = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C0062oOooOoOooO(runnable));
            threadNewThread.setName(this.f4551oOOoooOOoo + this.f4550O000oO000o.getAndIncrement());
            return threadNewThread;
        }
    }

    /* renamed from: OooOOɲOooOOҍɲ.OoOoOƓOoOoOಢƓ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C1401oOooooOooo extends AbstractRunnableC1413oOOoooOOoo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ ExecutorService f4554O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final /* synthetic */ long f4555O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final /* synthetic */ TimeUnit f4556O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ String f4557oOOoooOOoo;

        public C1401oOooooOooo(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
            this.f4557oOOoooOOoo = str;
            this.f4554O000oO000o = executorService;
            this.f4555O00ooO00oo = j;
            this.f4556O0O0oO0O0o = timeUnit;
        }

        @Override // p153OooOOOooOO.AbstractRunnableC1413oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public void mo3904oOooOoOooO() {
            try {
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Executing shutdown hook for " + this.f4557oOOoooOOoo);
                this.f4554O000oO000o.shutdown();
                if (this.f4554O000oO000o.awaitTermination(this.f4555O00ooO00oo, this.f4556O0O0oO0O0o)) {
                    return;
                }
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo(this.f4557oOOoooOOoo + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.f4554O000oO000o.shutdownNow();
            } catch (InterruptedException unused) {
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f4557oOOoooOOoo));
                this.f4554O000oO000o.shutdownNow();
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static ExecutorService m3899O000oO000o(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static ThreadFactory m3900oOOoooOOoo(String str) {
        return new oOooOoOooO(str, new AtomicLong(1L));
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static ExecutorService m3901oOoOoOoO(String str) {
        ExecutorService executorServiceM3899O000oO000o = m3899O000oO000o(m3900oOOoooOOoo(str), new ThreadPoolExecutor.DiscardPolicy());
        m3902oOooOoOooO(str, executorServiceM3899O000oO000o);
        return executorServiceM3899O000oO000o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m3902oOooOoOooO(String str, ExecutorService executorService) {
        m3903oOooooOooo(str, executorService, 2L, TimeUnit.SECONDS);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m3903oOooooOooo(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new C1401oOooooOooo(str, executorService, j, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }
}
