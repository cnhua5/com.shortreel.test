package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.C1086oOooooOooo;
import p091OOoOOOoO.EnumC1125oOooooOooo;
import p091OOoOOOoO.O000oO000o;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes8.dex */
public final class oOOoooOOoo extends AbstractC5888OOoOOOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean f15624O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Executor f15625O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean f15626oOOoooOOoo;

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.oOOooşoOOooವş$oOOooşoOOooವş, reason: invalid class name and collision with other inner class name */
    public static final class C0669oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final AbstractC5888OOoOOOoO f15627oOooOoOooO = p080OOOoOOOo.oOooOoOooO.m1616O000oO000o();
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public final class oOooOoOooO implements Runnable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final RunnableC5926oOooooOooo f15639oOOoooOOoo;

        public oOooOoOooO(RunnableC5926oOooooOooo runnableC5926oOooooOooo) {
            this.f15639oOOoooOOoo = runnableC5926oOooooOooo;
        }

        @Override // java.lang.Runnable
        public void run() {
            RunnableC5926oOooooOooo runnableC5926oOooooOooo = this.f15639oOOoooOOoo;
            runnableC5926oOooooOooo.direct.m1889oOooOoOooO(oOOoooOOoo.this.scheduleDirect(runnableC5926oOooooOooo));
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class RunnableC5926oOooooOooo extends AtomicReference implements Runnable, p070OOOOoOOOOo.oOoOoOoO {
        private static final long serialVersionUID = -4101336210206799084L;
        final O000oO000o direct;
        final O000oO000o timed;

        public RunnableC5926oOooooOooo(Runnable runnable) {
            super(runnable);
            this.timed = new O000oO000o();
            this.direct = new O000oO000o();
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            if (getAndSet(null) != null) {
                this.timed.dispose();
                this.direct.dispose();
            }
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = (Runnable) get();
            if (runnable != null) {
                try {
                    try {
                        runnable.run();
                        lazySet(null);
                        O000oO000o o000oO000o = this.timed;
                        EnumC1125oOooooOooo enumC1125oOooooOooo = EnumC1125oOooooOooo.DISPOSED;
                        o000oO000o.lazySet(enumC1125oOooooOooo);
                        this.direct.lazySet(enumC1125oOooooOooo);
                    } catch (Throwable th) {
                        lazySet(null);
                        this.timed.lazySet(EnumC1125oOooooOooo.DISPOSED);
                        this.direct.lazySet(EnumC1125oOooooOooo.DISPOSED);
                        throw th;
                    }
                } catch (Throwable th2) {
                    p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th2);
                    throw th2;
                }
            }
        }
    }

    public oOOoooOOoo(Executor executor, boolean z, boolean z2) {
        this.f15625O00ooO00oo = executor;
        this.f15626oOOoooOOoo = z;
        this.f15624O000oO000o = z2;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public AbstractC5888OOoOOOoO.oOoOoOoO createWorker() {
        return new oOoOoOoO(this.f15625O00ooO00oo, this.f15626oOOoooOOoo, this.f15624O000oO000o);
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public p070OOOOoOOOOo.oOoOoOoO scheduleDirect(Runnable runnable) {
        Runnable runnableM2820O0ooO0oo = p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable);
        try {
            if (this.f15625O00ooO00oo instanceof ExecutorService) {
                O0o00O0o00 o0o00O0o00 = new O0o00O0o00(runnableM2820O0ooO0oo, this.f15626oOOoooOOoo);
                o0o00O0o00.m13920oOooooOooo(((ExecutorService) this.f15625O00ooO00oo).submit(o0o00O0o00));
                return o0o00O0o00;
            }
            if (this.f15626oOOoooOOoo) {
                oOoOoOoO.RunnableC5925oOooooOooo runnableC5925oOooooOooo = new oOoOoOoO.RunnableC5925oOooooOooo(runnableM2820O0ooO0oo, null);
                this.f15625O00ooO00oo.execute(runnableC5925oOooooOooo);
                return runnableC5925oOooooOooo;
            }
            oOoOoOoO.oOooOoOooO oooooooooo = new oOoOoOoO.oOooOoOooO(runnableM2820O0ooO0oo);
            this.f15625O00ooO00oo.execute(oooooooooo);
            return oooooooooo;
        } catch (RejectedExecutionException e) {
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(e);
            return p091OOoOOOoO.oOoOoOoO.INSTANCE;
        }
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public p070OOOOoOOOOo.oOoOoOoO schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        if (!(this.f15625O00ooO00oo instanceof ScheduledExecutorService)) {
            return super.schedulePeriodicallyDirect(runnable, j, j2, timeUnit);
        }
        try {
            RunnableC5916O0OooO0Ooo runnableC5916O0OooO0Ooo = new RunnableC5916O0OooO0Ooo(p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable), this.f15626oOOoooOOoo);
            runnableC5916O0OooO0Ooo.m13920oOooooOooo(((ScheduledExecutorService) this.f15625O00ooO00oo).scheduleAtFixedRate(runnableC5916O0OooO0Ooo, j, j2, timeUnit));
            return runnableC5916O0OooO0Ooo;
        } catch (RejectedExecutionException e) {
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(e);
            return p091OOoOOOoO.oOoOoOoO.INSTANCE;
        }
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public p070OOOOoOOOOo.oOoOoOoO scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        Runnable runnableM2820O0ooO0oo = p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable);
        if (this.f15625O00ooO00oo instanceof ScheduledExecutorService) {
            try {
                O0o00O0o00 o0o00O0o00 = new O0o00O0o00(runnableM2820O0ooO0oo, this.f15626oOOoooOOoo);
                o0o00O0o00.m13920oOooooOooo(((ScheduledExecutorService) this.f15625O00ooO00oo).schedule(o0o00O0o00, j, timeUnit));
                return o0o00O0o00;
            } catch (RejectedExecutionException e) {
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(e);
                return p091OOoOOOoO.oOoOoOoO.INSTANCE;
            }
        }
        RunnableC5926oOooooOooo runnableC5926oOooooOooo = new RunnableC5926oOooooOooo(runnableM2820O0ooO0oo);
        runnableC5926oOooooOooo.timed.m1889oOooOoOooO(C0669oOOoooOOoo.f15627oOooOoOooO.scheduleDirect(new oOooOoOooO(runnableC5926oOooooOooo), j, timeUnit));
        return runnableC5926oOooooOooo;
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.oOOooşoOOooವş$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends AbstractC5888OOoOOOoO.oOoOoOoO implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final boolean f15628O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final Executor f15629O00ooO00oo;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public volatile boolean f15631O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final boolean f15634oOOoooOOoo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final AtomicInteger f15632O0Oo0O0Oo0 = new AtomicInteger();

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final C1086oOooooOooo f15633O0OooO0Ooo = new C1086oOooooOooo();

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final p104Oo00Oo00.oOooOoOooO f15630O0O0oO0O0o = new p104Oo00Oo00.oOooOoOooO();

        /* renamed from: io.reactivex.rxjava3.internal.schedulers.oOOooşoOOooವş$oOoOŞoOoO๓Ş$oOoOŞoOoO๓Ş, reason: invalid class name and collision with other inner class name */
        public final class RunnableC0670oOoOoOoO implements Runnable {

            /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
            public final Runnable f15635O000oO000o;

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final O000oO000o f15637oOOoooOOoo;

            public RunnableC0670oOoOoOoO(O000oO000o o000oO000o, Runnable runnable) {
                this.f15637oOOoooOOoo = o000oO000o;
                this.f15635O000oO000o = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f15637oOOoooOOoo.m1889oOooOoOooO(oOoOoOoO.this.schedule(this.f15635O000oO000o));
            }
        }

        /* renamed from: io.reactivex.rxjava3.internal.schedulers.oOOooşoOOooವş$oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
        public static final class oOooOoOooO extends AtomicBoolean implements Runnable, p070OOOOoOOOOo.oOoOoOoO {
            private static final long serialVersionUID = -2421395018820541164L;
            final Runnable actual;

            public oOooOoOooO(Runnable runnable) {
                this.actual = runnable;
            }

            @Override // p070OOOOoOOOOo.oOoOoOoO
            public void dispose() {
                lazySet(true);
            }

            @Override // p070OOOOoOOOOo.oOoOoOoO
            public boolean isDisposed() {
                return get();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.actual.run();
                } finally {
                }
            }
        }

        /* renamed from: io.reactivex.rxjava3.internal.schedulers.oOOooşoOOooವş$oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
        public static final class RunnableC5925oOooooOooo extends AtomicInteger implements Runnable, p070OOOOoOOOOo.oOoOoOoO {
            private static final long serialVersionUID = -3603436687413320876L;
            final Runnable run;
            final p070OOOOoOOOOo.oOOoooOOoo tasks;
            volatile Thread thread;

            public RunnableC5925oOooooOooo(Runnable runnable, p070OOOOoOOOOo.oOOoooOOoo oooooooooo) {
                this.run = runnable;
                this.tasks = oooooooooo;
            }

            @Override // p070OOOOoOOOOo.oOoOoOoO
            public void dispose() {
                while (true) {
                    int i = get();
                    if (i >= 2) {
                        return;
                    }
                    if (i == 0) {
                        if (compareAndSet(0, 4)) {
                            m13918oOooOoOooO();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.thread;
                        if (thread != null) {
                            thread.interrupt();
                            this.thread = null;
                        }
                        set(4);
                        m13918oOooOoOooO();
                        return;
                    }
                }
            }

            @Override // p070OOOOoOOOOo.oOoOoOoO
            public boolean isDisposed() {
                return get() >= 2;
            }

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public void m13918oOooOoOooO() {
                p070OOOOoOOOOo.oOOoooOOoo oooooooooo = this.tasks;
                if (oooooooooo != null) {
                    oooooooooo.mo1520oOooooOooo(this);
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.thread = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.thread = null;
                        return;
                    }
                    try {
                        this.run.run();
                        this.thread = null;
                        if (compareAndSet(1, 2)) {
                            m13918oOooOoOooO();
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th) {
                        try {
                            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
                            throw th;
                        } catch (Throwable th2) {
                            this.thread = null;
                            if (compareAndSet(1, 2)) {
                                m13918oOooOoOooO();
                            } else {
                                while (get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            }
                            throw th2;
                        }
                    }
                }
            }
        }

        public oOoOoOoO(Executor executor, boolean z, boolean z2) {
            this.f15629O00ooO00oo = executor;
            this.f15634oOOoooOOoo = z;
            this.f15628O000oO000o = z2;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            if (this.f15631O0OOoO0OOo) {
                return;
            }
            this.f15631O0OOoO0OOo = true;
            this.f15633O0OooO0Ooo.dispose();
            if (this.f15632O0Oo0O0Oo0.getAndIncrement() == 0) {
                this.f15630O0O0oO0O0o.clear();
            }
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return this.f15631O0OOoO0OOo;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m13916oOooOoOooO() {
            p104Oo00Oo00.oOooOoOooO oooooooooo = this.f15630O0O0oO0O0o;
            int iAddAndGet = 1;
            while (!this.f15631O0OOoO0OOo) {
                do {
                    Runnable runnable = (Runnable) oooooooooo.poll();
                    if (runnable != null) {
                        runnable.run();
                    } else if (this.f15631O0OOoO0OOo) {
                        oooooooooo.clear();
                        return;
                    } else {
                        iAddAndGet = this.f15632O0Oo0O0Oo0.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } while (!this.f15631O0OOoO0OOo);
                oooooooooo.clear();
                return;
            }
            oooooooooo.clear();
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m13917oOooooOooo() {
            p104Oo00Oo00.oOooOoOooO oooooooooo = this.f15630O0O0oO0O0o;
            if (this.f15631O0OOoO0OOo) {
                oooooooooo.clear();
                return;
            }
            ((Runnable) oooooooooo.poll()).run();
            if (this.f15631O0OOoO0OOo) {
                oooooooooo.clear();
            } else if (this.f15632O0Oo0O0Oo0.decrementAndGet() != 0) {
                this.f15629O00ooO00oo.execute(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f15628O000oO000o) {
                m13917oOooooOooo();
            } else {
                m13916oOooOoOooO();
            }
        }

        @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
        public p070OOOOoOOOOo.oOoOoOoO schedule(Runnable runnable) {
            p070OOOOoOOOOo.oOoOoOoO oooooooooo;
            if (this.f15631O0OOoO0OOo) {
                return p091OOoOOOoO.oOoOoOoO.INSTANCE;
            }
            Runnable runnableM2820O0ooO0oo = p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable);
            if (this.f15634oOOoooOOoo) {
                oooooooooo = new RunnableC5925oOooooOooo(runnableM2820O0ooO0oo, this.f15633O0OooO0Ooo);
                this.f15633O0OooO0Ooo.mo1518oOoOoOoO(oooooooooo);
            } else {
                oooooooooo = new oOooOoOooO(runnableM2820O0ooO0oo);
            }
            this.f15630O0O0oO0O0o.offer(oooooooooo);
            if (this.f15632O0Oo0O0Oo0.getAndIncrement() != 0) {
                return oooooooooo;
            }
            try {
                this.f15629O00ooO00oo.execute(this);
                return oooooooooo;
            } catch (RejectedExecutionException e) {
                this.f15631O0OOoO0OOo = true;
                this.f15630O0O0oO0O0o.clear();
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(e);
                return p091OOoOOOoO.oOoOoOoO.INSTANCE;
            }
        }

        @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
        public p070OOOOoOOOOo.oOoOoOoO schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (j <= 0) {
                return schedule(runnable);
            }
            if (this.f15631O0OOoO0OOo) {
                return p091OOoOOOoO.oOoOoOoO.INSTANCE;
            }
            O000oO000o o000oO000o = new O000oO000o();
            O000oO000o o000oO000o2 = new O000oO000o(o000oO000o);
            RunnableC5917O0o0OO0o0O runnableC5917O0o0OO0o0O = new RunnableC5917O0o0OO0o0O(new RunnableC0670oOoOoOoO(o000oO000o2, p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable)), this.f15633O0OooO0Ooo, this.f15634oOOoooOOoo);
            this.f15633O0OooO0Ooo.mo1518oOoOoOoO(runnableC5917O0o0OO0o0O);
            Executor executor = this.f15629O00ooO00oo;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    runnableC5917O0o0OO0o0O.m13905oOooOoOooO(((ScheduledExecutorService) executor).schedule((Callable) runnableC5917O0o0OO0o0O, j, timeUnit));
                } catch (RejectedExecutionException e) {
                    this.f15631O0OOoO0OOo = true;
                    p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(e);
                    return p091OOoOOOoO.oOoOoOoO.INSTANCE;
                }
            } else {
                runnableC5917O0o0OO0o0O.m13905oOooOoOooO(new io.reactivex.rxjava3.internal.schedulers.oOoOoOoO(C0669oOOoooOOoo.f15627oOooOoOooO.scheduleDirect(runnableC5917O0o0OO0o0O, j, timeUnit)));
            }
            o000oO000o.m1889oOooOoOooO(runnableC5917O0o0OO0o0O);
            return o000oO000o2;
        }
    }
}
