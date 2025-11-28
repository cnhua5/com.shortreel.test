package io.reactivex.rxjava3.internal.operators.completable;

import io.reactivex.rxjava3.core.AbstractC5894oOooooOooo;
import io.reactivex.rxjava3.core.InterfaceC5892oOoOoOoO;
import io.reactivex.rxjava3.core.O000oO000o;
import io.reactivex.rxjava3.core.oOOoooOOoo;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.oOoOoOoO;
import p091OOoOOOoO.C1124oOooOoOooO;
import p091OOoOOOoO.EnumC1125oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.completable.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes8.dex */
public final class oOooOoOooO extends AbstractC5894oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O000oO000o f15481oOooOoOooO;

    /* renamed from: io.reactivex.rxjava3.internal.operators.completable.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static final class C0658oOooOoOooO extends AtomicReference implements InterfaceC5892oOoOoOoO, oOoOoOoO {
        private static final long serialVersionUID = -2467358622224974244L;
        final oOOoooOOoo downstream;

        public C0658oOooOoOooO(oOOoooOOoo oooooooooo) {
            this.downstream = oooooooooo;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public void m13842O0O0oO0O0o(oOoOoOoO oooooooo) {
            EnumC1125oOooooOooo.m1894O0OOoO0OOo(this, oooooooo);
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            EnumC1125oOooooOooo.m1898oOooOoOooO(this);
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return EnumC1125oOooooOooo.m1899oOooooOooo((oOoOoOoO) get());
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m13843oOoOoOoO(Throwable th) {
            if (mo13829oOooOoOooO(th)) {
                return;
            }
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
        }

        @Override // io.reactivex.rxjava3.core.InterfaceC5892oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo13829oOooOoOooO(Throwable th) {
            oOoOoOoO oooooooo;
            if (th == null) {
                th = io.reactivex.rxjava3.internal.util.oOOoooOOoo.m13952oOooooOooo("onError called with a null Throwable.");
            }
            Object obj = get();
            EnumC1125oOooooOooo enumC1125oOooooOooo = EnumC1125oOooooOooo.DISPOSED;
            if (obj == enumC1125oOooooOooo || (oooooooo = (oOoOoOoO) getAndSet(enumC1125oOooooOooo)) == enumC1125oOooooOooo) {
                return false;
            }
            try {
                this.downstream.onError(th);
            } finally {
                if (oooooooo != null) {
                    oooooooo.dispose();
                }
            }
        }

        @Override // io.reactivex.rxjava3.core.InterfaceC5892oOoOoOoO
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo13830oOooooOooo(p079OOOoOOOo.oOoOoOoO oooooooo) {
            m13842O0O0oO0O0o(new C1124oOooOoOooO(oooooooo));
        }

        @Override // io.reactivex.rxjava3.core.InterfaceC5892oOoOoOoO
        public void onComplete() {
            oOoOoOoO oooooooo;
            Object obj = get();
            EnumC1125oOooooOooo enumC1125oOooooOooo = EnumC1125oOooooOooo.DISPOSED;
            if (obj == enumC1125oOooooOooo || (oooooooo = (oOoOoOoO) getAndSet(enumC1125oOooooOooo)) == enumC1125oOooooOooo) {
                return;
            }
            try {
                this.downstream.onComplete();
            } finally {
                if (oooooooo != null) {
                    oooooooo.dispose();
                }
            }
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", C0658oOooOoOooO.class.getSimpleName(), super.toString());
        }
    }

    public oOooOoOooO(O000oO000o o000oO000o) {
        this.f15481oOooOoOooO = o000oO000o;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5894oOooooOooo
    /* renamed from: oOOooşoOOooವş */
    public void mo13833oOOoooOOoo(oOOoooOOoo oooooooooo) {
        C0658oOooOoOooO c0658oOooOoOooO = new C0658oOooOoOooO(oooooooooo);
        oooooooooo.onSubscribe(c0658oOooOoOooO);
        try {
            this.f15481oOooOoOooO.mo13772oOooOoOooO(c0658oOooOoOooO);
        } catch (Throwable th) {
            p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
            c0658oOooOoOooO.m13843oOoOoOoO(th);
        }
    }
}
