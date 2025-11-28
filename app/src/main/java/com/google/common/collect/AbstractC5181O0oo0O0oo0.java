package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.io.Serializable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.google.common.collect.O0oo0ŴO0oo0ဉŴ */
/* loaded from: classes5.dex */
public abstract class AbstractC5181O0oo0O0oo0 implements Comparable, Serializable {
    private static final long serialVersionUID = 0;
    final Comparable endpoint;

    /* renamed from: com.google.common.collect.O0oo0ŴO0oo0ဉŴ$oOoOŞoOoO๓Ş */
    public static final class oOoOoOoO extends AbstractC5181O0oo0O0oo0 {
        private static final long serialVersionUID = 0;

        public oOoOoOoO(Comparable comparable) {
            super((Comparable) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(comparable));
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        /* renamed from: O000oŠO000o͗Š */
        public void mo10847O000oO000o(StringBuilder sb) {
            sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            sb.append(this.endpoint);
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        /* renamed from: O00ooťO00ooӂť */
        public void mo10848O00ooO00oo(StringBuilder sb) {
            sb.append(this.endpoint);
            sb.append(')');
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        /* renamed from: O0OOoŨO0OOoચŨ */
        public boolean mo10850O0OOoO0OOo(Comparable comparable) {
            return C5211OoooOOoooO.m11051oOOoooOOoo(this.endpoint, comparable) <= 0;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((AbstractC5181O0oo0O0oo0) obj);
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        public int hashCode() {
            return this.endpoint.hashCode();
        }

        public String toString() {
            return "\\" + this.endpoint + "/";
        }
    }

    /* renamed from: com.google.common.collect.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends AbstractC5181O0oo0O0oo0 {

        /* renamed from: oOOooşoOOooವş */
        public static final oOooOoOooO f12429oOOoooOOoo = new oOooOoOooO();
        private static final long serialVersionUID = 0;

        public oOooOoOooO() {
            super("");
        }

        private Object readResolve() {
            return f12429oOOoooOOoo;
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        /* renamed from: O000oŠO000o͗Š */
        public void mo10847O000oO000o(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        /* renamed from: O00ooťO00ooӂť */
        public void mo10848O00ooO00oo(StringBuilder sb) {
            sb.append("+∞)");
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public Comparable mo10849O0O0oO0O0o() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        /* renamed from: O0OOoŨO0OOoચŨ */
        public boolean mo10850O0OOoO0OOo(Comparable comparable) {
            return false;
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // java.lang.Comparable
        /* renamed from: oOOooşoOOooವş */
        public int compareTo(AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo0) {
            return abstractC5181O0oo0O0oo0 == this ? 0 : 1;
        }

        public String toString() {
            return "+∞";
        }
    }

    /* renamed from: com.google.common.collect.O0oo0ŴO0oo0ဉŴ$oOoooĚoOoooюĚ */
    public static final class C5182oOooooOooo extends AbstractC5181O0oo0O0oo0 {

        /* renamed from: oOOooşoOOooವş */
        public static final C5182oOooooOooo f12430oOOoooOOoo = new C5182oOooooOooo();
        private static final long serialVersionUID = 0;

        public C5182oOooooOooo() {
            super("");
        }

        private Object readResolve() {
            return f12430oOOoooOOoo;
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        /* renamed from: O000oŠO000o͗Š */
        public void mo10847O000oO000o(StringBuilder sb) {
            sb.append("(-∞");
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        /* renamed from: O00ooťO00ooӂť */
        public void mo10848O00ooO00oo(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public Comparable mo10849O0O0oO0O0o() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        /* renamed from: O0OOoŨO0OOoચŨ */
        public boolean mo10850O0OOoO0OOo(Comparable comparable) {
            return true;
        }

        @Override // com.google.common.collect.AbstractC5181O0oo0O0oo0
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // java.lang.Comparable
        /* renamed from: oOOooşoOOooವş */
        public int compareTo(AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo0) {
            return abstractC5181O0oo0O0oo0 == this ? 0 : -1;
        }

        public String toString() {
            return "-∞";
        }
    }

    public AbstractC5181O0oo0O0oo0(Comparable comparable) {
        this.endpoint = comparable;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static AbstractC5181O0oo0O0oo0 m10844oOoOoOoO(Comparable comparable) {
        return new oOoOoOoO(comparable);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static AbstractC5181O0oo0O0oo0 m10845oOooOoOooO() {
        return oOooOoOooO.f12429oOOoooOOoo;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static AbstractC5181O0oo0O0oo0 m10846oOooooOooo() {
        return C5182oOooooOooo.f12430oOOoooOOoo;
    }

    /* renamed from: O000oŠO000o͗Š */
    public abstract void mo10847O000oO000o(StringBuilder sb);

    /* renamed from: O00ooťO00ooӂť */
    public abstract void mo10848O00ooO00oo(StringBuilder sb);

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public Comparable mo10849O0O0oO0O0o() {
        return this.endpoint;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public abstract boolean mo10850O0OOoO0OOo(Comparable comparable);

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC5181O0oo0O0oo0) {
            try {
                if (compareTo((AbstractC5181O0oo0O0oo0) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract int hashCode();

    /* renamed from: oOOooşoOOooವş */
    public int compareTo(AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo0) {
        if (abstractC5181O0oo0O0oo0 == m10846oOooooOooo()) {
            return 1;
        }
        if (abstractC5181O0oo0O0oo0 == m10845oOooOoOooO()) {
            return -1;
        }
        int iM11051oOOoooOOoo = C5211OoooOOoooO.m11051oOOoooOOoo(this.endpoint, abstractC5181O0oo0O0oo0.endpoint);
        return iM11051oOOoooOOoo != 0 ? iM11051oOOoooOOoo : Boolean.compare(false, false);
    }
}
