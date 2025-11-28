package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.O0OOoO0OOo;
import io.reactivex.rxjava3.core.O0o00O0o00;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C5904O0oOOO0oOO extends AbstractC5910oOooooOooo {

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0oOOŲO0oOOࢲŲ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AtomicLong implements O0o00O0o00, oOoOoOoO {
        private static final long serialVersionUID = -3176480756392482682L;
        boolean done;
        final InterfaceC1197oOooooOooo downstream;
        oOoOoOoO upstream;

        public oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
            this.downstream = interfaceC1197oOooooOooo;
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onError(Throwable th) {
            if (this.done) {
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            } else {
                this.done = true;
                this.downstream.onError(th);
            }
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onNext(Object obj) {
            if (this.done) {
                return;
            }
            if (get() != 0) {
                this.downstream.onNext(obj);
                io.reactivex.rxjava3.internal.util.oOoOoOoO.m13953oOoOoOoO(this, 1L);
            } else {
                this.upstream.cancel();
                onError(MissingBackpressureException.m13841oOooOoOooO());
            }
        }

        @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onSubscribe(oOoOoOoO oooooooo) {
            if (p114Oo0OOo0O.oOoOoOoO.m2541O0O0oO0O0o(this.upstream, oooooooo)) {
                this.upstream = oooooooo;
                this.downstream.onSubscribe(this);
                oooooooo.request(Long.MAX_VALUE);
            }
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void request(long j) {
            if (p114Oo0OOo0O.oOoOoOoO.m2540O00ooO00oo(j)) {
                io.reactivex.rxjava3.internal.util.oOoOoOoO.m13954oOooOoOooO(this, j);
            }
        }
    }

    public C5904O0oOOO0oOO(O0OOoO0OOo o0OOoO0OOo) {
        super(o0OOoO0OOo);
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this.f15535O000oO000o.m13792OOo0OOo0(new oOooOoOooO(interfaceC1197oOooooOooo));
    }
}
