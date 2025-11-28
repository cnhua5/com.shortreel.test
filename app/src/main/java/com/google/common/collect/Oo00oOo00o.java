package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.collect.AbstractC5184OOoOOOoO;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: com.google.common.collect.Oo00oƀOo00oરƀ */
/* loaded from: classes5.dex */
public abstract class Oo00oOo00o extends AbstractC5184OOoOOOoO implements List, RandomAccess {

    /* renamed from: O000oŠO000o͗Š */
    public static final AbstractC5227o0OO0o0OO0 f12436O000oO000o = new C5187oOooooOooo(o000o000.f12512O0OOoO0OOo, 0);
    private static final long serialVersionUID = -889275714;

    /* renamed from: com.google.common.collect.Oo00oƀOo00oરƀ$oOOooşoOOooವş */
    public final class oOOoooOOoo extends Oo00oOo00o {

        /* renamed from: O00ooťO00ooӂť */
        public final transient int f12437O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final transient int f12438O0O0oO0O0o;

        public oOOoooOOoo(int i, int i2) {
            this.f12437O00ooO00oo = i;
            this.f12438O0O0oO0O0o = i2;
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO
        /* renamed from: O000oŠO000o͗Š */
        public int mo10858O000oO000o() {
            return Oo00oOo00o.this.mo10858O000oO000o() + this.f12437O00ooO00oo;
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO
        /* renamed from: O00ooťO00ooӂť */
        public boolean mo10859O00ooO00oo() {
            return true;
        }

        @Override // com.google.common.collect.Oo00oOo00o, java.util.List
        /* renamed from: Oo0oOƆOo0oOࡂƆ */
        public Oo00oOo00o subList(int i, int i2) {
            AbstractC5159O0oOOO0oOO.m10695O0oO0O0oO0(i, i2, this.f12438O0O0oO0O0o);
            Oo00oOo00o oo00oOo00o = Oo00oOo00o.this;
            int i3 = this.f12437O00ooO00oo;
            return oo00oOo00o.subList(i + i3, i2 + i3);
        }

        @Override // java.util.List
        public Object get(int i) {
            AbstractC5159O0oOOO0oOO.m10689O0OOoO0OOo(i, this.f12438O0O0oO0O0o);
            return Oo00oOo00o.this.get(i + this.f12437O00ooO00oo);
        }

        @Override // com.google.common.collect.Oo00oOo00o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.Oo00oOo00o, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO
        /* renamed from: oOOooşoOOooವş */
        public int mo10861oOOoooOOoo() {
            return Oo00oOo00o.this.mo10858O000oO000o() + this.f12437O00ooO00oo + this.f12438O0O0oO0O0o;
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO
        /* renamed from: oOoOŞoOoO๓Ş */
        public Object[] mo10862oOoOoOoO() {
            return Oo00oOo00o.this.mo10862oOoOoOoO();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f12438O0O0oO0O0o;
        }

        @Override // com.google.common.collect.Oo00oOo00o, com.google.common.collect.AbstractC5184OOoOOOoO
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.Oo00oOo00o, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }
    }

    /* renamed from: com.google.common.collect.Oo00oƀOo00oરƀ$oOoOŞoOoO๓Ş */
    public static final class oOoOoOoO implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        public oOoOoOoO(Object[] objArr) {
            this.elements = objArr;
        }

        public Object readResolve() {
            return Oo00oOo00o.m10881O0oOoO0oOo(this.elements);
        }
    }

    /* renamed from: com.google.common.collect.Oo00oƀOo00oરƀ$oOooOęoOooOၑę */
    public static final class C5186oOooOoOooO extends AbstractC5184OOoOOOoO.oOooOoOooO {
        public C5186oOooOoOooO() {
            this(4);
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO.AbstractC5185oOooooOooo
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public C5186oOooOoOooO mo10872oOooOoOooO(Object obj) {
            super.m10865O000oO000o(obj);
            return this;
        }

        /* renamed from: O0OooūO0Oooېū */
        public C5186oOooOoOooO m10895O0OooO0Ooo(Object... objArr) {
            super.m10866O00ooO00oo(objArr);
            return this;
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public C5186oOooOoOooO m10896O0o00O0o00(Iterable iterable) {
            super.mo10869oOooooOooo(iterable);
            return this;
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public C5186oOooOoOooO m10897O0o0OO0o0O(Iterator it) {
            super.m10871oOoOoOoO(it);
            return this;
        }

        /* renamed from: O0o0oůO0o0oͻů */
        public Oo00oOo00o m10898O0o0oO0o0o() {
            this.f12433oOoOoOoO = true;
            return Oo00oOo00o.m10874O0Oo0O0Oo0(this.f12434oOooOoOooO, this.f12435oOooooOooo);
        }

        public C5186oOooOoOooO(int i) {
            super(i);
        }
    }

    /* renamed from: com.google.common.collect.Oo00oƀOo00oરƀ$oOoooĚoOoooюĚ */
    public static final class C5187oOooooOooo extends AbstractC5234oOooOoOooO {

        /* renamed from: O00ooťO00ooӂť */
        public final Oo00oOo00o f12439O00ooO00oo;

        public C5187oOooooOooo(Oo00oOo00o oo00oOo00o, int i) {
            super(oo00oOo00o.size(), i);
            this.f12439O00ooO00oo = oo00oOo00o;
        }

        @Override // com.google.common.collect.AbstractC5234oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public Object mo10899oOooOoOooO(int i) {
            return this.f12439O00ooO00oo.get(i);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static Oo00oOo00o m10873O0OOoO0OOo(Object[] objArr) {
        return m10874O0Oo0O0Oo0(objArr, objArr.length);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static Oo00oOo00o m10874O0Oo0O0Oo0(Object[] objArr, int i) {
        return i == 0 ? m10882O0oooO0ooo() : new o000o000(objArr, i);
    }

    /* renamed from: O0OooūO0Oooېū */
    public static C5186oOooOoOooO m10875O0OooO0Ooo() {
        return new C5186oOooOoOooO();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static C5186oOooOoOooO m10876O0o00O0o00(int i) {
        AbstractC5172O0OooO0Ooo.m10763oOooooOooo(i, "expectedSize");
        return new C5186oOooOoOooO(i);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static Oo00oOo00o m10877O0o0OO0o0O(Object... objArr) {
        return m10873O0OOoO0OOo(AbstractC5210Oooo0Oooo0.m11048oOooooOooo(objArr));
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static Oo00oOo00o m10878O0o0oO0o0o(Iterable iterable) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(iterable);
        return iterable instanceof Collection ? m10879O0oO0O0oO0((Collection) iterable) : m10880O0oOOO0oOO(iterable.iterator());
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static Oo00oOo00o m10879O0oO0O0oO0(Collection collection) {
        if (!(collection instanceof AbstractC5184OOoOOOoO)) {
            return m10877O0o0OO0o0O(collection.toArray());
        }
        Oo00oOo00o oo00oOo00oMo10863oOooOoOooO = ((AbstractC5184OOoOOOoO) collection).mo10863oOooOoOooO();
        return oo00oOo00oMo10863oOooOoOooO.mo10859O00ooO00oo() ? m10873O0OOoO0OOo(oo00oOo00oMo10863oOooOoOooO.toArray()) : oo00oOo00oMo10863oOooOoOooO;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static Oo00oOo00o m10880O0oOOO0oOO(Iterator it) {
        if (!it.hasNext()) {
            return m10882O0oooO0ooo();
        }
        Object next = it.next();
        return !it.hasNext() ? m10883OOOoOOOo(next) : new C5186oOooOoOooO().mo10872oOooOoOooO(next).m10897O0o0OO0o0O(it).m10898O0o0oO0o0o();
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static Oo00oOo00o m10881O0oOoO0oOo(Object[] objArr) {
        return objArr.length == 0 ? m10882O0oooO0ooo() : m10877O0o0OO0o0O((Object[]) objArr.clone());
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static Oo00oOo00o m10882O0oooO0ooo() {
        return o000o000.f12512O0OOoO0OOo;
    }

    /* renamed from: OOOoźOOOoօź */
    public static Oo00oOo00o m10883OOOoOOOo(Object obj) {
        return m10877O0o0OO0o0O(obj);
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static Oo00oOo00o m10884OOo0OOo0(Object obj, Object obj2) {
        return m10877O0o0OO0o0O(obj, obj2);
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public static Oo00oOo00o m10885OOoOOOoO(Object obj, Object obj2, Object obj3) {
        return m10877O0o0OO0o0O(obj, obj2, obj3);
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public static Oo00oOo00o m10886Oo00oOo00o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m10877O0o0OO0o0O(obj, obj2, obj3, obj4, obj5);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public static Oo00oOo00o m10887Oo0OOOo0OO(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return m10877O0o0OO0o0O(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static Oo00oOo00o m10888Oo0OoOo0Oo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        AbstractC5159O0oOOO0oOO.m10686O000oO000o(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr2 = new Object[objArr.length + 12];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        return m10877O0o0OO0o0O(objArr2);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public static Oo00oOo00o m10889Oo0o0Oo0o0(Comparator comparator, Iterable iterable) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(comparator);
        Object[] objArrM10990O0o00O0o00 = AbstractC5197OoO0OoO0.m10990O0o00O0o00(iterable);
        AbstractC5210Oooo0Oooo0.m11048oOooooOooo(objArrM10990O0o00O0o00);
        Arrays.sort(objArrM10990O0o00O0o00, comparator);
        return m10873O0OOoO0OOo(objArrM10990O0o00O0o00);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public AbstractC5226o0O0oo0O0o iterator() {
        return listIterator();
    }

    @Override // java.util.List
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public AbstractC5227o0OO0o0OO0 listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: O0ooŵO0ooॷŵ */
    public AbstractC5227o0OO0o0OO0 listIterator(int i) {
        AbstractC5159O0oOOO0oOO.m10693O0o0OO0o0O(i, size());
        return isEmpty() ? f12436O000oO000o : new C5187oOooooOooo(this, i);
    }

    @Override // java.util.List
    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public Oo00oOo00o subList(int i, int i2) {
        AbstractC5159O0oOOO0oOO.m10695O0oO0O0oO0(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? m10882O0oooO0ooo() : m10893OoO0OoO0(i, i2);
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public Oo00oOo00o m10893OoO0OoO0(int i, int i2) {
        return new oOOoooOOoo(i, i2 - i);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return OoOO0OoOO0.m11000oOooOoOooO(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~((i * 31) + get(i2).hashCode()));
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return OoOO0OoOO0.m11001oOooooOooo(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return OoOO0OoOO0.m10998oOOoooOOoo(this, obj);
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: oOooOęoOooOၑę */
    public final Oo00oOo00o mo10863oOooOoOooO() {
        return this;
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public int mo10864oOooooOooo(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    public Object writeReplace() {
        return new oOoOoOoO(toArray());
    }
}
