package io.reactivex.rxjava3.core;

import io.reactivex.rxjava3.internal.operators.flowable.C5904O0oOOO0oOO;
import io.reactivex.rxjava3.internal.operators.flowable.O0O0oO0O0o;
import io.reactivex.rxjava3.internal.operators.observable.C5914oOooooOooo;
import io.reactivex.rxjava3.internal.operators.observable.O00ooO00oo;
import io.reactivex.rxjava3.internal.operators.observable.oOOoooOOoo;
import io.reactivex.rxjava3.internal.operators.observable.oOoOoOoO;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p079OOOoOOOo.InterfaceC1097oOooOoOooO;
import p079OOOoOOOo.O000oO000o;
import p095OOooOOoo.AbstractC1140oOooooOooo;

/* renamed from: io.reactivex.rxjava3.core.O0oo0ŴO0oo0ဉŴ */
/* loaded from: classes8.dex */
public abstract class AbstractC5886O0oo0O0oo0 implements OOOoOOOo {

    /* renamed from: io.reactivex.rxjava3.core.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public static final /* synthetic */ int[] f15459oOooOoOooO;

        static {
            int[] iArr = new int[EnumC5893oOooOoOooO.values().length];
            f15459oOooOoOooO = iArr;
            try {
                iArr[EnumC5893oOooOoOooO.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15459oOooOoOooO[EnumC5893oOooOoOooO.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15459oOooOoOooO[EnumC5893oOooOoOooO.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15459oOooOoOooO[EnumC5893oOooOoOooO.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public static AbstractC5886O0oo0O0oo0 m13806O00ooO00oo(long j, long j2, TimeUnit timeUnit) {
        return m13807O0O0oO0O0o(j, j2, timeUnit, p080OOOoOOOo.oOooOoOooO.m1619oOooOoOooO());
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static AbstractC5886O0oo0O0oo0 m13807O0O0oO0O0o(long j, long j2, TimeUnit timeUnit, AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC5888OOoOOOoO, "scheduler is null");
        return p124Oo0oOo0o.oOooOoOooO.m2814O0o0oO0o0o(new oOOoooOOoo(Math.max(0L, j), Math.max(0L, j2), timeUnit, abstractC5888OOoOOOoO));
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static AbstractC5886O0oo0O0oo0 m13808oOoOoOoO(InterfaceC5887O0oooO0ooo interfaceC5887O0oooO0ooo) {
        Objects.requireNonNull(interfaceC5887O0oooO0ooo, "source is null");
        return p124Oo0oOo0o.oOooOoOooO.m2814O0o0oO0o0o(new C5914oOooooOooo(interfaceC5887O0oooO0ooo));
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static int m13809oOooooOooo() {
        return O0OOoO0OOo.m13779oOooOoOooO();
    }

    /* renamed from: O000oŠO000o͗Š */
    public final AbstractC5886O0oo0O0oo0 m13810O000oO000o(O000oO000o o000oO000o, boolean z) {
        Objects.requireNonNull(o000oO000o, "mapper is null");
        return p124Oo0oOo0o.oOooOoOooO.m2814O0o0oO0o0o(new oOoOoOoO(this, o000oO000o, z));
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final AbstractC5886O0oo0O0oo0 m13811O0OOoO0OOo(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        return m13812O0Oo0O0Oo0(abstractC5888OOoOOOoO, false, m13809oOooooOooo());
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final AbstractC5886O0oo0O0oo0 m13812O0Oo0O0Oo0(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO, boolean z, int i) {
        Objects.requireNonNull(abstractC5888OOoOOOoO, "scheduler is null");
        AbstractC1140oOooooOooo.m2067oOooOoOooO(i, "bufferSize");
        return p124Oo0oOo0o.oOooOoOooO.m2814O0o0oO0o0o(new io.reactivex.rxjava3.internal.operators.observable.O000oO000o(this, abstractC5888OOoOOOoO, z, i));
    }

    /* renamed from: O0OooūO0Oooېū */
    public final p070OOOOoOOOOo.oOoOoOoO m13813O0OooO0Ooo(p079OOOoOOOo.oOOoooOOoo oooooooooo) {
        return m13814O0o00O0o00(oooooooooo, p095OOooOOoo.oOooOoOooO.f2635O00ooO00oo, p095OOooOOoo.oOooOoOooO.f2642oOoOoOoO);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final p070OOOOoOOOOo.oOoOoOoO m13814O0o00O0o00(p079OOOoOOOo.oOOoooOOoo oooooooooo, p079OOOoOOOo.oOOoooOOoo oooooooooo2, InterfaceC1097oOooOoOooO interfaceC1097oOooOoOooO) {
        Objects.requireNonNull(oooooooooo, "onNext is null");
        Objects.requireNonNull(oooooooooo2, "onError is null");
        Objects.requireNonNull(interfaceC1097oOooOoOooO, "onComplete is null");
        io.reactivex.rxjava3.internal.observers.oOoOoOoO oooooooo = new io.reactivex.rxjava3.internal.observers.oOoOoOoO(oooooooooo, oooooooooo2, interfaceC1097oOooOoOooO, p095OOooOOoo.oOooOoOooO.m2063oOooOoOooO());
        mo13820oOooOoOooO(oooooooo);
        return oooooooo;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public abstract void mo13815O0o0OO0o0O(OOo0OOo0 oOo0OOo0);

    /* renamed from: O0o0oůO0o0oͻů */
    public final AbstractC5886O0oo0O0oo0 m13816O0o0oO0o0o(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        Objects.requireNonNull(abstractC5888OOoOOOoO, "scheduler is null");
        return p124Oo0oOo0o.oOooOoOooO.m2814O0o0oO0o0o(new O00ooO00oo(this, abstractC5888OOoOOOoO));
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public final O0OOoO0OOo m13817O0oO0O0oO0(EnumC5893oOooOoOooO enumC5893oOooOoOooO) {
        Objects.requireNonNull(enumC5893oOooOoOooO, "strategy is null");
        O0O0oO0O0o o0O0oO0O0o = new O0O0oO0O0o(this);
        int i = oOooOoOooO.f15459oOooOoOooO[enumC5893oOooOoOooO.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? o0O0oO0O0o.m13786O0oOOO0oOO() : p124Oo0oOo0o.oOooOoOooO.m2812O0o00O0o00(new C5904O0oOOO0oOO(o0O0oO0O0o)) : o0O0oO0O0o : o0O0oO0O0o.m13790O0ooO0oo() : o0O0oO0O0o.m13788O0oo0O0oo0();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final AbstractC5886O0oo0O0oo0 m13818O0oOOO0oOO(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        Objects.requireNonNull(abstractC5888OOoOOOoO, "scheduler is null");
        return p124Oo0oOo0o.oOooOoOooO.m2814O0o0oO0o0o(new io.reactivex.rxjava3.internal.operators.observable.O0O0oO0O0o(this, abstractC5888OOoOOOoO));
    }

    /* renamed from: oOOooşoOOooವş */
    public final AbstractC5886O0oo0O0oo0 m13819oOOoooOOoo(O000oO000o o000oO000o) {
        return m13810O000oO000o(o000oO000o, false);
    }

    @Override // io.reactivex.rxjava3.core.OOOoOOOo
    /* renamed from: oOooOęoOooOၑę */
    public final void mo13820oOooOoOooO(OOo0OOo0 oOo0OOo0) {
        Objects.requireNonNull(oOo0OOo0, "observer is null");
        try {
            OOo0OOo0 oOo0OOo0M2824Oo00oOo00o = p124Oo0oOo0o.oOooOoOooO.m2824Oo00oOo00o(this, oOo0OOo0);
            Objects.requireNonNull(oOo0OOo0M2824Oo00oOo00o, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo13815O0o0OO0o0O(oOo0OOo0M2824Oo00oOo00o);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            p322ooOoooOo.oOooOoOooO.m19025oOooooOooo(th);
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
