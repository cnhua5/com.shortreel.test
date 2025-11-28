package kotlinx.serialization.json;

import kotlin.oOOoooOOoo;

/* renamed from: kotlinx.serialization.json.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract /* synthetic */ class AbstractC6135oOooooOooo {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ String m15834oOooOoOooO(long j, int i) {
        if (j == 0) {
            return "0";
        }
        if (j > 0) {
            return Long.toString(j, i);
        }
        if (i < 2 || i > 36) {
            i = 10;
        }
        int i2 = 64;
        char[] cArr = new char[64];
        int i3 = i - 1;
        if ((i & i3) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i);
            do {
                i2--;
                cArr[i2] = Character.forDigit(((int) j) & i3, i);
                j >>>= iNumberOfTrailingZeros;
            } while (j != 0);
        } else {
            long jM15271oOooOoOooO = (i & 1) == 0 ? (j >>> 1) / (i >>> 1) : oOOoooOOoo.m15271oOooOoOooO(j, i);
            long j2 = i;
            cArr[63] = Character.forDigit((int) (j - (jM15271oOooOoOooO * j2)), i);
            i2 = 63;
            while (jM15271oOooOoOooO > 0) {
                i2--;
                cArr[i2] = Character.forDigit((int) (jM15271oOooOoOooO % j2), i);
                jM15271oOooOoOooO /= j2;
            }
        }
        return new String(cArr, i2, 64 - i2);
    }
}
