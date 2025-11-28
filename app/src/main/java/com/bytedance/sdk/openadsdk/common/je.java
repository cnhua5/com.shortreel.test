package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.ckl;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class je {
    private final jz bh;
    ckl fxn;
    private com.bytedance.sdk.openadsdk.core.bh.bh hie;
    private TextView jq;
    TTAdDislikeToast kg;
    private boolean mvp;
    private final RelativeLayout rb;

    /* renamed from: sg, reason: collision with root package name */
    private final Context f20071sg;
    private ImageView tw;
    final AtomicBoolean gff = new AtomicBoolean(false);
    final AtomicBoolean hm = new AtomicBoolean(false);
    private final int dgx = wc.kg(com.bytedance.sdk.openadsdk.core.rmu.fxn(), 44.0f);

    public je(Context context, RelativeLayout relativeLayout, jz jzVar) {
        this.f20071sg = context;
        this.rb = relativeLayout;
        this.bh = jzVar;
        rb();
    }

    private void bh() {
        try {
            if (this.fxn == null) {
                ckl cklVar = new ckl(this.f20071sg, this.bh);
                this.fxn = cklVar;
                cklVar.setDislikeSource("landing_page");
                this.fxn.setCallback(new ckl.fxn() { // from class: com.bytedance.sdk.openadsdk.common.je.6
                    @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                    public void fxn(View view) {
                        je.this.gff.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                    public void kg(View view) {
                        je.this.gff.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                    public void fxn(FilterWord filterWord) {
                        if (je.this.hm.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        je.this.hm.set(true);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) this.rb.getRootView().findViewById(R.id.content);
            frameLayout.addView(this.fxn);
            if (this.kg == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.f20071sg);
                this.kg = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTTitleNewStyleManager", th);
        }
    }

    private void rb() {
        this.tw = (ImageView) this.rb.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.gaw);
        this.jq = (TextView) this.rb.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.vts);
        ImageView imageView = (ImageView) this.rb.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.afz);
        this.hie = (com.bytedance.sdk.openadsdk.core.bh.bh) this.rb.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.rns);
        jz jzVar = this.bh;
        if (jzVar != null) {
            this.jq.setText(TextUtils.isEmpty(jzVar.ta()) ? com.bytedance.sdk.component.utils.jz.fxn(this.f20071sg, "tt_web_title_default") : this.bh.ta());
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.je.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                je.this.hm();
            }
        });
    }

    private void sg() {
        this.kg.show(TTAdDislikeToast.getDislikeTip());
    }

    public ImageView gff() {
        return this.tw;
    }

    public void hm() {
        if (this.hm.get()) {
            sg();
            return;
        }
        if (this.fxn == null) {
            bh();
        }
        ckl cklVar = this.fxn;
        if (cklVar != null) {
            cklVar.fxn();
        }
    }

    public void kg() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.rb.getLayoutParams();
            if (this.mvp || marginLayoutParams.topMargin != 0) {
                return;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, -this.dgx);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.je.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    je.this.rb.setLayoutParams(marginLayoutParams);
                }
            });
            valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.je.5
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    je.this.mvp = false;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    je.this.mvp = true;
                }
            });
            valueAnimatorOfInt.start();
        } catch (Throwable unused) {
        }
    }

    public void fxn(int i) {
        if (i == 100) {
            this.hie.setVisibility(8);
        } else {
            this.hie.setVisibility(0);
            this.hie.setProgress(i);
        }
    }

    public void fxn() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.rb.getLayoutParams();
            if (this.mvp) {
                return;
            }
            int i = marginLayoutParams.topMargin;
            int i2 = this.dgx;
            if (i == (-i2)) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-i2, 0);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.je.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        je.this.rb.setLayoutParams(marginLayoutParams);
                    }
                });
                valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.je.3
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        je.this.mvp = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        je.this.mvp = true;
                    }
                });
                valueAnimatorOfInt.start();
            }
        } catch (Throwable unused) {
        }
    }
}
