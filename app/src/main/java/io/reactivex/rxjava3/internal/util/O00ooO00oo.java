package io.reactivex.rxjava3.internal.util;

import java.io.Serializable;
import java.util.Objects;
import p119Oo0oOOo0oO.InterfaceC1197oOooooOooo;
import p119Oo0oOOo0oO.oOoOoOoO;

/* renamed from: io.reactivex.rxjava3.internal.util.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes8.dex */
public enum O00ooO00oo {
    COMPLETE;

    /* renamed from: io.reactivex.rxjava3.internal.util.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;
        final Throwable e;

        public oOooOoOooO(Throwable th) {
            this.e = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof oOooOoOooO) {
                return Objects.equals(this.e, ((oOooOoOooO) obj).e);
            }
            return false;
        }

        public int hashCode() {
            return this.e.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.e + "]";
        }
    }

    /* renamed from: io.reactivex.rxjava3.internal.util.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5931oOooooOooo implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
        final oOoOoOoO upstream;

        public C5931oOooooOooo(oOoOoOoO oooooooo) {
            this.upstream = oooooooo;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.upstream + "]";
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Object m13935O000oO000o(oOoOoOoO oooooooo) {
        return new C5931oOooooOooo(oooooooo);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Object m13936oOOoooOOoo(Object obj) {
        return obj;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Object m13937oOoOoOoO(Throwable th) {
        return new oOooOoOooO(th);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m13938oOooOoOooO(Object obj, InterfaceC1197oOooooOooo interfaceC1197oOooooOooo) {
        if (obj == COMPLETE) {
            interfaceC1197oOooooOooo.onComplete();
            return true;
        }
        if (obj instanceof oOooOoOooO) {
            interfaceC1197oOooooOooo.onError(((oOooOoOooO) obj).e);
            return true;
        }
        if (obj instanceof C5931oOooooOooo) {
            interfaceC1197oOooooOooo.onSubscribe(((C5931oOooooOooo) obj).upstream);
            return false;
        }
        interfaceC1197oOooooOooo.onNext(obj);
        return false;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Object m13939oOooooOooo() {
        return COMPLETE;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }
}
