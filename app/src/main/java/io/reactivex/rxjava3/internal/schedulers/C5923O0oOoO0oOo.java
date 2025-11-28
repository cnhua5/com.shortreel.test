package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C5923O0oOoO0oOo extends AbstractC5888OOoOOOoO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final C5923O0oOoO0oOo f15610oOOoooOOoo = new C5923O0oOoO0oOo();

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oOoųO0oOoৈų$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends AbstractC5888OOoOOOoO.oOoOoOoO {

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public volatile boolean f15613O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final PriorityBlockingQueue f15614oOOoooOOoo = new PriorityBlockingQueue();

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final AtomicInteger f15611O000oO000o = new AtomicInteger();

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final AtomicInteger f15612O00ooO00oo = new AtomicInteger();

        /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oOoųO0oOoৈų$oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
        public final class oOooOoOooO implements Runnable {

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final C5924oOooooOooo f15616oOOoooOOoo;

            public oOooOoOooO(C5924oOooooOooo c5924oOooooOooo) {
                this.f15616oOOoooOOoo = c5924oOooooOooo;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f15616oOOoooOOoo.f15622O0O0oO0O0o = true;
                oOoOoOoO.this.f15614oOOoooOOoo.remove(this.f15616oOOoooOOoo);
            }
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            this.f15613O0O0oO0O0o = true;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return this.f15613O0O0oO0O0o;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public p070OOOOoOOOOo.oOoOoOoO m13914oOooOoOooO(Runnable runnable, long j) {
            if (this.f15613O0O0oO0O0o) {
                return p091OOoOOOoO.oOoOoOoO.INSTANCE;
            }
            C5924oOooooOooo c5924oOooooOooo = new C5924oOooooOooo(runnable, Long.valueOf(j), this.f15612O00ooO00oo.incrementAndGet());
            this.f15614oOOoooOOoo.add(c5924oOooooOooo);
            if (this.f15611O000oO000o.getAndIncrement() != 0) {
                return p070OOOOoOOOOo.oOoOoOoO.m1521O000oO000o(new oOooOoOooO(c5924oOooooOooo));
            }
            int iAddAndGet = 1;
            while (!this.f15613O0O0oO0O0o) {
                C5924oOooooOooo c5924oOooooOooo2 = (C5924oOooooOooo) this.f15614oOOoooOOoo.poll();
                if (c5924oOooooOooo2 == null) {
                    iAddAndGet = this.f15611O000oO000o.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return p091OOoOOOoO.oOoOoOoO.INSTANCE;
                    }
                } else if (!c5924oOooooOooo2.f15622O0O0oO0O0o) {
                    c5924oOooooOooo2.f15623oOOoooOOoo.run();
                }
            }
            this.f15614oOOoooOOoo.clear();
            return p091OOoOOOoO.oOoOoOoO.INSTANCE;
        }

        @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
        public p070OOOOoOOOOo.oOoOoOoO schedule(Runnable runnable) {
            return m13914oOooOoOooO(runnable, now(TimeUnit.MILLISECONDS));
        }

        @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
        public p070OOOOoOOOOo.oOoOoOoO schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            long jNow = now(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return m13914oOooOoOooO(new oOooOoOooO(runnable, this, jNow), jNow);
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oOoųO0oOoৈų$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final oOoOoOoO f15617O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final long f15618O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Runnable f15619oOOoooOOoo;

        public oOooOoOooO(Runnable runnable, oOoOoOoO oooooooo, long j) {
            this.f15619oOOoooOOoo = runnable;
            this.f15617O000oO000o = oooooooo;
            this.f15618O00ooO00oo = j;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            if (this.f15617O000oO000o.f15613O0O0oO0O0o) {
                return;
            }
            long jNow = this.f15617O000oO000o.now(TimeUnit.MILLISECONDS);
            long j = this.f15618O00ooO00oo;
            if (j > jNow) {
                try {
                    Thread.sleep(j - jNow);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(e);
                    return;
                }
            }
            if (this.f15617O000oO000o.f15613O0O0oO0O0o) {
                return;
            }
            this.f15619oOOoooOOoo.run();
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oOoųO0oOoৈų$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5924oOooooOooo implements Comparable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final long f15620O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final int f15621O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public volatile boolean f15622O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Runnable f15623oOOoooOOoo;

        public C5924oOooooOooo(Runnable runnable, Long l, int i) {
            this.f15623oOOoooOOoo = runnable;
            this.f15620O000oO000o = l.longValue();
            this.f15621O00ooO00oo = i;
        }

        @Override // java.lang.Comparable
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(C5924oOooooOooo c5924oOooooOooo) {
            int iCompare = Long.compare(this.f15620O000oO000o, c5924oOooooOooo.f15620O000oO000o);
            return iCompare == 0 ? Integer.compare(this.f15621O00ooO00oo, c5924oOooooOooo.f15621O00ooO00oo) : iCompare;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C5923O0oOoO0oOo m13913oOooOoOooO() {
        return f15610oOOoooOOoo;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public AbstractC5888OOoOOOoO.oOoOoOoO createWorker() {
        return new oOoOoOoO();
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public p070OOOOoOOOOo.oOoOoOoO scheduleDirect(Runnable runnable) {
        p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable).run();
        return p091OOoOOOoO.oOoOoOoO.INSTANCE;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public p070OOOOoOOOOo.oOoOoOoO scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) throws InterruptedException {
        try {
            timeUnit.sleep(j);
            p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(e);
        }
        return p091OOoOOOoO.oOoOoOoO.INSTANCE;
    }
}
