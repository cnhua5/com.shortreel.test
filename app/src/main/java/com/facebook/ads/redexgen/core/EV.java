package com.facebook.ads.redexgen.core;

/* loaded from: assets/audience_network.dex */
public class EV implements InterfaceC4015ew {
    public final /* synthetic */ C3914dI A00;

    public EV(C3914dI c3914dI) {
        this.A00 = c3914dI;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4015ew
    public final void AGQ() {
        if (this.A00.A02 != null) {
            this.A00.A02.A4b(this.A00.A03.A8w());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4015ew
    public final void AGS(C4017ey c4017ey) {
        if (this.A00.A02 == null) {
            return;
        }
        if (c4017ey != null && c4017ey.A00()) {
            this.A00.A02.A4b(this.A00.A03.A8x());
        } else {
            this.A00.A02.A4b(this.A00.A03.A8w());
        }
    }
}
