package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.kU, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C4340kU implements InterfaceC3275Iw {
    public long A00 = -1;
    public long A01 = -1;
    public C3208Gg A02;
    public C3209Gh A03;

    public C4340kU(C3209Gh c3209Gh, C3208Gg c3208Gg) {
        this.A03 = c3209Gh;
        this.A02 = c3208Gg;
    }

    public final void A00(long j) {
        this.A00 = j;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3275Iw
    public final InterfaceC3224Gw A5R() {
        C3M.A08(this.A00 != -1);
        return new C4380lK(this.A03, this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3275Iw
    public final long AGd(InterfaceC4383lN interfaceC4383lN) {
        if (this.A01 < 0) {
            return -1L;
        }
        long result = -(this.A01 + 2);
        this.A01 = -1L;
        return result;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3275Iw
    public final void AJR(long j) {
        long[] jArr = this.A02.A01;
        this.A01 = jArr[AbstractC29064a.A0L(jArr, j, true, true)];
    }
}
