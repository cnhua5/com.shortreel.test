package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.2y */
/* loaded from: assets/audience_network.dex */
public class C28782y extends DG {
    public final /* synthetic */ D4 A00;

    public C28782y(D4 d4) {
        this.A00 = d4;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3540Tf
    /* renamed from: A00 */
    public final void A03(DH dh) {
        if (this.A00.A01 == null || dh.A00().getAction() != 0) {
            return;
        }
        this.A00.A04.removeCallbacksAndMessages(null);
        this.A00.A07(new C3946dp(this));
    }
}
