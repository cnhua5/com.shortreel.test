package com.thinkup.basead.ui.animplayerview.viewpager;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.WrapRoundImageView;
import com.thinkup.basead.ui.animplayerview.n;
import com.thinkup.core.common.ooo.o0o;
import java.util.List;

/* loaded from: classes7.dex */
public class VpMainImgAnimatorView extends RelativeLayout implements n {
    private static final int m = 100;
    private static final int n = 1500;
    private static final String o = "VpMainImgView";
    private static final int o0 = 500;
    private static final int oo = 8;
    private CircleIndicatorView m0;
    private int mm;
    private float mn;
    private CircleIndicatorView mo;
    private float n0;
    private ObjectAnimator nm;
    private ObjectAnimator nn;
    private final Handler no;
    private AnimatorSet o00;
    private WrapRoundImageView om;
    private WrapRoundImageView on;

    /* renamed from: com.thinkup.basead.ui.animplayerview.viewpager.VpMainImgAnimatorView$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            VpMainImgAnimatorView.this.o0();
        }
    }

    public class o implements Animator.AnimatorListener {
        private final View m;

        public o(View view) {
            this.m = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            View view = this.m;
            if (view == null || view.getTranslationX() >= 0.0f) {
                return;
            }
            this.m.setTranslationX(VpMainImgAnimatorView.this.n0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public VpMainImgAnimatorView(Context context) {
        this(context, null);
    }

    private void o() {
        this.m0 = new CircleIndicatorView(getContext());
        this.mo = new CircleIndicatorView(getContext());
        int iO = o0o.o(getContext(), 8.0f);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iO, iO);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iO, iO);
        layoutParams2.leftMargin = o0o.o(getContext(), 4.0f);
        linearLayout.addView(this.m0, layoutParams);
        linearLayout.addView(this.mo, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(12);
        layoutParams3.addRule(14);
        layoutParams3.bottomMargin = o0o.o(getContext(), 3.0f);
        addView(linearLayout, layoutParams3);
        m();
    }

    @Override // com.thinkup.basead.ui.animplayerview.n
    public void addMainView(Bitmap bitmap, WrapRoundImageView... wrapRoundImageViewArr) {
        if (wrapRoundImageViewArr == null || bitmap == null || wrapRoundImageViewArr.length < 2) {
            return;
        }
        removeAllViews();
        this.om = wrapRoundImageViewArr[0];
        this.on = wrapRoundImageViewArr[1];
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        layoutParams2.addRule(13);
        this.om.setLayoutParams(layoutParams);
        this.on.setLayoutParams(layoutParams2);
        addView(this.om);
        addView(this.on);
        int i = getContext().getResources().getDisplayMetrics().widthPixels;
        int i2 = getContext().getResources().getDisplayMetrics().heightPixels;
        this.om.setBitmapAndResize(bitmap, i, i2);
        this.on.setBitmapAndResize(bitmap, i, i2);
        ViewGroup.LayoutParams layoutParams3 = this.om.getLayoutParams();
        this.mm = layoutParams3.width;
        int i3 = layoutParams3.height;
        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
        layoutParams4.width = this.mm;
        layoutParams4.height = i3;
        setLayoutParams(layoutParams4);
        float translationX = this.om.getTranslationX();
        this.mn = translationX;
        float f = translationX + this.mm;
        this.n0 = f;
        this.on.setTranslationX(f);
        this.m0 = new CircleIndicatorView(getContext());
        this.mo = new CircleIndicatorView(getContext());
        int iO = o0o.o(getContext(), 8.0f);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(iO, iO);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(iO, iO);
        layoutParams6.leftMargin = o0o.o(getContext(), 4.0f);
        linearLayout.addView(this.m0, layoutParams5);
        linearLayout.addView(this.mo, layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(12);
        layoutParams7.addRule(14);
        layoutParams7.bottomMargin = o0o.o(getContext(), 3.0f);
        addView(linearLayout, layoutParams7);
        m();
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void pause() {
        AnimatorSet animatorSet = this.o00;
        if (animatorSet != null) {
            animatorSet.pause();
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.n
    public void release() {
        stop();
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void resume() {
        AnimatorSet animatorSet = this.o00;
        if (animatorSet != null) {
            animatorSet.resume();
            return;
        }
        Handler handler = this.no;
        if (handler != null) {
            handler.removeMessages(100);
            this.no.sendEmptyMessageDelayed(100, 1500L);
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void setBitmapResources(List<Bitmap> list) {
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void start() {
        if (this.o00 != null) {
            resume();
            return;
        }
        Handler handler = this.no;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(100, 1500L);
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void stop() {
        Handler handler = this.no;
        if (handler != null) {
            handler.removeMessages(100);
        }
        ObjectAnimator objectAnimator = this.nm;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.nm = null;
        }
        ObjectAnimator objectAnimator2 = this.nn;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllListeners();
            this.nn = null;
        }
        AnimatorSet animatorSet = this.o00;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.o00.cancel();
            this.o00 = null;
        }
    }

    public VpMainImgAnimatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        WrapRoundImageView wrapRoundImageView;
        if (this.m0 == null || this.mo == null || (wrapRoundImageView = this.om) == null) {
            return;
        }
        if (wrapRoundImageView.getTranslationX() == this.mn) {
            this.m0.setSelectStatus(true);
            this.mo.setSelectStatus(false);
        } else {
            this.m0.setSelectStatus(false);
            this.mo.setSelectStatus(true);
        }
    }

    private void n() {
        WrapRoundImageView wrapRoundImageView = this.om;
        if (wrapRoundImageView == null || this.on == null) {
            return;
        }
        if (this.mm == 0) {
            wrapRoundImageView.post(new AnonymousClass2());
        } else {
            o0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0() {
        float[] fArrO = o(this.om);
        float[] fArrO2 = o(this.on);
        this.nm = o(this.nm, this.om, fArrO[0], fArrO[1]);
        this.nn = o(this.nn, this.on, fArrO2[0], fArrO2[1]);
        if (this.o00 == null) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.o00 = animatorSet;
            animatorSet.playTogether(this.nm, this.nn);
            this.o00.setDuration(500L);
            this.o00.setInterpolator(new AccelerateDecelerateInterpolator());
            this.o00.addListener(new Animator.AnimatorListener() { // from class: com.thinkup.basead.ui.animplayerview.viewpager.VpMainImgAnimatorView.3
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    VpMainImgAnimatorView.this.m();
                    if (VpMainImgAnimatorView.this.no != null) {
                        VpMainImgAnimatorView.this.no.removeMessages(100);
                        VpMainImgAnimatorView.this.no.sendEmptyMessageDelayed(100, 1500L);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            });
        }
        this.o00.start();
    }

    public VpMainImgAnimatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.no = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.basead.ui.animplayerview.viewpager.VpMainImgAnimatorView.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what == 100) {
                    VpMainImgAnimatorView.o(VpMainImgAnimatorView.this);
                }
            }
        };
    }

    private float[] o(View view) {
        float translationX = view.getTranslationX();
        float f = this.mn;
        if (translationX != f) {
            f = this.n0;
        }
        float translationX2 = view.getTranslationX();
        float f2 = this.mn;
        if (translationX2 == f2) {
            f2 = -this.n0;
        }
        return new float[]{f, f2};
    }

    private ObjectAnimator o(ObjectAnimator objectAnimator, View view, float f, float f2) {
        if (objectAnimator == null) {
            objectAnimator = new ObjectAnimator();
            objectAnimator.setPropertyName("translationX");
            objectAnimator.addListener(new o(view));
        }
        objectAnimator.setTarget(view);
        objectAnimator.setFloatValues(f, f2);
        return objectAnimator;
    }

    public static /* synthetic */ void o(VpMainImgAnimatorView vpMainImgAnimatorView) {
        WrapRoundImageView wrapRoundImageView = vpMainImgAnimatorView.om;
        if (wrapRoundImageView == null || vpMainImgAnimatorView.on == null) {
            return;
        }
        if (vpMainImgAnimatorView.mm == 0) {
            wrapRoundImageView.post(vpMainImgAnimatorView.new AnonymousClass2());
        } else {
            vpMainImgAnimatorView.o0();
        }
    }
}
