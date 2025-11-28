package com.bytedance.sdk.component.adexpress.bh;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* loaded from: classes3.dex */
public class ckl extends FrameLayout {
    private Context fxn;
    private jz gff;
    private AnimatorSet hm;
    private ImageView kg;
    private boolean rb;

    public ckl(@NonNull Context context) {
        super(context);
        this.rb = true;
        this.fxn = context;
        this.hm = new AnimatorSet();
        gff();
        hm();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.bh.ckl.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ckl.this.kg.getLayoutParams();
                layoutParams.topMargin = (int) ((ckl.this.gff.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.hm.sg.fxn(ckl.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int) ((ckl.this.gff.getMeasuredWidth() / 2.0f) - com.bytedance.sdk.component.adexpress.hm.sg.fxn(ckl.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int) (((-ckl.this.gff.getMeasuredHeight()) / 2.0f) + com.bytedance.sdk.component.adexpress.hm.sg.fxn(ckl.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-ckl.this.gff.getMeasuredWidth()) / 2.0f) + com.bytedance.sdk.component.adexpress.hm.sg.fxn(ckl.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                ckl.this.kg.setLayoutParams(layoutParams);
            }
        });
    }

    private void hm() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.kg, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.bh.ckl.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (ckl.this.rb) {
                    ckl.this.gff.fxn();
                }
                ckl.this.rb = !r2.rb;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(ckl.this.kg, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat2.start();
                ckl.this.kg.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.kg, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(800L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.hm.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    private void gff() {
        this.gff = new jz(this.fxn);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.fxn, 40.0f), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.fxn, 40.0f));
        layoutParams.gravity = 8388627;
        addView(this.gff, layoutParams);
        this.kg = new ImageView(this.fxn);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.fxn, 62.0f), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.fxn, 62.0f));
        layoutParams2.gravity = 16;
        this.kg.setImageResource(com.bytedance.sdk.component.utils.jz.hm(this.fxn, "tt_splash_hand"));
        addView(this.kg, layoutParams2);
    }

    public void kg() {
        AnimatorSet animatorSet = this.hm;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        jz jzVar = this.gff;
        if (jzVar != null) {
            jzVar.kg();
        }
        ImageView imageView = this.kg;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public void fxn() {
        this.hm.start();
    }
}
