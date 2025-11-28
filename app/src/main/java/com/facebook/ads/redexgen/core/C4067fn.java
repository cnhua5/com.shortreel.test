package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.fn */
/* loaded from: assets/audience_network.dex */
public class C4067fn extends AbstractRunnableC3604Vt {
    public final /* synthetic */ C4066fm A00;
    public final /* synthetic */ C5G A01;

    public C4067fn(C4066fm c4066fm, C5G c5g) {
        this.A00 = c4066fm;
        this.A01 = c5g;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        this.A01.setAdViewabilityChecker(this.A00.A02.A1B());
        this.A00.A02.A1f(true, true);
    }
}
