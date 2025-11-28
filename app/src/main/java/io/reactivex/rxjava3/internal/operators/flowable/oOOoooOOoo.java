package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import io.reactivex.rxjava3.core.O0OOoO0OOo;
import io.reactivex.rxjava3.core.O0o00O0o00;
import java.util.concurrent.TimeUnit;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOOooşoOOooವş */
/* loaded from: classes8.dex */
public final class oOOoooOOoo extends AbstractC5910oOooooOooo {

    /* renamed from: O00ooťO00ooӂť */
    public final long f15517O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final TimeUnit f15518O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final AbstractC5888OOoOOOoO f15519O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final boolean f15520O0Oo0O0Oo0;

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOOooşoOOooವş$oOooOęoOooOၑę */
    public static final class oOooOoOooO implements O0o00O0o00, p119Oo0oOOo0oO.oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š */
        public final long f15521O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final TimeUnit f15522O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final AbstractC5888OOoOOOoO.oOoOoOoO f15523O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public final boolean f15524O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public p119Oo0oOOo0oO.oOoOoOoO f15525O0Oo0O0Oo0;

        /* renamed from: oOOooşoOOooವş */
        public final InterfaceC1197oOooooOooo f15526oOOoooOOoo;

        /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOOooşoOOooವş$oOooOęoOooOၑę$oOoOŞoOoO๓Ş */
        public final class oOoOoOoO implements Runnable {

            /* renamed from: oOOooşoOOooವş */
            public final Object f15528oOOoooOOoo;

            public oOoOoOoO(Object obj) {
                this.f15528oOOoooOOoo = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (oOooOoOooO.this.f15523O0O0oO0O0o.isDisposed()) {
                    return;
                }
                oOooOoOooO.this.f15526oOOoooOOoo.onNext(this.f15528oOOoooOOoo);
            }
        }

        /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOOooşoOOooವş$oOooOęoOooOၑę$oOooOęoOooOၑę */
        public final class RunnableC0662oOooOoOooO implements Runnable {
            public RunnableC0662oOooOoOooO() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    oOooOoOooO.this.f15526oOOoooOOoo.onComplete();
                } finally {
                    oOooOoOooO.this.f15523O0O0oO0O0o.dispose();
                }
            }
        }

        /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.oOOooşoOOooವş$oOooOęoOooOၑę$oOoooĚoOoooюĚ */
        public final class oOooooOooo implements Runnable {

            /* renamed from: oOOooşoOOooವş */
            public final Throwable f15531oOOoooOOoo;

            public oOooooOooo(Throwable th) {
                this.f15531oOOoooOOoo = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    oOooOoOooO.this.f15526oOOoooOOoo.onError(this.f15531oOOoooOOoo);
                } finally {
                    oOooOoOooO.this.f15523O0O0oO0O0o.dispose();
                }
            }
        }

        public oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, long j, TimeUnit timeUnit, AbstractC5888OOoOOOoO.oOoOoOoO oooooooo, boolean z) {
            this.f15526oOOoooOOoo = interfaceC1197oOooooOooo;
            this.f15521O000oO000o = j;
            this.f15522O00ooO00oo = timeUnit;
            this.f15523O0O0oO0O0o = oooooooo;
            this.f15524O0OOoO0OOo = z;
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void cancel() {
            this.f15525O0Oo0O0Oo0.cancel();
            this.f15523O0O0oO0O0o.dispose();
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onComplete() {
            this.f15523O0O0oO0O0o.schedule(new RunnableC0662oOooOoOooO(), this.f15521O000oO000o, this.f15522O00ooO00oo);
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onError(Throwable th) {
            this.f15523O0O0oO0O0o.schedule(new oOooooOooo(th), this.f15524O0OOoO0OOo ? this.f15521O000oO000o : 0L, this.f15522O00ooO00oo);
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onNext(Object obj) {
            this.f15523O0O0oO0O0o.schedule(new oOoOoOoO(obj), this.f15521O000oO000o, this.f15522O00ooO00oo);
        }

        @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onSubscribe(p119Oo0oOOo0oO.oOoOoOoO oooooooo) {
            if (p114Oo0OOo0O.oOoOoOoO.m2541O0O0oO0O0o(this.f15525O0Oo0O0Oo0, oooooooo)) {
                this.f15525O0Oo0O0Oo0 = oooooooo;
                this.f15526oOOoooOOoo.onSubscribe(this);
            }
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void request(long j) {
            this.f15525O0Oo0O0Oo0.request(j);
        }
    }

    public oOOoooOOoo(O0OOoO0OOo o0OOoO0OOo, long j, TimeUnit timeUnit, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO, boolean z) {
        super(o0OOoO0OOo);
        this.f15517O00ooO00oo = j;
        this.f15518O0O0oO0O0o = timeUnit;
        this.f15519O0OOoO0OOo = abstractC5888OOoOOOoO;
        this.f15520O0Oo0O0Oo0 = z;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this.f15535O000oO000o.m13792OOo0OOo0(new oOooOoOooO(this.f15520O0Oo0O0Oo0 ? interfaceC1197oOooooOooo : new p131OoO0OoO0.oOooOoOooO(interfaceC1197oOooooOooo), this.f15517O00ooO00oo, this.f15518O0O0oO0O0o, this.f15519O0OOoO0OOo.createWorker(), this.f15520O0Oo0O0Oo0));
    }
}
