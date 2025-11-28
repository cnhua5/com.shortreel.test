package p140OoOoOoOo;

import java.util.Arrays;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: OoOoȮOoOoՏȮ.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1328oOoOoOoO implements Oo0o0Oo0o0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long[] f4147O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long f4148O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long[] f4149oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long[] f4150oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f4151oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int[] f4152oOooooOooo;

    public C1328oOoOoOoO(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f4152oOooooOooo = iArr;
        this.f4150oOoOoOoO = jArr;
        this.f4149oOOoooOOoo = jArr2;
        this.f4147O000oO000o = jArr3;
        int length = iArr.length;
        this.f4151oOooOoOooO = length;
        if (length > 0) {
            this.f4148O00ooO00oo = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f4148O00ooO00oo = 0L;
        }
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public long getDurationUs() {
        return this.f4148O00ooO00oo;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public Oo0o0Oo0o0.oOooOoOooO getSeekPoints(long j) {
        int iM3462oOooOoOooO = m3462oOooOoOooO(j);
        C1323Oo0oOOo0oO c1323Oo0oOOo0oO = new C1323Oo0oOOo0oO(this.f4147O000oO000o[iM3462oOooOoOooO], this.f4150oOoOoOoO[iM3462oOooOoOooO]);
        if (c1323Oo0oOOo0oO.f4101oOooOoOooO >= j || iM3462oOooOoOooO == this.f4151oOooOoOooO - 1) {
            return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO);
        }
        int i = iM3462oOooOoOooO + 1;
        return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO, new C1323Oo0oOOo0oO(this.f4147O000oO000o[i], this.f4150oOoOoOoO[i]));
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public boolean isSeekable() {
        return true;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int m3462oOooOoOooO(long j) {
        return AbstractC6462OooOoOooOo.m17588O0Oo0O0Oo0(this.f4147O000oO000o, j, true, true);
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f4151oOooOoOooO + ", sizes=" + Arrays.toString(this.f4152oOooooOooo) + ", offsets=" + Arrays.toString(this.f4150oOoOoOoO) + ", timeUs=" + Arrays.toString(this.f4147O000oO000o) + ", durationsUs=" + Arrays.toString(this.f4149oOOoooOOoo) + ")";
    }
}
