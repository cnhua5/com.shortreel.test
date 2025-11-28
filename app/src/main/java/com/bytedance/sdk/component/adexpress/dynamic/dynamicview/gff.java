package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public class gff extends bh {
    private int dx;
    ObjectAnimator fxn;
    private Runnable iwp;
    ObjectAnimator kg;
    private boolean ums;

    public gff(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        this.dx = 0;
        this.ums = false;
        this.iwp = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.gff.1
            @Override // java.lang.Runnable
            public void run() {
                gff.this.fxn();
            }
        };
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ij
    public void kg() {
        removeCallbacks(this.iwp);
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
        postDelayed(this.iwp, 2500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn() {
        final View childAt;
        final View childAt2 = getChildAt(this.dx);
        if (childAt2 == null) {
            return;
        }
        int i = this.dx;
        if (i == 0) {
            this.ums = false;
        }
        if (i + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.dx + 1)).getChildCount() <= 0) {
            this.ums = true;
            childAt = getChildAt(this.dx - 1);
            this.fxn = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (this.f19960sg + getChildAt(this.dx).getWidth()) / 2);
        } else {
            childAt = getChildAt(this.dx + 1);
            this.fxn = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (-(this.f19960sg + getChildAt(this.dx).getWidth())) / 2);
        }
        if (childAt == null) {
            return;
        }
        this.fxn.setInterpolator(new LinearInterpolator());
        this.fxn.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.gff.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt2.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        if (this.ums) {
            this.kg = ObjectAnimator.ofFloat(childAt, "translationX", (-(this.f19960sg + childAt.getWidth())) / 2, 0.0f);
        } else {
            this.kg = ObjectAnimator.ofFloat(childAt, "translationX", (this.f19960sg + childAt.getWidth()) / 2, 0.0f);
        }
        this.kg.setInterpolator(new LinearInterpolator());
        this.kg.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.gff.3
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
                childAt.setVisibility(0);
            }
        });
        this.fxn.setDuration(500L);
        this.kg.setDuration(500L);
        this.fxn.start();
        this.kg.start();
        if (this.ums) {
            this.dx--;
        } else {
            this.dx++;
        }
        postDelayed(this.iwp, 2000L);
    }
}
