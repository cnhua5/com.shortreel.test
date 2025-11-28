package p140OoOoOoOo;

import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OoOoȮOoOoՏȮ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1331oOooooOooo {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m3500oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int i = 0;
        while (c6454Oo0oOOo0oO.m17533oOooOoOooO() != 0) {
            int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
            i += iM17514OoOooOoOoo;
            if (iM17514OoOooOoOoo != 255) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m3501oOooOoOooO(long j, C6454Oo0oOOo0oO c6454Oo0oOOo0oO, InterfaceC1325OoO0OoO0[] interfaceC1325OoO0OoO0Arr) {
        while (true) {
            if (c6454Oo0oOOo0oO.m17533oOooOoOooO() <= 1) {
                return;
            }
            int iM3500oOoOoOoO = m3500oOoOoOoO(c6454Oo0oOOo0oO);
            int iM3500oOoOoOoO2 = m3500oOoOoOoO(c6454Oo0oOOo0oO);
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo() + iM3500oOoOoOoO2;
            if (iM3500oOoOoOoO2 == -1 || iM3500oOoOoOoO2 > c6454Oo0oOOo0oO.m17533oOooOoOooO()) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17488O0O0oO0O0o();
            } else if (iM3500oOoOoOoO == 4 && iM3500oOoOoOoO2 >= 8) {
                int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
                int iM17498O0oo0O0oo0 = iM17523OoooOooo == 49 ? c6454Oo0oOOo0oO.m17498O0oo0O0oo0() : 0;
                int iM17514OoOooOoOoo2 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                if (iM17523OoooOooo == 47) {
                    c6454Oo0oOOo0oO.m17530o00Oo00O(1);
                }
                boolean z = iM17514OoOooOoOoo == 181 && (iM17523OoooOooo == 49 || iM17523OoooOooo == 47) && iM17514OoOooOoOoo2 == 3;
                if (iM17523OoooOooo == 49) {
                    z &= iM17498O0oo0O0oo0 == 1195456820;
                }
                if (z) {
                    m3502oOooooOooo(j, c6454Oo0oOOo0oO, interfaceC1325OoO0OoO0Arr);
                }
            }
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m3502oOooooOooo(long j, C6454Oo0oOOo0oO c6454Oo0oOOo0oO, InterfaceC1325OoO0OoO0[] interfaceC1325OoO0OoO0Arr) {
        long j2;
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        if ((iM17514OoOooOoOoo & 64) != 0) {
            c6454Oo0oOOo0oO.m17530o00Oo00O(1);
            int i = (iM17514OoOooOoOoo & 31) * 3;
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
            int length = interfaceC1325OoO0OoO0Arr.length;
            int i2 = 0;
            while (i2 < length) {
                InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0 = interfaceC1325OoO0OoO0Arr[i2];
                c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
                interfaceC1325OoO0OoO0.m3445oOooOoOooO(c6454Oo0oOOo0oO, i);
                if (j != -9223372036854775807L) {
                    j2 = j;
                    interfaceC1325OoO0OoO0.mo3390oOOoooOOoo(j2, 1, i, 0, null);
                } else {
                    j2 = j;
                }
                i2++;
                j = j2;
            }
        }
    }
}
