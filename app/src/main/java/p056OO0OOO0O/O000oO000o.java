package p056OO0OOO0O;

import p140OoOoOoOo.C1323Oo0oOOo0oO;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: OO0OȼOO0Oڞȼ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O000oO000o implements Oo0o0Oo0o0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long f1411O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f1412oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f1413oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOoOoOoO f1414oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f1415oOooooOooo;

    public O000oO000o(oOoOoOoO oooooooo, int i, long j, long j2) {
        this.f1414oOooOoOooO = oooooooo;
        this.f1415oOooooOooo = i;
        this.f1413oOoOoOoO = j;
        long j3 = (j2 - j) / oooooooo.f1418O000oO000o;
        this.f1412oOOoooOOoo = j3;
        this.f1411O000oO000o = m1164oOooOoOooO(j3);
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public long getDurationUs() {
        return this.f1411O000oO000o;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public Oo0o0Oo0o0.oOooOoOooO getSeekPoints(long j) {
        long jM17596O0oo0O0oo0 = AbstractC6462OooOoOooOo.m17596O0oo0O0oo0((this.f1414oOooOoOooO.f1422oOoOoOoO * j) / (this.f1415oOooooOooo * 1000000), 0L, this.f1412oOOoooOOoo - 1);
        long j2 = this.f1413oOoOoOoO + (this.f1414oOooOoOooO.f1418O000oO000o * jM17596O0oo0O0oo0);
        long jM1164oOooOoOooO = m1164oOooOoOooO(jM17596O0oo0O0oo0);
        C1323Oo0oOOo0oO c1323Oo0oOOo0oO = new C1323Oo0oOOo0oO(jM1164oOooOoOooO, j2);
        if (jM1164oOooOoOooO >= j || jM17596O0oo0O0oo0 == this.f1412oOOoooOOoo - 1) {
            return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO);
        }
        long j3 = jM17596O0oo0O0oo0 + 1;
        return new Oo0o0Oo0o0.oOooOoOooO(c1323Oo0oOOo0oO, new C1323Oo0oOOo0oO(m1164oOooOoOooO(j3), this.f1413oOoOoOoO + (this.f1414oOooOoOooO.f1418O000oO000o * j3)));
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public boolean isSeekable() {
        return true;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long m1164oOooOoOooO(long j) {
        return AbstractC6462OooOoOooOo.m17657oO0o0oO0o0(j * this.f1415oOooooOooo, 1000000L, this.f1414oOooOoOooO.f1422oOoOoOoO);
    }
}
