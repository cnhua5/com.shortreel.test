package io.reactivex.rxjava3.core;

import io.reactivex.rxjava3.internal.operators.maybe.C5911oOooooOooo;
import java.util.Objects;
import java.util.concurrent.Callable;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.core.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC5881O0o0OO0o0O implements InterfaceC5885O0oOoO0oOo {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static AbstractC5881O0o0OO0o0O m13799oOoOoOoO(Callable callable) {
        Objects.requireNonNull(callable, "callable is null");
        return oOooOoOooO.m2813O0o0OO0o0O(new C5911oOooooOooo(callable));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static AbstractC5881O0o0OO0o0O m13800oOooooOooo(InterfaceC5884O0oOOO0oOO interfaceC5884O0oOOO0oOO) {
        Objects.requireNonNull(interfaceC5884O0oOOO0oOO, "onSubscribe is null");
        return oOooOoOooO.m2813O0o0OO0o0O(new io.reactivex.rxjava3.internal.operators.maybe.oOooOoOooO(interfaceC5884O0oOOO0oOO));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public abstract void mo13801oOOoooOOoo(InterfaceC5883O0oO0O0oO0 interfaceC5883O0oO0O0oO0);

    @Override // io.reactivex.rxjava3.core.InterfaceC5885O0oOoO0oOo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void mo13802oOooOoOooO(InterfaceC5883O0oO0O0oO0 interfaceC5883O0oO0O0oO0) {
        Objects.requireNonNull(interfaceC5883O0oO0O0oO0, "observer is null");
        InterfaceC5883O0oO0O0oO0 interfaceC5883O0oO0O0oO0M2823OOoOOOoO = oOooOoOooO.m2823OOoOOOoO(this, interfaceC5883O0oO0O0oO0);
        Objects.requireNonNull(interfaceC5883O0oO0O0oO0M2823OOoOOOoO, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            mo13801oOOoooOOoo(interfaceC5883O0oO0O0oO0M2823OOoOOOoO);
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
