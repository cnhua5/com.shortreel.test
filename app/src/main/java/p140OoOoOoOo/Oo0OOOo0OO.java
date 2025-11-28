package p140OoOoOoOo;

import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OoOoȮOoOoՏȮ.Oo0OOƂOo0OOஐƂ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Oo0OOOo0OO implements Oo0o0Oo0o0 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean f4091oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f4092oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long[] f4093oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long[] f4094oOooooOooo;

    public Oo0OOOo0OO(long[] jArr, long[] jArr2, long j) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.f4091oOOoooOOoo = z;
        if (!z || jArr2[0] <= 0) {
            this.f4093oOooOoOooO = jArr;
            this.f4094oOooooOooo = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.f4093oOooOoOooO = jArr3;
            long[] jArr4 = new long[i];
            this.f4094oOooooOooo = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f4092oOoOoOoO = j;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public long getDurationUs() {
        return this.f4092oOoOoOoO;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public Oo0o0Oo0o0.oOooOoOooO getSeekPoints(long j) {
        if (!this.f4091oOOoooOOoo) {
            return new Oo0o0Oo0o0.oOooOoOooO(C1323Oo0oOOo0oO.f4100oOoOoOoO);
        }
        int iM17588O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17588O0Oo0O0Oo0(this.f4094oOooooOooo, j, true, true);
        C1323Oo0oOOo0oO c1323Oo0oOOo0oO = new C1323Oo0oOOo0oO(this.f4094oOooooOooo[iM17588O0Oo0O0Oo0], this.f4093oOooOoOooO[iM17588O0Oo0O0Oo0]);
        if (c1323Oo0oOOo0oO.f4101oOooOoOooO == j || iM17588O0Oo0O0Oo0 == this.f4094oOooooOooo.length - 1) {
            return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO);
        }
        int i = iM17588O0Oo0O0Oo0 + 1;
        return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO, new C1323Oo0oOOo0oO(this.f4094oOooooOooo[i], this.f4093oOooOoOooO[i]));
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public boolean isSeekable() {
        return this.f4091oOOoooOOoo;
    }
}
