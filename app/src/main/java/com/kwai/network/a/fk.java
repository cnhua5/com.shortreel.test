package com.kwai.network.a;

import android.animation.Animator;

/* loaded from: classes6.dex */
public interface fk extends Animator.AnimatorListener {
    @Override // android.animation.Animator.AnimatorListener
    default void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    default void onAnimationRepeat(Animator animator) {
    }
}
