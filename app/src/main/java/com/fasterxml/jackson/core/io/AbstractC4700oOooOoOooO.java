package com.fasterxml.jackson.core.io;

import java.util.Arrays;

/* renamed from: com.fasterxml.jackson.core.io.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4700oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final int[] f9523O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final int[] f9524O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final int[] f9525O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final int[] f9526O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final int[] f9527O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final int[] f9528O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final int[] f9529O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final int[] f9530O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final int[] f9531O0o0oO0o0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final byte[] f9532oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final byte[] f9533oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final char[] f9534oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final char[] f9535oOooooOooo;

    static {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        f9534oOooOoOooO = charArray;
        f9535oOooooOooo = "0123456789abcdef".toCharArray();
        int length = charArray.length;
        f9533oOoOoOoO = new byte[length];
        f9532oOOoooOOoo = new byte[length];
        for (int i = 0; i < length; i++) {
            f9533oOoOoOoO[i] = (byte) f9534oOooOoOooO[i];
            f9532oOOoooOOoo[i] = (byte) f9535oOooooOooo[i];
        }
        int[] iArr = new int[256];
        for (int i2 = 0; i2 < 32; i2++) {
            iArr[i2] = -1;
        }
        iArr[34] = 1;
        iArr[92] = 1;
        f9523O000oO000o = iArr;
        int length2 = iArr.length;
        int[] iArr2 = new int[length2];
        System.arraycopy(iArr, 0, iArr2, 0, length2);
        for (int i3 = 128; i3 < 256; i3++) {
            iArr2[i3] = (i3 & 224) == 192 ? 2 : (i3 & 240) == 224 ? 3 : (i3 & 248) == 240 ? 4 : -1;
        }
        f9524O00ooO00oo = iArr2;
        int[] iArr3 = new int[256];
        Arrays.fill(iArr3, -1);
        for (int i4 = 33; i4 < 256; i4++) {
            if (Character.isJavaIdentifierPart((char) i4)) {
                iArr3[i4] = 0;
            }
        }
        iArr3[64] = 0;
        iArr3[35] = 0;
        iArr3[42] = 0;
        iArr3[45] = 0;
        iArr3[43] = 0;
        f9525O0O0oO0O0o = iArr3;
        int[] iArr4 = new int[256];
        System.arraycopy(iArr3, 0, iArr4, 0, 256);
        Arrays.fill(iArr4, 128, 128, 0);
        f9526O0OOoO0OOo = iArr4;
        int[] iArr5 = new int[256];
        int[] iArr6 = f9524O00ooO00oo;
        System.arraycopy(iArr6, 128, iArr5, 128, 128);
        Arrays.fill(iArr5, 0, 32, -1);
        iArr5[9] = 0;
        iArr5[10] = 10;
        iArr5[13] = 13;
        iArr5[42] = 42;
        f9527O0Oo0O0Oo0 = iArr5;
        int[] iArr7 = new int[256];
        System.arraycopy(iArr6, 128, iArr7, 128, 128);
        Arrays.fill(iArr7, 0, 32, -1);
        iArr7[32] = 1;
        iArr7[9] = 1;
        iArr7[10] = 10;
        iArr7[13] = 13;
        iArr7[47] = 47;
        iArr7[35] = 35;
        f9528O0OooO0Ooo = iArr7;
        int[] iArr8 = new int[128];
        for (int i5 = 0; i5 < 32; i5++) {
            iArr8[i5] = -1;
        }
        iArr8[34] = 34;
        iArr8[92] = 92;
        iArr8[8] = 98;
        iArr8[9] = 116;
        iArr8[12] = 102;
        iArr8[10] = 110;
        iArr8[13] = 114;
        f9529O0o00O0o00 = iArr8;
        int[] iArrCopyOf = Arrays.copyOf(iArr8, iArr8.length);
        f9530O0o0OO0o0O = iArrCopyOf;
        iArrCopyOf[47] = 47;
        int[] iArr9 = new int[256];
        f9531O0o0oO0o0o = iArr9;
        Arrays.fill(iArr9, -1);
        for (int i6 = 0; i6 < 10; i6++) {
            f9531O0o0oO0o0o[i6 + 48] = i6;
        }
        for (int i7 = 0; i7 < 6; i7++) {
            int[] iArr10 = f9531O0o0oO0o0o;
            int i8 = i7 + 10;
            iArr10[i7 + 97] = i8;
            iArr10[i7 + 65] = i8;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static char m8064oOoOoOoO(int i) {
        return f9534oOooOoOooO[i];
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static byte[] m8065oOooOoOooO(boolean z) {
        return (byte[]) (z ? f9533oOoOoOoO.clone() : f9532oOOoooOOoo.clone());
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static char[] m8066oOooooOooo(boolean z) {
        return (char[]) (z ? f9534oOooOoOooO.clone() : f9535oOooooOooo.clone());
    }
}
