package io.reactivex.rxjava3.internal.schedulers;

import androidx.camera.view.AbstractC1783O0oooO0ooo;
import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.C1086oOooooOooo;
import p070OOOOoOOOOo.oOoOoOoO;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C5922O0oOOO0oOO extends AbstractC5888OOoOOOoO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final O0Oo0O0Oo0 f15603O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final ScheduledExecutorService f15604O0O0oO0O0o;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AtomicReference f15605O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ThreadFactory f15606oOOoooOOoo;

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oOOŲO0oOOࢲŲ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AbstractC5888OOoOOOoO.oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final C1086oOooooOooo f15607O000oO000o = new C1086oOooooOooo();

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public volatile boolean f15608O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final ScheduledExecutorService f15609oOOoooOOoo;

        public oOooOoOooO(ScheduledExecutorService scheduledExecutorService) {
            this.f15609oOOoooOOoo = scheduledExecutorService;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            if (this.f15608O00ooO00oo) {
                return;
            }
            this.f15608O00ooO00oo = true;
            this.f15607O000oO000o.dispose();
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return this.f15608O00ooO00oo;
        }

        @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
        public oOoOoOoO schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f15608O00ooO00oo) {
                return p091OOoOOOoO.oOoOoOoO.INSTANCE;
            }
            RunnableC5917O0o0OO0o0O runnableC5917O0o0OO0o0O = new RunnableC5917O0o0OO0o0O(p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable), this.f15607O000oO000o);
            this.f15607O000oO000o.mo1518oOoOoOoO(runnableC5917O0o0OO0o0O);
            try {
                runnableC5917O0o0OO0o0O.m13905oOooOoOooO(j <= 0 ? this.f15609oOOoooOOoo.submit((Callable) runnableC5917O0o0OO0o0O) : this.f15609oOOoooOOoo.schedule((Callable) runnableC5917O0o0OO0o0O, j, timeUnit));
                return runnableC5917O0o0OO0o0O;
            } catch (RejectedExecutionException e) {
                dispose();
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(e);
                return p091OOoOOOoO.oOoOoOoO.INSTANCE;
            }
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f15604O0O0oO0O0o = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f15603O00ooO00oo = new O0Oo0O0Oo0("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public C5922O0oOOO0oOO() {
        this(f15603O00ooO00oo);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static ScheduledExecutorService m13912oOooOoOooO(ThreadFactory threadFactory) {
        return AbstractC5918O0o0oO0o0o.m13906oOooOoOooO(threadFactory);
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public AbstractC5888OOoOOOoO.oOoOoOoO createWorker() {
        return new oOooOoOooO((ScheduledExecutorService) this.f15605O000oO000o.get());
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public oOoOoOoO scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        O0o00O0o00 o0o00O0o00 = new O0o00O0o00(p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable), true);
        try {
            o0o00O0o00.m13920oOooooOooo(j <= 0 ? ((ScheduledExecutorService) this.f15605O000oO000o.get()).submit(o0o00O0o00) : ((ScheduledExecutorService) this.f15605O000oO000o.get()).schedule(o0o00O0o00, j, timeUnit));
            return o0o00O0o00;
        } catch (RejectedExecutionException e) {
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(e);
            return p091OOoOOOoO.oOoOoOoO.INSTANCE;
        }
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public oOoOoOoO schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Runnable runnableM2820O0ooO0oo = p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable);
        if (j2 > 0) {
            RunnableC5916O0OooO0Ooo runnableC5916O0OooO0Ooo = new RunnableC5916O0OooO0Ooo(runnableM2820O0ooO0oo, true);
            try {
                runnableC5916O0OooO0Ooo.m13920oOooooOooo(((ScheduledExecutorService) this.f15605O000oO000o.get()).scheduleAtFixedRate(runnableC5916O0OooO0Ooo, j, j2, timeUnit));
                return runnableC5916O0OooO0Ooo;
            } catch (RejectedExecutionException e) {
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(e);
                return p091OOoOOOoO.oOoOoOoO.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f15605O000oO000o.get();
        O000oO000o o000oO000o = new O000oO000o(runnableM2820O0ooO0oo, scheduledExecutorService);
        try {
            o000oO000o.m13892oOooooOooo(j <= 0 ? scheduledExecutorService.submit(o000oO000o) : scheduledExecutorService.schedule(o000oO000o, j, timeUnit));
            return o000oO000o;
        } catch (RejectedExecutionException e2) {
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(e2);
            return p091OOoOOOoO.oOoOoOoO.INSTANCE;
        }
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public void start() {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorServiceM13912oOooOoOooO = null;
        do {
            scheduledExecutorService = (ScheduledExecutorService) this.f15605O000oO000o.get();
            if (scheduledExecutorService != f15604O0O0oO0O0o) {
                if (scheduledExecutorServiceM13912oOooOoOooO != null) {
                    scheduledExecutorServiceM13912oOooOoOooO.shutdown();
                    return;
                }
                return;
            } else if (scheduledExecutorServiceM13912oOooOoOooO == null) {
                scheduledExecutorServiceM13912oOooOoOooO = m13912oOooOoOooO(this.f15606oOOoooOOoo);
            }
        } while (!AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.f15605O000oO000o, scheduledExecutorService, scheduledExecutorServiceM13912oOooOoOooO));
    }

    public C5922O0oOOO0oOO(ThreadFactory threadFactory) {
        AtomicReference atomicReference = new AtomicReference();
        this.f15605O000oO000o = atomicReference;
        this.f15606oOOoooOOoo = threadFactory;
        atomicReference.lazySet(m13912oOooOoOooO(threadFactory));
    }
}
