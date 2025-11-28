package io.reactivex.rxjava3.core;

import java.util.Objects;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.core.Oo00oƀOo00oરƀ */
/* loaded from: classes8.dex */
public abstract class Oo00oOo00o implements InterfaceC5891Oo0oOOo0oO {
    /* renamed from: oOoooĚoOoooюĚ */
    public static Oo00oOo00o m13824oOooooOooo(Oo0o0Oo0o0 oo0o0Oo0o0) {
        Objects.requireNonNull(oo0o0Oo0o0, "source is null");
        return oOooOoOooO.m2815O0oO0O0oO0(new io.reactivex.rxjava3.internal.operators.single.oOooOoOooO(oo0o0Oo0o0));
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract void mo13825oOoOoOoO(InterfaceC5890Oo0OoOo0Oo interfaceC5890Oo0OoOo0Oo);

    @Override // io.reactivex.rxjava3.core.InterfaceC5891Oo0oOOo0oO
    /* renamed from: oOooOęoOooOၑę */
    public final void mo13826oOooOoOooO(InterfaceC5890Oo0OoOo0Oo interfaceC5890Oo0OoOo0Oo) {
        Objects.requireNonNull(interfaceC5890Oo0OoOo0Oo, "observer is null");
        InterfaceC5890Oo0OoOo0Oo interfaceC5890Oo0OoOo0OoM2825Oo0OOOo0OO = oOooOoOooO.m2825Oo0OOOo0OO(this, interfaceC5890Oo0OoOo0Oo);
        Objects.requireNonNull(interfaceC5890Oo0OoOo0OoM2825Oo0OOOo0OO, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            mo13825oOoOoOoO(interfaceC5890Oo0OoOo0OoM2825Oo0OOOo0OO);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
