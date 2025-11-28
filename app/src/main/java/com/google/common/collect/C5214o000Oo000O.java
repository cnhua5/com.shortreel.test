package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import kotlin.UByte;
import kotlin.UShort;

/* renamed from: com.google.common.collect.o000OƢo000OཱƢ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5214o000Oo000O extends AbstractC5188Oo0OoOo0Oo {

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final AbstractC5188Oo0OoOo0Oo f12492O0o00O0o00 = new C5214o000Oo000O(null, new Object[0], 0);
    private static final long serialVersionUID = 0;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final transient Object f12493O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final transient Object[] f12494O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final transient int f12495O0OooO0Ooo;

    /* renamed from: com.google.common.collect.o000OƢo000OཱƢ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends Oo00oOo00o {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final transient Object[] f12496O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final transient int f12497O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final transient int f12498O0OOoO0OOo;

        public oOoOoOoO(Object[] objArr, int i, int i2) {
            this.f12496O00ooO00oo = objArr;
            this.f12497O0O0oO0O0o = i;
            this.f12498O0OOoO0OOo = i2;
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO
        /* renamed from: O00ooťO00ooӂť */
        public boolean mo10859O00ooO00oo() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i) {
            AbstractC5159O0oOOO0oOO.m10689O0OOoO0OOo(i, this.f12498O0OOoO0OOo);
            Object obj = this.f12496O00ooO00oo[(i * 2) + this.f12497O0O0oO0O0o];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f12498O0OOoO0OOo;
        }

        @Override // com.google.common.collect.Oo00oOo00o, com.google.common.collect.AbstractC5184OOoOOOoO
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* renamed from: com.google.common.collect.o000OƢo000OཱƢ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AbstractC5192Oo0oOOo0oO {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final transient AbstractC5188Oo0OoOo0Oo f12499O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final transient Object[] f12500O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final transient int f12501O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final transient int f12502O0Oo0O0Oo0;

        /* renamed from: com.google.common.collect.o000OƢo000OཱƢ$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public class C0290oOooOoOooO extends Oo00oOo00o {
            public C0290oOooOoOooO() {
            }

            @Override // com.google.common.collect.AbstractC5184OOoOOOoO
            /* renamed from: O00ooťO00ooӂť */
            public boolean mo10859O00ooO00oo() {
                return true;
            }

            @Override // java.util.List
            /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry get(int i) {
                AbstractC5159O0oOOO0oOO.m10689O0OOoO0OOo(i, oOooOoOooO.this.f12502O0Oo0O0Oo0);
                int i2 = i * 2;
                Object obj = oOooOoOooO.this.f12500O0O0oO0O0o[oOooOoOooO.this.f12501O0OOoO0OOo + i2];
                Objects.requireNonNull(obj);
                Object obj2 = oOooOoOooO.this.f12500O0O0oO0O0o[i2 + (oOooOoOooO.this.f12501O0OOoO0OOo ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return oOooOoOooO.this.f12502O0Oo0O0Oo0;
            }

            @Override // com.google.common.collect.Oo00oOo00o, com.google.common.collect.AbstractC5184OOoOOOoO
            public Object writeReplace() {
                return super.writeReplace();
            }
        }

        public oOooOoOooO(AbstractC5188Oo0OoOo0Oo abstractC5188Oo0OoOo0Oo, Object[] objArr, int i, int i2) {
            this.f12499O00ooO00oo = abstractC5188Oo0OoOo0Oo;
            this.f12500O0O0oO0O0o = objArr;
            this.f12501O0OOoO0OOo = i;
            this.f12502O0Oo0O0Oo0 = i2;
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO
        /* renamed from: O00ooťO00ooӂť */
        public boolean mo10859O00ooO00oo() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public AbstractC5226o0O0oo0O0o iterator() {
            return mo10863oOooOoOooO().iterator();
        }

        @Override // com.google.common.collect.AbstractC5192Oo0oOOo0oO
        /* renamed from: O0oO0űO0oO0ƙű */
        public Oo00oOo00o mo10956O0oO0O0oO0() {
            return new C0290oOooOoOooO();
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f12499O00ooO00oo.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO
        /* renamed from: oOoooĚoOoooюĚ */
        public int mo10864oOooooOooo(Object[] objArr, int i) {
            return mo10863oOooOoOooO().mo10864oOooooOooo(objArr, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f12502O0Oo0O0Oo0;
        }

        @Override // com.google.common.collect.AbstractC5192Oo0oOOo0oO, com.google.common.collect.AbstractC5184OOoOOOoO
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* renamed from: com.google.common.collect.o000OƢo000OཱƢ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5215oOooooOooo extends AbstractC5192Oo0oOOo0oO {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final transient AbstractC5188Oo0OoOo0Oo f12503O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final transient Oo00oOo00o f12504O0O0oO0O0o;

        public C5215oOooooOooo(AbstractC5188Oo0OoOo0Oo abstractC5188Oo0OoOo0Oo, Oo00oOo00o oo00oOo00o) {
            this.f12503O00ooO00oo = abstractC5188Oo0OoOo0Oo;
            this.f12504O0O0oO0O0o = oo00oOo00o;
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO
        /* renamed from: O00ooťO00ooӂť */
        public boolean mo10859O00ooO00oo() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public AbstractC5226o0O0oo0O0o iterator() {
            return mo10863oOooOoOooO().iterator();
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f12503O00ooO00oo.get(obj) != null;
        }

        @Override // com.google.common.collect.AbstractC5192Oo0oOOo0oO, com.google.common.collect.AbstractC5184OOoOOOoO
        /* renamed from: oOooOęoOooOၑę */
        public Oo00oOo00o mo10863oOooOoOooO() {
            return this.f12504O0O0oO0O0o;
        }

        @Override // com.google.common.collect.AbstractC5184OOoOOOoO
        /* renamed from: oOoooĚoOoooюĚ */
        public int mo10864oOooooOooo(Object[] objArr, int i) {
            return mo10863oOooOoOooO().mo10864oOooooOooo(objArr, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f12503O00ooO00oo.size();
        }

        @Override // com.google.common.collect.AbstractC5192Oo0oOOo0oO, com.google.common.collect.AbstractC5184OOoOOOoO
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public C5214o000Oo000O(Object obj, Object[] objArr, int i) {
        this.f12493O0OOoO0OOo = obj;
        this.f12494O0Oo0O0Oo0 = objArr;
        this.f12495O0OooO0Ooo = i;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static C5214o000Oo000O m11067OOOoOOOo(int i, Object[] objArr) {
        return m11068OOo0OOo0(i, objArr, null);
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static C5214o000Oo000O m11068OOo0OOo0(int i, Object[] objArr, AbstractC5188Oo0OoOo0Oo.oOooOoOooO oooooooooo) {
        if (i == 0) {
            return (C5214o000Oo000O) f12492O0o00O0o00;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj, obj2);
            return new C5214o000Oo000O(null, objArr, 1);
        }
        AbstractC5159O0oOOO0oOO.m10693O0o0OO0o0O(i, objArr.length >> 1);
        Object objM11069OOoOOOoO = m11069OOoOOOoO(objArr, i, AbstractC5192Oo0oOOo0oO.m10945O0OooO0Ooo(i), 0);
        if (objM11069OOoOOOoO instanceof Object[]) {
            Object[] objArr2 = (Object[]) objM11069OOoOOOoO;
            AbstractC5188Oo0OoOo0Oo.oOooOoOooO.C0288oOooOoOooO c0288oOooOoOooO = (AbstractC5188Oo0OoOo0Oo.oOooOoOooO.C0288oOooOoOooO) objArr2[2];
            if (oooooooooo == null) {
                throw c0288oOooOoOooO.m10931oOooOoOooO();
            }
            oooooooooo.f12444O000oO000o = c0288oOooOoOooO;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objM11069OOoOOOoO = obj3;
            i = iIntValue;
        }
        return new C5214o000Oo000O(objM11069OOoOOOoO, objArr, i);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static Object m11069OOoOOOoO(Object[] objArr, int i, int i2, int i3) {
        int i4;
        AbstractC5188Oo0OoOo0Oo.oOooOoOooO.C0288oOooOoOooO c0288oOooOoOooO = null;
        int i5 = 1;
        if (i == 1) {
            Object obj = objArr[i3];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i3 ^ 1];
            Objects.requireNonNull(obj2);
            AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj, obj2);
            return null;
        }
        int i6 = i2 - 1;
        if (i2 <= 128) {
            byte[] bArr = new byte[i2];
            Arrays.fill(bArr, (byte) -1);
            int i7 = 0;
            for (int i8 = 0; i8 < i; i8++) {
                int i9 = (i8 * 2) + i3;
                int i10 = (i7 * 2) + i3;
                Object obj3 = objArr[i9];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i9 ^ 1];
                Objects.requireNonNull(obj4);
                AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj3, obj4);
                int iM10857oOooooOooo = OOo0OOo0.m10857oOooooOooo(obj3.hashCode());
                while (true) {
                    int i11 = iM10857oOooooOooo & i6;
                    int i12 = bArr[i11] & UByte.MAX_VALUE;
                    if (i12 == 255) {
                        bArr[i11] = (byte) i10;
                        if (i7 < i8) {
                            objArr[i10] = obj3;
                            objArr[i10 ^ 1] = obj4;
                        }
                        i7++;
                    } else {
                        if (obj3.equals(objArr[i12])) {
                            int i13 = i12 ^ 1;
                            Object obj5 = objArr[i13];
                            Objects.requireNonNull(obj5);
                            c0288oOooOoOooO = new AbstractC5188Oo0OoOo0Oo.oOooOoOooO.C0288oOooOoOooO(obj3, obj4, obj5);
                            objArr[i13] = obj4;
                            break;
                        }
                        iM10857oOooooOooo = i11 + 1;
                    }
                }
            }
            return i7 == i ? bArr : new Object[]{bArr, Integer.valueOf(i7), c0288oOooOoOooO};
        }
        if (i2 <= 32768) {
            short[] sArr = new short[i2];
            Arrays.fill(sArr, (short) -1);
            int i14 = 0;
            for (int i15 = 0; i15 < i; i15++) {
                int i16 = (i15 * 2) + i3;
                int i17 = (i14 * 2) + i3;
                Object obj6 = objArr[i16];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i16 ^ 1];
                Objects.requireNonNull(obj7);
                AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj6, obj7);
                int iM10857oOooooOooo2 = OOo0OOo0.m10857oOooooOooo(obj6.hashCode());
                while (true) {
                    int i18 = iM10857oOooooOooo2 & i6;
                    int i19 = sArr[i18] & UShort.MAX_VALUE;
                    if (i19 == 65535) {
                        sArr[i18] = (short) i17;
                        if (i14 < i15) {
                            objArr[i17] = obj6;
                            objArr[i17 ^ 1] = obj7;
                        }
                        i14++;
                    } else {
                        if (obj6.equals(objArr[i19])) {
                            int i20 = i19 ^ 1;
                            Object obj8 = objArr[i20];
                            Objects.requireNonNull(obj8);
                            c0288oOooOoOooO = new AbstractC5188Oo0OoOo0Oo.oOooOoOooO.C0288oOooOoOooO(obj6, obj7, obj8);
                            objArr[i20] = obj7;
                            break;
                        }
                        iM10857oOooooOooo2 = i18 + 1;
                    }
                }
            }
            return i14 == i ? sArr : new Object[]{sArr, Integer.valueOf(i14), c0288oOooOoOooO};
        }
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        int i21 = 0;
        int i22 = 0;
        while (i21 < i) {
            int i23 = (i21 * 2) + i3;
            int i24 = (i22 * 2) + i3;
            Object obj9 = objArr[i23];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i23 ^ i5];
            Objects.requireNonNull(obj10);
            AbstractC5172O0OooO0Ooo.m10762oOooOoOooO(obj9, obj10);
            int iM10857oOooooOooo3 = OOo0OOo0.m10857oOooooOooo(obj9.hashCode());
            while (true) {
                int i25 = iM10857oOooooOooo3 & i6;
                int i26 = iArr[i25];
                if (i26 == -1) {
                    iArr[i25] = i24;
                    if (i22 < i21) {
                        objArr[i24] = obj9;
                        objArr[i24 ^ 1] = obj10;
                    }
                    i22++;
                    i4 = i5;
                } else {
                    i4 = i5;
                    if (obj9.equals(objArr[i26])) {
                        int i27 = i26 ^ 1;
                        Object obj11 = objArr[i27];
                        Objects.requireNonNull(obj11);
                        c0288oOooOoOooO = new AbstractC5188Oo0OoOo0Oo.oOooOoOooO.C0288oOooOoOooO(obj9, obj10, obj11);
                        objArr[i27] = obj10;
                        break;
                    }
                    iM10857oOooooOooo3 = i25 + 1;
                    i5 = i4;
                }
            }
            i21++;
            i5 = i4;
        }
        int i28 = i5;
        if (i22 == i) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i28] = Integer.valueOf(i22);
        objArr2[2] = c0288oOooOoOooO;
        return objArr2;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static Object m11070Oo00oOo00o(Object obj, Object[] objArr, int i, int i2, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i == 1) {
            Object obj3 = objArr[i2];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i2 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iM10857oOooooOooo = OOo0OOo0.m10857oOooooOooo(obj2.hashCode());
            while (true) {
                int i3 = iM10857oOooooOooo & length;
                int i4 = bArr[i3] & UByte.MAX_VALUE;
                if (i4 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i4])) {
                    return objArr[i4 ^ 1];
                }
                iM10857oOooooOooo = i3 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iM10857oOooooOooo2 = OOo0OOo0.m10857oOooooOooo(obj2.hashCode());
            while (true) {
                int i5 = iM10857oOooooOooo2 & length2;
                int i6 = sArr[i5] & UShort.MAX_VALUE;
                if (i6 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i6])) {
                    return objArr[i6 ^ 1];
                }
                iM10857oOooooOooo2 = i5 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iM10857oOooooOooo3 = OOo0OOo0.m10857oOooooOooo(obj2.hashCode());
            while (true) {
                int i7 = iM10857oOooooOooo3 & length3;
                int i8 = iArr[i7];
                if (i8 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i8])) {
                    return objArr[i8 ^ 1];
                }
                iM10857oOooooOooo3 = i7 + 1;
            }
        }
    }

    @Override // com.google.common.collect.AbstractC5188Oo0OoOo0Oo
    /* renamed from: O000oŠO000o͗Š */
    public AbstractC5192Oo0oOOo0oO mo10914O000oO000o() {
        return new C5215oOooooOooo(this, new oOoOoOoO(this.f12494O0Oo0O0Oo0, 0, this.f12495O0OooO0Ooo));
    }

    @Override // com.google.common.collect.AbstractC5188Oo0OoOo0Oo
    /* renamed from: O00ooťO00ooӂť */
    public AbstractC5184OOoOOOoO mo10915O00ooO00oo() {
        return new oOoOoOoO(this.f12494O0Oo0O0Oo0, 1, this.f12495O0OooO0Ooo);
    }

    @Override // com.google.common.collect.AbstractC5188Oo0OoOo0Oo
    /* renamed from: O0OOoŨO0OOoચŨ */
    public boolean mo10917O0OOoO0OOo() {
        return false;
    }

    @Override // com.google.common.collect.AbstractC5188Oo0OoOo0Oo, java.util.Map
    public Object get(Object obj) {
        Object objM11070Oo00oOo00o = m11070Oo00oOo00o(this.f12493O0OOoO0OOo, this.f12494O0Oo0O0Oo0, this.f12495O0OooO0Ooo, 0, obj);
        if (objM11070Oo00oOo00o == null) {
            return null;
        }
        return objM11070Oo00oOo00o;
    }

    @Override // com.google.common.collect.AbstractC5188Oo0OoOo0Oo
    /* renamed from: oOOooşoOOooವş */
    public AbstractC5192Oo0oOOo0oO mo10920oOOoooOOoo() {
        return new oOooOoOooO(this, this.f12494O0Oo0O0Oo0, 0, this.f12495O0OooO0Ooo);
    }

    @Override // java.util.Map
    public int size() {
        return this.f12495O0OooO0Ooo;
    }

    @Override // com.google.common.collect.AbstractC5188Oo0OoOo0Oo
    public Object writeReplace() {
        return super.writeReplace();
    }
}
