package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Lr, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3348Lr implements InterfaceC3728aH {
    public final /* synthetic */ C3333Lc A00;

    public C3348Lr(C3333Lc c3333Lc) {
        this.A00 = c3333Lc;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3728aH
    public final void ACI() {
        if (this.A00.A0V()) {
            this.A00.A0L();
            this.A00.A0a.setToolbarActionMessage("");
            this.A00.A0a.setToolbarActionMode(0);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3728aH
    public final void AE7() {
        this.A00.A0F = false;
        this.A00.A0O.A07();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3728aH
    public final void AE8() {
        this.A00.A0F = true;
        this.A00.A0O.A06();
    }
}
