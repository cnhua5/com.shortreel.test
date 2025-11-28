package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.O0OOoO0OOo;
import p079OOOoOOOo.oOOoooOOoo;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0oOoųO0oOoৈų */
/* loaded from: classes8.dex */
public final class C5905O0oOoO0oOo extends AbstractC5910oOooooOooo {

    /* renamed from: O00ooťO00ooӂť */
    public final oOOoooOOoo f15510O00ooO00oo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.flowable.O0oOoųO0oOoৈų$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends AbstractC5909oOooOoOooO {
        private static final long serialVersionUID = 163080509307634843L;
        final oOOoooOOoo onDropped;

        public oOooOoOooO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo, oOOoooOOoo oooooooooo) {
            super(interfaceC1197oOooooOooo);
            this.onDropped = oooooooooo;
        }

        @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
        public void onNext(Object obj) {
            Object andSet = this.current.getAndSet(obj);
            oOOoooOOoo oooooooooo = this.onDropped;
            if (oooooooooo != null && andSet != null) {
                try {
                    oooooooooo.accept(andSet);
                } catch (Throwable th) {
                    p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
                    this.upstream.cancel();
                    this.downstream.onError(th);
                }
            }
            m13871oOoOoOoO();
        }
    }

    public C5905O0oOoO0oOo(O0OOoO0OOo o0OOoO0OOo, oOOoooOOoo oooooooooo) {
        super(o0OOoO0OOo);
        this.f15510O00ooO00oo = oooooooooo;
    }

    @Override // io.reactivex.rxjava3.core.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo13793OOoOOOoO(InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        this.f15535O000oO000o.m13792OOo0OOo0(new oOooOoOooO(interfaceC1197oOooooOooo, this.f15510O00ooO00oo));
    }
}
