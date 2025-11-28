package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public class ci extends bh {
    private int dx;
    ObjectAnimator fxn;
    private Runnable iwp;
    ObjectAnimator kg;
    private boolean ums;

    public ci(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        this.dx = 0;
        this.ums = false;
        this.iwp = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ci.1
            @Override // java.lang.Runnable
            public void run() {
                ci.this.fxn();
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
        int i = this.dx;
        if (i == 0) {
            this.ums = false;
        }
        boolean z = i + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.dx + 1)).getChildCount() <= 0;
        if (this.rlu.hie().rb().fxn() || !z) {
            View childAt3 = z ? getChildAt((this.dx + 2) % getChildCount()) : getChildAt((this.dx + 1) % getChildCount());
            this.fxn = ObjectAnimator.ofFloat(childAt2, "translationY", 0.0f, (-(this.tw + getChildAt(this.dx).getHeight())) / 2);
            if (z) {
                this.dx++;
            }
            childAt = childAt3;
        } else {
            this.ums = true;
            childAt = getChildAt(this.dx - 1);
            this.fxn = ObjectAnimator.ofFloat(childAt2, "translationY", 0.0f, (this.tw + getChildAt(this.dx).getHeight()) / 2);
        }
        this.fxn.setInterpolator(new LinearInterpolator());
        this.fxn.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ci.2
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
            this.kg = ObjectAnimator.ofFloat(childAt, "translationY", (-(this.tw + childAt.getHeight())) / 2, 0.0f);
        } else {
            this.kg = ObjectAnimator.ofFloat(childAt, "translationY", (this.tw + childAt.getHeight()) / 2, 0.0f);
        }
        this.kg.setInterpolator(new LinearInterpolator());
        this.kg.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ci.3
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
            int i2 = this.dx + 1;
            this.dx = i2;
            this.dx = i2 % getChildCount();
        }
        postDelayed(this.iwp, 3000L);
    }
}
