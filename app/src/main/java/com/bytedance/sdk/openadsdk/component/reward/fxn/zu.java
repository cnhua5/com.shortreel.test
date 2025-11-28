package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public class zu {
    private com.bytedance.sdk.openadsdk.core.widget.sg bh;
    com.bytedance.sdk.openadsdk.core.widget.tw fxn;
    private final Context gff;
    private final int hm;
    private final jz kg;
    private final fxn rb;

    /* renamed from: sg */
    private AnimatorSet f20092sg;

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.zu$1 */
    public class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass1() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            com.bytedance.sdk.openadsdk.core.widget.tw twVar = zu.this.fxn;
            if (twVar != null) {
                twVar.setProgress(iIntValue);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.zu$2 */
    public class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass2() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            com.bytedance.sdk.openadsdk.core.widget.tw twVar = zu.this.fxn;
            if (twVar != null) {
                twVar.setProgress(iIntValue);
            }
        }
    }

    public zu(fxn fxnVar) {
        this.gff = fxnVar.kee;
        this.kg = fxnVar.kg;
        this.hm = fxnVar.fqt;
        this.rb = fxnVar;
    }

    public void fxn() {
        try {
            if (ggo.gff(this.kg)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.widget.sg sgVar = new com.bytedance.sdk.openadsdk.core.widget.sg(this.gff);
            this.bh = sgVar;
            this.fxn = sgVar.getLoadingProgressBar();
            com.bytedance.sdk.openadsdk.core.bh.tw downloadButton = this.bh.getDownloadButton();
            if (downloadButton != null) {
                downloadButton.setOnClickListener(this.rb.ggo.rb());
            }
            this.bh.fxn(this.kg, this.hm);
        } catch (Throwable unused) {
        }
    }

    public void gff() {
        AnimatorSet animatorSet = this.f20092sg;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public View hm() {
        return this.bh;
    }

    public void kg() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, 80);
        valueAnimatorOfInt.setDuration(2000L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.zu.1
            public AnonymousClass1() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.tw twVar = zu.this.fxn;
                if (twVar != null) {
                    twVar.setProgress(iIntValue);
                }
            }
        });
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(81, 99);
        valueAnimatorOfInt2.setDuration(3000L);
        valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.zu.2
            public AnonymousClass2() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.tw twVar = zu.this.fxn;
                if (twVar != null) {
                    twVar.setProgress(iIntValue);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f20092sg = animatorSet;
        animatorSet.play(valueAnimatorOfInt).before(valueAnimatorOfInt2);
        this.f20092sg.start();
    }
}
