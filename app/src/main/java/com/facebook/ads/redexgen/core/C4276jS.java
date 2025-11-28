package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.jS, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C4276jS implements InterfaceC3224Gw {
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final C3316Kl A04;

    public C4276jS(C3316Kl c3316Kl, int i, long j, long j2) {
        this.A04 = c3316Kl;
        this.A00 = i;
        this.A03 = j;
        this.A01 = (j2 - j) / c3316Kl.A02;
        this.A02 = A00(this.A01);
    }

    private long A00(long j) {
        return AbstractC29064a.A0U(j * this.A00, 1000000L, this.A04.A04);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final long A7l() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final C3223Gv A8t(long j) {
        long jA0T = AbstractC29064a.A0T((this.A04.A04 * j) / (this.A00 * 1000000), 0L, this.A01 - 1);
        long j2 = this.A03 + (this.A04.A02 * jA0T);
        long jA00 = A00(jA0T);
        C3225Gx c3225Gx = new C3225Gx(jA00, j2);
        if (jA00 >= j || jA0T == this.A01 - 1) {
            return new C3223Gv(c3225Gx);
        }
        long j3 = 1 + jA0T;
        return new C3223Gv(c3225Gx, new C3225Gx(A00(j3), this.A03 + (this.A04.A02 * j3)));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final boolean AAa() {
        return true;
    }
}
