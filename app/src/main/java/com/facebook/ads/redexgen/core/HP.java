package com.facebook.ads.redexgen.core;

/* loaded from: assets/audience_network.dex */
public class HP implements InterfaceC3613Wc {
    public final /* synthetic */ C29194n A00;

    public HP(C29194n c29194n) {
        this.A00 = c29194n;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3613Wc
    public final void ACp() {
        this.A00.A0M.ACy(this.A00.A0C);
        this.A00.A0M.ACZ();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3613Wc
    public final void AEn(float f) {
        int i;
        float totalForce = (this.A00.A0C - f) + (this.A00.A0a ? 0 : this.A00.A0P.getDuration());
        if (this.A00.A0a) {
            i = this.A00.A0C;
        } else {
            i = this.A00.A0B;
        }
        float seenTime = i;
        this.A00.A0M.AJs(totalForce / seenTime);
    }
}
