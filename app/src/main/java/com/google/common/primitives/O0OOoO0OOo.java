package com.google.common.primitives;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.util.Arrays;

/* renamed from: com.google.common.primitives.O0OOoŨO0OOoચŨ */
/* loaded from: classes5.dex */
public abstract class O0OOoO0OOo {

    /* renamed from: com.google.common.primitives.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public static final byte[] f12582oOooOoOooO;

        static {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i = 0; i < 10; i++) {
                bArr[i + 48] = (byte) i;
            }
            for (int i2 = 0; i2 < 26; i2++) {
                byte b = (byte) (i2 + 10);
                bArr[i2 + 65] = b;
                bArr[i2 + 97] = b;
            }
            f12582oOooOoOooO = bArr;
        }

        /* renamed from: oOooOęoOooOၑę */
        public static int m11194oOooOoOooO(char c) {
            if (c < 128) {
                return f12582oOooOoOooO[c];
            }
            return -1;
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static long m11188O000oO000o(long... jArr) {
        AbstractC5159O0oOOO0oOO.m10699oOOoooOOoo(jArr.length > 0);
        long j = jArr[0];
        for (int i = 1; i < jArr.length; i++) {
            long j2 = jArr[i];
            if (j2 < j) {
                j = j2;
            }
        }
        return j;
    }

    /* renamed from: O00ooťO00ooӂť */
    public static Long m11189O00ooO00oo(String str, int i) {
        if (((String) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(str)).isEmpty()) {
            return null;
        }
        if (i < 2 || i > 36) {
            throw new IllegalArgumentException("radix must be between MIN_RADIX and MAX_RADIX but was " + i);
        }
        int i2 = str.charAt(0) == '-' ? 1 : 0;
        if (i2 == str.length()) {
            return null;
        }
        int i3 = i2 + 1;
        int iM11194oOooOoOooO = oOooOoOooO.m11194oOooOoOooO(str.charAt(i2));
        if (iM11194oOooOoOooO < 0 || iM11194oOooOoOooO >= i) {
            return null;
        }
        long j = -iM11194oOooOoOooO;
        long j2 = i;
        long j3 = Long.MIN_VALUE / j2;
        while (i3 < str.length()) {
            int i4 = i3 + 1;
            int iM11194oOooOoOooO2 = oOooOoOooO.m11194oOooOoOooO(str.charAt(i3));
            if (iM11194oOooOoOooO2 < 0 || iM11194oOooOoOooO2 >= i || j < j3) {
                return null;
            }
            long j4 = j * j2;
            long j5 = iM11194oOooOoOooO2;
            if (j4 < j5 - Long.MIN_VALUE) {
                return null;
            }
            j = j4 - j5;
            i3 = i4;
        }
        if (i2 != 0) {
            return Long.valueOf(j);
        }
        if (j == Long.MIN_VALUE) {
            return null;
        }
        return Long.valueOf(-j);
    }

    /* renamed from: oOOooşoOOooವş */
    public static long m11190oOOoooOOoo(long... jArr) {
        AbstractC5159O0oOOO0oOO.m10699oOOoooOOoo(jArr.length > 0);
        long j = jArr[0];
        for (int i = 1; i < jArr.length; i++) {
            long j2 = jArr[i];
            if (j2 > j) {
                j = j2;
            }
        }
        return j;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static int m11191oOoOoOoO(long j) {
        return Long.hashCode(j);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static int m11192oOooOoOooO(long j) {
        int i = (int) j;
        AbstractC5159O0oOOO0oOO.m10688O0O0oO0O0o(j == ((long) i), "the total number of elements (%s) in the arrays must fit in an int", j);
        return i;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static long[] m11193oOooooOooo(long[]... jArr) {
        long length = 0;
        for (long[] jArr2 : jArr) {
            length += jArr2.length;
        }
        long[] jArr3 = new long[m11192oOooOoOooO(length)];
        int length2 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, length2, jArr4.length);
            length2 += jArr4.length;
        }
        return jArr3;
    }
}
