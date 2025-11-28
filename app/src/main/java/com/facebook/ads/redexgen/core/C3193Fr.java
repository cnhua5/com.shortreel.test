package com.facebook.ads.redexgen.core;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;

/* renamed from: com.facebook.ads.redexgen.X.Fr, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3193Fr extends AbstractRunnableC3604Vt {
    public final /* synthetic */ InterfaceC3867cW A00;
    public final /* synthetic */ C3868cX A01;

    public C3193Fr(C3868cX c3868cX, InterfaceC3867cW interfaceC3867cW) {
        this.A01 = c3868cX;
        this.A00 = interfaceC3867cW;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setAnimationListener(new C3194Fs(this));
        this.A01.startAnimation(alphaAnimation);
    }
}
