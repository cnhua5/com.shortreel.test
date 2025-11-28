package io.reactivex.rxjava3.internal.observers;

import io.reactivex.rxjava3.core.OOo0OOo0;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import p079OOOoOOOo.InterfaceC1097oOooOoOooO;
import p079OOOoOOOo.oOOoooOOoo;
import p091OOoOOOoO.EnumC1125oOooooOooo;
import p322ooOoooOo.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.observers.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes8.dex */
public final class oOoOoOoO extends AtomicReference implements OOo0OOo0, p070OOOOoOOOOo.oOoOoOoO {
    private static final long serialVersionUID = -7251123623727029452L;
    final InterfaceC1097oOooOoOooO onComplete;
    final oOOoooOOoo onError;
    final oOOoooOOoo onNext;
    final oOOoooOOoo onSubscribe;

    public oOoOoOoO(oOOoooOOoo oooooooooo, oOOoooOOoo oooooooooo2, InterfaceC1097oOooOoOooO interfaceC1097oOooOoOooO, oOOoooOOoo oooooooooo3) {
        this.onNext = oooooooooo;
        this.onError = oooooooooo2;
        this.onComplete = interfaceC1097oOooOoOooO;
        this.onSubscribe = oooooooooo3;
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public void dispose() {
        EnumC1125oOooooOooo.m1898oOooOoOooO(this);
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public boolean isDisposed() {
        return get() == EnumC1125oOooooOooo.DISPOSED;
    }

    @Override // io.reactivex.rxjava3.core.OOo0OOo0
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        lazySet(EnumC1125oOooooOooo.DISPOSED);
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            oOooOoOooO.m19025oOooooOooo(th);
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
        }
    }

    @Override // io.reactivex.rxjava3.core.OOo0OOo0
    public void onError(Throwable th) {
        if (isDisposed()) {
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            return;
        }
        lazySet(EnumC1125oOooooOooo.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            oOooOoOooO.m19025oOooooOooo(th2);
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.rxjava3.core.OOo0OOo0
    public void onNext(Object obj) {
        if (isDisposed()) {
            return;
        }
        try {
            this.onNext.accept(obj);
        } catch (Throwable th) {
            oOooOoOooO.m19025oOooooOooo(th);
            ((p070OOOOoOOOOo.oOoOoOoO) get()).dispose();
            onError(th);
        }
    }

    @Override // io.reactivex.rxjava3.core.OOo0OOo0
    public void onSubscribe(p070OOOOoOOOOo.oOoOoOoO oooooooo) {
        if (EnumC1125oOooooOooo.m1895O0Oo0O0Oo0(this, oooooooo)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                oOooOoOooO.m19025oOooooOooo(th);
                oooooooo.dispose();
                onError(th);
            }
        }
    }
}
