package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.O0OOoO0OOo;
import io.reactivex.rxjava3.core.O0o00O0o00;
import java.util.concurrent.atomic.AtomicLong;
import p079OOOoOOOo.oOOoooOOoo;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0oO0űO0oO0ƙű */
/* loaded from: classes8.dex */
public final class C5903O0oO0O0oO0 extends AbstractC5910oOooooOooo implements oOOoooOOoo {

    /* renamed from: O00ooťO00ooӂť */
    public final oOOoooOOoo f15509O00ooO00oo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0oO0űO0oO0ƙű$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends AtomicLong implements O0o00O0o00, oOoOoOoO {
        private static final long serialVersionUID = -6246093802440953054L;
        boolean done;
        final InterfaceC1197oOooooOooo downstream;
        final oOOoooOOoo onDrop;
        oOoOoOoO upstream;

        public oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, oOOoooOOoo oooooooooo) {
            this.downstream = interfaceC1197oOooooOooo;
            this.onDrop = oooooooooo;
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
                return;
            }
            try {
                this.onDrop.accept(obj);
            } catch (Throwable th) {
                p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
                cancel();
                onError(th);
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

    public C5903O0oO0O0oO0(O0OOoO0OOo o0OOoO0OOo) {
        super(o0OOoO0OOo);
        this.f15509O00ooO00oo = this;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this.f15535O000oO000o.m13792OOo0OOo0(new oOooOoOooO(interfaceC1197oOooooOooo, this.f15509O00ooO00oo));
    }

    @Override // p079OOOoOOOo.oOOoooOOoo
    public void accept(Object obj) {
    }
}
