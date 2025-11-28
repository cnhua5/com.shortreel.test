package p124Oo0oOo0o;

import io.reactivex.rxjava3.core.AbstractC5881O0o0OO0o0O;
import io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0;
import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import io.reactivex.rxjava3.core.AbstractC5894oOooooOooo;
import io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0;
import io.reactivex.rxjava3.core.InterfaceC5890Oo0OoOo0Oo;
import io.reactivex.rxjava3.core.OOo0OOo0;
import io.reactivex.rxjava3.core.Oo00oOo00o;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.exceptions.QueueOverflowException;
import io.reactivex.rxjava3.exceptions.UndeliverableException;
import java.util.Objects;
import java.util.concurrent.Executor;
import p079OOOoOOOo.O000oO000o;
import p079OOOoOOOo.O0OOoO0OOo;
import p079OOOoOOOo.oOOoooOOoo;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;

/* renamed from: Oo0oΓOo0oڨΓ.oOooOęoOooOၑę */
/* loaded from: classes8.dex */
public abstract class oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š */
    public static volatile O000oO000o f3405O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public static volatile O000oO000o f3406O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static volatile O000oO000o f3407O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static volatile O000oO000o f3408O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static volatile O000oO000o f3409O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public static volatile O000oO000o f3410O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static volatile O000oO000o f3411O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static volatile O000oO000o f3412O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public static volatile O000oO000o f3413O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public static volatile O000oO000o f3414O0oO0O0oO0;

    /* renamed from: oOOooşoOOooವş */
    public static volatile O000oO000o f3415oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public static volatile O000oO000o f3416oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public static volatile oOOoooOOoo f3417oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public static volatile O000oO000o f3418oOooooOooo;

    /* renamed from: O000oŠO000o͗Š */
    public static AbstractC5888OOoOOOoO m2806O000oO000o(O0OOoO0OOo o0OOoO0OOo) {
        Objects.requireNonNull(o0OOoO0OOo, "Scheduler Supplier can't be null");
        O000oO000o o000oO000o = f3416oOoOoOoO;
        return o000oO000o == null ? m2828oOoOoOoO(o0OOoO0OOo) : m2830oOooooOooo(o000oO000o, o0OOoO0OOo);
    }

    /* renamed from: O00ooťO00ooӂť */
    public static AbstractC5888OOoOOOoO m2807O00ooO00oo(O0OOoO0OOo o0OOoO0OOo) {
        Objects.requireNonNull(o0OOoO0OOo, "Scheduler Supplier can't be null");
        O000oO000o o000oO000o = f3405O000oO000o;
        return o000oO000o == null ? m2828oOoOoOoO(o0OOoO0OOo) : m2830oOooooOooo(o000oO000o, o0OOoO0OOo);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static AbstractC5888OOoOOOoO m2808O0O0oO0O0o(O0OOoO0OOo o0OOoO0OOo) {
        Objects.requireNonNull(o0OOoO0OOo, "Scheduler Supplier can't be null");
        O000oO000o o000oO000o = f3406O00ooO00oo;
        return o000oO000o == null ? m2828oOoOoOoO(o0OOoO0OOo) : m2830oOooooOooo(o000oO000o, o0OOoO0OOo);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static AbstractC5888OOoOOOoO m2809O0OOoO0OOo(O0OOoO0OOo o0OOoO0OOo) {
        Objects.requireNonNull(o0OOoO0OOo, "Scheduler Supplier can't be null");
        O000oO000o o000oO000o = f3415oOOoooOOoo;
        return o000oO000o == null ? m2828oOoOoOoO(o0OOoO0OOo) : m2830oOooooOooo(o000oO000o, o0OOoO0OOo);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static boolean m2810O0Oo0O0Oo0(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof QueueOverflowException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    /* renamed from: O0OooūO0Oooېū */
    public static AbstractC5894oOooooOooo m2811O0OooO0Ooo(AbstractC5894oOooooOooo abstractC5894oOooooOooo) {
        O000oO000o o000oO000o = f3414O0oO0O0oO0;
        return o000oO000o != null ? (AbstractC5894oOooooOooo) m2829oOooOoOooO(o000oO000o, abstractC5894oOooooOooo) : abstractC5894oOooooOooo;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static io.reactivex.rxjava3.core.O0OOoO0OOo m2812O0o00O0o00(io.reactivex.rxjava3.core.O0OOoO0OOo o0OOoO0OOo) {
        O000oO000o o000oO000o = f3410O0OooO0Ooo;
        return o000oO000o != null ? (io.reactivex.rxjava3.core.O0OOoO0OOo) m2829oOooOoOooO(o000oO000o, o0OOoO0OOo) : o0OOoO0OOo;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static AbstractC5881O0o0OO0o0O m2813O0o0OO0o0O(AbstractC5881O0o0OO0o0O abstractC5881O0o0OO0o0O) {
        O000oO000o o000oO000o = f3412O0o0OO0o0O;
        return o000oO000o != null ? (AbstractC5881O0o0OO0o0O) m2829oOooOoOooO(o000oO000o, abstractC5881O0o0OO0o0O) : abstractC5881O0o0OO0o0O;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static AbstractC5886O0oo0O0oo0 m2814O0o0oO0o0o(AbstractC5886O0oo0O0oo0 abstractC5886O0oo0O0oo0) {
        O000oO000o o000oO000o = f3411O0o00O0o00;
        return o000oO000o != null ? (AbstractC5886O0oo0O0oo0) m2829oOooOoOooO(o000oO000o, abstractC5886O0oo0O0oo0) : abstractC5886O0oo0O0oo0;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static Oo00oOo00o m2815O0oO0O0oO0(Oo00oOo00o oo00oOo00o) {
        O000oO000o o000oO000o = f3413O0o0oO0o0o;
        return o000oO000o != null ? (Oo00oOo00o) m2829oOooOoOooO(o000oO000o, oo00oOo00o) : oo00oOo00o;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static AbstractC5888OOoOOOoO m2816O0oOOO0oOO(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        O000oO000o o000oO000o = f3407O0O0oO0O0o;
        return o000oO000o == null ? abstractC5888OOoOOOoO : (AbstractC5888OOoOOOoO) m2829oOooOoOooO(o000oO000o, abstractC5888OOoOOOoO);
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static void m2817O0oOoO0oOo(Throwable th) {
        oOOoooOOoo oooooooooo = f3417oOooOoOooO;
        if (th == null) {
            th = io.reactivex.rxjava3.internal.util.oOOoooOOoo.m13952oOooooOooo("onError called with a null Throwable.");
        } else if (!m2810O0Oo0O0Oo0(th)) {
            th = new UndeliverableException(th);
        }
        if (oooooooooo != null) {
            try {
                oooooooooo.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                m2826Oo0OoOo0Oo(th2);
            }
        }
        th.printStackTrace();
        m2826Oo0OoOo0Oo(th);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static AbstractC5888OOoOOOoO m2818O0oo0O0oo0(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        O000oO000o o000oO000o = f3409O0Oo0O0Oo0;
        return o000oO000o == null ? abstractC5888OOoOOOoO : (AbstractC5888OOoOOOoO) m2829oOooOoOooO(o000oO000o, abstractC5888OOoOOOoO);
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static AbstractC5888OOoOOOoO m2819O0oooO0ooo(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        O000oO000o o000oO000o = f3408O0OOoO0OOo;
        return o000oO000o == null ? abstractC5888OOoOOOoO : (AbstractC5888OOoOOOoO) m2829oOooOoOooO(o000oO000o, abstractC5888OOoOOOoO);
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static Runnable m2820O0ooO0oo(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        O000oO000o o000oO000o = f3418oOooooOooo;
        return o000oO000o == null ? runnable : (Runnable) m2829oOooOoOooO(o000oO000o, runnable);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static void m2826Oo0OoOo0Oo(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    /* renamed from: oOOooşoOOooವş */
    public static AbstractC5888OOoOOOoO m2827oOOoooOOoo(Executor executor, boolean z, boolean z2) {
        return new io.reactivex.rxjava3.internal.schedulers.oOOoooOOoo(executor, z, z2);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static AbstractC5888OOoOOOoO m2828oOoOoOoO(O0OOoO0OOo o0OOoO0OOo) {
        try {
            Object obj = o0OOoO0OOo.get();
            Objects.requireNonNull(obj, "Scheduler Supplier result can't be null");
            return (AbstractC5888OOoOOOoO) obj;
        } catch (Throwable th) {
            throw io.reactivex.rxjava3.internal.util.oOOoooOOoo.m13948O00ooO00oo(th);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static Object m2829oOooOoOooO(O000oO000o o000oO000o, Object obj) {
        try {
            return o000oO000o.apply(obj);
        } catch (Throwable th) {
            throw io.reactivex.rxjava3.internal.util.oOOoooOOoo.m13948O00ooO00oo(th);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static AbstractC5888OOoOOOoO m2830oOooooOooo(O000oO000o o000oO000o, O0OOoO0OOo o0OOoO0OOo) {
        Object objM2829oOooOoOooO = m2829oOooOoOooO(o000oO000o, o0OOoO0OOo);
        Objects.requireNonNull(objM2829oOooOoOooO, "Scheduler Supplier result can't be null");
        return (AbstractC5888OOoOOOoO) objM2829oOooOoOooO;
    }

    /* renamed from: OOOoźOOOoօź */
    public static InterfaceC1197oOooooOooo m2821OOOoOOOo(io.reactivex.rxjava3.core.O0OOoO0OOo o0OOoO0OOo, InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        return interfaceC1197oOooooOooo;
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static io.reactivex.rxjava3.core.oOOoooOOoo m2822OOo0OOo0(AbstractC5894oOooooOooo abstractC5894oOooooOooo, io.reactivex.rxjava3.core.oOOoooOOoo oooooooooo) {
        return oooooooooo;
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public static InterfaceC5883O0oO0O0oO0 m2823OOoOOOoO(AbstractC5881O0o0OO0o0O abstractC5881O0o0OO0o0O, InterfaceC5883O0oO0O0oO0 interfaceC5883O0oO0O0oO0) {
        return interfaceC5883O0oO0O0oO0;
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public static OOo0OOo0 m2824Oo00oOo00o(AbstractC5886O0oo0O0oo0 abstractC5886O0oo0O0oo0, OOo0OOo0 oOo0OOo0) {
        return oOo0OOo0;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public static InterfaceC5890Oo0OoOo0Oo m2825Oo0OOOo0OO(Oo00oOo00o oo00oOo00o, InterfaceC5890Oo0OoOo0Oo interfaceC5890Oo0OoOo0Oo) {
        return interfaceC5890Oo0OoOo0Oo;
    }
}
