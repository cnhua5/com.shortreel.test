package com.thinkup.basead.ui.guidetoclickv2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class FullOrientationG2CV2View extends BaseG2CV2View {
    public static final int DEFAULT_SIZE = 120;
    RelativeLayout.LayoutParams m0;
    private float mm;
    private float mn;
    private int mo;
    private float n0;
    private int nm;
    private int nn;
    private float no;
    ValueAnimator o0;
    ImageView om;
    o0 on;
    ViewGroup oo;

    /* renamed from: com.thinkup.basead.ui.guidetoclickv2.FullOrientationG2CV2View$1, reason: invalid class name */
    public class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass1() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            if (FullOrientationG2CV2View.this.om != null) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = FullOrientationG2CV2View.this.mo % 4;
                if (i == 1) {
                    FullOrientationG2CV2View.this.om.setTranslationY(fFloatValue);
                    return;
                }
                if (i == 2) {
                    FullOrientationG2CV2View.this.om.setTranslationX(-fFloatValue);
                } else if (i != 3) {
                    FullOrientationG2CV2View.this.om.setTranslationY(-fFloatValue);
                } else {
                    FullOrientationG2CV2View.this.om.setTranslationX(fFloatValue);
                }
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.guidetoclickv2.FullOrientationG2CV2View$2, reason: invalid class name */
    public class AnonymousClass2 extends AnimatorListenerAdapter {
        public AnonymousClass2() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            FullOrientationG2CV2View.m(FullOrientationG2CV2View.this);
        }
    }

    public static class o {
        public static final int m = 502;
        public static final int n = 504;
        public static final int o = 501;
        public static final int o0 = 505;
        public static final int oo = 507;
    }

    public FullOrientationG2CV2View(Context context) {
        super(context);
        this.mo = 0;
        this.nn = o0o.o(getContext(), 120.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        o0 o0Var;
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        while (true) {
            if (parent.getParent() == null) {
                o0Var = null;
                break;
            } else {
                if (parent instanceof o0) {
                    o0Var = (o0) parent;
                    break;
                }
                parent = parent.getParent();
            }
        }
        this.on = o0Var;
        if (o0Var != null) {
            o0Var.setCallback(new n() { // from class: com.thinkup.basead.ui.guidetoclickv2.FullOrientationG2CV2View.3
                @Override // com.thinkup.basead.ui.guidetoclickv2.n
                public final boolean o(MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        FullOrientationG2CV2View.this.mm = motionEvent.getX();
                        FullOrientationG2CV2View.this.mn = motionEvent.getY();
                        return true;
                    }
                    if (action != 1) {
                        if (action == 2) {
                            float x = motionEvent.getX() - FullOrientationG2CV2View.this.mm;
                            float y = motionEvent.getY() - FullOrientationG2CV2View.this.mn;
                            FullOrientationG2CV2View.n(FullOrientationG2CV2View.this, Math.abs(x));
                            FullOrientationG2CV2View.o0(FullOrientationG2CV2View.this, Math.abs(y));
                            FullOrientationG2CV2View.this.mm = motionEvent.getX();
                            FullOrientationG2CV2View.this.mn = motionEvent.getY();
                            return false;
                        }
                        if (action != 3) {
                            return false;
                        }
                    }
                    if (FullOrientationG2CV2View.this.n0 + FullOrientationG2CV2View.this.no <= FullOrientationG2CV2View.this.nm) {
                        return false;
                    }
                    m.o oVar = FullOrientationG2CV2View.this.n;
                    if (oVar != null) {
                        oVar.o(11, 21);
                    }
                    return true;
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o0 o0Var = this.on;
        if (o0Var != null) {
            o0Var.setCallback(null);
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        ValueAnimator valueAnimator = this.o0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void setViewMode(int i) {
        int i2 = this.nn;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        this.m0 = layoutParams;
        if (i == 502 || i == 504 || i == 505) {
            layoutParams.addRule(13);
            return;
        }
        layoutParams.addRule(12);
        this.m0.addRule(14);
        this.m0.addRule(14);
        this.m0.setMargins(0, 0, 0, o0o.o(getContext(), 140.0f));
    }

    public void updateSize(int i) {
        int i2 = (int) (i * 0.72f);
        RelativeLayout.LayoutParams layoutParams = this.m0;
        layoutParams.width = -2;
        layoutParams.height = i2;
        this.oo.setBackgroundColor(0);
        View viewFindViewById = findViewById(o0o.o(getContext(), "myoffer_g2c_fullori_bg", "id"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i2, i2);
        layoutParams2.width = i2;
        layoutParams2.height = i2;
        layoutParams2.topMargin = 0;
        layoutParams2.addRule(15);
        viewFindViewById.setLayoutParams(layoutParams2);
        this.om = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_fullori_finger", "id"));
        float f = i2;
        float f2 = f * 0.5f;
        int i3 = (int) f2;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i3, i3);
        layoutParams3.topMargin = 0;
        layoutParams3.leftMargin = (int) ((f - f2) * 0.5f);
        layoutParams3.addRule(15);
        this.om.setLayoutParams(layoutParams3);
        TextView textView = (TextView) findViewById(o0o.o(getContext(), "myoffer_g2c_fullori_text", "id"));
        textView.setTextSize(2, 10.0f);
        textView.setText(o0o.o(getContext(), "myoffer_g2c_fuu_ori_hint_small", "string"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.width = -2;
        layoutParams4.topMargin = 0;
        layoutParams4.leftMargin = o0o.o(getContext(), 10.0f);
        layoutParams4.addRule(15);
        layoutParams4.addRule(1, viewFindViewById.getId());
        textView.setLayoutParams(layoutParams4);
        this.oo.setLayoutParams(this.m0);
    }

    public static /* synthetic */ int m(FullOrientationG2CV2View fullOrientationG2CV2View) {
        int i = fullOrientationG2CV2View.mo;
        fullOrientationG2CV2View.mo = i + 1;
        return i;
    }

    public static /* synthetic */ float n(FullOrientationG2CV2View fullOrientationG2CV2View, float f) {
        float f2 = fullOrientationG2CV2View.n0 + f;
        fullOrientationG2CV2View.n0 = f2;
        return f2;
    }

    public static /* synthetic */ float o0(FullOrientationG2CV2View fullOrientationG2CV2View, float f) {
        float f2 = fullOrientationG2CV2View.no + f;
        fullOrientationG2CV2View.no = f2;
        return f2;
    }

    private o0 oo() {
        for (ViewParent parent = getParent(); parent.getParent() != null; parent = parent.getParent()) {
            if (parent instanceof o0) {
                return (o0) parent;
            }
        }
        return null;
    }

    private void o0() {
        if (this.o0 == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, o0o.o(getContext(), 12.0f), 0.0f);
            this.o0 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(500L);
            this.o0.setRepeatCount(-1);
            this.o0.addUpdateListener(new AnonymousClass1());
            this.o0.addListener(new AnonymousClass2());
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void m() {
        super.m();
        ValueAnimator valueAnimator = this.o0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_g2c_v2_full_orientation", "layout"), this);
        this.nm = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        ViewGroup viewGroup = (ViewGroup) findViewById(o0o.o(getContext(), "myoffer_g2c_fullori_container", "id"));
        this.oo = viewGroup;
        RelativeLayout.LayoutParams layoutParams = this.m0;
        if (layoutParams != null) {
            viewGroup.setLayoutParams(layoutParams);
        }
        this.om = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_fullori_finger", "id"));
        if (this.o0 == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, o0o.o(getContext(), 12.0f), 0.0f);
            this.o0 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(500L);
            this.o0.setRepeatCount(-1);
            this.o0.addUpdateListener(new AnonymousClass1());
            this.o0.addListener(new AnonymousClass2());
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o() {
        super.o();
        ValueAnimator valueAnimator = this.o0;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
