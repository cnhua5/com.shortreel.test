package io.reactivex.rxjava3.core;

import io.reactivex.rxjava3.internal.schedulers.C5919O0oO0O0oO0;
import io.reactivex.rxjava3.internal.schedulers.O0OOoO0OOo;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p091OOoOOOoO.O000oO000o;

/* renamed from: io.reactivex.rxjava3.core.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC5888OOoOOOoO {
    static boolean IS_DRIFT_USE_NANOTIME = Boolean.getBoolean("rx3.scheduler.use-nanotime");
    static final long CLOCK_DRIFT_TOLERANCE_NANOSECONDS = computeClockDrift(Long.getLong("rx3.scheduler.drift-tolerance", 15).longValue(), System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes"));

    /* renamed from: io.reactivex.rxjava3.core.OOoOŽOOoOࣗŽ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static abstract class oOoOoOoO implements p070OOOOoOOOOo.oOoOoOoO {

        /* renamed from: io.reactivex.rxjava3.core.OOoOŽOOoOࣗŽ$oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
        public final class oOooOoOooO implements Runnable {

            /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
            public final O000oO000o f15460O000oO000o;

            /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
            public final long f15461O00ooO00oo;

            /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
            public long f15462O0O0oO0O0o;

            /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
            public long f15463O0OOoO0OOo;

            /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
            public long f15464O0Oo0O0Oo0;

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final Runnable f15466oOOoooOOoo;

            public oOooOoOooO(long j, Runnable runnable, long j2, O000oO000o o000oO000o, long j3) {
                this.f15466oOOoooOOoo = runnable;
                this.f15460O000oO000o = o000oO000o;
                this.f15461O00ooO00oo = j3;
                this.f15463O0OOoO0OOo = j2;
                this.f15464O0Oo0O0Oo0 = j;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    r12 = this;
                    java.lang.Runnable r0 = r12.f15466oOOoooOOoo
                    r0.run()
                    OOoOΏOOoOဤΏ.O000oŠO000o͗Š r0 = r12.f15460O000oO000o
                    boolean r0 = r0.isDisposed()
                    if (r0 != 0) goto L51
                    io.reactivex.rxjava3.core.OOoOŽOOoOࣗŽ$oOoOŞoOoO๓Ş r0 = io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO.this
                    java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
                    long r2 = r0.now(r1)
                    long r4 = io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.CLOCK_DRIFT_TOLERANCE_NANOSECONDS
                    long r6 = r2 + r4
                    long r8 = r12.f15463O0OOoO0OOo
                    int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    r6 = 1
                    if (r0 < 0) goto L34
                    long r10 = r12.f15461O00ooO00oo
                    long r8 = r8 + r10
                    long r8 = r8 + r4
                    int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                    if (r0 < 0) goto L2a
                    goto L34
                L2a:
                    long r4 = r12.f15464O0Oo0O0Oo0
                    long r8 = r12.f15462O0O0oO0O0o
                    long r8 = r8 + r6
                    r12.f15462O0O0oO0O0o = r8
                    long r8 = r8 * r10
                    long r4 = r4 + r8
                    goto L43
                L34:
                    long r4 = r12.f15461O00ooO00oo
                    long r8 = r2 + r4
                    long r10 = r12.f15462O0O0oO0O0o
                    long r10 = r10 + r6
                    r12.f15462O0O0oO0O0o = r10
                    long r4 = r4 * r10
                    long r4 = r8 - r4
                    r12.f15464O0Oo0O0Oo0 = r4
                    r4 = r8
                L43:
                    r12.f15463O0OOoO0OOo = r2
                    long r4 = r4 - r2
                    OOoOΏOOoOဤΏ.O000oŠO000o͗Š r0 = r12.f15460O000oO000o
                    io.reactivex.rxjava3.core.OOoOŽOOoOࣗŽ$oOoOŞoOoO๓Ş r2 = io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO.this
                    OOOOoΊOOOOoඋΊ.oOoOŞoOoO๓Ş r1 = r2.schedule(r12, r4, r1)
                    r0.m1889oOooOoOooO(r1)
                L51:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO.oOooOoOooO.run():void");
            }
        }

        public long now(TimeUnit timeUnit) {
            return AbstractC5888OOoOOOoO.computeNow(timeUnit);
        }

        public p070OOOOoOOOOo.oOoOoOoO schedule(Runnable runnable) {
            return schedule(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract p070OOOOoOOOOo.oOoOoOoO schedule(Runnable runnable, long j, TimeUnit timeUnit);

        public p070OOOOoOOOOo.oOoOoOoO schedulePeriodically(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            O000oO000o o000oO000o = new O000oO000o();
            O000oO000o o000oO000o2 = new O000oO000o(o000oO000o);
            Runnable runnableM2820O0ooO0oo = p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable);
            long nanos = timeUnit.toNanos(j2);
            long jNow = now(TimeUnit.NANOSECONDS);
            p070OOOOoOOOOo.oOoOoOoO ooooooooSchedule = schedule(new oOooOoOooO(jNow + timeUnit.toNanos(j), runnableM2820O0ooO0oo, jNow, o000oO000o2, nanos), j, timeUnit);
            if (ooooooooSchedule == p091OOoOOOoO.oOoOoOoO.INSTANCE) {
                return ooooooooSchedule;
            }
            o000oO000o.m1889oOooOoOooO(ooooooooSchedule);
            return o000oO000o2;
        }
    }

    /* renamed from: io.reactivex.rxjava3.core.OOoOŽOOoOࣗŽ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements p070OOOOoOOOOo.oOoOoOoO, Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final oOoOoOoO f15467O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public Thread f15468O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Runnable f15469oOOoooOOoo;

        public oOooOoOooO(Runnable runnable, oOoOoOoO oooooooo) {
            this.f15469oOOoooOOoo = runnable;
            this.f15467O000oO000o = oooooooo;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            if (this.f15468O00ooO00oo == Thread.currentThread()) {
                oOoOoOoO oooooooo = this.f15467O000oO000o;
                if (oooooooo instanceof O0OOoO0OOo) {
                    ((O0OOoO0OOo) oooooooo).m13900O0O0oO0O0o();
                    return;
                }
            }
            this.f15467O000oO000o.dispose();
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return this.f15467O000oO000o.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15468O00ooO00oo = Thread.currentThread();
            try {
                this.f15469oOOoooOOoo.run();
            } finally {
            }
        }
    }

    /* renamed from: io.reactivex.rxjava3.core.OOoOŽOOoOࣗŽ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class RunnableC5889oOooooOooo implements p070OOOOoOOOOo.oOoOoOoO, Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final oOoOoOoO f15470O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public volatile boolean f15471O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Runnable f15472oOOoooOOoo;

        public RunnableC5889oOooooOooo(Runnable runnable, oOoOoOoO oooooooo) {
            this.f15472oOOoooOOoo = runnable;
            this.f15470O000oO000o = oooooooo;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            this.f15471O00ooO00oo = true;
            this.f15470O000oO000o.dispose();
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return this.f15471O00ooO00oo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f15471O00ooO00oo) {
                return;
            }
            try {
                this.f15472oOOoooOOoo.run();
            } catch (Throwable th) {
                dispose();
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
                throw th;
            }
        }
    }

    public static long clockDriftTolerance() {
        return CLOCK_DRIFT_TOLERANCE_NANOSECONDS;
    }

    public static long computeClockDrift(long j, String str) {
        return "seconds".equalsIgnoreCase(str) ? TimeUnit.SECONDS.toNanos(j) : "milliseconds".equalsIgnoreCase(str) ? TimeUnit.MILLISECONDS.toNanos(j) : TimeUnit.MINUTES.toNanos(j);
    }

    public static long computeNow(TimeUnit timeUnit) {
        return !IS_DRIFT_USE_NANOTIME ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public abstract oOoOoOoO createWorker();

    public long now(TimeUnit timeUnit) {
        return computeNow(timeUnit);
    }

    public p070OOOOoOOOOo.oOoOoOoO scheduleDirect(Runnable runnable) {
        return scheduleDirect(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public p070OOOOoOOOOo.oOoOoOoO schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        oOoOoOoO ooooooooCreateWorker = createWorker();
        RunnableC5889oOooooOooo runnableC5889oOooooOooo = new RunnableC5889oOooooOooo(p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable), ooooooooCreateWorker);
        p070OOOOoOOOOo.oOoOoOoO ooooooooSchedulePeriodically = ooooooooCreateWorker.schedulePeriodically(runnableC5889oOooooOooo, j, j2, timeUnit);
        return ooooooooSchedulePeriodically == p091OOoOOOoO.oOoOoOoO.INSTANCE ? ooooooooSchedulePeriodically : runnableC5889oOooooOooo;
    }

    public void start() {
    }

    public <S extends AbstractC5888OOoOOOoO & p070OOOOoOOOOo.oOoOoOoO> S when(p079OOOoOOOo.O000oO000o o000oO000o) {
        Objects.requireNonNull(o000oO000o, "combine is null");
        return new C5919O0oO0O0oO0(o000oO000o, this);
    }

    public p070OOOOoOOOOo.oOoOoOoO scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        oOoOoOoO ooooooooCreateWorker = createWorker();
        oOooOoOooO oooooooooo = new oOooOoOooO(p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable), ooooooooCreateWorker);
        ooooooooCreateWorker.schedule(oooooooooo, j, timeUnit);
        return oooooooooo;
    }
}
