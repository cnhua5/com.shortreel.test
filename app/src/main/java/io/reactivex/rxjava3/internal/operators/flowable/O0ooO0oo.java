package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import io.reactivex.rxjava3.core.O0OOoO0OOo;
import io.reactivex.rxjava3.core.O0o00O0o00;
import java.util.concurrent.atomic.AtomicBoolean;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0ooŵO0ooॷŵ */
/* loaded from: classes8.dex */
public final class O0ooO0oo extends AbstractC5910oOooooOooo {

    /* renamed from: O00ooťO00ooӂť */
    public final AbstractC5888OOoOOOoO f15515O00ooO00oo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0ooŵO0ooॷŵ$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends AtomicBoolean implements O0o00O0o00, oOoOoOoO {
        private static final long serialVersionUID = 1015244841293359600L;
        final InterfaceC1197oOooooOooo downstream;
        final AbstractC5888OOoOOOoO scheduler;
        oOoOoOoO upstream;

        /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0ooŵO0ooॷŵ$oOooOęoOooOၑę$oOooOęoOooOၑę */
        public final class RunnableC0661oOooOoOooO implements Runnable {
            public RunnableC0661oOooOoOooO() {
            }

            @Override // java.lang.Runnable
            public void run() {
                oOooOoOooO.this.upstream.cancel();
            }
        }

        public oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
            this.downstream = interfaceC1197oOooooOooo;
            this.scheduler = abstractC5888OOoOOOoO;
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void cancel() {
            if (compareAndSet(false, true)) {
                this.scheduler.scheduleDirect(new RunnableC0661oOooOoOooO());
            }
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onComplete() {
            if (get()) {
                return;
            }
            this.downstream.onComplete();
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onError(Throwable th) {
            if (get()) {
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            } else {
                this.downstream.onError(th);
            }
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onNext(Object obj) {
            if (get()) {
                return;
            }
            this.downstream.onNext(obj);
        }

        @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onSubscribe(oOoOoOoO oooooooo) {
            if (p114Oo0OOo0O.oOoOoOoO.m2541O0O0oO0O0o(this.upstream, oooooooo)) {
                this.upstream = oooooooo;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void request(long j) {
            this.upstream.request(j);
        }
    }

    public O0ooO0oo(O0OOoO0OOo o0OOoO0OOo, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        super(o0OOoO0OOo);
        this.f15515O00ooO00oo = abstractC5888OOoOOOoO;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this.f15535O000oO000o.m13792OOo0OOo0(new oOooOoOooO(interfaceC1197oOooooOooo, this.f15515O00ooO00oo));
    }
}
