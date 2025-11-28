package io.reactivex.rxjava3.internal.observers;

import io.reactivex.rxjava3.core.oOOoooOOoo;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.oOoOoOoO;
import p091OOoOOOoO.EnumC1125oOooooOooo;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.observers.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C5897oOooooOooo extends AtomicReference implements oOOoooOOoo, oOoOoOoO {
    private static final long serialVersionUID = -7545121636549663526L;

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public void dispose() {
        EnumC1125oOooooOooo.m1898oOooOoOooO(this);
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public boolean isDisposed() {
        return get() == EnumC1125oOooooOooo.DISPOSED;
    }

    @Override // io.reactivex.rxjava3.core.oOOoooOOoo
    public void onComplete() {
        lazySet(EnumC1125oOooooOooo.DISPOSED);
    }

    @Override // io.reactivex.rxjava3.core.oOOoooOOoo
    public void onError(Throwable th) {
        lazySet(EnumC1125oOooooOooo.DISPOSED);
        oOooOoOooO.m2817O0oOoO0oOo(new OnErrorNotImplementedException(th));
    }

    @Override // io.reactivex.rxjava3.core.oOOoooOOoo
    public void onSubscribe(oOoOoOoO oooooooo) {
        EnumC1125oOooooOooo.m1895O0Oo0O0Oo0(this, oooooooo);
    }
}
