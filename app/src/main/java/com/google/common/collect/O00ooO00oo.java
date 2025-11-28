package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.collect.Ooo00Ooo00;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.common.collect.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class O00ooO00oo implements OoOoOOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public transient Set f12393O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public transient Collection f12394O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public transient Map f12395O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public transient Collection f12396oOOoooOOoo;

    /* renamed from: com.google.common.collect.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends Ooo00Ooo00.AbstractC5206oOooooOooo {
        public oOooOoOooO() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return O00ooO00oo.this.mo10749O0Oo0O0Oo0();
        }

        @Override // com.google.common.collect.Ooo00Ooo00.AbstractC5206oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public OoOoOOoOoO mo10757oOooOoOooO() {
            return O00ooO00oo.this;
        }
    }

    /* renamed from: com.google.common.collect.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public final class C5171oOooooOooo extends AbstractCollection {
        public C5171oOooooOooo() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            O00ooO00oo.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return O00ooO00oo.this.mo10753oOOoooOOoo(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return O00ooO00oo.this.mo10752O0o0OO0o0O();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return O00ooO00oo.this.size();
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public abstract Map mo10745O000oO000o();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public abstract Collection mo10746O00ooO00oo();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public abstract Set mo10747O0O0oO0O0o();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public abstract Collection mo10748O0OOoO0OOo();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public abstract Iterator mo10749O0Oo0O0Oo0();

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public Set mo10750O0OooO0Ooo() {
        Set set = this.f12393O000oO000o;
        if (set != null) {
            return set;
        }
        Set setMo10747O0O0oO0O0o = mo10747O0O0oO0O0o();
        this.f12393O000oO000o = setMo10747O0O0oO0O0o;
        return setMo10747O0O0oO0O0o;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean mo10751O0o00O0o00(Object obj, Iterable iterable) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return !collection.isEmpty() && get(obj).addAll(collection);
        }
        Iterator it = iterable.iterator();
        return it.hasNext() && AbstractC5194OoO0oOoO0o.m10980oOooOoOooO(get(obj), it);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public abstract Iterator mo10752O0o0OO0o0O();

    public boolean equals(Object obj) {
        return Ooo00Ooo00.m11038oOooOoOooO(this, obj);
    }

    public int hashCode() {
        return mo10756oOooooOooo().hashCode();
    }

    @Override // com.google.common.collect.OoOoOOoOoO
    public boolean isEmpty() {
        return size() == 0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean mo10753oOOoooOOoo(Object obj) {
        Iterator it = mo10756oOooooOooo().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.OoOoOOoOoO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean mo10754oOoOoOoO(Object obj, Object obj2) {
        Collection collection = (Collection) mo10756oOooooOooo().get(obj);
        return collection != null && collection.contains(obj2);
    }

    @Override // com.google.common.collect.OoOoOOoOoO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Collection mo10755oOooOoOooO() {
        Collection collection = this.f12396oOOoooOOoo;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo10746O00ooO00oo = mo10746O00ooO00oo();
        this.f12396oOOoooOOoo = collectionMo10746O00ooO00oo;
        return collectionMo10746O00ooO00oo;
    }

    @Override // com.google.common.collect.OoOoOOoOoO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Map mo10756oOooooOooo() {
        Map map = this.f12395O0O0oO0O0o;
        if (map != null) {
            return map;
        }
        Map mapMo10745O000oO000o = mo10745O000oO000o();
        this.f12395O0O0oO0O0o = mapMo10745O000oO000o;
        return mapMo10745O000oO000o;
    }

    @Override // com.google.common.collect.OoOoOOoOoO
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) mo10756oOooooOooo().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return mo10756oOooooOooo().toString();
    }

    @Override // com.google.common.collect.OoOoOOoOoO
    public Collection values() {
        Collection collection = this.f12394O00ooO00oo;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo10748O0OOoO0OOo = mo10748O0OOoO0OOo();
        this.f12394O00ooO00oo = collectionMo10748O0OOoO0OOo;
        return collectionMo10748O0OOoO0OOo;
    }
}
