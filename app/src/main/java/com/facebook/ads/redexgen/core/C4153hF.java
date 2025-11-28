package com.facebook.ads.redexgen.core;

import android.os.Message;

/* renamed from: com.facebook.ads.redexgen.X.hF */
/* loaded from: assets/audience_network.dex */
public class C4153hF extends AbstractRunnableC3591Vg {
    public final /* synthetic */ Message A00;
    public final /* synthetic */ AbstractC4151hD A01;

    public C4153hF(AbstractC4151hD abstractC4151hD, Message message) {
        this.A01 = abstractC4151hD;
        this.A00 = message;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3591Vg
    public final void A01() {
        this.A01.A05.A9b(this.A00);
    }
}
