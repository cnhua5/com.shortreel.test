package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.collect.AbstractC5202OoOoOoOo;
import com.google.common.collect.O00ooO00oo;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: com.google.common.collect.oOOooşoOOooವş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5228oOOoooOOoo extends com.google.common.collect.O00ooO00oo implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public transient Map f12536O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public transient int f12537O0Oo0O0Oo0;

    /* renamed from: com.google.common.collect.oOOooşoOOooವş$O000oŠO000o͗Š, reason: invalid class name */
    public class O000oO000o extends AbstractC5202OoOoOoOo.O00ooO00oo {

        /* renamed from: com.google.common.collect.oOOooşoOOooವş$O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements Iterator {

            /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
            public final /* synthetic */ Iterator f12539O000oO000o;

            /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
            public final /* synthetic */ O000oO000o f12540O00ooO00oo;

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public Map.Entry f12541oOOoooOOoo;

            public oOooOoOooO(O000oO000o o000oO000o, Iterator it) {
                this.f12539O000oO000o = it;
                this.f12540O00ooO00oo = o000oO000o;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f12539O000oO000o.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Map.Entry entry = (Map.Entry) this.f12539O000oO000o.next();
                this.f12541oOOoooOOoo = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC5159O0oOOO0oOO.m10697O0oOoO0oOo(this.f12541oOOoooOOoo != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) this.f12541oOOoooOOoo.getValue();
                this.f12539O000oO000o.remove();
                AbstractC5228oOOoooOOoo.m11115O0ooO0oo(AbstractC5228oOOoooOOoo.this, collection.size());
                collection.clear();
                this.f12541oOOoooOOoo = null;
            }
        }

        public O000oO000o(Map map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractC5194OoO0oOoO0o.m10979oOoOoOoO(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return m11029oOooOoOooO().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || m11029oOooOoOooO().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return m11029oOooOoOooO().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new oOooOoOooO(this, m11029oOooOoOooO().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection collection = (Collection) m11029oOooOoOooO().remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                AbstractC5228oOOoooOOoo.m11115O0ooO0oo(AbstractC5228oOOoooOOoo.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* renamed from: com.google.common.collect.oOOooşoOOooವş$O00ooťO00ooӂť, reason: invalid class name */
    public final class O00ooO00oo extends O0Oo0O0Oo0 implements NavigableMap {
        public O00ooO00oo(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.O0Oo0O0Oo0
        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet mo11126O00ooO00oo() {
            return AbstractC5228oOOoooOOoo.this.new O0O0oO0O0o(mo11128O0OOoO0OOo());
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.O0Oo0O0Oo0, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap headMap(Object obj) {
            return headMap(obj, false);
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public Map.Entry m11131O0o00O0o00(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Collection collectionMo10759OOo0OOo0 = AbstractC5228oOOoooOOoo.this.mo10759OOo0OOo0();
            collectionMo10759OOo0OOo0.addAll((Collection) entry.getValue());
            it.remove();
            return AbstractC5202OoOoOoOo.m11012O000oO000o(entry.getKey(), AbstractC5228oOOoooOOoo.this.mo11125OoO0OoO0(collectionMo10759OOo0OOo0));
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.O0Oo0O0Oo0
        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap mo11128O0OOoO0OOo() {
            return (NavigableMap) super.mo11128O0OOoO0OOo();
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.O0Oo0O0Oo0, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.O0Oo0O0Oo0, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            Map.Entry entryCeilingEntry = mo11128O0OOoO0OOo().ceilingEntry(obj);
            if (entryCeilingEntry == null) {
                return null;
            }
            return m11151O000oO000o(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return mo11128O0OOoO0OOo().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return AbstractC5228oOOoooOOoo.this.new O00ooO00oo(mo11128O0OOoO0OOo().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry entryFirstEntry = mo11128O0OOoO0OOo().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return m11151O000oO000o(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            Map.Entry entryFloorEntry = mo11128O0OOoO0OOo().floorEntry(obj);
            if (entryFloorEntry == null) {
                return null;
            }
            return m11151O000oO000o(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return mo11128O0OOoO0OOo().floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            Map.Entry entryHigherEntry = mo11128O0OOoO0OOo().higherEntry(obj);
            if (entryHigherEntry == null) {
                return null;
            }
            return m11151O000oO000o(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return mo11128O0OOoO0OOo().higherKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry entryLastEntry = mo11128O0OOoO0OOo().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return m11151O000oO000o(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            Map.Entry entryLowerEntry = mo11128O0OOoO0OOo().lowerEntry(obj);
            if (entryLowerEntry == null) {
                return null;
            }
            return m11151O000oO000o(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return mo11128O0OOoO0OOo().lowerKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return mo11127O0O0oO0O0o();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return m11131O0o00O0o00(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return m11131O0o00O0o00(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z) {
            return AbstractC5228oOOoooOOoo.this.new O00ooO00oo(mo11128O0OOoO0OOo().headMap(obj, z));
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.O0Oo0O0Oo0, com.google.common.collect.AbstractC5228oOOoooOOoo.oOoOoOoO, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* renamed from: keySet, reason: merged with bridge method [inline-methods] */
        public NavigableSet mo11127O0O0oO0O0o() {
            return (NavigableSet) super.mo11127O0O0oO0O0o();
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
            return AbstractC5228oOOoooOOoo.this.new O00ooO00oo(mo11128O0OOoO0OOo().subMap(obj, z, obj2, z2));
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z) {
            return AbstractC5228oOOoooOOoo.this.new O00ooO00oo(mo11128O0OOoO0OOo().tailMap(obj, z));
        }
    }

    /* renamed from: com.google.common.collect.oOOooşoOOooವş$O0O0oŦO0O0oࢼŦ, reason: invalid class name */
    public final class O0O0oO0O0o extends C5229O0OooO0Ooo implements NavigableSet {
        public O0O0oO0O0o(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.C5229O0OooO0Ooo, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.C5229O0OooO0Ooo, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return mo11139oOooooOooo().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return AbstractC5228oOOoooOOoo.this.new O0O0oO0O0o(mo11139oOooooOooo().descendingMap());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return mo11139oOooooOooo().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return mo11139oOooooOooo().higherKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return mo11139oOooooOooo().lowerKey(obj);
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.C5229O0OooO0Ooo
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap mo11139oOooooOooo() {
            return (NavigableMap) super.mo11139oOooooOooo();
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.C5229O0OooO0Ooo, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return AbstractC5194OoO0oOoO0o.m10974O0oOoO0oOo(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return AbstractC5194OoO0oOoO0o.m10974O0oOoO0oOo(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z) {
            return AbstractC5228oOOoooOOoo.this.new O0O0oO0O0o(mo11139oOooooOooo().headMap(obj, z));
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
            return AbstractC5228oOOoooOOoo.this.new O0O0oO0O0o(mo11139oOooooOooo().subMap(obj, z, obj2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z) {
            return AbstractC5228oOOoooOOoo.this.new O0O0oO0O0o(mo11139oOooooOooo().tailMap(obj, z));
        }
    }

    /* renamed from: com.google.common.collect.oOOooşoOOooವş$O0OOoŨO0OOoચŨ, reason: invalid class name */
    public final class O0OOoO0OOo extends C5230O0o0OO0o0O implements RandomAccess {
        public O0OOoO0OOo(Object obj, List list, O0o00O0o00 o0o00O0o00) {
            super(obj, list, o0o00O0o00);
        }
    }

    /* renamed from: com.google.common.collect.oOOooşoOOooವş$O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
    public class O0Oo0O0Oo0 extends oOoOoOoO implements SortedMap {

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public SortedSet f12545O0OOoO0OOo;

        public O0Oo0O0Oo0(SortedMap sortedMap) {
            super(sortedMap);
        }

        /* renamed from: O00ooťO00ooӂť */
        public SortedSet mo11126O00ooO00oo() {
            return AbstractC5228oOOoooOOoo.this.new C5229O0OooO0Ooo(mo11128O0OOoO0OOo());
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.oOoOoOoO, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public SortedSet mo11127O0O0oO0O0o() {
            SortedSet sortedSet = this.f12545O0OOoO0OOo;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet sortedSetMo11126O00ooO00oo = mo11126O00ooO00oo();
            this.f12545O0OOoO0OOo = sortedSetMo11126O00ooO00oo;
            return sortedSetMo11126O00ooO00oo;
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public SortedMap mo11128O0OOoO0OOo() {
            return (SortedMap) this.f12563O00ooO00oo;
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return mo11128O0OOoO0OOo().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return mo11128O0OOoO0OOo().firstKey();
        }

        public SortedMap headMap(Object obj) {
            return AbstractC5228oOOoooOOoo.this.new O0Oo0O0Oo0(mo11128O0OOoO0OOo().headMap(obj));
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return mo11128O0OOoO0OOo().lastKey();
        }

        public SortedMap subMap(Object obj, Object obj2) {
            return AbstractC5228oOOoooOOoo.this.new O0Oo0O0Oo0(mo11128O0OOoO0OOo().subMap(obj, obj2));
        }

        public SortedMap tailMap(Object obj) {
            return AbstractC5228oOOoooOOoo.this.new O0Oo0O0Oo0(mo11128O0OOoO0OOo().tailMap(obj));
        }
    }

    /* renamed from: com.google.common.collect.oOOooşoOOooವş$O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
    public class C5229O0OooO0Ooo extends O000oO000o implements SortedSet {
        public C5229O0OooO0Ooo(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo11139oOooooOooo().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return mo11139oOooooOooo().firstKey();
        }

        public SortedSet headSet(Object obj) {
            return AbstractC5228oOOoooOOoo.this.new C5229O0OooO0Ooo(mo11139oOooooOooo().headMap(obj));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return mo11139oOooooOooo().lastKey();
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public SortedMap mo11139oOooooOooo() {
            return (SortedMap) super.m11029oOooOoOooO();
        }

        public SortedSet subSet(Object obj, Object obj2) {
            return AbstractC5228oOOoooOOoo.this.new C5229O0OooO0Ooo(mo11139oOooooOooo().subMap(obj, obj2));
        }

        public SortedSet tailSet(Object obj) {
            return AbstractC5228oOOoooOOoo.this.new C5229O0OooO0Ooo(mo11139oOooooOooo().tailMap(obj));
        }
    }

    /* renamed from: com.google.common.collect.oOOooşoOOooವş$oOOooşoOOooವş, reason: invalid class name and collision with other inner class name */
    public abstract class AbstractC0292oOOoooOOoo implements Iterator {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public Object f12558O000oO000o = null;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public Collection f12559O00ooO00oo = null;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public Iterator f12560O0O0oO0O0o = AbstractC5194OoO0oOoO0o.m10966O0OOoO0OOo();

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Iterator f12562oOOoooOOoo;

        public AbstractC0292oOOoooOOoo() {
            this.f12562oOOoooOOoo = AbstractC5228oOOoooOOoo.this.f12536O0OOoO0OOo.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12562oOOoooOOoo.hasNext() || this.f12560O0O0oO0O0o.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f12560O0O0oO0O0o.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f12562oOOoooOOoo.next();
                this.f12558O000oO000o = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                this.f12559O00ooO00oo = collection;
                this.f12560O0O0oO0O0o = collection.iterator();
            }
            return mo11150oOooOoOooO(AbstractC5209OooOoOooOo.m11043oOooOoOooO(this.f12558O000oO000o), this.f12560O0O0oO0O0o.next());
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public abstract Object mo11150oOooOoOooO(Object obj, Object obj2);

        @Override // java.util.Iterator
        public void remove() {
            this.f12560O0O0oO0O0o.remove();
            Collection collection = this.f12559O00ooO00oo;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f12562oOOoooOOoo.remove();
            }
            AbstractC5228oOOoooOOoo.m11112O0oOoO0oOo(AbstractC5228oOOoooOOoo.this);
        }
    }

    /* renamed from: com.google.common.collect.oOOooşoOOooವş$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO extends AbstractC5202OoOoOoOo.O0OOoO0OOo {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final transient Map f12563O00ooO00oo;

        /* renamed from: com.google.common.collect.oOOooşoOOooವş$oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
        public final class oOooOoOooO extends AbstractC5202OoOoOoOo.oOOoooOOoo {
            public oOooOoOooO() {
            }

            @Override // com.google.common.collect.AbstractC5202OoOoOoOo.oOOoooOOoo, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return com.google.common.collect.O0o00O0o00.m10764oOoOoOoO(oOoOoOoO.this.f12563O00ooO00oo.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return oOoOoOoO.this.new C5231oOooooOooo();
            }

            @Override // com.google.common.collect.AbstractC5202OoOoOoOo.oOOoooOOoo
            /* renamed from: oOooOęoOooOၑę */
            public Map mo11028oOooOoOooO() {
                return oOoOoOoO.this;
            }

            @Override // com.google.common.collect.AbstractC5202OoOoOoOo.oOOoooOOoo, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractC5228oOOoooOOoo.this.m11121Oo0o0Oo0o0(entry.getKey());
                return true;
            }
        }

        /* renamed from: com.google.common.collect.oOOooşoOOooವş$oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
        public final class C5231oOooooOooo implements Iterator {

            /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
            public Collection f12566O000oO000o;

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final Iterator f12568oOOoooOOoo;

            public C5231oOooooOooo() {
                this.f12568oOOoooOOoo = oOoOoOoO.this.f12563O00ooO00oo.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f12568oOOoooOOoo.hasNext();
            }

            @Override // java.util.Iterator
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry next() {
                Map.Entry entry = (Map.Entry) this.f12568oOOoooOOoo.next();
                this.f12566O000oO000o = (Collection) entry.getValue();
                return oOoOoOoO.this.m11151O000oO000o(entry);
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC5159O0oOOO0oOO.m10697O0oOoO0oOo(this.f12566O000oO000o != null, "no calls to next() since the last call to remove()");
                this.f12568oOOoooOOoo.remove();
                AbstractC5228oOOoooOOoo.m11115O0ooO0oo(AbstractC5228oOOoooOOoo.this, this.f12566O000oO000o.size());
                this.f12566O000oO000o.clear();
                this.f12566O000oO000o = null;
            }
        }

        public oOoOoOoO(Map map) {
            this.f12563O00ooO00oo = map;
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public Map.Entry m11151O000oO000o(Map.Entry entry) {
            Object key = entry.getKey();
            return AbstractC5202OoOoOoOo.m11012O000oO000o(key, AbstractC5228oOOoooOOoo.this.mo11124OoO0oOoO0o(key, (Collection) entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f12563O00ooO00oo == AbstractC5228oOOoooOOoo.this.f12536O0OOoO0OOo) {
                AbstractC5228oOOoooOOoo.this.clear();
            } else {
                AbstractC5194OoO0oOoO0o.m10979oOoOoOoO(new C5231oOooooOooo());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return AbstractC5202OoOoOoOo.m11017O0OooO0Ooo(this.f12563O00ooO00oo, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f12563O00ooO00oo.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f12563O00ooO00oo.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* renamed from: keySet */
        public Set mo11127O0O0oO0O0o() {
            return AbstractC5228oOOoooOOoo.this.mo10750O0OooO0Ooo();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            Collection collection = (Collection) this.f12563O00ooO00oo.remove(obj);
            if (collection == null) {
                return null;
            }
            Collection collectionMo10759OOo0OOo0 = AbstractC5228oOOoooOOoo.this.mo10759OOo0OOo0();
            collectionMo10759OOo0OOo0.addAll(collection);
            AbstractC5228oOOoooOOoo.m11115O0ooO0oo(AbstractC5228oOOoooOOoo.this, collection.size());
            collection.clear();
            return collectionMo10759OOo0OOo0;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            Collection collection = (Collection) AbstractC5202OoOoOoOo.m11018O0o00O0o00(this.f12563O00ooO00oo, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC5228oOOoooOOoo.this.mo11124OoO0oOoO0o(obj, collection);
        }

        @Override // com.google.common.collect.AbstractC5202OoOoOoOo.O0OOoO0OOo
        /* renamed from: oOooOęoOooOၑę */
        public Set mo11031oOooOoOooO() {
            return new oOooOoOooO();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f12563O00ooO00oo.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f12563O00ooO00oo.toString();
        }
    }

    /* renamed from: com.google.common.collect.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends AbstractC0292oOOoooOOoo {
        public oOooOoOooO() {
            super();
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.AbstractC0292oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public Object mo11150oOooOoOooO(Object obj, Object obj2) {
            return obj2;
        }
    }

    /* renamed from: com.google.common.collect.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5232oOooooOooo extends AbstractC0292oOOoooOOoo {
        public C5232oOooooOooo() {
            super();
        }

        @Override // com.google.common.collect.AbstractC5228oOOoooOOoo.AbstractC0292oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry mo11150oOooOoOooO(Object obj, Object obj2) {
            return AbstractC5202OoOoOoOo.m11012O000oO000o(obj, obj2);
        }
    }

    public AbstractC5228oOOoooOOoo(Map map) {
        AbstractC5159O0oOOO0oOO.m10699oOOoooOOoo(map.isEmpty());
        this.f12536O0OOoO0OOo = map;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static /* synthetic */ int m11111O0oOOO0oOO(AbstractC5228oOOoooOOoo abstractC5228oOOoooOOoo) {
        int i = abstractC5228oOOoooOOoo.f12537O0Oo0O0Oo0;
        abstractC5228oOOoooOOoo.f12537O0Oo0O0Oo0 = i + 1;
        return i;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static /* synthetic */ int m11112O0oOoO0oOo(AbstractC5228oOOoooOOoo abstractC5228oOOoooOOoo) {
        int i = abstractC5228oOOoooOOoo.f12537O0Oo0O0Oo0;
        abstractC5228oOOoooOOoo.f12537O0Oo0O0Oo0 = i - 1;
        return i;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static /* synthetic */ int m11113O0oo0O0oo0(AbstractC5228oOOoooOOoo abstractC5228oOOoooOOoo, int i) {
        int i2 = abstractC5228oOOoooOOoo.f12537O0Oo0O0Oo0 + i;
        abstractC5228oOOoooOOoo.f12537O0Oo0O0Oo0 = i2;
        return i2;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static /* synthetic */ int m11115O0ooO0oo(AbstractC5228oOOoooOOoo abstractC5228oOOoooOOoo, int i) {
        int i2 = abstractC5228oOOoooOOoo.f12537O0Oo0O0Oo0 - i;
        abstractC5228oOOoooOOoo.f12537O0Oo0O0Oo0 = i2;
        return i2;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static Iterator m11116Oo0OoOo0Oo(Collection collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O000oŠO000o͗Š */
    public Map mo10745O000oO000o() {
        return new oOoOoOoO(this.f12536O0OOoO0OOo);
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O00ooťO00ooӂť */
    public Collection mo10746O00ooO00oo() {
        return new O00ooO00oo.oOooOoOooO();
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public Set mo10747O0O0oO0O0o() {
        return new O000oO000o(this.f12536O0OOoO0OOo);
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O0OOoŨO0OOoચŨ */
    public Collection mo10748O0OOoO0OOo() {
        return new O00ooO00oo.C5171oOooooOooo();
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public Iterator mo10749O0Oo0O0Oo0() {
        return new C5232oOooooOooo();
    }

    @Override // com.google.common.collect.O00ooO00oo
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public Iterator mo10752O0o0OO0o0O() {
        return new oOooOoOooO();
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public Map m11117OOOoOOOo() {
        return this.f12536O0OOoO0OOo;
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public abstract Collection mo10759OOo0OOo0();

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public Collection m11118OOoOOOoO(Object obj) {
        return mo10759OOo0OOo0();
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final Map m11119Oo00oOo00o() {
        Map map = this.f12536O0OOoO0OOo;
        return map instanceof NavigableMap ? new O00ooO00oo((NavigableMap) this.f12536O0OOoO0OOo) : map instanceof SortedMap ? new O0Oo0O0Oo0((SortedMap) this.f12536O0OOoO0OOo) : new oOoOoOoO(this.f12536O0OOoO0OOo);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final Set m11120Oo0OOOo0OO() {
        Map map = this.f12536O0OOoO0OOo;
        return map instanceof NavigableMap ? new O0O0oO0O0o((NavigableMap) this.f12536O0OOoO0OOo) : map instanceof SortedMap ? new C5229O0OooO0Ooo((SortedMap) this.f12536O0OOoO0OOo) : new O000oO000o(this.f12536O0OOoO0OOo);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final void m11121Oo0o0Oo0o0(Object obj) {
        Collection collection = (Collection) AbstractC5202OoOoOoOo.m11019O0o0OO0o0O(this.f12536O0OOoO0OOo, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f12537O0Oo0O0Oo0 -= size;
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final void m11122Oo0oOOo0oO(Map map) {
        this.f12536O0OOoO0OOo = map;
        this.f12537O0Oo0O0Oo0 = 0;
        for (Collection collection : map.values()) {
            AbstractC5159O0oOOO0oOO.m10699oOOoooOOoo(!collection.isEmpty());
            this.f12537O0Oo0O0Oo0 += collection.size();
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final List m11123OoO0OOoO0O(Object obj, List list, O0o00O0o00 o0o00O0o00) {
        return list instanceof RandomAccess ? new O0OOoO0OOo(obj, list, o0o00O0o00) : new C5230O0o0OO0o0O(obj, list, o0o00O0o00);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public abstract Collection mo11124OoO0oOoO0o(Object obj, Collection collection);

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public abstract Collection mo11125OoO0OoO0(Collection collection);

    @Override // com.google.common.collect.OoOoOOoOoO
    public void clear() {
        Iterator it = this.f12536O0OOoO0OOo.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f12536O0OOoO0OOo.clear();
        this.f12537O0Oo0O0Oo0 = 0;
    }

    @Override // com.google.common.collect.OoOoOOoOoO, com.google.common.collect.OoO0OOoO0O
    public Collection get(Object obj) {
        Collection collectionM11118OOoOOOoO = (Collection) this.f12536O0OOoO0OOo.get(obj);
        if (collectionM11118OOoOOOoO == null) {
            collectionM11118OOoOOOoO = m11118OOoOOOoO(obj);
        }
        return mo11124OoO0oOoO0o(obj, collectionM11118OOoOOOoO);
    }

    @Override // com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public Collection mo10755oOooOoOooO() {
        return super.mo10755oOooOoOooO();
    }

    @Override // com.google.common.collect.OoOoOOoOoO
    public boolean put(Object obj, Object obj2) {
        Collection collection = (Collection) this.f12536O0OOoO0OOo.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f12537O0Oo0O0Oo0++;
            return true;
        }
        Collection collectionM11118OOoOOOoO = m11118OOoOOOoO(obj);
        if (!collectionM11118OOoOOOoO.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f12537O0Oo0O0Oo0++;
        this.f12536O0OOoO0OOo.put(obj, collectionM11118OOoOOOoO);
        return true;
    }

    @Override // com.google.common.collect.OoOoOOoOoO
    public int size() {
        return this.f12537O0Oo0O0Oo0;
    }

    @Override // com.google.common.collect.O00ooO00oo, com.google.common.collect.OoOoOOoOoO
    public Collection values() {
        return super.values();
    }

    /* renamed from: com.google.common.collect.oOOooşoOOooವş$O0o00ŬO0o00̹Ŭ, reason: invalid class name */
    public class O0o00O0o00 extends AbstractCollection {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public Collection f12548O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final O0o00O0o00 f12549O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final Collection f12550O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Object f12552oOOoooOOoo;

        public O0o00O0o00(Object obj, Collection collection, O0o00O0o00 o0o00O0o00) {
            this.f12552oOOoooOOoo = obj;
            this.f12548O000oO000o = collection;
            this.f12549O00ooO00oo = o0o00O0o00;
            this.f12550O0O0oO0O0o = o0o00O0o00 == null ? null : o0o00O0o00.m11143oOoOoOoO();
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void m11140O000oO000o() {
            Collection collection;
            O0o00O0o00 o0o00O0o00 = this.f12549O00ooO00oo;
            if (o0o00O0o00 != null) {
                o0o00O0o00.m11140O000oO000o();
                if (this.f12549O00ooO00oo.m11143oOoOoOoO() != this.f12550O0O0oO0O0o) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f12548O000oO000o.isEmpty() || (collection = (Collection) AbstractC5228oOOoooOOoo.this.f12536O0OOoO0OOo.get(this.f12552oOOoooOOoo)) == null) {
                    return;
                }
                this.f12548O000oO000o = collection;
            }
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public void m11141O00ooO00oo() {
            O0o00O0o00 o0o00O0o00 = this.f12549O00ooO00oo;
            if (o0o00O0o00 != null) {
                o0o00O0o00.m11141O00ooO00oo();
            } else if (this.f12548O000oO000o.isEmpty()) {
                AbstractC5228oOOoooOOoo.this.f12536O0OOoO0OOo.remove(this.f12552oOOoooOOoo);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            m11140O000oO000o();
            boolean zIsEmpty = this.f12548O000oO000o.isEmpty();
            boolean zAdd = this.f12548O000oO000o.add(obj);
            if (zAdd) {
                AbstractC5228oOOoooOOoo.m11111O0oOOO0oOO(AbstractC5228oOOoooOOoo.this);
                if (zIsEmpty) {
                    m11144oOooOoOooO();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f12548O000oO000o.addAll(collection);
            if (zAddAll) {
                AbstractC5228oOOoooOOoo.m11113O0oo0O0oo0(AbstractC5228oOOoooOOoo.this, this.f12548O000oO000o.size() - size);
                if (size == 0) {
                    m11144oOooOoOooO();
                }
            }
            return zAddAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f12548O000oO000o.clear();
            AbstractC5228oOOoooOOoo.m11115O0ooO0oo(AbstractC5228oOOoooOOoo.this, size);
            m11141O00ooO00oo();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m11140O000oO000o();
            return this.f12548O000oO000o.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            m11140O000oO000o();
            return this.f12548O000oO000o.containsAll(collection);
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            m11140O000oO000o();
            return this.f12548O000oO000o.equals(obj);
        }

        @Override // java.util.Collection
        public int hashCode() {
            m11140O000oO000o();
            return this.f12548O000oO000o.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            m11140O000oO000o();
            return new oOooOoOooO();
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public Object m11142oOOoooOOoo() {
            return this.f12552oOOoooOOoo;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public Collection m11143oOoOoOoO() {
            return this.f12548O000oO000o;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m11144oOooOoOooO() {
            O0o00O0o00 o0o00O0o00 = this.f12549O00ooO00oo;
            if (o0o00O0o00 != null) {
                o0o00O0o00.m11144oOooOoOooO();
            } else {
                AbstractC5228oOOoooOOoo.this.f12536O0OOoO0OOo.put(this.f12552oOOoooOOoo, this.f12548O000oO000o);
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public O0o00O0o00 m11145oOooooOooo() {
            return this.f12549O00ooO00oo;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m11140O000oO000o();
            boolean zRemove = this.f12548O000oO000o.remove(obj);
            if (zRemove) {
                AbstractC5228oOOoooOOoo.m11112O0oOoO0oOo(AbstractC5228oOOoooOOoo.this);
                m11141O00ooO00oo();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f12548O000oO000o.removeAll(collection);
            if (zRemoveAll) {
                AbstractC5228oOOoooOOoo.m11113O0oo0O0oo0(AbstractC5228oOOoooOOoo.this, this.f12548O000oO000o.size() - size);
                m11141O00ooO00oo();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(collection);
            int size = size();
            boolean zRetainAll = this.f12548O000oO000o.retainAll(collection);
            if (zRetainAll) {
                AbstractC5228oOOoooOOoo.m11113O0oo0O0oo0(AbstractC5228oOOoooOOoo.this, this.f12548O000oO000o.size() - size);
                m11141O00ooO00oo();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m11140O000oO000o();
            return this.f12548O000oO000o.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m11140O000oO000o();
            return this.f12548O000oO000o.toString();
        }

        /* renamed from: com.google.common.collect.oOOooşoOOooವş$O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements Iterator {

            /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
            public final Collection f12553O000oO000o;

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final Iterator f12555oOOoooOOoo;

            public oOooOoOooO() {
                Collection collection = O0o00O0o00.this.f12548O000oO000o;
                this.f12553O000oO000o = collection;
                this.f12555oOOoooOOoo = AbstractC5228oOOoooOOoo.m11116Oo0OoOo0Oo(collection);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m11147oOooooOooo();
                return this.f12555oOOoooOOoo.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                m11147oOooooOooo();
                return this.f12555oOOoooOOoo.next();
            }

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public Iterator m11146oOooOoOooO() {
                m11147oOooooOooo();
                return this.f12555oOOoooOOoo;
            }

            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
            public void m11147oOooooOooo() {
                O0o00O0o00.this.m11140O000oO000o();
                if (O0o00O0o00.this.f12548O000oO000o != this.f12553O000oO000o) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f12555oOOoooOOoo.remove();
                AbstractC5228oOOoooOOoo.m11112O0oOoO0oOo(AbstractC5228oOOoooOOoo.this);
                O0o00O0o00.this.m11141O00ooO00oo();
            }

            public oOooOoOooO(Iterator it) {
                this.f12553O000oO000o = O0o00O0o00.this.f12548O000oO000o;
                this.f12555oOOoooOOoo = it;
            }
        }
    }

    /* renamed from: com.google.common.collect.oOOooşoOOooವş$O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
    public class C5230O0o0OO0o0O extends O0o00O0o00 implements List {

        /* renamed from: com.google.common.collect.oOOooşoOOooವş$O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę, reason: invalid class name */
        public final class oOooOoOooO extends O0o00O0o00.oOooOoOooO implements ListIterator {
            public oOooOoOooO() {
                super();
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                boolean zIsEmpty = C5230O0o0OO0o0O.this.isEmpty();
                m11149oOoOoOoO().add(obj);
                AbstractC5228oOOoooOOoo.m11111O0oOOO0oOO(AbstractC5228oOOoooOOoo.this);
                if (zIsEmpty) {
                    C5230O0o0OO0o0O.this.m11144oOooOoOooO();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m11149oOoOoOoO().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m11149oOoOoOoO().nextIndex();
            }

            /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
            public final ListIterator m11149oOoOoOoO() {
                return (ListIterator) m11146oOooOoOooO();
            }

            @Override // java.util.ListIterator
            public Object previous() {
                return m11149oOoOoOoO().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m11149oOoOoOoO().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                m11149oOoOoOoO().set(obj);
            }

            public oOooOoOooO(int i) {
                super(C5230O0o0OO0o0O.this.m11148O0O0oO0O0o().listIterator(i));
            }
        }

        public C5230O0o0OO0o0O(Object obj, List list, O0o00O0o00 o0o00O0o00) {
            super(obj, list, o0o00O0o00);
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public List m11148O0O0oO0O0o() {
            return (List) m11143oOoOoOoO();
        }

        @Override // java.util.List
        public void add(int i, Object obj) {
            m11140O000oO000o();
            boolean zIsEmpty = m11143oOoOoOoO().isEmpty();
            m11148O0O0oO0O0o().add(i, obj);
            AbstractC5228oOOoooOOoo.m11111O0oOOO0oOO(AbstractC5228oOOoooOOoo.this);
            if (zIsEmpty) {
                m11144oOooOoOooO();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = m11148O0O0oO0O0o().addAll(i, collection);
            if (zAddAll) {
                AbstractC5228oOOoooOOoo.m11113O0oo0O0oo0(AbstractC5228oOOoooOOoo.this, m11143oOoOoOoO().size() - size);
                if (size == 0) {
                    m11144oOooOoOooO();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public Object get(int i) {
            m11140O000oO000o();
            return m11148O0O0oO0O0o().get(i);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m11140O000oO000o();
            return m11148O0O0oO0O0o().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m11140O000oO000o();
            return m11148O0O0oO0O0o().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            m11140O000oO000o();
            return new oOooOoOooO();
        }

        @Override // java.util.List
        public Object remove(int i) {
            m11140O000oO000o();
            Object objRemove = m11148O0O0oO0O0o().remove(i);
            AbstractC5228oOOoooOOoo.m11112O0oOoO0oOo(AbstractC5228oOOoooOOoo.this);
            m11141O00ooO00oo();
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i, Object obj) {
            m11140O000oO000o();
            return m11148O0O0oO0O0o().set(i, obj);
        }

        @Override // java.util.List
        public List subList(int i, int i2) {
            m11140O000oO000o();
            return AbstractC5228oOOoooOOoo.this.m11123OoO0OOoO0O(m11142oOOoooOOoo(), m11148O0O0oO0O0o().subList(i, i2), m11145oOooooOooo() == null ? this : m11145oOooooOooo());
        }

        @Override // java.util.List
        public ListIterator listIterator(int i) {
            m11140O000oO000o();
            return new oOooOoOooO(i);
        }
    }
}
