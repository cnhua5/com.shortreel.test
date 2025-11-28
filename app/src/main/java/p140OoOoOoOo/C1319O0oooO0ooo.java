package p140OoOoOoOo;

import p140OoOoOoOo.OOOoOOOo;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OoOoȮOoOoՏȮ.O0oooŷO0oooـŷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1319O0oooO0ooo implements Oo0o0Oo0o0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final OOOoOOOo f4069oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f4070oOooooOooo;

    public C1319O0oooO0ooo(OOOoOOOo oOOoOOOo, long j) {
        this.f4069oOooOoOooO = oOOoOOOo;
        this.f4070oOooooOooo = j;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public long getDurationUs() {
        return this.f4069oOooOoOooO.m3422O00ooO00oo();
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public Oo0o0Oo0o0.oOooOoOooO getSeekPoints(long j) {
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f4069oOooOoOooO.f4078O0o00O0o00);
        OOOoOOOo oOOoOOOo = this.f4069oOooOoOooO;
        OOOoOOOo.oOooOoOooO oooooooooo = oOOoOOOo.f4078O0o00O0o00;
        long[] jArr = oooooooooo.f4084oOooOoOooO;
        long[] jArr2 = oooooooooo.f4085oOooooOooo;
        int iM17588O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17588O0Oo0O0Oo0(jArr, oOOoOOOo.m3425O0Oo0O0Oo0(j), true, false);
        C1323Oo0oOOo0oO c1323Oo0oOOo0oOM3409oOooOoOooO = m3409oOooOoOooO(iM17588O0Oo0O0Oo0 == -1 ? 0L : jArr[iM17588O0Oo0O0Oo0], iM17588O0Oo0O0Oo0 != -1 ? jArr2[iM17588O0Oo0O0Oo0] : 0L);
        if (c1323Oo0oOOo0oOM3409oOooOoOooO.f4101oOooOoOooO == j || iM17588O0Oo0O0Oo0 == jArr.length - 1) {
            return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oOM3409oOooOoOooO);
        }
        int i = iM17588O0Oo0O0Oo0 + 1;
        return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oOM3409oOooOoOooO, m3409oOooOoOooO(jArr[i], jArr2[i]));
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public boolean isSeekable() {
        return true;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C1323Oo0oOOo0oO m3409oOooOoOooO(long j, long j2) {
        return new C1323Oo0oOOo0oO((j * 1000000) / this.f4069oOooOoOooO.f4072O000oO000o, this.f4070oOooooOooo + j2);
    }
}
