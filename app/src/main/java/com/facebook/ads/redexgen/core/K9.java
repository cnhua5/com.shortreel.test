package com.facebook.ads.redexgen.core;

/* loaded from: assets/audience_network.dex */
public class K9 extends AbstractRunnableC3604Vt {
    public final /* synthetic */ AbstractC3722aB A00;

    public K9(AbstractC3722aB abstractC3722aB) {
        this.A00 = abstractC3722aB;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        if (!this.A00.isPressed()) {
            this.A00.setPressed(true);
            this.A00.postOnAnimationDelayed(this.A00.A0A, 250L);
        } else {
            this.A00.postDelayed(this, this.A00.A08);
        }
    }
}
