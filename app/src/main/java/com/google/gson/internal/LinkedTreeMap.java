package com.google.gson.internal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes5.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Comparator<Comparable> NATURAL_ORDER = new C5304oOooOoOooO();
    private final boolean allowNullValues;
    private final Comparator<? super K> comparator;
    private LinkedTreeMap<K, V>.C5305oOooooOooo entrySet;
    final O000oO000o header;
    private LinkedTreeMap<K, V>.oOoOoOoO keySet;
    int modCount;
    O000oO000o root;
    int size;

    /* renamed from: com.google.gson.internal.LinkedTreeMap$oOOooşoOOooವş, reason: invalid class name */
    public abstract class oOOoooOOoo implements Iterator {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public O000oO000o f13042O000oO000o = null;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public int f13043O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public O000oO000o f13045oOOoooOOoo;

        public oOOoooOOoo() {
            this.f13045oOOoooOOoo = LinkedTreeMap.this.header.f13035O0O0oO0O0o;
            this.f13043O00ooO00oo = LinkedTreeMap.this.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f13045oOOoooOOoo != LinkedTreeMap.this.header;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final O000oO000o m11744oOooOoOooO() {
            O000oO000o o000oO000o = this.f13045oOOoooOOoo;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (o000oO000o == linkedTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedTreeMap.modCount != this.f13043O00ooO00oo) {
                throw new ConcurrentModificationException();
            }
            this.f13045oOOoooOOoo = o000oO000o.f13035O0O0oO0O0o;
            this.f13042O000oO000o = o000oO000o;
            return o000oO000o;
        }

        @Override // java.util.Iterator
        public final void remove() {
            O000oO000o o000oO000o = this.f13042O000oO000o;
            if (o000oO000o == null) {
                throw new IllegalStateException();
            }
            LinkedTreeMap.this.m11738oOOoooOOoo(o000oO000o, true);
            this.f13042O000oO000o = null;
            this.f13043O00ooO00oo = LinkedTreeMap.this.modCount;
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$oOoOŞoOoO๓Ş, reason: invalid class name */
    public final class oOoOoOoO extends AbstractSet {

        /* renamed from: com.google.gson.internal.LinkedTreeMap$oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO extends oOOoooOOoo {
            public oOooOoOooO() {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return m11744oOooOoOooO().f13037O0Oo0O0Oo0;
            }
        }

        public oOoOoOoO() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new oOooOoOooO();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.m11737O000oO000o(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C5304oOooOoOooO implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5305oOooooOooo extends AbstractSet {

        /* renamed from: com.google.gson.internal.LinkedTreeMap$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO extends oOOoooOOoo {
            public oOooOoOooO() {
                super();
            }

            @Override // java.util.Iterator
            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return m11744oOooOoOooO();
            }
        }

        public C5305oOooooOooo() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.m11741oOooooOooo((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new oOooOoOooO();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            O000oO000o o000oO000oM11741oOooooOooo;
            if (!(obj instanceof Map.Entry) || (o000oO000oM11741oOooooOooo = LinkedTreeMap.this.m11741oOooooOooo((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.m11738oOOoooOOoo(o000oO000oM11741oOooooOooo, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.size;
        }
    }

    public LinkedTreeMap() {
        this(NATURAL_ORDER, true);
    }

    private static boolean equal(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private void rebalance(O000oO000o o000oO000o, boolean z) {
        while (o000oO000o != null) {
            O000oO000o o000oO000o2 = o000oO000o.f13033O000oO000o;
            O000oO000o o000oO000o3 = o000oO000o.f13034O00ooO00oo;
            int i = o000oO000o2 != null ? o000oO000o2.f13040O0o0OO0o0O : 0;
            int i2 = o000oO000o3 != null ? o000oO000o3.f13040O0o0OO0o0O : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                O000oO000o o000oO000o4 = o000oO000o3.f13033O000oO000o;
                O000oO000o o000oO000o5 = o000oO000o3.f13034O00ooO00oo;
                int i4 = (o000oO000o4 != null ? o000oO000o4.f13040O0o0OO0o0O : 0) - (o000oO000o5 != null ? o000oO000o5.f13040O0o0OO0o0O : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    rotateLeft(o000oO000o);
                } else {
                    rotateRight(o000oO000o3);
                    rotateLeft(o000oO000o);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                O000oO000o o000oO000o6 = o000oO000o2.f13033O000oO000o;
                O000oO000o o000oO000o7 = o000oO000o2.f13034O00ooO00oo;
                int i5 = (o000oO000o6 != null ? o000oO000o6.f13040O0o0OO0o0O : 0) - (o000oO000o7 != null ? o000oO000o7.f13040O0o0OO0o0O : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    rotateRight(o000oO000o);
                } else {
                    rotateLeft(o000oO000o2);
                    rotateRight(o000oO000o);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                o000oO000o.f13040O0o0OO0o0O = i + 1;
                if (z) {
                    return;
                }
            } else {
                o000oO000o.f13040O0o0OO0o0O = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            o000oO000o = o000oO000o.f13041oOOoooOOoo;
        }
    }

    private void replaceInParent(O000oO000o o000oO000o, O000oO000o o000oO000o2) {
        O000oO000o o000oO000o3 = o000oO000o.f13041oOOoooOOoo;
        o000oO000o.f13041oOOoooOOoo = null;
        if (o000oO000o2 != null) {
            o000oO000o2.f13041oOOoooOOoo = o000oO000o3;
        }
        if (o000oO000o3 == null) {
            this.root = o000oO000o2;
        } else if (o000oO000o3.f13033O000oO000o == o000oO000o) {
            o000oO000o3.f13033O000oO000o = o000oO000o2;
        } else {
            o000oO000o3.f13034O00ooO00oo = o000oO000o2;
        }
    }

    private void rotateLeft(O000oO000o o000oO000o) {
        O000oO000o o000oO000o2 = o000oO000o.f13033O000oO000o;
        O000oO000o o000oO000o3 = o000oO000o.f13034O00ooO00oo;
        O000oO000o o000oO000o4 = o000oO000o3.f13033O000oO000o;
        O000oO000o o000oO000o5 = o000oO000o3.f13034O00ooO00oo;
        o000oO000o.f13034O00ooO00oo = o000oO000o4;
        if (o000oO000o4 != null) {
            o000oO000o4.f13041oOOoooOOoo = o000oO000o;
        }
        replaceInParent(o000oO000o, o000oO000o3);
        o000oO000o3.f13033O000oO000o = o000oO000o;
        o000oO000o.f13041oOOoooOOoo = o000oO000o3;
        int iMax = Math.max(o000oO000o2 != null ? o000oO000o2.f13040O0o0OO0o0O : 0, o000oO000o4 != null ? o000oO000o4.f13040O0o0OO0o0O : 0) + 1;
        o000oO000o.f13040O0o0OO0o0O = iMax;
        o000oO000o3.f13040O0o0OO0o0O = Math.max(iMax, o000oO000o5 != null ? o000oO000o5.f13040O0o0OO0o0O : 0) + 1;
    }

    private void rotateRight(O000oO000o o000oO000o) {
        O000oO000o o000oO000o2 = o000oO000o.f13033O000oO000o;
        O000oO000o o000oO000o3 = o000oO000o.f13034O00ooO00oo;
        O000oO000o o000oO000o4 = o000oO000o2.f13033O000oO000o;
        O000oO000o o000oO000o5 = o000oO000o2.f13034O00ooO00oo;
        o000oO000o.f13033O000oO000o = o000oO000o5;
        if (o000oO000o5 != null) {
            o000oO000o5.f13041oOOoooOOoo = o000oO000o;
        }
        replaceInParent(o000oO000o, o000oO000o2);
        o000oO000o2.f13034O00ooO00oo = o000oO000o;
        o000oO000o.f13041oOOoooOOoo = o000oO000o2;
        int iMax = Math.max(o000oO000o3 != null ? o000oO000o3.f13040O0o0OO0o0O : 0, o000oO000o5 != null ? o000oO000o5.f13040O0o0OO0o0O : 0) + 1;
        o000oO000o.f13040O0o0OO0o0O = iMax;
        o000oO000o2.f13040O0o0OO0o0O = Math.max(iMax, o000oO000o4 != null ? o000oO000o4.f13040O0o0OO0o0O : 0) + 1;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public O000oO000o m11737O000oO000o(Object obj) {
        O000oO000o o000oO000oM11739oOoOoOoO = m11739oOoOoOoO(obj);
        if (o000oO000oM11739oOoOoOoO != null) {
            m11738oOOoooOOoo(o000oO000oM11739oOoOoOoO, true);
        }
        return o000oO000oM11739oOoOoOoO;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        O000oO000o o000oO000o = this.header;
        o000oO000o.f13036O0OOoO0OOo = o000oO000o;
        o000oO000o.f13035O0O0oO0O0o = o000oO000o;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m11739oOoOoOoO(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.C5305oOooooOooo c5305oOooooOooo = this.entrySet;
        if (c5305oOooooOooo != null) {
            return c5305oOooooOooo;
        }
        LinkedTreeMap<K, V>.C5305oOooooOooo c5305oOooooOooo2 = new C5305oOooooOooo();
        this.entrySet = c5305oOooooOooo2;
        return c5305oOooooOooo2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        O000oO000o o000oO000oM11739oOoOoOoO = m11739oOoOoOoO(obj);
        if (o000oO000oM11739oOoOoOoO != null) {
            return (V) o000oO000oM11739oOoOoOoO.f13039O0o00O0o00;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.oOoOoOoO oooooooo = this.keySet;
        if (oooooooo != null) {
            return oooooooo;
        }
        LinkedTreeMap<K, V>.oOoOoOoO oooooooo2 = new oOoOoOoO();
        this.keySet = oooooooo2;
        return oooooooo2;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m11738oOOoooOOoo(O000oO000o o000oO000o, boolean z) {
        int i;
        if (z) {
            O000oO000o o000oO000o2 = o000oO000o.f13036O0OOoO0OOo;
            o000oO000o2.f13035O0O0oO0O0o = o000oO000o.f13035O0O0oO0O0o;
            o000oO000o.f13035O0O0oO0O0o.f13036O0OOoO0OOo = o000oO000o2;
        }
        O000oO000o o000oO000o3 = o000oO000o.f13033O000oO000o;
        O000oO000o o000oO000o4 = o000oO000o.f13034O00ooO00oo;
        O000oO000o o000oO000o5 = o000oO000o.f13041oOOoooOOoo;
        int i2 = 0;
        if (o000oO000o3 == null || o000oO000o4 == null) {
            if (o000oO000o3 != null) {
                replaceInParent(o000oO000o, o000oO000o3);
                o000oO000o.f13033O000oO000o = null;
            } else if (o000oO000o4 != null) {
                replaceInParent(o000oO000o, o000oO000o4);
                o000oO000o.f13034O00ooO00oo = null;
            } else {
                replaceInParent(o000oO000o, null);
            }
            rebalance(o000oO000o5, false);
            this.size--;
            this.modCount++;
            return;
        }
        O000oO000o o000oO000oM11743oOooooOooo = o000oO000o3.f13040O0o0OO0o0O > o000oO000o4.f13040O0o0OO0o0O ? o000oO000o3.m11743oOooooOooo() : o000oO000o4.m11742oOooOoOooO();
        m11738oOOoooOOoo(o000oO000oM11743oOooooOooo, false);
        O000oO000o o000oO000o6 = o000oO000o.f13033O000oO000o;
        if (o000oO000o6 != null) {
            i = o000oO000o6.f13040O0o0OO0o0O;
            o000oO000oM11743oOooooOooo.f13033O000oO000o = o000oO000o6;
            o000oO000o6.f13041oOOoooOOoo = o000oO000oM11743oOooooOooo;
            o000oO000o.f13033O000oO000o = null;
        } else {
            i = 0;
        }
        O000oO000o o000oO000o7 = o000oO000o.f13034O00ooO00oo;
        if (o000oO000o7 != null) {
            i2 = o000oO000o7.f13040O0o0OO0o0O;
            o000oO000oM11743oOooooOooo.f13034O00ooO00oo = o000oO000o7;
            o000oO000o7.f13041oOOoooOOoo = o000oO000oM11743oOooooOooo;
            o000oO000o.f13034O00ooO00oo = null;
        }
        o000oO000oM11743oOooooOooo.f13040O0o0OO0o0O = Math.max(i, i2) + 1;
        replaceInParent(o000oO000o, o000oO000oM11743oOooooOooo);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public O000oO000o m11739oOoOoOoO(Object obj) {
        if (obj != null) {
            try {
                return m11740oOooOoOooO(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public O000oO000o m11740oOooOoOooO(Object obj, boolean z) {
        int iCompareTo;
        O000oO000o o000oO000o;
        Comparator<? super K> comparator = this.comparator;
        O000oO000o o000oO000o2 = this.root;
        if (o000oO000o2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(o000oO000o2.f13037O0Oo0O0Oo0) : comparator.compare(obj, (Object) o000oO000o2.f13037O0Oo0O0Oo0);
                if (iCompareTo == 0) {
                    return o000oO000o2;
                }
                O000oO000o o000oO000o3 = iCompareTo < 0 ? o000oO000o2.f13033O000oO000o : o000oO000o2.f13034O00ooO00oo;
                if (o000oO000o3 == null) {
                    break;
                }
                o000oO000o2 = o000oO000o3;
            }
        } else {
            iCompareTo = 0;
        }
        O000oO000o o000oO000o4 = o000oO000o2;
        if (!z) {
            return null;
        }
        O000oO000o o000oO000o5 = this.header;
        if (o000oO000o4 != null) {
            o000oO000o = new O000oO000o(this.allowNullValues, o000oO000o4, obj, o000oO000o5, o000oO000o5.f13036O0OOoO0OOo);
            if (iCompareTo < 0) {
                o000oO000o4.f13033O000oO000o = o000oO000o;
            } else {
                o000oO000o4.f13034O00ooO00oo = o000oO000o;
            }
            rebalance(o000oO000o4, true);
        } else {
            if (comparator == NATURAL_ORDER && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName() + " is not Comparable");
            }
            o000oO000o = new O000oO000o(this.allowNullValues, o000oO000o4, obj, o000oO000o5, o000oO000o5.f13036O0OOoO0OOo);
            this.root = o000oO000o;
        }
        this.size++;
        this.modCount++;
        return o000oO000o;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public O000oO000o m11741oOooooOooo(Map.Entry entry) {
        O000oO000o o000oO000oM11739oOoOoOoO = m11739oOoOoOoO(entry.getKey());
        if (o000oO000oM11739oOoOoOoO == null || !equal(o000oO000oM11739oOoOoOoO.f13039O0o00O0o00, entry.getValue())) {
            return null;
        }
        return o000oO000oM11739oOoOoOoO;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        if (v == null && !this.allowNullValues) {
            throw new NullPointerException("value == null");
        }
        O000oO000o o000oO000oM11740oOooOoOooO = m11740oOooOoOooO(k, true);
        V v2 = (V) o000oO000oM11740oOooOoOooO.f13039O0o00O0o00;
        o000oO000oM11740oOooOoOooO.f13039O0o00O0o00 = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        O000oO000o o000oO000oM11737O000oO000o = m11737O000oO000o(obj);
        if (o000oO000oM11737O000oO000o != null) {
            return (V) o000oO000oM11737O000oO000o.f13039O0o00O0o00;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedTreeMap(boolean z) {
        this(NATURAL_ORDER, z);
    }

    public LinkedTreeMap(Comparator<? super K> comparator, boolean z) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.allowNullValues = z;
        this.header = new O000oO000o(z);
    }

    /* renamed from: com.google.gson.internal.LinkedTreeMap$O000oŠO000o͗Š, reason: invalid class name */
    public static final class O000oO000o implements Map.Entry {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public O000oO000o f13033O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public O000oO000o f13034O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public O000oO000o f13035O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public O000oO000o f13036O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final Object f13037O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final boolean f13038O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public Object f13039O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public int f13040O0o0OO0o0O;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public O000oO000o f13041oOOoooOOoo;

        public O000oO000o(boolean z) {
            this.f13037O0Oo0O0Oo0 = null;
            this.f13038O0OooO0Ooo = z;
            this.f13036O0OOoO0OOo = this;
            this.f13035O0O0oO0O0o = this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.f13037O0Oo0O0Oo0;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.f13039O0o00O0o00;
                    if (obj3 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (obj3.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f13037O0Oo0O0Oo0;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f13039O0o00O0o00;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f13037O0Oo0O0Oo0;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.f13039O0o00O0o00;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public O000oO000o m11742oOooOoOooO() {
            O000oO000o o000oO000o = this;
            for (O000oO000o o000oO000o2 = this.f13033O000oO000o; o000oO000o2 != null; o000oO000o2 = o000oO000o2.f13033O000oO000o) {
                o000oO000o = o000oO000o2;
            }
            return o000oO000o;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public O000oO000o m11743oOooooOooo() {
            O000oO000o o000oO000o = this;
            for (O000oO000o o000oO000o2 = this.f13034O00ooO00oo; o000oO000o2 != null; o000oO000o2 = o000oO000o2.f13034O00ooO00oo) {
                o000oO000o = o000oO000o2;
            }
            return o000oO000o;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj == null && !this.f13038O0OooO0Ooo) {
                throw new NullPointerException("value == null");
            }
            Object obj2 = this.f13039O0o00O0o00;
            this.f13039O0o00O0o00 = obj;
            return obj2;
        }

        public String toString() {
            return this.f13037O0Oo0O0Oo0 + "=" + this.f13039O0o00O0o00;
        }

        public O000oO000o(boolean z, O000oO000o o000oO000o, Object obj, O000oO000o o000oO000o2, O000oO000o o000oO000o3) {
            this.f13041oOOoooOOoo = o000oO000o;
            this.f13037O0Oo0O0Oo0 = obj;
            this.f13038O0OooO0Ooo = z;
            this.f13040O0o0OO0o0O = 1;
            this.f13035O0O0oO0O0o = o000oO000o2;
            this.f13036O0OOoO0OOo = o000oO000o3;
            o000oO000o3.f13035O0O0oO0O0o = this;
            o000oO000o2.f13036O0OOoO0OOo = this;
        }
    }
}
