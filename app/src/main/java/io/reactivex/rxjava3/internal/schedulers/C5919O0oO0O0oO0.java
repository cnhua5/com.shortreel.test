package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import io.reactivex.rxjava3.core.AbstractC5894oOooooOooo;
import io.reactivex.rxjava3.core.O0OOoO0OOo;
import io.reactivex.rxjava3.processors.oOooOoOooO;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oO0űO0oO0ƙű */
/* loaded from: classes8.dex */
public class C5919O0oO0O0oO0 extends AbstractC5888OOoOOOoO implements p070OOOOoOOOOo.oOoOoOoO {

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static final p070OOOOoOOOOo.oOoOoOoO f15590O0O0oO0O0o = new O0O0oO0O0o();

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final p070OOOOoOOOOo.oOoOoOoO f15591O0OOoO0OOo = p070OOOOoOOOOo.oOoOoOoO.m1523oOOoooOOoo();

    /* renamed from: O000oŠO000o͗Š */
    public final oOooOoOooO f15592O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public p070OOOOoOOOOo.oOoOoOoO f15593O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public final AbstractC5888OOoOOOoO f15594oOOoooOOoo;

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oO0űO0oO0ƙű$O00ooťO00ooӂť */
    public static abstract class O00ooO00oo extends AtomicReference implements p070OOOOoOOOOo.oOoOoOoO {
        public O00ooO00oo() {
            super(C5919O0oO0O0oO0.f15590O0O0oO0O0o);
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            ((p070OOOOoOOOOo.oOoOoOoO) getAndSet(C5919O0oO0O0oO0.f15591O0OOoO0OOo)).dispose();
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return ((p070OOOOoOOOOo.oOoOoOoO) get()).isDisposed();
        }

        /* renamed from: oOooOęoOooOၑę */
        public void m13909oOooOoOooO(AbstractC5888OOoOOOoO.oOoOoOoO oooooooo, io.reactivex.rxjava3.core.oOOoooOOoo oooooooooo) {
            p070OOOOoOOOOo.oOoOoOoO oooooooo2;
            p070OOOOoOOOOo.oOoOoOoO oooooooo3 = (p070OOOOoOOOOo.oOoOoOoO) get();
            if (oooooooo3 != C5919O0oO0O0oO0.f15591O0OOoO0OOo && oooooooo3 == (oooooooo2 = C5919O0oO0O0oO0.f15590O0O0oO0O0o)) {
                p070OOOOoOOOOo.oOoOoOoO ooooooooMo13910oOooooOooo = mo13910oOooooOooo(oooooooo, oooooooooo);
                if (compareAndSet(oooooooo2, ooooooooMo13910oOooooOooo)) {
                    return;
                }
                ooooooooMo13910oOooooOooo.dispose();
            }
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public abstract p070OOOOoOOOOo.oOoOoOoO mo13910oOooooOooo(AbstractC5888OOoOOOoO.oOoOoOoO oooooooo, io.reactivex.rxjava3.core.oOOoooOOoo oooooooooo);
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oO0űO0oO0ƙű$O0O0oŦO0O0oࢼŦ */
    public static final class O0O0oO0O0o implements p070OOOOoOOOOo.oOoOoOoO {
        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return false;
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oO0űO0oO0ƙű$oOOooşoOOooವş */
    public static class oOOoooOOoo implements Runnable {

        /* renamed from: O000oŠO000o͗Š */
        public final Runnable f15598O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final io.reactivex.rxjava3.core.oOOoooOOoo f15599oOOoooOOoo;

        public oOOoooOOoo(Runnable runnable, io.reactivex.rxjava3.core.oOOoooOOoo oooooooooo) {
            this.f15598O000oO000o = runnable;
            this.f15599oOOoooOOoo = oooooooooo;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f15598O000oO000o.run();
            } finally {
                this.f15599oOOoooOOoo.onComplete();
            }
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oO0űO0oO0ƙű$oOoOŞoOoO๓Ş */
    public static class oOoOoOoO extends O00ooO00oo {
        private final Runnable action;

        public oOoOoOoO(Runnable runnable) {
            this.action = runnable;
        }

        @Override // io.reactivex.rxjava3.internal.schedulers.C5919O0oO0O0oO0.O00ooO00oo
        /* renamed from: oOoooĚoOoooюĚ */
        public p070OOOOoOOOOo.oOoOoOoO mo13910oOooooOooo(AbstractC5888OOoOOOoO.oOoOoOoO oooooooo, io.reactivex.rxjava3.core.oOOoooOOoo oooooooooo) {
            return oooooooo.schedule(new oOOoooOOoo(this.action, oooooooooo));
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oO0űO0oO0ƙű$oOooOęoOooOၑę */
    public static final class C5920oOooOoOooO implements p079OOOoOOOo.O000oO000o {

        /* renamed from: oOooOęoOooOၑę */
        public final AbstractC5888OOoOOOoO.oOoOoOoO f15600oOooOoOooO;

        /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oO0űO0oO0ƙű$oOooOęoOooOၑę$oOooOęoOooOၑę */
        public final class C0668oOooOoOooO extends AbstractC5894oOooooOooo {

            /* renamed from: oOooOęoOooOၑę */
            public final O00ooO00oo f15601oOooOoOooO;

            public C0668oOooOoOooO(O00ooO00oo o00ooO00oo) {
                this.f15601oOooOoOooO = o00ooO00oo;
            }

            @Override // io.reactivex.rxjava3.core.AbstractC5894oOooooOooo
            /* renamed from: oOOooşoOOooವş */
            public void mo13833oOOoooOOoo(io.reactivex.rxjava3.core.oOOoooOOoo oooooooooo) {
                oooooooooo.onSubscribe(this.f15601oOooOoOooO);
                this.f15601oOooOoOooO.m13909oOooOoOooO(C5920oOooOoOooO.this.f15600oOooOoOooO, oooooooooo);
            }
        }

        public C5920oOooOoOooO(AbstractC5888OOoOOOoO.oOoOoOoO oooooooo) {
            this.f15600oOooOoOooO = oooooooo;
        }

        @Override // p079OOOoOOOo.O000oO000o
        /* renamed from: oOooOęoOooOၑę */
        public AbstractC5894oOooooOooo apply(O00ooO00oo o00ooO00oo) {
            return new C0668oOooOoOooO(o00ooO00oo);
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oO0űO0oO0ƙű$oOoooĚoOoooюĚ */
    public static class C5921oOooooOooo extends O00ooO00oo {
        private final Runnable action;
        private final long delayTime;
        private final TimeUnit unit;

        public C5921oOooooOooo(Runnable runnable, long j, TimeUnit timeUnit) {
            this.action = runnable;
            this.delayTime = j;
            this.unit = timeUnit;
        }

        @Override // io.reactivex.rxjava3.internal.schedulers.C5919O0oO0O0oO0.O00ooO00oo
        /* renamed from: oOoooĚoOoooюĚ */
        public p070OOOOoOOOOo.oOoOoOoO mo13910oOooooOooo(AbstractC5888OOoOOOoO.oOoOoOoO oooooooo, io.reactivex.rxjava3.core.oOOoooOOoo oooooooooo) {
            return oooooooo.schedule(new oOOoooOOoo(this.action, oooooooooo), this.delayTime, this.unit);
        }
    }

    public C5919O0oO0O0oO0(p079OOOoOOOo.O000oO000o o000oO000o, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        this.f15594oOOoooOOoo = abstractC5888OOoOOOoO;
        oOooOoOooO ooooooooooM13993Oo0o0Oo0o0 = io.reactivex.rxjava3.processors.oOoOoOoO.m13987OoO0OoO0().m13993Oo0o0Oo0o0();
        this.f15592O000oO000o = ooooooooooM13993Oo0o0Oo0o0;
        try {
            this.f15593O00ooO00oo = ((AbstractC5894oOooooOooo) o000oO000o.apply(ooooooooooM13993Oo0o0Oo0o0)).m13834oOoOoOoO();
        } catch (Throwable th) {
            throw io.reactivex.rxjava3.internal.util.oOOoooOOoo.m13948O00ooO00oo(th);
        }
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public AbstractC5888OOoOOOoO.oOoOoOoO createWorker() {
        AbstractC5888OOoOOOoO.oOoOoOoO ooooooooCreateWorker = this.f15594oOOoooOOoo.createWorker();
        oOooOoOooO ooooooooooM13993Oo0o0Oo0o0 = io.reactivex.rxjava3.processors.oOoOoOoO.m13987OoO0OoO0().m13993Oo0o0Oo0o0();
        O0OOoO0OOo o0OOoO0OOoM13783O0o0OO0o0O = ooooooooooM13993Oo0o0Oo0o0.m13783O0o0OO0o0O(new C5920oOooOoOooO(ooooooooCreateWorker));
        O000oO000o o000oO000o = new O000oO000o(ooooooooooM13993Oo0o0Oo0o0, ooooooooCreateWorker);
        this.f15592O000oO000o.onNext(o0OOoO0OOoM13783O0o0OO0o0O);
        return o000oO000o;
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public void dispose() {
        this.f15593O00ooO00oo.dispose();
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public boolean isDisposed() {
        return this.f15593O00ooO00oo.isDisposed();
    }

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0oO0űO0oO0ƙű$O000oŠO000o͗Š */
    public static final class O000oO000o extends AbstractC5888OOoOOOoO.oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š */
        public final oOooOoOooO f15595O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final AbstractC5888OOoOOOoO.oOoOoOoO f15596O00ooO00oo;

        /* renamed from: oOOooşoOOooವş */
        public final AtomicBoolean f15597oOOoooOOoo = new AtomicBoolean();

        public O000oO000o(oOooOoOooO oooooooooo, AbstractC5888OOoOOOoO.oOoOoOoO oooooooo) {
            this.f15595O000oO000o = oooooooooo;
            this.f15596O00ooO00oo = oooooooo;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            if (this.f15597oOOoooOOoo.compareAndSet(false, true)) {
                this.f15595O000oO000o.onComplete();
                this.f15596O00ooO00oo.dispose();
            }
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return this.f15597oOOoooOOoo.get();
        }

        @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
        public p070OOOOoOOOOo.oOoOoOoO schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            C5921oOooooOooo c5921oOooooOooo = new C5921oOooooOooo(runnable, j, timeUnit);
            this.f15595O000oO000o.onNext(c5921oOooooOooo);
            return c5921oOooooOooo;
        }

        @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
        public p070OOOOoOOOOo.oOoOoOoO schedule(Runnable runnable) {
            oOoOoOoO oooooooo = new oOoOoOoO(runnable);
            this.f15595O000oO000o.onNext(oooooooo);
            return oooooooo;
        }
    }
}
