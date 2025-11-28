package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Ko */
/* loaded from: assets/audience_network.dex */
public class C3319Ko extends AbstractRunnableC3604Vt {
    public final WeakReference<C3990eX> A00;

    public C3319Ko(C3990eX c3990eX) {
        this.A00 = new WeakReference<>(c3990eX);
    }

    public C3319Ko(WeakReference<C3990eX> weakReference) {
        this.A00 = weakReference;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        C3990eX viewabilityChecker = this.A00.get();
        if (viewabilityChecker != null) {
            viewabilityChecker.A0U();
        }
    }
}
