package com.google.common.primitives;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;
import kotlin.UByte;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.google.common.primitives.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class O00ooO00oo extends O0O0oO0O0o {

    /* renamed from: com.google.common.primitives.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AbstractList implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final int[] array;
        final int end;
        final int start;

        public oOooOoOooO(int[] iArr) {
            this(iArr, 0, iArr.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && O00ooO00oo.m11173O0OooO0Ooo(this.array, ((Integer) obj).intValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof oOooOoOooO)) {
                return super.equals(obj);
            }
            oOooOoOooO oooooooooo = (oOooOoOooO) obj;
            int size = size();
            if (oooooooooo.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.array[this.start + i] != oooooooooo.array[oooooooooo.start + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iHashCode = 1;
            for (int i = this.start; i < this.end; i++) {
                iHashCode = (iHashCode * 31) + Integer.hashCode(this.array[i]);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM11173O0OooO0Ooo;
            if (!(obj instanceof Integer) || (iM11173O0OooO0Ooo = O00ooO00oo.m11173O0OooO0Ooo(this.array, ((Integer) obj).intValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM11173O0OooO0Ooo - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM11174O0o00O0o00;
            if (!(obj instanceof Integer) || (iM11174O0o00O0o00 = O00ooO00oo.m11174O0o00O0o00(this.array, ((Integer) obj).intValue(), this.start, this.end)) < 0) {
                return -1;
            }
            return iM11174O0o00O0o00 - this.start;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int[] m11184oOOoooOOoo() {
            return Arrays.copyOfRange(this.array, this.start, this.end);
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.List
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Spliterator.OfInt spliterator() {
            return Spliterators.spliterator(this.array, this.start, this.end, 0);
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Integer get(int i) {
            AbstractC5159O0oOOO0oOO.m10689O0OOoO0OOo(i, size());
            return Integer.valueOf(this.array[this.start + i]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Integer set(int i, Integer num) {
            AbstractC5159O0oOOO0oOO.m10689O0OOoO0OOo(i, size());
            int[] iArr = this.array;
            int i2 = this.start;
            int i3 = iArr[i2 + i];
            iArr[i2 + i] = ((Integer) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(num)).intValue();
            return Integer.valueOf(i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i, int i2) {
            AbstractC5159O0oOOO0oOO.m10695O0oO0O0oO0(i, i2, size());
            if (i == i2) {
                return Collections.EMPTY_LIST;
            }
            int[] iArr = this.array;
            int i3 = this.start;
            return new oOooOoOooO(iArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            sb.append(this.array[this.start]);
            int i = this.start;
            while (true) {
                i++;
                if (i >= this.end) {
                    sb.append(AbstractJsonLexerKt.END_LIST);
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.array[i]);
            }
        }

        public oOooOoOooO(int[] iArr, int i, int i2) {
            this.array = iArr;
            this.start = i;
            this.end = i2;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m11168O000oO000o(long j) {
        int i = (int) j;
        AbstractC5159O0oOOO0oOO.m10688O0O0oO0O0o(((long) i) == j, "Out of range: %s", j);
        return i;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int[] m11169O00ooO00oo(int[]... iArr) {
        long length = 0;
        for (int[] iArr2 : iArr) {
            length += iArr2.length;
        }
        int[] iArr3 = new int[m11180oOOoooOOoo(length)];
        int length2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, length2, iArr4.length);
            length2 += iArr4.length;
        }
        return iArr3;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m11170O0O0oO0O0o(int i, int i2, int i3) {
        AbstractC5159O0oOOO0oOO.m10687O00ooO00oo(i2 <= i3, "min (%s) must be less than or equal to max (%s)", i2, i3);
        return Math.min(Math.max(i, i2), i3);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static int m11171O0OOoO0OOo(byte[] bArr) {
        AbstractC5159O0oOOO0oOO.m10687O00ooO00oo(bArr.length >= 4, "array too small: %s < %s", bArr.length, 4);
        return m11172O0Oo0O0Oo0(bArr[0], bArr[1], bArr[2], bArr[3]);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static int m11172O0Oo0O0Oo0(byte b, byte b2, byte b3, byte b4) {
        return (b << 24) | ((b2 & UByte.MAX_VALUE) << 16) | ((b3 & UByte.MAX_VALUE) << 8) | (b4 & UByte.MAX_VALUE);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static int m11173O0OooO0Ooo(int[] iArr, int i, int i2, int i3) {
        while (i2 < i3) {
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static int m11174O0o00O0o00(int[] iArr, int i, int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            if (iArr[i4] == i) {
                return i4;
            }
        }
        return -1;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static int m11175O0o0OO0o0O(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static int[] m11176O0o0oO0o0o(Collection collection) {
        if (collection instanceof oOooOoOooO) {
            return ((oOooOoOooO) collection).m11184oOOoooOOoo();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = ((Number) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(array[i])).intValue();
        }
        return iArr;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static byte[] m11177O0oO0O0oO0(int i) {
        return new byte[]{(byte) (i >> 24), (byte) (i >> 16), (byte) (i >> 8), (byte) i};
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static Integer m11178O0oOOO0oOO(String str) {
        return m11179O0oOoO0oOo(str, 10);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static Integer m11179O0oOoO0oOo(String str, int i) {
        Long lM11189O00ooO00oo = O0OOoO0OOo.m11189O00ooO00oo(str, i);
        if (lM11189O00ooO00oo == null || lM11189O00ooO00oo.longValue() != lM11189O00ooO00oo.intValue()) {
            return null;
        }
        return Integer.valueOf(lM11189O00ooO00oo.intValue());
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static int m11180oOOoooOOoo(long j) {
        int i = (int) j;
        AbstractC5159O0oOOO0oOO.m10688O0O0oO0O0o(j == ((long) i), "the total number of elements (%s) in the arrays must fit in an int", j);
        return i;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static List m11181oOoOoOoO(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new oOooOoOooO(iArr);
    }
}
