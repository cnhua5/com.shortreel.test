package com.facebook.ads.redexgen.core;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.0K */
/* loaded from: assets/audience_network.dex */
public final class C0K extends C28110h {
    public C29505s A00;
    public List<C3884cn> A01;

    public C0K(C3917dL c3917dL) {
        super(c3917dL);
        this.A00 = new C29505s(this, 1, null, null, null);
    }

    public final void A20(C3990eX c3990eX) {
        if (this.A00 != null) {
            this.A00.A0c(c3990eX);
        }
    }

    public C29505s getCarouselCardBehaviorHelper() {
        return this.A00;
    }

    public void setCardsInfo(ArrayList arrayList) {
        this.A01 = arrayList;
        this.A00.A0d(this.A01);
    }
}
