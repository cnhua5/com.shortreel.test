package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.base.AbstractC5161O0oo0O0oo0;
import com.google.common.base.InterfaceC5160O0oOoO0oOo;
import com.google.common.collect.O0o00O0o00;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.common.collect.o00Ooƨo00Oo٨ƨ */
/* loaded from: classes5.dex */
public abstract class AbstractC5219o00Ooo00Oo {

    /* renamed from: com.google.common.collect.o00Ooƨo00Oo٨ƨ$O000oŠO000o͗Š */
    public static abstract class O000oO000o extends AbstractSet {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return AbstractC5219o00Ooo00Oo.m11086O0Oo0O0Oo0(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return super.retainAll((Collection) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(collection));
        }
    }

    /* renamed from: com.google.common.collect.o00Ooƨo00Oo٨ƨ$O00ooťO00ooӂť */
    public static abstract class O00ooO00oo extends AbstractSet {
        public /* synthetic */ O00ooO00oo(C5220oOooOoOooO c5220oOooOoOooO) {
            this();
        }

        /* renamed from: O000oŠO000o͗Š */
        public static int m11093O000oO000o(Set set) {
            return set instanceof O00ooO00oo ? ((O00ooO00oo) set).mo11095oOOoooOOoo() : set.size();
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public static int m11094oOoOoOoO(Set set) {
            return set instanceof O00ooO00oo ? ((O00ooO00oo) set).mo11097oOooooOooo() : set.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            Set set;
            int iM11094oOoOoOoO;
            int iM11093O000oO000o;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Set) || mo11095oOOoooOOoo() > (iM11094oOoOoOoO = m11094oOoOoOoO((set = (Set) obj))) || mo11097oOooooOooo() < (iM11093O000oO000o = m11093O000oO000o(set))) {
                return false;
            }
            AbstractC5226o0O0oo0O0o it = iterator();
            int i = 0;
            while (it.hasNext()) {
                try {
                    if (!set.contains(it.next())) {
                        return false;
                    }
                    i++;
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            if (i == iM11094oOoOoOoO) {
                return true;
            }
            if (i < iM11093O000oO000o) {
                return false;
            }
            Iterator it2 = set.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                it2.next();
                i2++;
                if (i2 > i) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: oOOooşoOOooವş */
        public abstract int mo11095oOOoooOOoo();

        /* renamed from: oOooOęoOooOၑę */
        public abstract AbstractC5226o0O0oo0O0o iterator();

        /* renamed from: oOoooĚoOoooюĚ */
        public abstract int mo11097oOooooOooo();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        public O00ooO00oo() {
        }
    }

    /* renamed from: com.google.common.collect.o00Ooƨo00Oo٨ƨ$oOOooşoOOooವş */
    public static class oOOoooOOoo extends oOoOoOoO implements SortedSet {
        public oOOoooOOoo(SortedSet sortedSet, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
            super(sortedSet, interfaceC5160O0oOoO0oOo);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return ((SortedSet) this.f12401oOOoooOOoo).comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return AbstractC5194OoO0oOoO0o.m10968O0OooO0Ooo(this.f12401oOOoooOOoo.iterator(), this.f12400O000oO000o);
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return new oOOoooOOoo(((SortedSet) this.f12401oOOoooOOoo).headSet(obj), this.f12400O000oO000o);
        }

        @Override // java.util.SortedSet
        public Object last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f12401oOOoooOOoo;
            while (true) {
                Object objLast = sortedSetHeadSet.last();
                if (this.f12400O000oO000o.apply(objLast)) {
                    return objLast;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return new oOOoooOOoo(((SortedSet) this.f12401oOOoooOOoo).subSet(obj, obj2), this.f12400O000oO000o);
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return new oOOoooOOoo(((SortedSet) this.f12401oOOoooOOoo).tailSet(obj), this.f12400O000oO000o);
        }
    }

    /* renamed from: com.google.common.collect.o00Ooƨo00Oo٨ƨ$oOoOŞoOoO๓Ş */
    public static class oOoOoOoO extends O0o00O0o00.oOooOoOooO implements Set {
        public oOoOoOoO(Set set, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
            super(set, interfaceC5160O0oOoO0oOo);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return AbstractC5219o00Ooo00Oo.m11091oOooOoOooO(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return AbstractC5219o00Ooo00Oo.m11089oOOoooOOoo(this);
        }
    }

    /* renamed from: com.google.common.collect.o00Ooƨo00Oo٨ƨ$oOooOęoOooOၑę */
    public class C5220oOooOoOooO extends O00ooO00oo {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ Set f12517O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ Set f12518oOOoooOOoo;

        /* renamed from: com.google.common.collect.o00Ooƨo00Oo٨ƨ$oOooOęoOooOၑę$oOooOęoOooOၑę */
        public class C0291oOooOoOooO extends AbstractC5235oOooooOooo {

            /* renamed from: O00ooťO00ooӂť */
            public final Iterator f12519O00ooO00oo;

            /* renamed from: O0O0oŦO0O0oࢼŦ */
            public final Iterator f12520O0O0oO0O0o;

            /* renamed from: O0OOoŨO0OOoચŨ */
            public final /* synthetic */ Set f12521O0OOoO0OOo;

            /* renamed from: O0Oo0ũO0Oo0ಒũ */
            public final /* synthetic */ Set f12522O0Oo0O0Oo0;

            /* renamed from: O0OooūO0Oooېū */
            public final /* synthetic */ C5220oOooOoOooO f12523O0OooO0Ooo;

            public C0291oOooOoOooO(C5220oOooOoOooO c5220oOooOoOooO, Set set, Set set2) {
                this.f12521O0OOoO0OOo = set;
                this.f12522O0Oo0O0Oo0 = set2;
                this.f12523O0OooO0Ooo = c5220oOooOoOooO;
                this.f12519O00ooO00oo = set.iterator();
                this.f12520O0O0oO0O0o = set2.iterator();
            }

            @Override // com.google.common.collect.AbstractC5235oOooooOooo
            /* renamed from: oOooOęoOooOၑę */
            public Object mo10983oOooOoOooO() {
                if (this.f12519O00ooO00oo.hasNext()) {
                    return this.f12519O00ooO00oo.next();
                }
                while (this.f12520O0O0oO0O0o.hasNext()) {
                    Object next = this.f12520O0O0oO0O0o.next();
                    if (!this.f12521O0OOoO0OOo.contains(next)) {
                        return next;
                    }
                }
                return m11157oOooooOooo();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5220oOooOoOooO(Set set, Set set2) {
            super(null);
            this.f12518oOOoooOOoo = set;
            this.f12517O000oO000o = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f12518oOOoooOOoo.contains(obj) || this.f12517O000oO000o.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f12518oOOoooOOoo.isEmpty() && this.f12517O000oO000o.isEmpty();
        }

        @Override // com.google.common.collect.AbstractC5219o00Ooo00Oo.O00ooO00oo
        /* renamed from: oOOooşoOOooವş */
        public int mo11095oOOoooOOoo() {
            return Math.max(O00ooO00oo.m11093O000oO000o(this.f12518oOOoooOOoo), O00ooO00oo.m11093O000oO000o(this.f12517O000oO000o));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: oOooOęoOooOၑę */
        public AbstractC5226o0O0oo0O0o iterator() {
            return new C0291oOooOoOooO(this, this.f12518oOOoooOOoo, this.f12517O000oO000o);
        }

        @Override // com.google.common.collect.AbstractC5219o00Ooo00Oo.O00ooO00oo
        /* renamed from: oOoooĚoOoooюĚ */
        public int mo11097oOooooOooo() {
            return p049O0oO0o.oOoOoOoO.m1080oOoOoOoO(O00ooO00oo.m11094oOoOoOoO(this.f12518oOOoooOOoo), O00ooO00oo.m11094oOoOoOoO(this.f12517O000oO000o));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f12518oOOoooOOoo.size();
            Iterator it = this.f12517O000oO000o.iterator();
            while (it.hasNext()) {
                if (!this.f12518oOOoooOOoo.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }
    }

    /* renamed from: com.google.common.collect.o00Ooƨo00Oo٨ƨ$oOoooĚoOoooюĚ */
    public class C5221oOooooOooo extends O00ooO00oo {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ Set f12524O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ Set f12525oOOoooOOoo;

        /* renamed from: com.google.common.collect.o00Ooƨo00Oo٨ƨ$oOoooĚoOoooюĚ$oOooOęoOooOၑę */
        public class oOooOoOooO extends AbstractC5235oOooooOooo {

            /* renamed from: O00ooťO00ooӂť */
            public final Iterator f12526O00ooO00oo;

            /* renamed from: O0O0oŦO0O0oࢼŦ */
            public final /* synthetic */ Set f12527O0O0oO0O0o;

            /* renamed from: O0OOoŨO0OOoચŨ */
            public final /* synthetic */ Set f12528O0OOoO0OOo;

            /* renamed from: O0Oo0ũO0Oo0ಒũ */
            public final /* synthetic */ C5221oOooooOooo f12529O0Oo0O0Oo0;

            public oOooOoOooO(C5221oOooooOooo c5221oOooooOooo, Set set, Set set2) {
                this.f12527O0O0oO0O0o = set;
                this.f12528O0OOoO0OOo = set2;
                this.f12529O0Oo0O0Oo0 = c5221oOooooOooo;
                this.f12526O00ooO00oo = set.iterator();
            }

            @Override // com.google.common.collect.AbstractC5235oOooooOooo
            /* renamed from: oOooOęoOooOၑę */
            public Object mo10983oOooOoOooO() {
                while (this.f12526O00ooO00oo.hasNext()) {
                    Object next = this.f12526O00ooO00oo.next();
                    if (this.f12528O0OOoO0OOo.contains(next)) {
                        return next;
                    }
                }
                return m11157oOooooOooo();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5221oOooooOooo(Set set, Set set2) {
            super(null);
            this.f12525oOOoooOOoo = set;
            this.f12524O000oO000o = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f12525oOOoooOOoo.contains(obj) && this.f12524O000oO000o.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return this.f12525oOOoooOOoo.containsAll(collection) && this.f12524O000oO000o.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f12524O000oO000o, this.f12525oOOoooOOoo);
        }

        @Override // com.google.common.collect.AbstractC5219o00Ooo00Oo.O00ooO00oo
        /* renamed from: oOOooşoOOooವş */
        public int mo11095oOOoooOOoo() {
            return 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: oOooOęoOooOၑę */
        public AbstractC5226o0O0oo0O0o iterator() {
            return new oOooOoOooO(this, this.f12525oOOoooOOoo, this.f12524O000oO000o);
        }

        @Override // com.google.common.collect.AbstractC5219o00Ooo00Oo.O00ooO00oo
        /* renamed from: oOoooĚoOoooюĚ */
        public int mo11097oOooooOooo() {
            return Math.min(O00ooO00oo.m11094oOoOoOoO(this.f12525oOOoooOOoo), O00ooO00oo.m11094oOoOoOoO(this.f12524O000oO000o));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator it = this.f12525oOOoooOOoo.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (this.f12524O000oO000o.contains(it.next())) {
                    i++;
                }
            }
            return i;
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static O00ooO00oo m11082O000oO000o(Set set, Set set2) {
        AbstractC5159O0oOOO0oOO.m10692O0o00O0o00(set, "set1");
        AbstractC5159O0oOOO0oOO.m10692O0o00O0o00(set2, "set2");
        return new C5221oOooooOooo(set, set2);
    }

    /* renamed from: O00ooťO00ooӂť */
    public static Set m11083O00ooO00oo() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static HashSet m11084O0O0oO0O0o(int i) {
        return new HashSet(AbstractC5202OoOoOoOo.m11025oOooOoOooO(i));
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static Set m11085O0OOoO0OOo() {
        return Collections.newSetFromMap(AbstractC5202OoOoOoOo.m11014O0O0oO0O0o());
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static boolean m11086O0Oo0O0Oo0(Set set, Collection collection) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(collection);
        if (collection instanceof InterfaceC5207Ooo0OOoo0O) {
            collection = ((InterfaceC5207Ooo0OOoo0O) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? m11087O0OooO0Ooo(set, collection.iterator()) : AbstractC5194OoO0oOoO0o.m10975O0oo0O0oo0(set.iterator(), collection);
    }

    /* renamed from: O0OooūO0Oooېū */
    public static boolean m11087O0OooO0Ooo(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static O00ooO00oo m11088O0o00O0o00(Set set, Set set2) {
        AbstractC5159O0oOOO0oOO.m10692O0o00O0o00(set, "set1");
        AbstractC5159O0oOOO0oOO.m10692O0o00O0o00(set2, "set2");
        return new C5220oOooOoOooO(set, set2);
    }

    /* renamed from: oOOooşoOOooವş */
    public static int m11089oOOoooOOoo(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: oOoOŞoOoO๓Ş */
    public static SortedSet m11090oOoOoOoO(SortedSet sortedSet, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
        if (!(sortedSet instanceof oOoOoOoO)) {
            return new oOOoooOOoo((SortedSet) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(sortedSet), (InterfaceC5160O0oOoO0oOo) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(interfaceC5160O0oOoO0oOo));
        }
        oOoOoOoO oooooooo = (oOoOoOoO) sortedSet;
        return new oOOoooOOoo((SortedSet) oooooooo.f12401oOOoooOOoo, AbstractC5161O0oo0O0oo0.m10706oOooooOooo(oooooooo.f12400O000oO000o, interfaceC5160O0oOoO0oOo));
    }

    /* renamed from: oOooOęoOooOၑę */
    public static boolean m11091oOooOoOooO(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static Set m11092oOooooOooo(Set set, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
        if (set instanceof SortedSet) {
            return m11090oOoOoOoO((SortedSet) set, interfaceC5160O0oOoO0oOo);
        }
        if (!(set instanceof oOoOoOoO)) {
            return new oOoOoOoO((Set) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(set), (InterfaceC5160O0oOoO0oOo) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(interfaceC5160O0oOoO0oOo));
        }
        oOoOoOoO oooooooo = (oOoOoOoO) set;
        return new oOoOoOoO((Set) oooooooo.f12401oOOoooOOoo, AbstractC5161O0oo0O0oo0.m10706oOooooOooo(oooooooo.f12400O000oO000o, interfaceC5160O0oOoO0oOo));
    }
}
