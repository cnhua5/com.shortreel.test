package com.thinkup.basead.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.thinkup.basead.o0.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.oo;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public abstract class BaseShakeView extends LinearLayout {
    protected ImageView m;
    protected String m0;
    protected int mm;
    protected o mn;
    protected Bitmap mo;
    ValueAnimator n;
    private int n0;
    private mo no;
    protected ImageView o;
    protected int o0;
    protected String om;
    protected String on;
    protected String oo;

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$1 */
    public class AnonymousClass1 extends mo {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.o0.mo
        public final boolean o() {
            o oVar;
            if (BaseShakeView.this.hasWindowFocus() && BaseShakeView.this.isShown() && (oVar = BaseShakeView.this.mn) != null) {
                return oVar.o();
            }
            return false;
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$10 */
    public class AnonymousClass10 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass10() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseShakeView.this.o.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$11 */
    public class AnonymousClass11 extends AnimatorListenerAdapter {
        public AnonymousClass11() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            BaseShakeView.o(BaseShakeView.this);
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$12 */
    public class AnonymousClass12 implements Interpolator {
        public AnonymousClass12() {
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            if (BaseShakeView.this.n0 % 3 == 2) {
                return 0.0f;
            }
            return f;
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$13 */
    public class AnonymousClass13 implements Runnable {
        public AnonymousClass13() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseShakeView.this.o.setPivotX((int) (BaseShakeView.this.o.getWidth() * 0.5d));
            BaseShakeView.this.o.setPivotY((int) (BaseShakeView.this.o.getHeight() * 0.5d));
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$14 */
    public class AnonymousClass14 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass14() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseShakeView.this.o.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$2 */
    public class AnonymousClass2 extends AnimatorListenerAdapter {
        public AnonymousClass2() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            BaseShakeView.o(BaseShakeView.this);
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$3 */
    public class AnonymousClass3 implements Interpolator {
        public AnonymousClass3() {
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            if ((BaseShakeView.this.n0 / 2) % 3 == 0) {
                return 0.0f;
            }
            return f;
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImageView imageView = BaseShakeView.this.o;
            if (imageView == null || imageView.getWidth() <= 0 || BaseShakeView.this.o.getHeight() <= 0) {
                return;
            }
            BaseShakeView.this.o.setPivotX((int) (BaseShakeView.this.o.getWidth() * 0.8d));
            BaseShakeView.this.o.setPivotY((int) (BaseShakeView.this.o.getHeight() * 0.8d));
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$5 */
    public class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int iMin;
            try {
                iMin = Math.min(BaseShakeView.this.getResources().getDisplayMetrics().widthPixels, BaseShakeView.this.getResources().getDisplayMetrics().heightPixels) / 2;
            } catch (Throwable unused) {
                iMin = 0;
            }
            BaseShakeView baseShakeView = BaseShakeView.this;
            baseShakeView.mo = com.thinkup.core.common.res.m.o(baseShakeView.getContext()).m(new oo(3, BaseShakeView.this.oo), iMin, iMin);
            BaseShakeView.this.o0();
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$6 */
    public class AnonymousClass6 implements Runnable {
        public AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            BaseShakeView baseShakeView = BaseShakeView.this;
            ImageView imageView = baseShakeView.o;
            if (imageView != null) {
                Bitmap bitmap = baseShakeView.mo;
                if (bitmap != null) {
                    imageView.setImageBitmap(bitmap);
                } else {
                    imageView.setImageResource(o0o.o(baseShakeView.getContext(), "myoffer_shake_icon", mn.n));
                }
            }
            BaseShakeView baseShakeView2 = BaseShakeView.this;
            ImageView imageView2 = baseShakeView2.m;
            if (imageView2 != null) {
                Bitmap bitmap2 = baseShakeView2.mo;
                if (bitmap2 != null) {
                    imageView2.setImageBitmap(bitmap2);
                } else {
                    imageView2.setImageResource(o0o.o(baseShakeView2.getContext(), "myoffer_shake_icon", mn.n));
                }
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$7 */
    public class AnonymousClass7 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass7() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseShakeView.this.o.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$8 */
    public class AnonymousClass8 extends AnimatorListenerAdapter {
        public AnonymousClass8() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            BaseShakeView.o(BaseShakeView.this);
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseShakeView$9 */
    public class AnonymousClass9 implements Interpolator {
        public AnonymousClass9() {
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            if (BaseShakeView.this.n0 % 3 == 2) {
                return 0.0f;
            }
            return f;
        }
    }

    public interface o {
        boolean o();
    }

    public BaseShakeView(Context context) {
        super(context);
        this.n0 = 0;
        this.no = new mo() { // from class: com.thinkup.basead.ui.BaseShakeView.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.o0.mo
            public final boolean o() {
                o oVar;
                if (BaseShakeView.this.hasWindowFocus() && BaseShakeView.this.isShown() && (oVar = BaseShakeView.this.mn) != null) {
                    return oVar.o();
                }
                return false;
            }
        };
        o();
    }

    public static /* synthetic */ int o(BaseShakeView baseShakeView) {
        int i = baseShakeView.n0;
        baseShakeView.n0 = i + 1;
        return i;
    }

    public void o0() {
        o0n.m().m(new Runnable() { // from class: com.thinkup.basead.ui.BaseShakeView.6
            public AnonymousClass6() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseShakeView baseShakeView = BaseShakeView.this;
                ImageView imageView = baseShakeView.o;
                if (imageView != null) {
                    Bitmap bitmap = baseShakeView.mo;
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    } else {
                        imageView.setImageResource(o0o.o(baseShakeView.getContext(), "myoffer_shake_icon", mn.n));
                    }
                }
                BaseShakeView baseShakeView2 = BaseShakeView.this;
                ImageView imageView2 = baseShakeView2.m;
                if (imageView2 != null) {
                    Bitmap bitmap2 = baseShakeView2.mo;
                    if (bitmap2 != null) {
                        imageView2.setImageBitmap(bitmap2);
                    } else {
                        imageView2.setImageResource(o0o.o(baseShakeView2.getContext(), "myoffer_shake_icon", mn.n));
                    }
                }
            }
        });
    }

    public abstract void o();

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        startShakeIconAnimation();
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        n();
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            m();
        } else {
            n();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            m();
        } else {
            n();
        }
    }

    public void setOnShakeListener(o oVar, oon oonVar) {
        this.no.o(oonVar);
        this.mn = oVar;
    }

    public void setShakeSetting(oon oonVar, int i) {
        if (oonVar != null) {
            this.o0 = oonVar.oo();
            this.oo = oonVar.om();
            this.om = oonVar.on();
            this.on = oonVar.m0();
            this.m0 = oonVar.mo();
            this.mm = i;
            if (TextUtils.isEmpty(this.oo)) {
                o0();
            } else {
                com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.basead.ui.BaseShakeView.5
                    public AnonymousClass5() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iMin;
                        try {
                            iMin = Math.min(BaseShakeView.this.getResources().getDisplayMetrics().widthPixels, BaseShakeView.this.getResources().getDisplayMetrics().heightPixels) / 2;
                        } catch (Throwable unused) {
                            iMin = 0;
                        }
                        BaseShakeView baseShakeView = BaseShakeView.this;
                        baseShakeView.mo = com.thinkup.core.common.res.m.o(baseShakeView.getContext()).m(new oo(3, BaseShakeView.this.oo), iMin, iMin);
                        BaseShakeView.this.o0();
                    }
                }, 2);
            }
        }
    }

    public void startShakeIconAnimation() {
        ValueAnimator valueAnimatorOfFloat;
        if (this.o != null) {
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = this.o0;
            if (i == 1) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -25.0f, 0.0f, 25.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(500L);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.addUpdateListener(new AnonymousClass10());
                valueAnimatorOfFloat.addListener(new AnonymousClass11());
                valueAnimatorOfFloat.setInterpolator(new AnonymousClass12());
                this.o.post(new AnonymousClass13());
            } else if (i != 2) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(-10.0f, 10.0f);
                valueAnimatorOfFloat.setDuration(150L);
                valueAnimatorOfFloat.setRepeatMode(2);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.addUpdateListener(new AnonymousClass14());
                valueAnimatorOfFloat.addListener(new AnonymousClass2());
                valueAnimatorOfFloat.setInterpolator(new AnonymousClass3());
                this.o.post(new AnonymousClass4());
            } else {
                int iO = o0o.o(getContext(), 8.0f);
                float f = iO;
                float f2 = -iO;
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f, f2, f, f2, iO / 2, r6 / 2, iO / 4, r6 / 4, 0.0f);
                valueAnimatorOfFloat.setDuration(1000L);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.addUpdateListener(new AnonymousClass7());
                valueAnimatorOfFloat.addListener(new AnonymousClass8());
                valueAnimatorOfFloat.setInterpolator(new AnonymousClass9());
            }
            this.n = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }

    private ValueAnimator o(int i) {
        if (i == 1) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -25.0f, 0.0f, 25.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.addUpdateListener(new AnonymousClass10());
            valueAnimatorOfFloat.addListener(new AnonymousClass11());
            valueAnimatorOfFloat.setInterpolator(new AnonymousClass12());
            this.o.post(new AnonymousClass13());
            return valueAnimatorOfFloat;
        }
        if (i != 2) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(-10.0f, 10.0f);
            valueAnimatorOfFloat2.setDuration(150L);
            valueAnimatorOfFloat2.setRepeatMode(2);
            valueAnimatorOfFloat2.setRepeatCount(-1);
            valueAnimatorOfFloat2.addUpdateListener(new AnonymousClass14());
            valueAnimatorOfFloat2.addListener(new AnonymousClass2());
            valueAnimatorOfFloat2.setInterpolator(new AnonymousClass3());
            this.o.post(new AnonymousClass4());
            return valueAnimatorOfFloat2;
        }
        int iO = o0o.o(getContext(), 8.0f);
        float f = iO;
        float f2 = -iO;
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, f, f2, f, f2, iO / 2, r5 / 2, iO / 4, r5 / 4, 0.0f);
        valueAnimatorOfFloat3.setDuration(1000L);
        valueAnimatorOfFloat3.setRepeatCount(-1);
        valueAnimatorOfFloat3.addUpdateListener(new AnonymousClass7());
        valueAnimatorOfFloat3.addListener(new AnonymousClass8());
        valueAnimatorOfFloat3.setInterpolator(new AnonymousClass9());
        return valueAnimatorOfFloat3;
    }

    public void m() {
        com.thinkup.core.express.n.o.o().o(this.no);
    }

    public void n() {
        com.thinkup.core.express.n.o.o().m(this.no);
    }

    public BaseShakeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n0 = 0;
        this.no = new mo() { // from class: com.thinkup.basead.ui.BaseShakeView.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.o0.mo
            public final boolean o() {
                o oVar;
                if (BaseShakeView.this.hasWindowFocus() && BaseShakeView.this.isShown() && (oVar = BaseShakeView.this.mn) != null) {
                    return oVar.o();
                }
                return false;
            }
        };
        o();
    }

    public BaseShakeView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n0 = 0;
        this.no = new mo() { // from class: com.thinkup.basead.ui.BaseShakeView.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.o0.mo
            public final boolean o() {
                o oVar;
                if (BaseShakeView.this.hasWindowFocus() && BaseShakeView.this.isShown() && (oVar = BaseShakeView.this.mn) != null) {
                    return oVar.o();
                }
                return false;
            }
        };
        o();
    }

    @RequiresApi(api = 21)
    public BaseShakeView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.n0 = 0;
        this.no = new mo() { // from class: com.thinkup.basead.ui.BaseShakeView.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.o0.mo
            public final boolean o() {
                o oVar;
                if (BaseShakeView.this.hasWindowFocus() && BaseShakeView.this.isShown() && (oVar = BaseShakeView.this.mn) != null) {
                    return oVar.o();
                }
                return false;
            }
        };
        o();
    }
}
