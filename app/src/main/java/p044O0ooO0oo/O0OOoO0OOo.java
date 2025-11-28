package p044O0ooO0oo;

import p048O0oO0o.OOo0OOo0;
import p140OoOoOoOo.C1323Oo0oOOo0oO;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: O0ooȷO0ooऑȷ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0OOoO0OOo implements O0O0oO0O0o {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f1156oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f1157oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long[] f1158oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long[] f1159oOooooOooo;

    public O0OOoO0OOo(long[] jArr, long[] jArr2, long j, long j2) {
        this.f1158oOooOoOooO = jArr;
        this.f1159oOooooOooo = jArr2;
        this.f1157oOoOoOoO = j;
        this.f1156oOOoooOOoo = j2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O0OOoO0OOo m959oOooOoOooO(long j, long j2, OOo0OOo0.oOooOoOooO oooooooooo, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17514OoOooOoOoo;
        c6454Oo0oOOo0oO.m17530o00Oo00O(10);
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        O0OOoO0OOo o0OOoO0OOo = null;
        if (iM17498O0oo0O0oo0 <= 0) {
            return null;
        }
        int i = oooooooooo.f1245oOOoooOOoo;
        long jM17657oO0o0oO0o0 = AbstractC6462OooOoOooOo.m17657oO0o0oO0o0(iM17498O0oo0O0oo0, (i >= 32000 ? 1152 : 576) * 1000000, i);
        int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
        int iM17523OoooOooo2 = c6454Oo0oOOo0oO.m17523OoooOooo();
        int iM17523OoooOooo3 = c6454Oo0oOOo0oO.m17523OoooOooo();
        int i2 = 2;
        c6454Oo0oOOo0oO.m17530o00Oo00O(2);
        long j3 = j2 + oooooooooo.f1246oOoOoOoO;
        long[] jArr = new long[iM17523OoooOooo];
        long[] jArr2 = new long[iM17523OoooOooo];
        int i3 = 0;
        long j4 = j2;
        while (i3 < iM17523OoooOooo) {
            O0OOoO0OOo o0OOoO0OOo2 = o0OOoO0OOo;
            int i4 = iM17523OoooOooo2;
            long[] jArr3 = jArr;
            jArr3[i3] = (i3 * jM17657oO0o0oO0o0) / iM17523OoooOooo;
            jArr2[i3] = Math.max(j4, j3);
            if (iM17523OoooOooo3 == 1) {
                iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
            } else if (iM17523OoooOooo3 == i2) {
                iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17523OoooOooo();
            } else if (iM17523OoooOooo3 == 3) {
                iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17518Ooo0oOoo0o();
            } else {
                if (iM17523OoooOooo3 != 4) {
                    return o0OOoO0OOo2;
                }
                iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17519OooOoOooOo();
            }
            j4 += iM17514OoOooOoOoo * i4;
            i3++;
            o0OOoO0OOo = o0OOoO0OOo2;
            iM17523OoooOooo2 = i4;
            jArr = jArr3;
            j3 = j3;
            i2 = 2;
        }
        long[] jArr4 = jArr;
        if (j != -1 && j != j4) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("VbriSeeker", "VBRI data size mismatch: " + j + ", " + j4);
        }
        return new O0OOoO0OOo(jArr4, jArr2, jM17657oO0o0oO0o0, j4);
    }

    @Override // p044O0ooO0oo.O0O0oO0O0o
    public long getDataEndPosition() {
        return this.f1156oOOoooOOoo;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public long getDurationUs() {
        return this.f1157oOoOoOoO;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public Oo0o0Oo0o0.oOooOoOooO getSeekPoints(long j) {
        int iM17588O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17588O0Oo0O0Oo0(this.f1158oOooOoOooO, j, true, true);
        C1323Oo0oOOo0oO c1323Oo0oOOo0oO = new C1323Oo0oOOo0oO(this.f1158oOooOoOooO[iM17588O0Oo0O0Oo0], this.f1159oOooooOooo[iM17588O0Oo0O0Oo0]);
        if (c1323Oo0oOOo0oO.f4101oOooOoOooO >= j || iM17588O0Oo0O0Oo0 == this.f1158oOooOoOooO.length - 1) {
            return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO);
        }
        int i = iM17588O0Oo0O0Oo0 + 1;
        return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO, new C1323Oo0oOOo0oO(this.f1158oOooOoOooO[i], this.f1159oOooooOooo[i]));
    }

    @Override // p044O0ooO0oo.O0O0oO0O0o
    public long getTimeUs(long j) {
        return this.f1158oOooOoOooO[AbstractC6462OooOoOooOo.m17588O0Oo0O0Oo0(this.f1159oOooooOooo, j, true, true)];
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public boolean isSeekable() {
        return true;
    }
}
