package com.google.common.collect;

import com.google.common.collect.AbstractC5184OOoOOOoO;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;

/* renamed from: com.google.common.collect.Oo0OoƃOo0Oo෦ƃ */
/* loaded from: classes5.dex */
public abstract class AbstractC5188Oo0OoOo0Oo implements Map, Serializable {

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static final Map.Entry[] f12440O0O0oO0O0o = new Map.Entry[0];
    private static final long serialVersionUID = 912559;

    /* renamed from: O000oŠO000o͗Š */
    public transient AbstractC5192Oo0oOOo0oO f12441O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public transient AbstractC5184OOoOOOoO f12442O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public transient AbstractC5192Oo0oOOo0oO f12443oOOoooOOoo;

    /* renamed from: com.google.common.collect.Oo0OoƃOo0Oo෦ƃ$oOooOęoOooOၑę */
    public static class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š */
        public C0288oOooOoOooO f12444O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public boolean f12445oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public int f12446oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public Comparator f12447oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public Object[] f12448oOooooOooo;

        /* renamed from: com.google.common.collect.Oo0OoƃOo0Oo෦ƃ$oOooOęoOooOၑę$oOooOęoOooOၑę */
        public static final class C0288oOooOoOooO {

            /* renamed from: oOoOŞoOoO๓Ş */
            public final Object f12449oOoOoOoO;

            /* renamed from: oOooOęoOooOၑę */
            public final Object f12450oOooOoOooO;

            /* renamed from: oOoooĚoOoooюĚ */
            public final Object f12451oOooooOooo;

            public C0288oOooOoOooO(Object obj, Object obj2, Object obj3) {
                this.f12450oOooOoOooO = obj;
                this.f12451oOooooOooo = obj2;
                this.f12449oOoOoOoO = obj3;
            }

            /* renamed from: oOooOęoOooOၑę */
            public IllegalArgumentException m10931oOooOoOooO() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f12450oOooOoOooO + "=" + this.f12451oOooooOooo + " and " + this.f12450oOooOoOooO + "=" + this.f12449oOoOoOoO);
            }
        }

        public oOooOoOooO() {
            this(4);
        }

        /* renamed from: O0OooūO0Oooېū */
        public static void m10921O0OooO0Ooo(Object[] objArr, int i, Comparator comparator) {
            Map.Entry[] entryArr = new Map.Entry[i];
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = i2 * 2;
                Object obj = objArr[i3];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i3 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i2] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i, AbstractC5213OoooOooo.m11063oOooooOooo(comparator).m11064oOOoooOOoo(AbstractC5202OoOoOoOo.m11021O0oO0O0oO0()));
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = i4 * 2;
                objArr[i5] = entryArr[i4].getKey();
                objArr[i5 + 1] = entryArr[i4].getValue();
            }
        }

        /* renamed from: O000oŠO000o͗Š */
        public final Object[] m10922O000oO000o(Object[] objArr, int i) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i2 = i - 1; i2 >= 0; i2--) {
                Object obj = objArr[i2 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i2);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i - bitSet.cardinality()) * 2];
            int i3 = 0;
            int i4 = 0;
            while (i3 < i * 2) {
                if (bitSet.get(i3 >>> 1)) {
                    i3 += 2;
                } else {
                    int i5 = i4 + 1;
                    int i6 = i3 + 1;
                    Object obj2 = objArr[i3];
                    Objects.requireNonNull(obj2);
                    objArr2[i4] = obj2;
                    i4 += 2;
                    i3 += 2;
                    Object obj3 = objArr[i6];
                    Objects.requireNonNull(obj3);
                    objArr2[i5] = obj3;
                }
            }
            return objArr2;
        }

        /* renamed from: O00ooťO00ooӂť */
        public oOooOoOooO m10923O00ooO00oo(Object obj, Object obj2) {
            m10927oOOoooOOoo(this.f12446oOoOoOoO + 1);
            AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj, obj2);
            Object[] objArr = this.f12448oOooooOooo;
            int i = this.f12446oOoOoOoO;
            objArr[i * 2] = obj;
            objArr[(i * 2) + 1] = obj2;
            this.f12446oOoOoOoO = i + 1;
            return this;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public oOooOoOooO m10924O0O0oO0O0o(Map.Entry entry) {
            return m10923O00ooO00oo(entry.getKey(), entry.getValue());
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public oOooOoOooO m10925O0OOoO0OOo(Iterable iterable) {
            if (iterable instanceof Collection) {
                m10927oOOoooOOoo(this.f12446oOoOoOoO + ((Collection) iterable).size());
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m10924O0O0oO0O0o((Map.Entry) it.next());
            }
            return this;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public oOooOoOooO m10926O0Oo0O0Oo0(Map map) {
            return m10925O0OOoO0OOo(map.entrySet());
        }

        /* renamed from: oOOooşoOOooವş */
        public final void m10927oOOoooOOoo(int i) {
            int i2 = i * 2;
            Object[] objArr = this.f12448oOooooOooo;
            if (i2 > objArr.length) {
                this.f12448oOooooOooo = Arrays.copyOf(objArr, AbstractC5184OOoOOOoO.AbstractC5185oOooooOooo.m10870oOOoooOOoo(objArr.length, i2));
                this.f12445oOOoooOOoo = false;
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public AbstractC5188Oo0OoOo0Oo m10928oOoOoOoO() {
            return m10930oOooooOooo(true);
        }

        /* renamed from: oOooOęoOooOၑę */
        public AbstractC5188Oo0OoOo0Oo m10929oOooOoOooO() {
            return m10928oOoOoOoO();
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public final AbstractC5188Oo0OoOo0Oo m10930oOooooOooo(boolean z) {
            Object[] objArrM10922O000oO000o;
            C0288oOooOoOooO c0288oOooOoOooO;
            C0288oOooOoOooO c0288oOooOoOooO2;
            if (z && (c0288oOooOoOooO2 = this.f12444O000oO000o) != null) {
                throw c0288oOooOoOooO2.m10931oOooOoOooO();
            }
            int length = this.f12446oOoOoOoO;
            if (this.f12447oOooOoOooO == null) {
                objArrM10922O000oO000o = this.f12448oOooooOooo;
            } else {
                if (this.f12445oOOoooOOoo) {
                    this.f12448oOooooOooo = Arrays.copyOf(this.f12448oOooooOooo, length * 2);
                }
                objArrM10922O000oO000o = this.f12448oOooooOooo;
                if (!z) {
                    objArrM10922O000oO000o = m10922O000oO000o(objArrM10922O000oO000o, this.f12446oOoOoOoO);
                    if (objArrM10922O000oO000o.length < this.f12448oOooooOooo.length) {
                        length = objArrM10922O000oO000o.length >>> 1;
                    }
                }
                m10921O0OooO0Ooo(objArrM10922O000oO000o, length, this.f12447oOooOoOooO);
            }
            this.f12445oOOoooOOoo = true;
            C5214o000Oo000O c5214o000Oo000OM11068OOo0OOo0 = C5214o000Oo000O.m11068OOo0OOo0(length, objArrM10922O000oO000o, this);
            if (!z || (c0288oOooOoOooO = this.f12444O000oO000o) == null) {
                return c5214o000Oo000OM11068OOo0OOo0;
            }
            throw c0288oOooOoOooO.m10931oOooOoOooO();
        }

        public oOooOoOooO(int i) {
            this.f12448oOooooOooo = new Object[i * 2];
            this.f12446oOoOoOoO = 0;
            this.f12445oOOoooOOoo = false;
        }
    }

    /* renamed from: com.google.common.collect.Oo0OoƃOo0Oo෦ƃ$oOoooĚoOoooюĚ */
    public static class C5189oOooooOooo implements Serializable {
        private static final long serialVersionUID = 0;
        private final Object keys;
        private final Object values;

        public C5189oOooooOooo(AbstractC5188Oo0OoOo0Oo abstractC5188Oo0OoOo0Oo) {
            Object[] objArr = new Object[abstractC5188Oo0OoOo0Oo.size()];
            Object[] objArr2 = new Object[abstractC5188Oo0OoOo0Oo.size()];
            AbstractC5226o0O0oo0O0o it = abstractC5188Oo0OoOo0Oo.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                objArr[i] = entry.getKey();
                objArr2[i] = entry.getValue();
                i++;
            }
            this.keys = objArr;
            this.values = objArr2;
        }

        /* renamed from: oOooOęoOooOၑę */
        public final Object m10932oOooOoOooO() {
            Object[] objArr = (Object[]) this.keys;
            Object[] objArr2 = (Object[]) this.values;
            oOooOoOooO ooooooooooM10933oOooooOooo = m10933oOooooOooo(objArr.length);
            for (int i = 0; i < objArr.length; i++) {
                ooooooooooM10933oOooooOooo.m10923O00ooO00oo(objArr[i], objArr2[i]);
            }
            return ooooooooooM10933oOooooOooo.m10928oOoOoOoO();
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public oOooOoOooO m10933oOooooOooo(int i) {
            return new oOooOoOooO(i);
        }

        public final Object readResolve() {
            Object obj = this.keys;
            if (!(obj instanceof AbstractC5192Oo0oOOo0oO)) {
                return m10932oOooOoOooO();
            }
            AbstractC5192Oo0oOOo0oO abstractC5192Oo0oOOo0oO = (AbstractC5192Oo0oOOo0oO) obj;
            AbstractC5184OOoOOOoO abstractC5184OOoOOOoO = (AbstractC5184OOoOOOoO) this.values;
            oOooOoOooO ooooooooooM10933oOooooOooo = m10933oOooooOooo(abstractC5192Oo0oOOo0oO.size());
            AbstractC5226o0O0oo0O0o it = abstractC5192Oo0oOOo0oO.iterator();
            AbstractC5226o0O0oo0O0o it2 = abstractC5184OOoOOOoO.iterator();
            while (it.hasNext()) {
                ooooooooooM10933oOooooOooo.m10923O00ooO00oo(it.next(), it2.next());
            }
            return ooooooooooM10933oOooooOooo.m10928oOoOoOoO();
        }
    }

    /* renamed from: O0OooūO0Oooېū */
    public static AbstractC5188Oo0OoOo0Oo m10902O0OooO0Ooo() {
        return C5214o000Oo000O.f12492O0o00O0o00;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static AbstractC5188Oo0OoOo0Oo m10903O0o00O0o00(Object obj, Object obj2) {
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj, obj2);
        return C5214o000Oo000O.m11067OOOoOOOo(1, new Object[]{obj, obj2});
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static AbstractC5188Oo0OoOo0Oo m10904O0o0OO0o0O(Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj, obj2);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj3, obj4);
        return C5214o000Oo000O.m11067OOOoOOOo(2, new Object[]{obj, obj2, obj3, obj4});
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static AbstractC5188Oo0OoOo0Oo m10905O0o0oO0o0o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj, obj2);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj3, obj4);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj5, obj6);
        return C5214o000Oo000O.m11067OOOoOOOo(3, new Object[]{obj, obj2, obj3, obj4, obj5, obj6});
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static AbstractC5188Oo0OoOo0Oo m10906O0oO0O0oO0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj, obj2);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj3, obj4);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj5, obj6);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj7, obj8);
        return C5214o000Oo000O.m11067OOOoOOOo(4, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8});
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static AbstractC5188Oo0OoOo0Oo m10907O0oOOO0oOO(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj, obj2);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj3, obj4);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj5, obj6);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj7, obj8);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj9, obj10);
        return C5214o000Oo000O.m11067OOOoOOOo(5, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10});
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static AbstractC5188Oo0OoOo0Oo m10908O0oOoO0oOo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj, obj2);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj3, obj4);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj5, obj6);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj7, obj8);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj9, obj10);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj11, obj12);
        return C5214o000Oo000O.m11067OOOoOOOo(6, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12});
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static AbstractC5188Oo0OoOo0Oo m10909O0oo0O0oo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16) {
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj, obj2);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj3, obj4);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj5, obj6);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj7, obj8);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj9, obj10);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj11, obj12);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj13, obj14);
        AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj15, obj16);
        return C5214o000Oo000O.m11067OOOoOOOo(8, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16});
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static AbstractC5188Oo0OoOo0Oo m10910O0ooO0oo(Map.Entry... entryArr) {
        return m10913oOooooOooo(Arrays.asList(entryArr));
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static AbstractC5188Oo0OoOo0Oo m10911oOoOoOoO(Map map) {
        if ((map instanceof AbstractC5188Oo0OoOo0Oo) && !(map instanceof SortedMap)) {
            AbstractC5188Oo0OoOo0Oo abstractC5188Oo0OoOo0Oo = (AbstractC5188Oo0OoOo0Oo) map;
            if (!abstractC5188Oo0OoOo0Oo.mo10917O0OOoO0OOo()) {
                return abstractC5188Oo0OoOo0Oo;
            }
        }
        return m10913oOooooOooo(map.entrySet());
    }

    /* renamed from: oOooOęoOooOၑę */
    public static oOooOoOooO m10912oOooOoOooO() {
        return new oOooOoOooO();
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static AbstractC5188Oo0OoOo0Oo m10913oOooooOooo(Iterable iterable) {
        oOooOoOooO oooooooooo = new oOooOoOooO(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        oooooooooo.m10925O0OOoO0OOo(iterable);
        return oooooooooo.m10929oOooOoOooO();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* renamed from: O000oŠO000o͗Š */
    public abstract AbstractC5192Oo0oOOo0oO mo10914O000oO000o();

    /* renamed from: O00ooťO00ooӂť */
    public abstract AbstractC5184OOoOOOoO mo10915O00ooO00oo();

    @Override // java.util.Map
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public AbstractC5192Oo0oOOo0oO entrySet() {
        AbstractC5192Oo0oOOo0oO abstractC5192Oo0oOOo0oO = this.f12443oOOoooOOoo;
        if (abstractC5192Oo0oOOo0oO != null) {
            return abstractC5192Oo0oOOo0oO;
        }
        AbstractC5192Oo0oOOo0oO abstractC5192Oo0oOOo0oOMo10920oOOoooOOoo = mo10920oOOoooOOoo();
        this.f12443oOOoooOOoo = abstractC5192Oo0oOOo0oOMo10920oOOoooOOoo;
        return abstractC5192Oo0oOOo0oOMo10920oOOoooOOoo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public abstract boolean mo10917O0OOoO0OOo();

    @Override // java.util.Map
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public AbstractC5192Oo0oOOo0oO keySet() {
        AbstractC5192Oo0oOOo0oO abstractC5192Oo0oOOo0oO = this.f12441O000oO000o;
        if (abstractC5192Oo0oOOo0oO != null) {
            return abstractC5192Oo0oOOo0oO;
        }
        AbstractC5192Oo0oOOo0oO abstractC5192Oo0oOOo0oOMo10914O000oO000o = mo10914O000oO000o();
        this.f12441O000oO000o = abstractC5192Oo0oOOo0oOMo10914O000oO000o;
        return abstractC5192Oo0oOOo0oOMo10914O000oO000o;
    }

    @Override // java.util.Map
    /* renamed from: O0oooŷO0oooـŷ */
    public AbstractC5184OOoOOOoO values() {
        AbstractC5184OOoOOOoO abstractC5184OOoOOOoO = this.f12442O00ooO00oo;
        if (abstractC5184OOoOOOoO != null) {
            return abstractC5184OOoOOOoO;
        }
        AbstractC5184OOoOOOoO abstractC5184OOoOOOoOMo10915O00ooO00oo = mo10915O00ooO00oo();
        this.f12442O00ooO00oo = abstractC5184OOoOOOoOMo10915O00ooO00oo;
        return abstractC5184OOoOOOoOMo10915O00ooO00oo;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return AbstractC5202OoOoOoOo.m11023oOOoooOOoo(this, obj);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public int hashCode() {
        return AbstractC5219o00Ooo00Oo.m11089oOOoooOOoo(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* renamed from: oOOooşoOOooವş */
    public abstract AbstractC5192Oo0oOOo0oO mo10920oOOoooOOoo();

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return AbstractC5202OoOoOoOo.m11020O0o0oO0o0o(this);
    }

    public Object writeReplace() {
        return new C5189oOooooOooo(this);
    }
}
