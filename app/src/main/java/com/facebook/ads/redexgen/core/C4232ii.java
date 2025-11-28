package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.ii, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C4232ii extends AbstractRunnableC3604Vt {
    public final /* synthetic */ MW A00;

    public C4232ii(MW mw) {
        this.A00 = mw;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        this.A00.A07();
        this.A00.A02.A06();
        this.A00.A05.countDown();
    }
}
