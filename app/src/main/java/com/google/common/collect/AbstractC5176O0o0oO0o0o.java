package com.google.common.collect;

import java.util.Arrays;
import java.util.Objects;
import kotlin.UByte;
import kotlin.UShort;

/* renamed from: com.google.common.collect.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5176O0o0oO0o0o {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m10823O000oO000o(int i) {
        return (i < 32 ? 4 : 2) * (i + 1);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m10824O00ooO00oo(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i2;
        int i3;
        int iM10855oOoOoOoO = OOo0OOo0.m10855oOoOoOoO(obj);
        int i4 = iM10855oOoOoOoO & i;
        int iM10826O0OOoO0OOo = m10826O0OOoO0OOo(obj3, i4);
        if (iM10826O0OOoO0OOo == 0) {
            return -1;
        }
        int iM10832oOooooOooo = m10832oOooooOooo(iM10855oOoOoOoO, i);
        int i5 = -1;
        while (true) {
            i2 = iM10826O0OOoO0OOo - 1;
            i3 = iArr[i2];
            if (m10832oOooooOooo(i3, i) == iM10832oOooooOooo && Objects.equals(obj, objArr[i2]) && (objArr2 == null || Objects.equals(obj2, objArr2[i2]))) {
                break;
            }
            int iM10830oOoOoOoO = m10830oOoOoOoO(i3, i);
            if (iM10830oOoOoOoO == 0) {
                return -1;
            }
            i5 = i2;
            iM10826O0OOoO0OOo = iM10830oOoOoOoO;
        }
        int iM10830oOoOoOoO2 = m10830oOoOoOoO(i3, i);
        if (i5 == -1) {
            m10827O0Oo0O0Oo0(obj3, i4, iM10830oOoOoOoO2);
            return i2;
        }
        iArr[i5] = m10829oOOoooOOoo(iArr[i5], iM10830oOoOoOoO2, i);
        return i2;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m10825O0O0oO0O0o(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static int m10826O0OOoO0OOo(Object obj, int i) {
        return obj instanceof byte[] ? ((byte[]) obj)[i] & UByte.MAX_VALUE : obj instanceof short[] ? ((short[]) obj)[i] & UShort.MAX_VALUE : ((int[]) obj)[i];
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static void m10827O0Oo0O0Oo0(Object obj, int i, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static int m10828O0OooO0Ooo(int i) {
        return Math.max(4, OOo0OOo0.m10856oOooOoOooO(i + 1, 1.0d));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static int m10829oOOoooOOoo(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m10830oOoOoOoO(int i, int i2) {
        return i & i2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Object m10831oOooOoOooO(int i) {
        if (i >= 2 && i <= 1073741824 && Integer.highestOneBit(i) == i) {
            return i <= 256 ? new byte[i] : i <= 65536 ? new short[i] : new int[i];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + i);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m10832oOooooOooo(int i, int i2) {
        return i & (~i2);
    }
}
