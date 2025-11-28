package io.reactivex.rxjava3.internal.subscribers;

import io.reactivex.rxjava3.core.O0o00O0o00;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import p079OOOoOOOo.InterfaceC1097oOooOoOooO;
import p079OOOoOOOo.oOOoooOOoo;
import p322ooOoooOo.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.subscribers.oOoOŞoOoO๓Ş */
/* loaded from: classes8.dex */
public final class oOoOoOoO extends AtomicReference implements O0o00O0o00, p119Oo0oOOo0oO.oOoOoOoO, p070OOOOoOOOOo.oOoOoOoO {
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

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void cancel() {
        p114Oo0OOo0O.oOoOoOoO.m2544oOooOoOooO(this);
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public void dispose() {
        cancel();
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public boolean isDisposed() {
        return get() == p114Oo0OOo0O.oOoOoOoO.CANCELLED;
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onComplete() {
        Object obj = get();
        p114Oo0OOo0O.oOoOoOoO oooooooo = p114Oo0OOo0O.oOoOoOoO.CANCELLED;
        if (obj != oooooooo) {
            lazySet(oooooooo);
            try {
                this.onComplete.run();
            } catch (Throwable th) {
                oOooOoOooO.m19025oOooooOooo(th);
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            }
        }
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onError(Throwable th) {
        Object obj = get();
        p114Oo0OOo0O.oOoOoOoO oooooooo = p114Oo0OOo0O.oOoOoOoO.CANCELLED;
        if (obj == oooooooo) {
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            return;
        }
        lazySet(oooooooo);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            oOooOoOooO.m19025oOooooOooo(th2);
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(new CompositeException(th, th2));
        }
    }

    @Override // p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onNext(Object obj) {
        if (isDisposed()) {
            return;
        }
        try {
            this.onNext.accept(obj);
        } catch (Throwable th) {
            oOooOoOooO.m19025oOooooOooo(th);
            ((p119Oo0oOOo0oO.oOoOoOoO) get()).cancel();
            onError(th);
        }
    }

    @Override // io.reactivex.rxjava3.core.O0o00O0o00, p119Oo0oOOo0oO.InterfaceC1197oOooooOooo
    public void onSubscribe(p119Oo0oOOo0oO.oOoOoOoO oooooooo) {
        if (p114Oo0OOo0O.oOoOoOoO.m2539O000oO000o(this, oooooooo)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                oOooOoOooO.m19025oOooooOooo(th);
                oooooooo.cancel();
                onError(th);
            }
        }
    }

    @Override // p119Oo0oOOo0oO.oOoOoOoO
    public void request(long j) {
        ((p119Oo0oOOo0oO.oOoOoOoO) get()).request(j);
    }
}
