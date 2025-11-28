package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.util.Objects;

/* renamed from: com.google.common.collect.o000ơo000ࠦơ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class o000o000 extends Oo00oOo00o {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final Oo00oOo00o f12512O0OOoO0OOo = new o000o000(new Object[0], 0);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final transient Object[] f12513O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final transient int f12514O0O0oO0O0o;

    public o000o000(Object[] objArr, int i) {
        this.f12513O00ooO00oo = objArr;
        this.f12514O0O0oO0O0o = i;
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

    @Override // java.util.List
    public Object get(int i) {
        AbstractC5159O0oOOO0oOO.m10689O0OOoO0OOo(i, this.f12514O0O0oO0O0o);
        Object obj = this.f12513O00ooO00oo[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: oOOooşoOOooವş */
    public int mo10861oOOoooOOoo() {
        return this.f12514O0O0oO0O0o;
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public Object[] mo10862oOoOoOoO() {
        return this.f12513O00ooO00oo;
    }

    @Override // com.google.common.collect.Oo00oOo00o, com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public int mo10864oOooooOooo(Object[] objArr, int i) {
        System.arraycopy(this.f12513O00ooO00oo, 0, objArr, i, this.f12514O0O0oO0O0o);
        return i + this.f12514O0O0oO0O0o;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12514O0O0oO0O0o;
    }

    @Override // com.google.common.collect.Oo00oOo00o, com.google.common.collect.AbstractC5184OOoOOOoO
    public Object writeReplace() {
        return super.writeReplace();
    }
}
