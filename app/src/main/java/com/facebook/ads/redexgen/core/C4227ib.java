package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.ib */
/* loaded from: assets/audience_network.dex */
public class C4227ib extends AbstractRunnableC3604Vt {
    public final /* synthetic */ C4225iZ A00;
    public final /* synthetic */ C5G A01;

    public C4227ib(C4225iZ c4225iZ, C5G c5g) {
        this.A00 = c4225iZ;
        this.A01 = c5g;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        this.A00.A00.A0A();
        if (this.A00.A00.A0C != null) {
            this.A01.setAdViewabilityChecker(this.A00.A00.A0C);
            this.A00.A00.A0C.A0U();
        }
    }
}
