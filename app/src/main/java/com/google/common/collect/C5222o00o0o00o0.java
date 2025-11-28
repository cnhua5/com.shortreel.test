package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.google.common.collect.o00o0Ʃo00o0శƩ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5222o00o0o00o0 extends AbstractC5192Oo0oOOo0oO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final transient Object f12530O00ooO00oo;

    public C5222o00o0o00o0(Object obj) {
        this.f12530O00ooO00oo = AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(obj);
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: O00ooťO00ooӂť */
    public boolean mo10859O00ooO00oo() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public AbstractC5226o0O0oo0O0o iterator() {
        return AbstractC5194OoO0oOoO0o.m10976O0oooO0ooo(this.f12530O00ooO00oo);
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f12530O00ooO00oo.equals(obj);
    }

    @Override // com.google.common.collect.AbstractC5192Oo0oOOo0oO, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f12530O00ooO00oo.hashCode();
    }

    @Override // com.google.common.collect.AbstractC5192Oo0oOOo0oO, com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: oOooOęoOooOၑę */
    public Oo00oOo00o mo10863oOooOoOooO() {
        return Oo00oOo00o.m10883OOOoOOOo(this.f12530O00ooO00oo);
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public int mo10864oOooooOooo(Object[] objArr, int i) {
        objArr[i] = this.f12530O00ooO00oo;
        return i + 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return AbstractJsonLexerKt.BEGIN_LIST + this.f12530O00ooO00oo.toString() + AbstractJsonLexerKt.END_LIST;
    }

    @Override // com.google.common.collect.AbstractC5192Oo0oOOo0oO, com.google.common.collect.AbstractC5184OOoOOOoO
    public Object writeReplace() {
        return super.writeReplace();
    }
}
