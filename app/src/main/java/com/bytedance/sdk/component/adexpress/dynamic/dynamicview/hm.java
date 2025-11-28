package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public class hm extends bh {
    private int dx;
    ObjectAnimator fxn;
    ObjectAnimator kg;
    private Runnable ums;

    public hm(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        this.dx = 0;
        this.ums = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.hm.1
            @Override // java.lang.Runnable
            public void run() {
                hm.this.fxn();
            }
        };
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ij
    public void kg() {
        removeCallbacks(this.ums);
        ObjectAnimator objectAnimator = this.fxn;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.fxn.cancel();
        }
        ObjectAnimator objectAnimator2 = this.kg;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.kg.cancel();
        }
        super.kg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (this.tw - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.ums, 2500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn() {
        final View childAt = getChildAt(this.dx);
        final View childAt2 = getChildAt((this.dx + 1) % getChildCount());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(childAt, "translationY", 0.0f, (-(this.tw + getChildAt(this.dx).getHeight())) / 2);
        this.fxn = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.fxn.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.hm.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(childAt2, "translationY", (this.tw + childAt2.getHeight()) / 2, 0.0f);
        this.kg = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        this.kg.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.hm.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt2.setVisibility(0);
            }
        });
        this.fxn.setDuration(500L);
        this.kg.setDuration(500L);
        this.fxn.start();
        this.kg.start();
        int i = this.dx + 1;
        this.dx = i;
        this.dx = i % getChildCount();
        postDelayed(this.ums, 2000L);
    }
}
