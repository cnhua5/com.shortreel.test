package com.facebook.ads.redexgen.core;

import android.view.animation.Animation;

/* renamed from: com.facebook.ads.redexgen.X.Fs */
/* loaded from: assets/audience_network.dex */
public class C3194Fs extends XO {
    public final /* synthetic */ C3193Fr A00;

    public C3194Fs(C3193Fr c3193Fr) {
        this.A00 = c3193Fr;
    }

    @Override // com.facebook.ads.redexgen.core.XO, android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        XP.A0F(this.A00.A01);
        this.A00.A00.ADh();
    }
}
