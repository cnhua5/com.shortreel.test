package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.bI, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3791bI extends AbstractRunnableC3604Vt {
    public final /* synthetic */ C3891cu A00;

    public C3791bI(C3891cu c3891cu) {
        this.A00 = c3891cu;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        for (C3525Sq c3525Sq : C3524Sp.A02()) {
            C3524Sp.A0A(this.A00, c3525Sq.A02(), c3525Sq.A00(), c3525Sq.A01(), false);
        }
        C3524Sp.A02().clear();
    }
}
