package com.bytedance.sdk.component.adexpress.bh;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* loaded from: classes3.dex */
public class xdg extends FrameLayout {
    private TextView bh;
    private Context fxn;
    private jz gff;
    private AnimatorSet hm;
    private ImageView kg;
    private boolean rb;

    public xdg(@NonNull Context context) {
        super(context);
        this.rb = true;
        this.fxn = context;
        this.hm = new AnimatorSet();
        gff();
        hm();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.bh.xdg.1
            @Override // java.lang.Runnable
            public void run() {
                int iFxn = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(xdg.this.fxn, 50.0f);
                int iFxn2 = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(xdg.this.fxn, 50.0f);
                if (xdg.this.gff.getMeasuredHeight() > 0) {
                    iFxn = xdg.this.gff.getMeasuredHeight();
                }
                if (xdg.this.gff.getMeasuredWidth() > 0) {
                    iFxn2 = xdg.this.gff.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xdg.this.kg.getLayoutParams();
                layoutParams.topMargin = ((int) ((iFxn / 2.0f) - com.bytedance.sdk.component.adexpress.hm.sg.fxn(xdg.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(xdg.this.fxn, 40.0f));
                layoutParams.leftMargin = ((int) ((iFxn2 / 2.0f) - com.bytedance.sdk.component.adexpress.hm.sg.fxn(xdg.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(xdg.this.fxn, 20.0f));
                layoutParams.bottomMargin = (int) (((-iFxn) / 2.0f) + com.bytedance.sdk.component.adexpress.hm.sg.fxn(xdg.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-iFxn2) / 2.0f) + com.bytedance.sdk.component.adexpress.hm.sg.fxn(xdg.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                xdg.this.kg.setLayoutParams(layoutParams);
            }
        });
    }

    public void setGuideText(String str) {
        this.bh.setVisibility(0);
        this.bh.setText(str);
    }

    public void setGuideTextColor(int i) {
        this.bh.setTextColor(i);
    }

    private void gff() {
        this.gff = new jz(this.fxn);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.fxn, 50.0f), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.fxn, 50.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.fxn, 40.0f);
        int iFxn = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.fxn, 20.0f);
        layoutParams.leftMargin = iFxn;
        layoutParams.setMarginStart(iFxn);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.gff, layoutParams);
        this.kg = new ImageView(this.fxn);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.fxn, 78.0f), (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.fxn, 78.0f));
        this.kg.setImageResource(com.bytedance.sdk.component.utils.jz.hm(this.fxn, "tt_splash_hand"));
        addView(this.kg, layoutParams2);
        TextView textView = new TextView(this.fxn);
        this.bh = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.fxn, 10.0f);
        addView(this.bh, layoutParams3);
        this.bh.setVisibility(8);
    }

    private void hm() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.kg, "scaleX", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.bh.xdg.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (xdg.this.rb) {
                    xdg.this.gff.fxn();
                }
                xdg.this.rb = !r2.rb;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(xdg.this.kg, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                xdg.this.kg.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.kg, "scaleY", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(600L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.hm.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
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
