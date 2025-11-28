package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Jt, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3298Jt implements InterfaceC3613Wc {
    public final /* synthetic */ C29375f A00;

    public C3298Jt(C29375f c29375f) {
        this.A00 = c29375f;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3613Wc
    public final void ACp() {
        this.A00.A02 = false;
        if (this.A00.A07 != null) {
            this.A00.A07.setToolbarActionMode(this.A00.getCloseButtonStyle());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3613Wc
    public final void AEn(float f) {
        if (this.A00.A07 != null) {
            this.A00.A07.setProgressImmediate(100.0f * (1.0f - (f / this.A00.getAdInfo().A0K().A00())));
        }
    }
}
