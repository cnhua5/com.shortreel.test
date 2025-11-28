package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.gA, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C4089gA implements InterfaceC3471Qn {
    public final /* synthetic */ C29646g A00;

    public C4089gA(C29646g c29646g) {
        this.A00 = c29646g;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3471Qn
    public final void AGP(AbstractC3464Qg abstractC3464Qg, QJ qj, QJ qj2) {
        this.A00.A1l(abstractC3464Qg, qj, qj2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3471Qn
    public final void AGR(AbstractC3464Qg abstractC3464Qg, QJ qj, QJ qj2) {
        this.A00.A0r.A0Y(abstractC3464Qg);
        this.A00.A1m(abstractC3464Qg, qj, qj2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3471Qn
    public final void AGT(AbstractC3464Qg abstractC3464Qg, QJ qj, QJ qj2) {
        abstractC3464Qg.A0d(false);
        if (this.A00.A0C) {
            if (this.A00.A05.A0R(abstractC3464Qg, abstractC3464Qg, qj, qj2)) {
                this.A00.A1O();
            }
        } else {
            if (!this.A00.A05.A0Q(abstractC3464Qg, qj, qj2)) {
                return;
            }
            this.A00.A1O();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3471Qn
    public final void AJo(AbstractC3464Qg abstractC3464Qg) {
        this.A00.A06.A1F(abstractC3464Qg.A0H, this.A00.A0r);
    }
}
