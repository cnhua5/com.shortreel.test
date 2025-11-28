package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.collect.AbstractC5184OOoOOOoO;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* renamed from: com.google.common.collect.Oo0oOƆOo0oOࡂƆ */
/* loaded from: classes5.dex */
public abstract class AbstractC5192Oo0oOOo0oO extends AbstractC5184OOoOOOoO implements Set {
    private static final long serialVersionUID = 912559;

    /* renamed from: O000oŠO000o͗Š */
    public transient Oo00oOo00o f12464O000oO000o;

    /* renamed from: com.google.common.collect.Oo0oOƆOo0oOࡂƆ$oOooOęoOooOၑę */
    public static class oOooOoOooO extends AbstractC5184OOoOOOoO.oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š */
        public int f12465O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public Object[] f12466oOOoooOOoo;

        public oOooOoOooO() {
            super(4);
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO.AbstractC5185oOooooOooo
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public oOooOoOooO mo10872oOooOoOooO(Object obj) {
            AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(obj);
            if (this.f12466oOOoooOOoo != null && AbstractC5192Oo0oOOo0oO.m10945O0OooO0Ooo(this.f12435oOooooOooo) <= this.f12466oOOoooOOoo.length) {
                m10961O0o0OO0o0O(obj);
                return this;
            }
            this.f12466oOOoooOOoo = null;
            super.m10865O000oO000o(obj);
            return this;
        }

        /* renamed from: O0OooūO0Oooېū */
        public oOooOoOooO m10959O0OooO0Ooo(Object... objArr) {
            if (this.f12466oOOoooOOoo == null) {
                super.m10866O00ooO00oo(objArr);
                return this;
            }
            for (Object obj : objArr) {
                mo10872oOooOoOooO(obj);
            }
            return this;
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public oOooOoOooO m10960O0o00O0o00(Iterable iterable) {
            AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(iterable);
            if (this.f12466oOOoooOOoo == null) {
                super.mo10869oOooooOooo(iterable);
                return this;
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo10872oOooOoOooO(it.next());
            }
            return this;
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public final void m10961O0o0OO0o0O(Object obj) {
            Objects.requireNonNull(this.f12466oOOoooOOoo);
            int length = this.f12466oOOoooOOoo.length - 1;
            int iHashCode = obj.hashCode();
            int iM10857oOooooOooo = OOo0OOo0.m10857oOooooOooo(iHashCode);
            while (true) {
                int i = iM10857oOooooOooo & length;
                Object[] objArr = this.f12466oOOoooOOoo;
                Object obj2 = objArr[i];
                if (obj2 == null) {
                    objArr[i] = obj;
                    this.f12465O000oO000o += iHashCode;
                    super.m10865O000oO000o(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iM10857oOooooOooo = i + 1;
                }
            }
        }

        /* renamed from: O0o0oůO0o0oͻů */
        public AbstractC5192Oo0oOOo0oO m10962O0o0oO0o0o() {
            AbstractC5192Oo0oOOo0oO abstractC5192Oo0oOOo0oOM10946O0o00O0o00;
            int i = this.f12435oOooooOooo;
            if (i == 0) {
                return AbstractC5192Oo0oOOo0oO.m10949O0oOoO0oOo();
            }
            if (i == 1) {
                Object obj = this.f12434oOooOoOooO[0];
                Objects.requireNonNull(obj);
                return AbstractC5192Oo0oOOo0oO.m10950O0oo0O0oo0(obj);
            }
            if (this.f12466oOOoooOOoo == null || AbstractC5192Oo0oOOo0oO.m10945O0OooO0Ooo(i) != this.f12466oOOoooOOoo.length) {
                abstractC5192Oo0oOOo0oOM10946O0o00O0o00 = AbstractC5192Oo0oOOo0oO.m10946O0o00O0o00(this.f12435oOooooOooo, this.f12434oOooOoOooO);
                this.f12435oOooooOooo = abstractC5192Oo0oOOo0oOM10946O0o00O0o00.size();
            } else {
                Object[] objArrCopyOf = AbstractC5192Oo0oOOo0oO.m10955OOoOOOoO(this.f12435oOooooOooo, this.f12434oOooOoOooO.length) ? Arrays.copyOf(this.f12434oOooOoOooO, this.f12435oOooooOooo) : this.f12434oOooOoOooO;
                abstractC5192Oo0oOOo0oOM10946O0o00O0o00 = new C5216o000oo000o(objArrCopyOf, this.f12465O000oO000o, this.f12466oOOoooOOoo, r5.length - 1, this.f12435oOooooOooo);
            }
            this.f12433oOoOoOoO = true;
            this.f12466oOOoooOOoo = null;
            return abstractC5192Oo0oOOo0oOM10946O0o00O0o00;
        }
    }

    /* renamed from: com.google.common.collect.Oo0oOƆOo0oOࡂƆ$oOoooĚoOoooюĚ */
    public static final class C5193oOooooOooo implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        public C5193oOooooOooo(Object[] objArr) {
            this.elements = objArr;
        }

        public Object readResolve() {
            return AbstractC5192Oo0oOOo0oO.m10948O0o0oO0o0o(this.elements);
        }
    }

    /* renamed from: O0OooūO0Oooېū */
    public static int m10945O0OooO0Ooo(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            AbstractC5159O0oOOO0oOO.m10686O000oO000o(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (iHighestOneBit * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static AbstractC5192Oo0oOOo0oO m10946O0o00O0o00(int i, Object... objArr) {
        if (i == 0) {
            return m10949O0oOoO0oOo();
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return m10950O0oo0O0oo0(obj);
        }
        int iM10945O0OooO0Ooo = m10945O0OooO0Ooo(i);
        Object[] objArr2 = new Object[iM10945O0OooO0Ooo];
        int i2 = iM10945O0OooO0Ooo - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object objM11047oOooOoOooO = AbstractC5210Oooo0Oooo0.m11047oOooOoOooO(objArr[i5], i5);
            int iHashCode = objM11047oOooOoOooO.hashCode();
            int iM10857oOooooOooo = OOo0OOo0.m10857oOooooOooo(iHashCode);
            while (true) {
                int i6 = iM10857oOooooOooo & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    objArr[i4] = objM11047oOooOoOooO;
                    objArr2[i6] = objM11047oOooOoOooO;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj2.equals(objM11047oOooOoOooO)) {
                    break;
                }
                iM10857oOooooOooo++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new C5222o00o0o00o0(obj3);
        }
        if (m10945O0OooO0Ooo(i4) < iM10945O0OooO0Ooo / 2) {
            return m10946O0o00O0o00(i4, objArr);
        }
        if (m10955OOoOOOoO(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new C5216o000oo000o(objArr, i3, objArr2, i2, i4);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static AbstractC5192Oo0oOOo0oO m10947O0o0OO0o0O(Collection collection) {
        if ((collection instanceof AbstractC5192Oo0oOOo0oO) && !(collection instanceof SortedSet)) {
            AbstractC5192Oo0oOOo0oO abstractC5192Oo0oOOo0oO = (AbstractC5192Oo0oOOo0oO) collection;
            if (!abstractC5192Oo0oOOo0oO.mo10859O00ooO00oo()) {
                return abstractC5192Oo0oOOo0oO;
            }
        }
        Object[] array = collection.toArray();
        return m10946O0o00O0o00(array.length, array);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static AbstractC5192Oo0oOOo0oO m10948O0o0oO0o0o(Object[] objArr) {
        int length = objArr.length;
        return length != 0 ? length != 1 ? m10946O0o00O0o00(objArr.length, (Object[]) objArr.clone()) : m10950O0oo0O0oo0(objArr[0]) : m10949O0oOoO0oOo();
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static AbstractC5192Oo0oOOo0oO m10949O0oOoO0oOo() {
        return C5216o000oo000o.f12506O0o0OO0o0O;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static AbstractC5192Oo0oOOo0oO m10950O0oo0O0oo0(Object obj) {
        return new C5222o00o0o00o0(obj);
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static AbstractC5192Oo0oOOo0oO m10951O0oooO0ooo(Object obj, Object obj2, Object obj3) {
        return m10946O0o00O0o00(3, obj, obj2, obj3);
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static AbstractC5192Oo0oOOo0oO m10952O0ooO0oo(Object obj, Object obj2) {
        return m10946O0o00O0o00(2, obj, obj2);
    }

    /* renamed from: OOOoźOOOoօź */
    public static AbstractC5192Oo0oOOo0oO m10953OOOoOOOo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m10946O0o00O0o00(5, obj, obj2, obj3, obj4, obj5);
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static AbstractC5192Oo0oOOo0oO m10954OOo0OOo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        AbstractC5159O0oOOO0oOO.m10686O000oO000o(objArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return m10946O0o00O0o00(length, objArr2);
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public static boolean m10955OOoOOOoO(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public abstract AbstractC5226o0O0oo0O0o iterator();

    /* renamed from: O0oO0űO0oO0ƙű */
    public Oo00oOo00o mo10956O0oO0O0oO0() {
        return Oo00oOo00o.m10873O0OOoO0OOo(toArray());
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public boolean mo10957O0oOOO0oOO() {
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC5192Oo0oOOo0oO) && mo10957O0oOOO0oOO() && ((AbstractC5192Oo0oOOo0oO) obj).mo10957O0oOOO0oOO() && hashCode() != obj.hashCode()) {
            return false;
        }
        return AbstractC5219o00Ooo00Oo.m11091oOooOoOooO(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC5219o00Ooo00Oo.m11089oOOoooOOoo(this);
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    /* renamed from: oOooOęoOooOၑę */
    public Oo00oOo00o mo10863oOooOoOooO() {
        Oo00oOo00o oo00oOo00o = this.f12464O000oO000o;
        if (oo00oOo00o != null) {
            return oo00oOo00o;
        }
        Oo00oOo00o oo00oOo00oMo10956O0oO0O0oO0 = mo10956O0oO0O0oO0();
        this.f12464O000oO000o = oo00oOo00oMo10956O0oO0O0oO0;
        return oo00oOo00oMo10956O0oO0O0oO0;
    }

    @Override // com.google.common.collect.AbstractC5184OOoOOOoO
    public Object writeReplace() {
        return new C5193oOooooOooo(toArray());
    }
}
