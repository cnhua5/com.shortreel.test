package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.fc */
/* loaded from: assets/audience_network.dex */
public class C4056fc extends AbstractRunnableC3591Vg {
    public final /* synthetic */ C4055fb A00;

    public C4056fc(C4055fb c4055fb) {
        this.A00 = c4055fb;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3591Vg
    public final void A01() {
        if (this.A00.A01.A00.A00() != null) {
            this.A00.A01.A00.A00().onAdsLoaded();
        }
    }
}
