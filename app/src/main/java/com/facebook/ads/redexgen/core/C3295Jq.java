package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Jq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3295Jq implements InterfaceC3613Wc {
    public final /* synthetic */ C29355d A00;

    public C3295Jq(C29355d c29355d) {
        this.A00 = c29355d;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3613Wc
    public final void ACp() {
        this.A00.A0B = false;
        if (this.A00.A06 != null) {
            this.A00.A06.setToolbarActionMode(this.A00.getCloseButtonStyle());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3613Wc
    public final void AEn(float f) {
        if (this.A00.A06 != null) {
            this.A00.A06.setProgressImmediate(100.0f * (1.0f - (f / this.A00.getAdInfo().A0K().A00())));
        }
    }
}
