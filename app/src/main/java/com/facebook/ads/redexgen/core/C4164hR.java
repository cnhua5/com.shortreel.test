package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.hR, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C4164hR extends AbstractRunnableC3604Vt {
    public final /* synthetic */ AbstractC4163hQ A00;
    public final /* synthetic */ V1 A01;

    public C4164hR(AbstractC4163hQ abstractC4163hQ, V1 v1) {
        this.A00 = abstractC4163hQ;
        this.A01 = v1;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        this.A00.A0B.A0F().A5Y(this.A01.A03().getErrorCode(), this.A01.A04());
        if (this.A00.A07 != null) {
            this.A00.A07.A0G(this.A01);
        }
    }
}
