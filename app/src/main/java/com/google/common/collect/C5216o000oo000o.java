package com.google.common.collect;

/* renamed from: com.google.common.collect.o000oƣo000o০ƣ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5216o000oo000o extends AbstractC5192Oo0oOOo0oO {

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final Object[] f12505O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final C5216o000oo000o f12506O0o0OO0o0O;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final transient Object[] f12507O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final transient int f12508O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final transient Object[] f12509O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final transient int f12510O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final transient int f12511O0OooO0Ooo;

    static {
        Object[] objArr = new Object[0];
        f12505O0o00O0o00 = objArr;
        f12506O0o0OO0o0O = new C5216o000oo000o(objArr, 0, objArr, 0, 0);
    }

    public C5216o000oo000o(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f12507O00ooO00oo = objArr;
        this.f12508O0O0oO0O0o = i;
        this.f12509O0OOoO0OOo = objArr2;
        this.f12510O0Oo0O0Oo0 = i2;
        this.f12511O0OooO0Ooo = i3;
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: O000oŠO000o͗Š */
    public int mo10858O000oO000o() {
        return 0;
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: O00ooťO00ooӂť */
    public boolean mo10859O00ooO00oo() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public AbstractC5226o0O0oo0O0o iterator() {
        return mo10863oOooOoOooO().iterator();
    }

    @Override // com.google.common.collect.AbstractC5192Oo0oOOo0oO
    /* renamed from: O0oO0űO0oO0ƙű */
    public Oo00oOo00o mo10956O0oO0O0oO0() {
        return Oo00oOo00o.m10874O0Oo0O0Oo0(this.f12507O00ooO00oo, this.f12511O0OooO0Ooo);
    }

    @Override // com.google.common.collect.AbstractC5192Oo0oOOo0oO
    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public boolean mo10957O0oOOO0oOO() {
        return true;
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        Object[] objArr = this.f12509O0OOoO0OOo;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iM10855oOoOoOoO = OOo0OOo0.m10855oOoOoOoO(obj);
        while (true) {
            int i = iM10855oOoOoOoO & this.f12510O0Oo0O0Oo0;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iM10855oOoOoOoO = i + 1;
        }
    }

    @Override // com.google.common.collect.AbstractC5192Oo0oOOo0oO, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f12508O0O0oO0O0o;
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: oOOooşoOOooವş */
    public int mo10861oOOoooOOoo() {
        return this.f12511O0OooO0Ooo;
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public Object[] mo10862oOoOoOoO() {
        return this.f12507O00ooO00oo;
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public int mo10864oOooooOooo(Object[] objArr, int i) {
        System.arraycopy(this.f12507O00ooO00oo, 0, objArr, i, this.f12511O0OooO0Ooo);
        return i + this.f12511O0OooO0Ooo;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f12511O0OooO0Ooo;
    }

    @Override // com.google.common.collect.AbstractC5192Oo0oOOo0oO, com.google.common.collect.AbstractC5184OOoOOOoO
    public Object writeReplace() {
        return super.writeReplace();
    }
}
