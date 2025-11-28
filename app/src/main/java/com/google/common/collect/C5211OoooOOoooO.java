package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.base.InterfaceC5160O0oOoO0oOo;
import java.io.Serializable;

/* renamed from: com.google.common.collect.OoooOƟOoooOˡƟ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5211OoooOOoooO implements InterfaceC5160O0oOoO0oOo, Serializable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final C5211OoooOOoooO f12491oOOoooOOoo = new C5211OoooOOoooO(AbstractC5181O0oo0O0oo0.m10846oOooooOooo(), AbstractC5181O0oo0O0oo0.m10845oOooOoOooO());
    private static final long serialVersionUID = 0;
    final AbstractC5181O0oo0O0oo0 lowerBound;
    final AbstractC5181O0oo0O0oo0 upperBound;

    public C5211OoooOOoooO(AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo0, AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo02) {
        this.lowerBound = (AbstractC5181O0oo0O0oo0) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(abstractC5181O0oo0O0oo0);
        this.upperBound = (AbstractC5181O0oo0O0oo0) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(abstractC5181O0oo0O0oo02);
        if (abstractC5181O0oo0O0oo0.compareTo(abstractC5181O0oo0O0oo02) > 0 || abstractC5181O0oo0O0oo0 == AbstractC5181O0oo0O0oo0.m10845oOooOoOooO() || abstractC5181O0oo0O0oo02 == AbstractC5181O0oo0O0oo0.m10846oOooooOooo()) {
            throw new IllegalArgumentException("Invalid range: " + m11050O0Oo0O0Oo0(abstractC5181O0oo0O0oo0, abstractC5181O0oo0O0oo02));
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static C5211OoooOOoooO m11049O00ooO00oo(AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo0, AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo02) {
        return new C5211OoooOOoooO(abstractC5181O0oo0O0oo0, abstractC5181O0oo0O0oo02);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static String m11050O0Oo0O0Oo0(AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo0, AbstractC5181O0oo0O0oo0 abstractC5181O0oo0O0oo02) {
        StringBuilder sb = new StringBuilder(16);
        abstractC5181O0oo0O0oo0.mo10847O000oO000o(sb);
        sb.append("..");
        abstractC5181O0oo0O0oo02.mo10848O00ooO00oo(sb);
        return sb.toString();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static int m11051oOOoooOOoo(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static C5211OoooOOoooO m11052oOoOoOoO(Comparable comparable, Comparable comparable2) {
        return m11049O00ooO00oo(AbstractC5181O0oo0O0oo0.m10844oOoOoOoO(comparable), AbstractC5181O0oo0O0oo0.m10844oOoOoOoO(comparable2));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C5211OoooOOoooO m11053oOooOoOooO() {
        return f12491oOOoooOOoo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean m11054O000oO000o(Comparable comparable) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(comparable);
        return this.lowerBound.mo10850O0OOoO0OOo(comparable) && !this.upperBound.mo10850O0OOoO0OOo(comparable);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean m11055O0O0oO0O0o() {
        return this.upperBound != AbstractC5181O0oo0O0oo0.m10845oOooOoOooO();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean m11056O0OOoO0OOo() {
        return this.lowerBound.equals(this.upperBound);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public Comparable m11057O0OooO0Ooo() {
        return this.upperBound.mo10849O0O0oO0O0o();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C5211OoooOOoooO) {
            C5211OoooOOoooO c5211OoooOOoooO = (C5211OoooOOoooO) obj;
            if (this.lowerBound.equals(c5211OoooOOoooO.lowerBound) && this.upperBound.equals(c5211OoooOOoooO.upperBound)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.lowerBound.hashCode() * 31) + this.upperBound.hashCode();
    }

    @Override // com.google.common.base.InterfaceC5160O0oOoO0oOo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean apply(Comparable comparable) {
        return m11054O000oO000o(comparable);
    }

    public Object readResolve() {
        return equals(f12491oOOoooOOoo) ? m11053oOooOoOooO() : this;
    }

    public String toString() {
        return m11050O0Oo0O0Oo0(this.lowerBound, this.upperBound);
    }
}
