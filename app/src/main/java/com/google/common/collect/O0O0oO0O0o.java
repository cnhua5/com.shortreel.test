package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.common.collect.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O0O0oO0O0o extends AbstractC5233oOoOoOoO {
    private static final long serialVersionUID = 0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public transient int f12399O0OooO0Ooo;

    public O0O0oO0O0o() {
        this(12, 3);
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public static O0O0oO0O0o m10758OoOO0OoOO0() {
        return new O0O0oO0O0o();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f12399O0OooO0Ooo = 3;
        int iM11077oOoOoOoO = AbstractC5217o00OOo00OO.m11077oOoOoOoO(objectInputStream);
        m11122Oo0oOOo0oO(C5173O0o0OO0o0O.m10776O0ooO0oo());
        AbstractC5217o00OOo00OO.m11079oOooooOooo(this, objectInputStream, iM11077oOoOoOoO);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        AbstractC5217o00OOo00OO.m11076oOOoooOOoo(this, objectOutputStream);
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O0OooūO0Oooېū */
    public /* bridge */ /* synthetic */ Set mo10750O0OooO0Ooo() {
        return super.mo10750O0OooO0Ooo();
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public /* bridge */ /* synthetic */ boolean mo10751O0o00O0o00(Object obj, Iterable iterable) {
        return super.mo10751O0o00O0o00(obj, iterable);
    }

    @Override // com.google.common.collect.AbstractC5228oOOoooOOoo
    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public List mo10759OOo0OOo0() {
        return new ArrayList(this.f12399O0OooO0Ooo);
    }

    @Override // com.google.common.collect.AbstractC5228oOOoooOOoo, com.google.common.collect.OoOoOOoOoO
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.AbstractC5233oOoOoOoO, com.google.common.collect.O00ooO00oo
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractC5233oOoOoOoO, com.google.common.collect.AbstractC5228oOOoooOOoo, com.google.common.collect.OoOoOOoOoO, com.google.common.collect.OoO0OOoO0O
    public /* bridge */ /* synthetic */ List get(Object obj) {
        return super.get(obj);
    }

    @Override // com.google.common.collect.O00ooO00oo
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: oOOooşoOOooವş */
    public /* bridge */ /* synthetic */ boolean mo10753oOOoooOOoo(Object obj) {
        return super.mo10753oOOoooOOoo(obj);
    }

    @Override // com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public /* bridge */ /* synthetic */ boolean mo10754oOoOoOoO(Object obj, Object obj2) {
        return super.mo10754oOoOoOoO(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC5228oOOoooOOoo, com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public /* bridge */ /* synthetic */ Collection mo10755oOooOoOooO() {
        return super.mo10755oOooOoOooO();
    }

    @Override // com.google.common.collect.AbstractC5233oOoOoOoO, com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public /* bridge */ /* synthetic */ Map mo10756oOooooOooo() {
        return super.mo10756oOooooOooo();
    }

    @Override // com.google.common.collect.AbstractC5233oOoOoOoO, com.google.common.collect.AbstractC5228oOOoooOOoo, com.google.common.collect.OoOoOOoOoO
    public /* bridge */ /* synthetic */ boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC5228oOOoooOOoo, com.google.common.collect.OoOoOOoOoO
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.O00ooO00oo
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.AbstractC5228oOOoooOOoo, com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    public O0O0oO0O0o(int i, int i2) {
        super(AbstractC5212OooooOoooo.m11059oOoOoOoO(i));
        AbstractC5172O0OooO0Ooo.m10763oOooooOooo(i2, "expectedValuesPerKey");
        this.f12399O0OooO0Ooo = i2;
    }
}
