package com.facebook.ads.redexgen.core;

import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.Da */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3124Da extends RelativeLayout implements InterfaceC3934dc {
    public E1 A00;

    public AbstractC3124Da(C3917dL c3917dL) {
        super(c3917dL);
    }

    public AbstractC3124Da(C3917dL c3917dL, AttributeSet attributeSet, int i) {
        super(c3917dL, attributeSet, i);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(params);
    }

    public void A07() {
    }

    public void A08() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3934dc
    public final void AAm(E1 e1) {
        this.A00 = e1;
        A07();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3934dc
    public final void AJk(E1 e1) {
        A08();
        this.A00 = null;
    }

    public E1 getVideoView() {
        return this.A00;
    }
}
