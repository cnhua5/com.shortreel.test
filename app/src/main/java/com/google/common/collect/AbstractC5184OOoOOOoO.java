package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.collect.Oo00oOo00o;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;

/* renamed from: com.google.common.collect.OOoOŽOOoOࣗŽ */
/* loaded from: classes5.dex */
public abstract class AbstractC5184OOoOOOoO extends AbstractCollection implements Serializable {

    /* renamed from: oOOooşoOOooವş */
    public static final Object[] f12432oOOoooOOoo = new Object[0];
    private static final long serialVersionUID = 912559;

    /* renamed from: com.google.common.collect.OOoOŽOOoOࣗŽ$oOooOęoOooOၑę */
    public static abstract class oOooOoOooO extends AbstractC5185oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş */
        public boolean f12433oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public Object[] f12434oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public int f12435oOooooOooo;

        public oOooOoOooO(int i) {
            AbstractC5172O0OooO0Ooo.m10763oOooooOooo(i, "initialCapacity");
            this.f12434oOooOoOooO = new Object[i];
            this.f12435oOooooOooo = 0;
        }

        /* renamed from: O000oŠO000o͗Š */
        public oOooOoOooO m10865O000oO000o(Object obj) {
            AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(obj);
            m10868O0OOoO0OOo(1);
            Object[] objArr = this.f12434oOooOoOooO;
            int i = this.f12435oOooooOooo;
            this.f12435oOooooOooo = i + 1;
            objArr[i] = obj;
            return this;
        }

        /* renamed from: O00ooťO00ooӂť */
        public AbstractC5185oOooooOooo m10866O00ooO00oo(Object... objArr) {
            m10867O0O0oO0O0o(objArr, objArr.length);
            return this;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final void m10867O0O0oO0O0o(Object[] objArr, int i) {
            AbstractC5210Oooo0Oooo0.m11046oOoOoOoO(objArr, i);
            m10868O0OOoO0OOo(i);
            System.arraycopy(objArr, 0, this.f12434oOooOoOooO, this.f12435oOooooOooo, i);
            this.f12435oOooooOooo += i;
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public final void m10868O0OOoO0OOo(int i) {
            Object[] objArr = this.f12434oOooOoOooO;
            int iM10870oOOoooOOoo = AbstractC5185oOooooOooo.m10870oOOoooOOoo(objArr.length, this.f12435oOooooOooo + i);
            if (iM10870oOOoooOOoo > objArr.length || this.f12433oOoOoOoO) {
                this.f12434oOooOoOooO = Arrays.copyOf(this.f12434oOooOoOooO, iM10870oOOoooOOoo);
                this.f12433oOoOoOoO = false;
            }
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO.AbstractC5185oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ */
        public AbstractC5185oOooooOooo mo10869oOooooOooo(Iterable iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                m10868O0OOoO0OOo(collection.size());
                if (collection instanceof AbstractC5184OOoOOOoO) {
                    this.f12435oOooooOooo = ((AbstractC5184OOoOOOoO) collection).mo10864oOooooOooo(this.f12434oOooOoOooO, this.f12435oOooooOooo);
                    return this;
                }
            }
            super.mo10869oOooooOooo(iterable);
            return this;
        }
    }

    /* renamed from: com.google.common.collect.OOoOŽOOoOࣗŽ$oOoooĚoOoooюĚ */
    public static abstract class AbstractC5185oOooooOooo {
        /* renamed from: oOOooşoOOooವş */
        public static int m10870oOOoooOOoo(int i, int i2) {
            if (i2 < 0) {
                throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
            }
            if (i2 <= i) {
                return i;
            }
            int iHighestOneBit = i + (i >> 1) + 1;
            if (iHighestOneBit < i2) {
                iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public AbstractC5185oOooooOooo m10871oOoOoOoO(Iterator it) {
            while (it.hasNext()) {
                mo10872oOooOoOooO(it.next());
            }
            return this;
        }

        /* renamed from: oOooOęoOooOၑę */
        public abstract AbstractC5185oOooooOooo mo10872oOooOoOooO(Object obj);

        /* renamed from: oOoooĚoOoooюĚ */
        public AbstractC5185oOooooOooo mo10869oOooooOooo(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo10872oOooOoOooO(it.next());
            }
            return this;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* renamed from: O000oŠO000o͗Š */
    public int mo10858O000oO000o() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: O00ooťO00ooӂť */
    public abstract boolean mo10859O00ooO00oo();

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public abstract AbstractC5226o0O0oo0O0o iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(Object obj);

    /* renamed from: oOOooşoOOooವş */
    public int mo10861oOOoooOOoo() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public Object[] mo10862oOoOoOoO() {
        return null;
    }

    /* renamed from: oOooOęoOooOၑę */
    public Oo00oOo00o mo10863oOooOoOooO() {
        return isEmpty() ? Oo00oOo00o.m10882O0oooO0ooo() : Oo00oOo00o.m10873O0OOoO0OOo(toArray());
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public int mo10864oOooooOooo(Object[] objArr, int i) {
        AbstractC5226o0O0oo0O0o it = iterator();
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f12432oOOoooOOoo);
    }

    public Object writeReplace() {
        return new Oo00oOo00o.oOoOoOoO(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(objArr);
        int size = size();
        if (objArr.length < size) {
            Object[] objArrMo10862oOoOoOoO = mo10862oOoOoOoO();
            if (objArrMo10862oOoOoOoO != null) {
                return AbstractC5212OooooOoooo.m11060oOooOoOooO(objArrMo10862oOoOoOoO, mo10858O000oO000o(), mo10861oOOoooOOoo(), objArr);
            }
            objArr = AbstractC5210Oooo0Oooo0.m11045oOOoooOOoo(objArr, size);
        } else if (objArr.length > size) {
            objArr[size] = null;
        }
        mo10864oOooooOooo(objArr, 0);
        return objArr;
    }
}
