package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.core.AbstractC5881O0o0OO0o0O;
import io.reactivex.rxjava3.core.InterfaceC5882O0o0oO0o0o;
import io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0;
import io.reactivex.rxjava3.core.InterfaceC5884O0oOOO0oOO;
import io.reactivex.rxjava3.internal.util.oOOoooOOoo;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.oOoOoOoO;
import p091OOoOOOoO.C1124oOooOoOooO;
import p091OOoOOOoO.EnumC1125oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.maybe.oOooOęoOooOၑę */
/* loaded from: classes8.dex */
public final class oOooOoOooO extends AbstractC5881O0o0OO0o0O {

    /* renamed from: oOOooşoOOooವş */
    public final InterfaceC5884O0oOOO0oOO f15536oOOoooOOoo;

    /* renamed from: io.reactivex.rxjava3.internal.operators.maybe.oOooOęoOooOၑę$oOooOęoOooOၑę */
    public static final class C0664oOooOoOooO extends AtomicReference implements InterfaceC5882O0o0oO0o0o, oOoOoOoO {
        private static final long serialVersionUID = -2467358622224974244L;
        final InterfaceC5883O0oO0O0oO0 downstream;

        public C0664oOooOoOooO(InterfaceC5883O0oO0O0oO0 interfaceC5883O0oO0O0oO0) {
            this.downstream = interfaceC5883O0oO0O0oO0;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void m13873O0O0oO0O0o(oOoOoOoO oooooooo) {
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

        /* renamed from: oOoOŞoOoO๓Ş */
        public void m13874oOoOoOoO(Throwable th) {
            if (mo13803oOooOoOooO(th)) {
                return;
            }
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
        }

        @Override // io.reactivex.rxjava3.core.InterfaceC5882O0o0oO0o0o
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo13803oOooOoOooO(Throwable th) {
            oOoOoOoO oooooooo;
            if (th == null) {
                th = oOOoooOOoo.m13952oOooooOooo("onError called with a null Throwable.");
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

        @Override // io.reactivex.rxjava3.core.InterfaceC5882O0o0oO0o0o
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo13804oOooooOooo(p079OOOoOOOo.oOoOoOoO oooooooo) {
            m13873O0O0oO0O0o(new C1124oOooOoOooO(oooooooo));
        }

        @Override // io.reactivex.rxjava3.core.InterfaceC5882O0o0oO0o0o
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

        @Override // io.reactivex.rxjava3.core.InterfaceC5882O0o0oO0o0o
        public void onSuccess(Object obj) {
            oOoOoOoO oooooooo;
            Object obj2 = get();
            EnumC1125oOooooOooo enumC1125oOooooOooo = EnumC1125oOooooOooo.DISPOSED;
            if (obj2 == enumC1125oOooooOooo || (oooooooo = (oOoOoOoO) getAndSet(enumC1125oOooooOooo)) == enumC1125oOooooOooo) {
                return;
            }
            try {
                if (obj == null) {
                    this.downstream.onError(oOOoooOOoo.m13952oOooooOooo("onSuccess called with a null value."));
                } else {
                    this.downstream.onSuccess(obj);
                }
                if (oooooooo != null) {
                    oooooooo.dispose();
                }
            } catch (Throwable th) {
                if (oooooooo != null) {
                    oooooooo.dispose();
                }
                throw th;
            }
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", C0664oOooOoOooO.class.getSimpleName(), super.toString());
        }
    }

    public oOooOoOooO(InterfaceC5884O0oOOO0oOO interfaceC5884O0oOOO0oOO) {
        this.f15536oOOoooOOoo = interfaceC5884O0oOOO0oOO;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5881O0o0OO0o0O
    /* renamed from: oOOooşoOOooವş */
    public void mo13801oOOoooOOoo(InterfaceC5883O0oO0O0oO0 interfaceC5883O0oO0O0oO0) {
        C0664oOooOoOooO c0664oOooOoOooO = new C0664oOooOoOooO(interfaceC5883O0oO0O0oO0);
        interfaceC5883O0oO0O0oO0.onSubscribe(c0664oOooOoOooO);
        try {
            this.f15536oOOoooOOoo.mo13805oOooOoOooO(c0664oOooOoOooO);
        } catch (Throwable th) {
            p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
            c0664oOooOoOooO.m13874oOoOoOoO(th);
        }
    }
}
