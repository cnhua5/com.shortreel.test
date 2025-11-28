package p064OO0oOO0o;

import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import java.util.concurrent.Callable;
import p079OOOoOOOo.O000oO000o;

/* renamed from: OO0oΆOO0oħΆ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static volatile O000oO000o f1705oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static volatile O000oO000o f1706oOooooOooo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static AbstractC5888OOoOOOoO m1324O000oO000o(AbstractC5888OOoOOOoO abstractC5888OOoOOOoO) {
        if (abstractC5888OOoOOOoO == null) {
            throw new NullPointerException("scheduler == null");
        }
        O000oO000o o000oO000o = f1706oOooooOooo;
        return o000oO000o == null ? abstractC5888OOoOOOoO : (AbstractC5888OOoOOOoO) m1327oOooOoOooO(o000oO000o, abstractC5888OOoOOOoO);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static AbstractC5888OOoOOOoO m1325oOOoooOOoo(Callable callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        O000oO000o o000oO000o = f1705oOooOoOooO;
        return o000oO000o == null ? m1326oOoOoOoO(callable) : m1328oOooooOooo(o000oO000o, callable);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static AbstractC5888OOoOOOoO m1326oOoOoOoO(Callable callable) {
        try {
            AbstractC5888OOoOOOoO abstractC5888OOoOOOoO = (AbstractC5888OOoOOOoO) callable.call();
            if (abstractC5888OOoOOOoO != null) {
                return abstractC5888OOoOOOoO;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw p322ooOoooOo.oOooOoOooO.m19024oOooOoOooO(th);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Object m1327oOooOoOooO(O000oO000o o000oO000o, Object obj) {
        try {
            return o000oO000o.apply(obj);
        } catch (Throwable th) {
            throw p322ooOoooOo.oOooOoOooO.m19024oOooOoOooO(th);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static AbstractC5888OOoOOOoO m1328oOooooOooo(O000oO000o o000oO000o, Callable callable) {
        AbstractC5888OOoOOOoO abstractC5888OOoOOOoO = (AbstractC5888OOoOOOoO) m1327oOooOoOooO(o000oO000o, callable);
        if (abstractC5888OOoOOOoO != null) {
            return abstractC5888OOoOOOoO;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }
}
