package com.facebook.ads.redexgen.core;

/* loaded from: assets/audience_network.dex */
public class K1 extends AbstractRunnableC3604Vt {
    public final /* synthetic */ AbstractC3722aB A00;

    public K1(AbstractC3722aB abstractC3722aB) {
        this.A00 = abstractC3722aB;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        this.A00.setPressed(false);
        this.A00.postOnAnimationDelayed(this.A00.A09, this.A00.A08);
    }
}
