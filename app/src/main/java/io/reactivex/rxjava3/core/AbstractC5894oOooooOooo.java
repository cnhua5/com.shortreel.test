package io.reactivex.rxjava3.core;

import io.reactivex.rxjava3.internal.observers.C5897oOooooOooo;
import java.util.Objects;
import p070OOOOoOOOOo.oOoOoOoO;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.core.oOoooĚoOoooюĚ */
/* loaded from: classes8.dex */
public abstract class AbstractC5894oOooooOooo implements O00ooO00oo {
    /* renamed from: O000oŠO000o͗Š */
    public static NullPointerException m13831O000oO000o(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static AbstractC5894oOooooOooo m13832oOooooOooo(O000oO000o o000oO000o) {
        Objects.requireNonNull(o000oO000o, "source is null");
        return oOooOoOooO.m2811O0OooO0Ooo(new io.reactivex.rxjava3.internal.operators.completable.oOooOoOooO(o000oO000o));
    }

    /* renamed from: oOOooşoOOooವş */
    public abstract void mo13833oOOoooOOoo(oOOoooOOoo oooooooooo);

    /* renamed from: oOoOŞoOoO๓Ş */
    public final oOoOoOoO m13834oOoOoOoO() {
        C5897oOooooOooo c5897oOooooOooo = new C5897oOooooOooo();
        mo13773oOooOoOooO(c5897oOooooOooo);
        return c5897oOooooOooo;
    }

    @Override // io.reactivex.rxjava3.core.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public final void mo13773oOooOoOooO(oOOoooOOoo oooooooooo) {
        Objects.requireNonNull(oooooooooo, "observer is null");
        try {
            oOOoooOOoo ooooooooooM2822OOo0OOo0 = oOooOoOooO.m2822OOo0OOo0(this, oooooooooo);
            Objects.requireNonNull(ooooooooooM2822OOo0OOo0, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo13833oOOoooOOoo(ooooooooooM2822OOo0OOo0);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
            oOooOoOooO.m2817O0oOoO0oOo(th);
            throw m13831O000oO000o(th);
        }
    }
}
