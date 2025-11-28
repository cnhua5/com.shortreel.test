package com.facebook.ads.redexgen.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: com.facebook.ads.redexgen.X.dp */
/* loaded from: assets/audience_network.dex */
public class C3946dp extends AnimatorListenerAdapter {
    public final /* synthetic */ C28782y A00;

    public C3946dp(C28782y c28782y) {
        this.A00 = c28782y;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.A00.A00.A04.postDelayed(new D5(this), 2000L);
    }
}
