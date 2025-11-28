package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.fr, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C4071fr extends AbstractRunnableC3591Vg {
    public final /* synthetic */ C4070fq A00;

    public C4071fr(C4070fq c4070fq) {
        this.A00 = c4070fq;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3591Vg
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onLoggingImpression(this.A00.A01.A07());
        }
    }
}
