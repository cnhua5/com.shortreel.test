package p140OoOoOoOo;

import p140OoOoOoOo.Oo0o0Oo0o0;

/* renamed from: OoOoȮOoOoՏȮ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOOoooOOoo implements Oo0o0Oo0o0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f4140O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long f4141O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean f4142O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f4143oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f4144oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f4145oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f4146oOooooOooo;

    public oOOoooOOoo(long j, long j2, int i, int i2, boolean z) {
        this.f4145oOooOoOooO = j;
        this.f4146oOooooOooo = j2;
        this.f4144oOoOoOoO = i2 == -1 ? 1 : i2;
        this.f4140O000oO000o = i;
        this.f4142O0O0oO0O0o = z;
        if (j == -1) {
            this.f4143oOOoooOOoo = -1L;
            this.f4141O00ooO00oo = -9223372036854775807L;
        } else {
            this.f4143oOOoooOOoo = j - j2;
            this.f4141O00ooO00oo = m3459oOoOoOoO(j, j2, i);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static long m3459oOoOoOoO(long j, long j2, int i) {
        return (Math.max(0L, j - j2) * 8000000) / i;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public long getDurationUs() {
        return this.f4141O00ooO00oo;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public Oo0o0Oo0o0.oOooOoOooO getSeekPoints(long j) {
        if (this.f4143oOOoooOOoo == -1 && !this.f4142O0O0oO0O0o) {
            return new Oo0o0Oo0o0.oOooOoOooO(new C1323Oo0oOOo0oO(0L, this.f4146oOooooOooo));
        }
        long jM3460oOooOoOooO = m3460oOooOoOooO(j);
        long jM3461oOooooOooo = m3461oOooooOooo(jM3460oOooOoOooO);
        C1323Oo0oOOo0oO c1323Oo0oOOo0oO = new C1323Oo0oOOo0oO(jM3461oOooooOooo, jM3460oOooOoOooO);
        if (this.f4143oOOoooOOoo != -1 && jM3461oOooooOooo < j) {
            int i = this.f4144oOoOoOoO;
            if (i + jM3460oOooOoOooO < this.f4145oOooOoOooO) {
                long j2 = jM3460oOooOoOooO + i;
                return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO, new C1323Oo0oOOo0oO(m3461oOooooOooo(j2), j2));
            }
        }
        return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO);
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public boolean isSeekable() {
        return this.f4143oOOoooOOoo != -1 || this.f4142O0O0oO0O0o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long m3460oOooOoOooO(long j) {
        int i = this.f4144oOoOoOoO;
        long jMin = (((j * this.f4140O000oO000o) / 8000000) / i) * i;
        long j2 = this.f4143oOOoooOOoo;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2 - i);
        }
        return this.f4146oOooooOooo + Math.max(jMin, 0L);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long m3461oOooooOooo(long j) {
        return m3459oOoOoOoO(j, this.f4146oOooooOooo, this.f4140O000oO000o);
    }
}
