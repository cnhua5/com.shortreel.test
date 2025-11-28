package p044O0ooO0oo;

import androidx.camera.video.AudioStats;
import p048O0oO0o.OOo0OOo0;
import p140OoOoOoOo.C1323Oo0oOOo0oO;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: O0ooȷO0ooऑȷ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0Oo0O0Oo0 implements O0O0oO0O0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long f1160O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long[] f1161O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f1162oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f1163oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f1164oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f1165oOooooOooo;

    public O0Oo0O0Oo0(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O0Oo0O0Oo0 m960oOooOoOooO(long j, long j2, OOo0OOo0.oOooOoOooO oooooooooo, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17519OooOoOooOo;
        int i = oooooooooo.f1244O0O0oO0O0o;
        int i2 = oooooooooo.f1245oOOoooOOoo;
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        if ((iM17498O0oo0O0oo0 & 1) != 1 || (iM17519OooOoOooOo = c6454Oo0oOOo0oO.m17519OooOoOooOo()) == 0) {
            return null;
        }
        long jM17657oO0o0oO0o0 = AbstractC6462OooOoOooOo.m17657oO0o0oO0o0(iM17519OooOoOooOo, i * 1000000, i2);
        if ((iM17498O0oo0O0oo0 & 6) != 6) {
            return new O0Oo0O0Oo0(j2, oooooooooo.f1246oOoOoOoO, jM17657oO0o0oO0o0);
        }
        long jM17517Ooo0OOoo0O = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        }
        if (j != -1) {
            long j3 = j2 + jM17517Ooo0OOoo0O;
            if (j != j3) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("XingSeeker", "XING data size mismatch: " + j + ", " + j3);
            }
        }
        return new O0Oo0O0Oo0(j2, oooooooooo.f1246oOoOoOoO, jM17657oO0o0oO0o0, jM17517Ooo0OOoo0O, jArr);
    }

    @Override // p044O0ooO0oo.O0O0oO0O0o
    public long getDataEndPosition() {
        return this.f1160O000oO000o;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public long getDurationUs() {
        return this.f1163oOoOoOoO;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public Oo0o0Oo0o0.oOooOoOooO getSeekPoints(long j) {
        if (!isSeekable()) {
            return new Oo0o0Oo0o0.oOooOoOooO(new C1323Oo0oOOo0oO(0L, this.f1164oOooOoOooO + this.f1165oOooooOooo));
        }
        long jM17596O0oo0O0oo0 = AbstractC6462OooOoOooOo.m17596O0oo0O0oo0(j, 0L, this.f1163oOoOoOoO);
        double d = (jM17596O0oo0O0oo0 * 100.0d) / this.f1163oOoOoOoO;
        double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                double d3 = ((long[]) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1161O00ooO00oo))[i];
                d2 = d3 + ((d - i) * ((i == 99 ? 256.0d : r3[i + 1]) - d3));
            }
        }
        return new Oo0o0Oo0o0.oOooOoOooO(new C1323Oo0oOOo0oO(jM17596O0oo0O0oo0, this.f1164oOooOoOooO + AbstractC6462OooOoOooOo.m17596O0oo0O0oo0(Math.round((d2 / 256.0d) * this.f1162oOOoooOOoo), this.f1165oOooooOooo, this.f1162oOOoooOOoo - 1)));
    }

    @Override // p044O0ooO0oo.O0O0oO0O0o
    public long getTimeUs(long j) {
        long j2 = j - this.f1164oOooOoOooO;
        if (!isSeekable() || j2 <= this.f1165oOooooOooo) {
            return 0L;
        }
        long[] jArr = (long[]) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1161O00ooO00oo);
        double d = (j2 * 256.0d) / this.f1162oOOoooOOoo;
        int iM17588O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17588O0Oo0O0Oo0(jArr, (long) d, true, true);
        long jM961oOooooOooo = m961oOooooOooo(iM17588O0Oo0O0Oo0);
        long j3 = jArr[iM17588O0Oo0O0Oo0];
        int i = iM17588O0Oo0O0Oo0 + 1;
        long jM961oOooooOooo2 = m961oOooooOooo(i);
        return jM961oOooooOooo + Math.round((j3 == (iM17588O0Oo0O0Oo0 == 99 ? 256L : jArr[i]) ? AudioStats.AUDIO_AMPLITUDE_NONE : (d - j3) / (r0 - j3)) * (jM961oOooooOooo2 - jM961oOooooOooo));
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public boolean isSeekable() {
        return this.f1161O00ooO00oo != null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long m961oOooooOooo(int i) {
        return (this.f1163oOoOoOoO * i) / 100;
    }

    public O0Oo0O0Oo0(long j, int i, long j2, long j3, long[] jArr) {
        this.f1164oOooOoOooO = j;
        this.f1165oOooooOooo = i;
        this.f1163oOoOoOoO = j2;
        this.f1161O00ooO00oo = jArr;
        this.f1162oOOoooOOoo = j3;
        this.f1160O000oO000o = j3 != -1 ? j + j3 : -1L;
    }
}
