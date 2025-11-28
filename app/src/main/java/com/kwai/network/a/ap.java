package com.kwai.network.a;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes6.dex */
public final class ap extends yo {
    public final /* synthetic */ View a;
    public final /* synthetic */ float[] b;

    public ap(View view, float[] fArr) {
        this.a = view;
        this.b = fArr;
    }

    @Override // com.kwai.network.a.yo, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.a.setVisibility(this.b[0] != 0.0f ? 4 : 0);
    }
}
