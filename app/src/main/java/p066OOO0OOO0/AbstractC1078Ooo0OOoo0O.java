package p066OOO0OOO0;

import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOO0ȻOOO0ůȻ.Ooo0OƗOoo0OઘƗ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1078Ooo0OOoo0O {
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static long m1498oOOoooOOoo(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static long m1499oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2) {
        c6454Oo0oOOo0oO.m17528o00O0o00O0(i);
        if (c6454Oo0oOOo0oO.m17533oOooOoOooO() < 5) {
            return -9223372036854775807L;
        }
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        if ((8388608 & iM17498O0oo0O0oo0) != 0 || ((2096896 & iM17498O0oo0O0oo0) >> 8) != i2 || (iM17498O0oo0O0oo0 & 32) == 0 || c6454Oo0oOOo0oO.m17514OoOooOoOoo() < 7 || c6454Oo0oOOo0oO.m17533oOooOoOooO() < 7 || (c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, 6);
        return m1498oOOoooOOoo(bArr);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m1500oOooOoOooO(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m1501oOooooOooo(byte[] bArr, int i, int i2, int i3) {
        int i4 = 0;
        for (int i5 = -4; i5 <= 4; i5++) {
            int i6 = (i5 * 188) + i3;
            if (i6 < i || i6 >= i2 || bArr[i6] != 71) {
                i4 = 0;
            } else {
                i4++;
                if (i4 == 5) {
                    return true;
                }
            }
        }
        return false;
    }
}
