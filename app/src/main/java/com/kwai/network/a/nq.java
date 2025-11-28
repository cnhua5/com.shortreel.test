package com.kwai.network.a;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes6.dex */
public class nq extends yo {
    public final /* synthetic */ t1 a;
    public final /* synthetic */ sp b;
    public final /* synthetic */ View c;

    public nq(oq oqVar, t1 t1Var, sp spVar, View view) {
        this.a = t1Var;
        this.b = spVar;
        this.c = view;
    }

    @Override // com.kwai.network.a.yo, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (animator != null) {
            animator.removeAllListeners();
        }
        if (2 == this.a.c) {
            this.b.a(4);
            this.c.setTranslationX(0.0f);
        }
    }

    @Override // com.kwai.network.a.yo, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (1 == this.a.c) {
            this.b.a(0);
        }
    }
}
