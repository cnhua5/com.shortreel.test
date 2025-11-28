package com.kwai.network.a;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes6.dex */
public class rq extends yo {
    public final /* synthetic */ h2 a;
    public final /* synthetic */ sp b;
    public final /* synthetic */ View c;

    public rq(sq sqVar, h2 h2Var, sp spVar, View view) {
        this.a = h2Var;
        this.b = spVar;
        this.c = view;
    }

    @Override // com.kwai.network.a.yo, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (animator != null) {
            animator.removeAllListeners();
        }
        if (this.a.e) {
            this.b.a(4);
            this.c.setAlpha(1.0f);
        }
    }

    @Override // com.kwai.network.a.yo, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (this.a.e) {
            return;
        }
        this.b.a(0);
    }
}
