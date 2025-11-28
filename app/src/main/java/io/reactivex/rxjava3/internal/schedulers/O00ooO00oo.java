package io.reactivex.rxjava3.internal.schedulers;

import androidx.camera.view.AbstractC1783O0oooO0ooo;
import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.C1086oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O00ooO00oo extends AbstractC5888OOoOOOoO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final O0Oo0O0Oo0 f15561O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final O0Oo0O0Oo0 f15562O0O0oO0O0o;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final oOoOoOoO f15565O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static boolean f15566O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final oOooOoOooO f15567O0o0OO0o0O;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AtomicReference f15568O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ThreadFactory f15569oOOoooOOoo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final TimeUnit f15564O0Oo0O0Oo0 = TimeUnit.SECONDS;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final long f15563O0OOoO0OOo = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O00ooťO00ooӂť$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends O0OOoO0OOo {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public long f15570O00ooO00oo;

        public oOoOoOoO(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f15570O00ooO00oo = 0L;
        }

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public long m13893O0OOoO0OOo() {
            return this.f15570O00ooO00oo;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public void m13894O0Oo0O0Oo0(long j) {
            this.f15570O00ooO00oo = j;
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final ConcurrentLinkedQueue f15571O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final C1086oOooooOooo f15572O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final ScheduledExecutorService f15573O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final Future f15574O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final ThreadFactory f15575O0Oo0O0Oo0;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final long f15576oOOoooOOoo;

        public oOooOoOooO(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            oOooOoOooO oooooooooo;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.f15576oOOoooOOoo = nanos;
            this.f15571O000oO000o = new ConcurrentLinkedQueue();
            this.f15572O00ooO00oo = new C1086oOooooOooo();
            this.f15575O0Oo0O0Oo0 = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, O00ooO00oo.f15562O0O0oO0O0o);
                oooooooooo = this;
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(oooooooooo, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                oooooooooo = this;
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            oooooooooo.f15573O0O0oO0O0o = scheduledExecutorServiceNewScheduledThreadPool;
            oooooooooo.f15574O0OOoO0OOo = scheduledFutureScheduleWithFixedDelay;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static long m13895oOoOoOoO() {
            return System.nanoTime();
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static void m13896oOooOoOooO(ConcurrentLinkedQueue concurrentLinkedQueue, C1086oOooooOooo c1086oOooooOooo) {
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jM13895oOoOoOoO = m13895oOoOoOoO();
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                oOoOoOoO oooooooo = (oOoOoOoO) it.next();
                if (oooooooo.m13893O0OOoO0OOo() > jM13895oOoOoOoO) {
                    return;
                }
                if (concurrentLinkedQueue.remove(oooooooo)) {
                    c1086oOooooOooo.mo1519oOooOoOooO(oooooooo);
                }
            }
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void m13897O000oO000o() {
            this.f15572O00ooO00oo.dispose();
            Future future = this.f15574O0OOoO0OOo;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f15573O0O0oO0O0o;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public void m13898oOOoooOOoo(oOoOoOoO oooooooo) {
            oooooooo.m13894O0Oo0O0Oo0(m13895oOoOoOoO() + this.f15576oOOoooOOoo);
            this.f15571O000oO000o.offer(oooooooo);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public oOoOoOoO m13899oOooooOooo() {
            if (this.f15572O00ooO00oo.isDisposed()) {
                return O00ooO00oo.f15565O0OooO0Ooo;
            }
            while (!this.f15571O000oO000o.isEmpty()) {
                oOoOoOoO oooooooo = (oOoOoOoO) this.f15571O000oO000o.poll();
                if (oooooooo != null) {
                    return oooooooo;
                }
            }
            oOoOoOoO oooooooo2 = new oOoOoOoO(this.f15575O0Oo0O0Oo0);
            this.f15572O00ooO00oo.mo1518oOoOoOoO(oooooooo2);
            return oooooooo2;
        }

        @Override // java.lang.Runnable
        public void run() {
            m13896oOooOoOooO(this.f15571O000oO000o, this.f15572O00ooO00oo);
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class RunnableC5915oOooooOooo extends AbstractC5888OOoOOOoO.oOoOoOoO implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final oOooOoOooO f15577O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final oOoOoOoO f15578O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final AtomicBoolean f15579O0O0oO0O0o = new AtomicBoolean();

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final C1086oOooooOooo f15580oOOoooOOoo = new C1086oOooooOooo();

        public RunnableC5915oOooooOooo(oOooOoOooO oooooooooo) {
            this.f15577O000oO000o = oooooooooo;
            this.f15578O00ooO00oo = oooooooooo.m13899oOooooOooo();
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            if (this.f15579O0O0oO0O0o.compareAndSet(false, true)) {
                this.f15580oOOoooOOoo.dispose();
                if (O00ooO00oo.f15566O0o00O0o00) {
                    this.f15578O00ooO00oo.m13902oOooOoOooO(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.f15577O000oO000o.m13898oOOoooOOoo(this.f15578O00ooO00oo);
                }
            }
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return this.f15579O0O0oO0O0o.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15577O000oO000o.m13898oOOoooOOoo(this.f15578O00ooO00oo);
        }

        @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
        public p070OOOOoOOOOo.oOoOoOoO schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.f15580oOOoooOOoo.isDisposed() ? p091OOoOOOoO.oOoOoOoO.INSTANCE : this.f15578O00ooO00oo.m13902oOooOoOooO(runnable, j, timeUnit, this.f15580oOOoooOOoo);
        }
    }

    static {
        oOoOoOoO oooooooo = new oOoOoOoO(new O0Oo0O0Oo0("RxCachedThreadSchedulerShutdown"));
        f15565O0OooO0Ooo = oooooooo;
        oooooooo.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        O0Oo0O0Oo0 o0Oo0O0Oo0 = new O0Oo0O0Oo0("RxCachedThreadScheduler", iMax);
        f15561O00ooO00oo = o0Oo0O0Oo0;
        f15562O0O0oO0O0o = new O0Oo0O0Oo0("RxCachedWorkerPoolEvictor", iMax);
        f15566O0o00O0o00 = Boolean.getBoolean("rx3.io-scheduled-release");
        oOooOoOooO oooooooooo = new oOooOoOooO(0L, null, o0Oo0O0Oo0);
        f15567O0o0OO0o0O = oooooooooo;
        oooooooooo.m13897O000oO000o();
    }

    public O00ooO00oo() {
        this(f15561O00ooO00oo);
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public AbstractC5888OOoOOOoO.oOoOoOoO createWorker() {
        return new RunnableC5915oOooooOooo((oOooOoOooO) this.f15568O000oO000o.get());
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public void start() {
        oOooOoOooO oooooooooo = new oOooOoOooO(f15563O0OOoO0OOo, f15564O0Oo0O0Oo0, this.f15569oOOoooOOoo);
        if (AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.f15568O000oO000o, f15567O0o0OO0o0O, oooooooooo)) {
            return;
        }
        oooooooooo.m13897O000oO000o();
    }

    public O00ooO00oo(ThreadFactory threadFactory) {
        this.f15569oOOoooOOoo = threadFactory;
        this.f15568O000oO000o = new AtomicReference(f15567O0o0OO0o0O);
        start();
    }
}
