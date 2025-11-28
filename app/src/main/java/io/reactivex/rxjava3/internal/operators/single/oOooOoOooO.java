package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.core.InterfaceC5890Oo0OoOo0Oo;
import io.reactivex.rxjava3.core.Oo00oOo00o;
import io.reactivex.rxjava3.core.Oo0OOOo0OO;
import io.reactivex.rxjava3.core.Oo0o0Oo0o0;
import io.reactivex.rxjava3.internal.util.oOOoooOOoo;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.oOoOoOoO;
import p091OOoOOOoO.C1124oOooOoOooO;
import p091OOoOOOoO.EnumC1125oOooooOooo;

/* renamed from: io.reactivex.rxjava3.internal.operators.single.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes8.dex */
public final class oOooOoOooO extends Oo00oOo00o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Oo0o0Oo0o0 f15554oOooOoOooO;

    /* renamed from: io.reactivex.rxjava3.internal.operators.single.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static final class C0667oOooOoOooO extends AtomicReference implements Oo0OOOo0OO, oOoOoOoO {
        private static final long serialVersionUID = -2467358622224974244L;
        final InterfaceC5890Oo0OoOo0Oo downstream;

        public C0667oOooOoOooO(InterfaceC5890Oo0OoOo0Oo interfaceC5890Oo0OoOo0Oo) {
            this.downstream = interfaceC5890Oo0OoOo0Oo;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public void m13888O0O0oO0O0o(oOoOoOoO oooooooo) {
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
        public void m13889oOoOoOoO(Throwable th) {
            if (mo13827oOooOoOooO(th)) {
                return;
            }
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
        }

        @Override // io.reactivex.rxjava3.core.Oo0OOOo0OO
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo13827oOooOoOooO(Throwable th) {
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

        @Override // io.reactivex.rxjava3.core.Oo0OOOo0OO
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo13828oOooooOooo(p079OOOoOOOo.oOoOoOoO oooooooo) {
            m13888O0O0oO0O0o(new C1124oOooOoOooO(oooooooo));
        }

        @Override // io.reactivex.rxjava3.core.Oo0OOOo0OO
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
            return String.format("%s{%s}", C0667oOooOoOooO.class.getSimpleName(), super.toString());
        }
    }

    public oOooOoOooO(Oo0o0Oo0o0 oo0o0Oo0o0) {
        this.f15554oOooOoOooO = oo0o0Oo0o0;
    }

    @Override // io.reactivex.rxjava3.core.Oo00oOo00o
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo13825oOoOoOoO(InterfaceC5890Oo0OoOo0Oo interfaceC5890Oo0OoOo0Oo) {
        C0667oOooOoOooO c0667oOooOoOooO = new C0667oOooOoOooO(interfaceC5890Oo0OoOo0Oo);
        interfaceC5890Oo0OoOo0Oo.onSubscribe(c0667oOooOoOooO);
        try {
            this.f15554oOooOoOooO.mo5655oOooOoOooO(c0667oOooOoOooO);
        } catch (Throwable th) {
            p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
            c0667oOooOoOooO.m13889oOoOoOoO(th);
        }
    }
}
