package com.facebook.ads.redexgen.core;

import android.R;

/* loaded from: assets/audience_network.dex */
public class NL extends AbstractRunnableC3604Vt {
    public final /* synthetic */ Y0 A00;

    public NL(Y0 y0) {
        this.A00 = y0;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        this.A00.A00.finish(3);
        this.A00.A00.A05().overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }
}
