package com.facebook.ads.redexgen.core;

/* loaded from: assets/audience_network.dex */
public class J6 extends AbstractRunnableC3604Vt {
    public final /* synthetic */ C3271Is A00;
    public final /* synthetic */ boolean A01;

    public J6(C3271Is c3271Is, boolean z) {
        this.A00 = c3271Is;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        AbstractC3647Xm abstractC3647XmA0C = this.A00.A0c.A0C();
        if (abstractC3647XmA0C == null) {
            return;
        }
        abstractC3647XmA0C.setPageDetailsVisible((this.A01 || abstractC3647XmA0C.A0B()) ? false : true);
        abstractC3647XmA0C.setToolbarActionMode(this.A00.getCloseButtonStyle());
    }
}
