package com.facebook.ads.redexgen.core;

import androidx.work.WorkRequest;

/* renamed from: com.facebook.ads.redexgen.X.kW, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C4342kW implements InterfaceC3224Gw {
    public final /* synthetic */ C4341kV A00;

    public C4342kW(C4341kV c4341kV) {
        this.A00 = c4341kV;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final long A7l() {
        return this.A00.A0B.A05(this.A00.A07);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final C3223Gv A8t(long j) {
        long jA06 = this.A00.A0B.A06(j);
        long j2 = this.A00.A09;
        long j3 = this.A00.A08;
        long targetGranule = this.A00.A09;
        long j4 = (j3 - targetGranule) * jA06;
        long targetGranule2 = this.A00.A07;
        long estimatedPosition = AbstractC29064a.A0T((j2 + (j4 / targetGranule2)) - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, this.A00.A09, this.A00.A08 - 1);
        return new C3223Gv(new C3225Gx(j, estimatedPosition));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final boolean AAa() {
        return true;
    }
}
