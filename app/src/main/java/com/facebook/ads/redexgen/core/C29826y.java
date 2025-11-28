package com.facebook.ads.redexgen.core;

import com.facebook.ads.CacheFlag;
import java.util.EnumSet;

/* renamed from: com.facebook.ads.redexgen.X.6y */
/* loaded from: assets/audience_network.dex */
public final class C29826y extends AbstractC4163hQ {
    public C29826y(C3917dL c3917dL, NT nt) {
        super(c3917dL, nt);
    }

    private C4161hO A00(Runnable runnable) {
        return new C4161hO(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC4163hQ
    public final AbstractC3370Mo A0I() {
        C4218iS successfullyLoadedAdapter = (C4218iS) this.A01;
        if (successfullyLoadedAdapter != null) {
            return successfullyLoadedAdapter.A09();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC4163hQ
    public final void A0P() {
        C4218iS interstitialAdapter = (C4218iS) this.A01;
        interstitialAdapter.A0B();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC4163hQ
    public final void A0R(MP mp, TE te, TC tc, NU nu) {
        C4218iS c4218iS = (C4218iS) mp;
        C4162hP c4162hP = new C4162hP(this, nu, c4218iS);
        A0H().postDelayed(c4162hP, te.A05().A05());
        EnumSet<CacheFlag> enumSet = this.A08.A0B;
        if (enumSet == null) {
            enumSet = CacheFlag.ALL;
        }
        c4218iS.A0A(this.A0B, A00(c4162hP), nu, enumSet, this.A08.A04, this.A08.A05, this.A08.A02);
    }
}
