package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.core.AbstractC5881O0o0OO0o0O;
import io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0;
import java.util.concurrent.Callable;
import p070OOOOoOOOOo.oOoOoOoO;
import p079OOOoOOOo.O0OOoO0OOo;
import p322ooOoooOo.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.operators.maybe.oOoooĚoOoooюĚ */
/* loaded from: classes8.dex */
public final class C5911oOooooOooo extends AbstractC5881O0o0OO0o0O implements O0OOoO0OOo {

    /* renamed from: oOOooşoOOooವş */
    public final Callable f15537oOOoooOOoo;

    public C5911oOooooOooo(Callable callable) {
        this.f15537oOOoooOOoo = callable;
    }

    @Override // p079OOOoOOOo.O0OOoO0OOo
    public Object get() {
        return this.f15537oOOoooOOoo.call();
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5881O0o0OO0o0O
    /* renamed from: oOOooşoOOooವş */
    public void mo13801oOOoooOOoo(InterfaceC5883O0oO0O0oO0 interfaceC5883O0oO0O0oO0) {
        oOoOoOoO ooooooooEmpty = oOoOoOoO.empty();
        interfaceC5883O0oO0O0oO0.onSubscribe(ooooooooEmpty);
        if (ooooooooEmpty.isDisposed()) {
            return;
        }
        try {
            Object objCall = this.f15537oOOoooOOoo.call();
            if (ooooooooEmpty.isDisposed()) {
                return;
            }
            if (objCall == null) {
                interfaceC5883O0oO0O0oO0.onComplete();
            } else {
                interfaceC5883O0oO0O0oO0.onSuccess(objCall);
            }
        } catch (Throwable th) {
            oOooOoOooO.m19025oOooooOooo(th);
            if (ooooooooEmpty.isDisposed()) {
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            } else {
                interfaceC5883O0oO0O0oO0.onError(th);
            }
        }
    }
}
