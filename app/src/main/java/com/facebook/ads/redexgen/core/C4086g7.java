package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.g7, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C4086g7 implements QI {
    public final /* synthetic */ C29646g A00;

    public C4086g7(C29646g c29646g) {
        this.A00 = c29646g;
    }

    @Override // com.facebook.ads.redexgen.core.QI
    public final void ACK(AbstractC3464Qg abstractC3464Qg) {
        abstractC3464Qg.A0d(true);
        if (abstractC3464Qg.A06 != null && abstractC3464Qg.A07 == null) {
            abstractC3464Qg.A06 = null;
        }
        abstractC3464Qg.A07 = null;
        if (!abstractC3464Qg.A0G() && !this.A00.A1x(abstractC3464Qg.A0H) && abstractC3464Qg.A0i()) {
            this.A00.removeDetachedView(abstractC3464Qg.A0H, false);
        }
    }
}
