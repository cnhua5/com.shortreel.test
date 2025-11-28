package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Kd, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3308Kd extends AbstractRunnableC3604Vt {
    public final /* synthetic */ C3699Zm A00;

    public C3308Kd(C3699Zm c3699Zm) {
        this.A00 = c3699Zm;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        this.A00.A03();
        if (!this.A00.A08) {
            return;
        }
        this.A00.A0D.postDelayed(this.A00.A0F, 250L);
    }
}
