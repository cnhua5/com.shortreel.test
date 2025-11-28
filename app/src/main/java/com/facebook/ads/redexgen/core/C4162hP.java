package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.protocol.AdErrorType;

/* renamed from: com.facebook.ads.redexgen.X.hP, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C4162hP extends AbstractRunnableC3604Vt {
    public final /* synthetic */ C4218iS A00;
    public final /* synthetic */ NU A01;
    public final /* synthetic */ C29826y A02;

    public C4162hP(C29826y c29826y, NU nu, C4218iS c4218iS) {
        this.A02 = c29826y;
        this.A01 = nu;
        this.A00 = c4218iS;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        this.A02.A0T(this.A01);
        this.A02.A0Q(this.A00);
        this.A02.A00 = null;
        V1 v1A00 = V1.A00(AdErrorType.INTERSTITIAL_AD_TIMEOUT);
        this.A02.A0B.A0F().A5Y(v1A00.A03().getErrorCode(), v1A00.A04());
        this.A02.A07.A0G(v1A00);
    }
}
