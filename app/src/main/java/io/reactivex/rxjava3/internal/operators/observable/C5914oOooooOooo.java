package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0;
import io.reactivex.rxjava3.core.InterfaceC5887O0oooO0ooo;
import io.reactivex.rxjava3.core.O0ooO0oo;
import io.reactivex.rxjava3.core.OOo0OOo0;
import io.reactivex.rxjava3.internal.util.oOOoooOOoo;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.oOoOoOoO;
import p091OOoOOOoO.C1124oOooOoOooO;
import p091OOoOOOoO.EnumC1125oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.observable.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C5914oOooooOooo extends AbstractC5886O0oo0O0oo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC5887O0oooO0ooo f15553oOooOoOooO;

    /* renamed from: io.reactivex.rxjava3.internal.operators.observable.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AtomicReference implements O0ooO0oo, oOoOoOoO {
        private static final long serialVersionUID = -3434801548987643227L;
        final OOo0OOo0 observer;

        public oOooOoOooO(OOo0OOo0 oOo0OOo0) {
            this.observer = oOo0OOo0;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            EnumC1125oOooooOooo.m1898oOooOoOooO(this);
        }

        @Override // io.reactivex.rxjava3.core.O0ooO0oo, p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return EnumC1125oOooooOooo.m1899oOooooOooo((oOoOoOoO) get());
        }

        @Override // io.reactivex.rxjava3.core.O0ooO0oo
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo13821oOoOoOoO(oOoOoOoO oooooooo) {
            EnumC1125oOooooOooo.m1894O0OOoO0OOo(this, oooooooo);
        }

        @Override // io.reactivex.rxjava3.core.O0ooO0oo
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo13822oOooOoOooO(Throwable th) {
            if (th == null) {
                th = oOOoooOOoo.m13952oOooooOooo("onError called with a null Throwable.");
            }
            if (isDisposed()) {
                return false;
            }
            try {
                this.observer.onError(th);
                dispose();
                return true;
            } catch (Throwable th2) {
                dispose();
                throw th2;
            }
        }

        @Override // io.reactivex.rxjava3.core.O0ooO0oo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo13823oOooooOooo(p079OOOoOOOo.oOoOoOoO oooooooo) {
            mo13821oOoOoOoO(new C1124oOooOoOooO(oooooooo));
        }

        @Override // io.reactivex.rxjava3.core.O0O0oO0O0o
        public void onComplete() {
            if (isDisposed()) {
                return;
            }
            try {
                this.observer.onComplete();
            } finally {
                dispose();
            }
        }

        @Override // io.reactivex.rxjava3.core.O0O0oO0O0o
        public void onError(Throwable th) {
            if (mo13822oOooOoOooO(th)) {
                return;
            }
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
        }

        @Override // io.reactivex.rxjava3.core.O0O0oO0O0o
        public void onNext(Object obj) {
            if (obj == null) {
                onError(oOOoooOOoo.m13952oOooooOooo("onNext called with a null value."));
            } else {
                if (isDisposed()) {
                    return;
                }
                this.observer.onNext(obj);
            }
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", oOooOoOooO.class.getSimpleName(), super.toString());
        }
    }

    public C5914oOooooOooo(InterfaceC5887O0oooO0ooo interfaceC5887O0oooO0ooo) {
        this.f15553oOooOoOooO = interfaceC5887O0oooO0ooo;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo13815O0o0OO0o0O(OOo0OOo0 oOo0OOo0) {
        oOooOoOooO oooooooooo = new oOooOoOooO(oOo0OOo0);
        oOo0OOo0.onSubscribe(oooooooooo);
        try {
            this.f15553oOooOoOooO.mo5656oOooOoOooO(oooooooooo);
        } catch (Throwable th) {
            p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
            oooooooooo.onError(th);
        }
    }
}
