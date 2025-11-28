package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.De, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3128De extends AbstractC3406Nz {
    public final /* synthetic */ C3126Dc A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3128De(C3126Dc c3126Dc, double d, double d2, double d3, boolean z) {
        super(d, d2, d3, z);
        this.A00 = c3126Dc;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3406Nz
    public final void A00(boolean z, boolean z2, O1 o1) {
        if ((!U7.A0z(this.A00.A0D) || !this.A00.A09) && z2) {
            this.A00.A09 = true;
            this.A00.A0R(this.A00.A0J, this.A00.A0J(EnumC3924dS.A03));
        }
    }
}
