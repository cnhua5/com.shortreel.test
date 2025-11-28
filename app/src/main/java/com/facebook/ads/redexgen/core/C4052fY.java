package com.facebook.ads.redexgen.core;

import android.graphics.drawable.Drawable;

/* renamed from: com.facebook.ads.redexgen.X.fY, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C4052fY extends AbstractRunnableC3604Vt {
    public final /* synthetic */ Drawable A00;
    public final /* synthetic */ RS A01;
    public final /* synthetic */ C3460Qc A02;

    public C4052fY(RS rs, C3460Qc c3460Qc, Drawable drawable) {
        this.A01 = rs;
        this.A02 = c3460Qc;
        this.A00 = drawable;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        this.A02.A1K(this.A00);
    }
}
