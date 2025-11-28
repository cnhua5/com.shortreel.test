package androidx.core.util;

import java.util.Objects;

/* loaded from: classes.dex */
public interface Predicate<T> {
    static <T> Predicate<T> isEqual(final Object obj) {
        return obj == null ? new Predicate() { // from class: androidx.core.util.oOoooĚoOoooюĚ
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj2) {
                return Objects.isNull(obj2);
            }
        } : new Predicate() { // from class: androidx.core.util.oOoOŞoOoO๓Ş
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj2) {
                return obj.equals(obj2);
            }
        };
    }

    static <T> Predicate<T> not(Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return predicate.negate();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    static /* synthetic */ boolean m4880oOOoooOOoo(Predicate predicate, Predicate predicate2, Object obj) {
        return predicate.test(obj) || predicate2.test(obj);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    static /* synthetic */ boolean m4882oOooOoOooO(Predicate predicate, Object obj) {
        return !predicate.test(obj);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    static /* synthetic */ boolean m4883oOooooOooo(Predicate predicate, Predicate predicate2, Object obj) {
        return predicate.test(obj) && predicate2.test(obj);
    }

    default Predicate<T> and(final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return new Predicate() { // from class: androidx.core.util.oOOooşoOOooವş
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Predicate.m4883oOooooOooo(this.f5802oOooOoOooO, predicate, obj);
            }
        };
    }

    default Predicate<T> negate() {
        return new Predicate() { // from class: androidx.core.util.O000oŠO000o͗Š
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Predicate.m4882oOooOoOooO(this.f5801oOooOoOooO, obj);
            }
        };
    }

    default Predicate<T> or(final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return new Predicate() { // from class: androidx.core.util.oOooOęoOooOၑę
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Predicate.m4880oOOoooOOoo(this.f5805oOooOoOooO, predicate, obj);
            }
        };
    }

    boolean test(T t);
}
