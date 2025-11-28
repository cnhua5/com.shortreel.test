package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import io.reactivex.rxjava3.core.OOOoOOOo;
import io.reactivex.rxjava3.core.OOo0OOo0;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.oOoOoOoO;
import p091OOoOOOoO.EnumC1125oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.observable.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O00ooO00oo extends AbstractC5913oOooOoOooO {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final AbstractC5888OOoOOOoO f15541oOooooOooo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.observable.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AtomicReference implements OOo0OOo0, oOoOoOoO {
        private static final long serialVersionUID = 8094547886072529208L;
        final OOo0OOo0 downstream;
        final AtomicReference<oOoOoOoO> upstream = new AtomicReference<>();

        public oOooOoOooO(OOo0OOo0 oOo0OOo0) {
            this.downstream = oOo0OOo0;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            EnumC1125oOooooOooo.m1898oOooOoOooO(this.upstream);
            EnumC1125oOooooOooo.m1898oOooOoOooO(this);
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return EnumC1125oOooooOooo.m1899oOooooOooo((oOoOoOoO) get());
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m13879oOooOoOooO(oOoOoOoO oooooooo) {
            EnumC1125oOooooOooo.m1895O0Oo0O0Oo0(this, oooooooo);
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onNext(Object obj) {
            this.downstream.onNext(obj);
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onSubscribe(oOoOoOoO oooooooo) {
            EnumC1125oOooooOooo.m1895O0Oo0O0Oo0(this.upstream, oooooooo);
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.operators.observable.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC5912oOooooOooo implements Runnable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final oOooOoOooO f15543oOOoooOOoo;

        public RunnableC5912oOooooOooo(oOooOoOooO oooooooooo) {
            this.f15543oOOoooOOoo = oooooooooo;
        }

        @Override // java.lang.Runnable
        public void run() {
            O00ooO00oo.this.f15552oOooOoOooO.mo13820oOooOoOooO(this.f15543oOOoooOOoo);
        }
    }

    public O00ooO00oo(OOOoOOOo oOOoOOOo, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        super(oOOoOOOo);
        this.f15541oOooooOooo = abstractC5888OOoOOOoO;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo13815O0o0OO0o0O(OOo0OOo0 oOo0OOo0) {
        oOooOoOooO oooooooooo = new oOooOoOooO(oOo0OOo0);
        oOo0OOo0.onSubscribe(oooooooooo);
        oooooooooo.m13879oOooOoOooO(this.f15541oOooooOooo.scheduleDirect(new RunnableC5912oOooooOooo(oooooooooo)));
    }
}
