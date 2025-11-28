package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import io.reactivex.rxjava3.core.OOOoOOOo;
import io.reactivex.rxjava3.core.OOo0OOo0;
import java.util.concurrent.atomic.AtomicBoolean;
import p070OOOOoOOOOo.oOoOoOoO;
import p091OOoOOOoO.EnumC1125oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.observable.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O0O0oO0O0o extends AbstractC5913oOooOoOooO {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final AbstractC5888OOoOOOoO f15544oOooooOooo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.observable.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AtomicBoolean implements OOo0OOo0, oOoOoOoO {
        private static final long serialVersionUID = 1015244841293359600L;
        final OOo0OOo0 downstream;
        final AbstractC5888OOoOOOoO scheduler;
        oOoOoOoO upstream;

        /* renamed from: io.reactivex.rxjava3.internal.operators.observable.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public final class RunnableC0665oOooOoOooO implements Runnable {
            public RunnableC0665oOooOoOooO() {
            }

            @Override // java.lang.Runnable
            public void run() {
                oOooOoOooO.this.upstream.dispose();
            }
        }

        public oOooOoOooO(OOo0OOo0 oOo0OOo0, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
            this.downstream = oOo0OOo0;
            this.scheduler = abstractC5888OOoOOOoO;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.scheduler.scheduleDirect(new RunnableC0665oOooOoOooO());
            }
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return get();
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onComplete() {
            if (get()) {
                return;
            }
            this.downstream.onComplete();
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onError(Throwable th) {
            if (get()) {
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            } else {
                this.downstream.onError(th);
            }
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onNext(Object obj) {
            if (get()) {
                return;
            }
            this.downstream.onNext(obj);
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onSubscribe(oOoOoOoO oooooooo) {
            if (EnumC1125oOooooOooo.m1896O0OooO0Ooo(this.upstream, oooooooo)) {
                this.upstream = oooooooo;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public O0O0oO0O0o(OOOoOOOo oOOoOOOo, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        super(oOOoOOOo);
        this.f15544oOooooOooo = abstractC5888OOoOOOoO;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo13815O0o0OO0o0O(OOo0OOo0 oOo0OOo0) {
        this.f15552oOooOoOooO.mo13820oOooOoOooO(new oOooOoOooO(oOo0OOo0, this.f15544oOooooOooo));
    }
}
