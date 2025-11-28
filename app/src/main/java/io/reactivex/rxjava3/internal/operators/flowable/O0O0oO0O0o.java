package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.O0OOoO0OOo;
import io.reactivex.rxjava3.core.OOOoOOOo;
import io.reactivex.rxjava3.core.OOo0OOo0;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O0O0oO0O0o extends O0OOoO0OOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final OOOoOOOo f15486O000oO000o;

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements OOo0OOo0, oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public p070OOOOoOOOOo.oOoOoOoO f15487O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final InterfaceC1197oOooooOooo f15488oOOoooOOoo;

        public oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
            this.f15488oOOoooOOoo = interfaceC1197oOooooOooo;
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void cancel() {
            this.f15487O000oO000o.dispose();
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onComplete() {
            this.f15488oOOoooOOoo.onComplete();
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onError(Throwable th) {
            this.f15488oOOoooOOoo.onError(th);
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onNext(Object obj) {
            this.f15488oOOoooOOoo.onNext(obj);
        }

        @Override // io.reactivex.rxjava3.core.OOo0OOo0
        public void onSubscribe(p070OOOOoOOOOo.oOoOoOoO oooooooo) {
            this.f15487O000oO000o = oooooooo;
            this.f15488oOOoooOOoo.onSubscribe(this);
        }

        @Override // p119Oo0oOOo0oO.oOoOoOoO
        public void request(long j) {
        }
    }

    public O0O0oO0O0o(OOOoOOOo oOOoOOOo) {
        this.f15486O000oO000o = oOOoOOOo;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this.f15486O000oO000o.mo13820oOooOoOooO(new oOooOoOooO(interfaceC1197oOooooOooo));
    }
}
