package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Oz, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3431Oz extends AbstractRunnableC3604Vt {
    public final /* synthetic */ C3614Wd A00;

    public C3431Oz(C3614Wd c3614Wd) {
        this.A00 = c3614Wd;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        if (!this.A00.A05()) {
            return;
        }
        this.A00.A02();
        this.A00.A05.postDelayed(this, this.A00.A02);
    }
}
