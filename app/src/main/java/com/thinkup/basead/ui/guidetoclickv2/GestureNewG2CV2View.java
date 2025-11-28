package com.thinkup.basead.ui.guidetoclickv2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.basead.ui.guidetoclickv2.o;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class GestureNewG2CV2View extends BaseG2CV2View {
    int m0;
    ViewGroup mm;
    o0 mn;
    int mo;
    private boolean n0;
    private float nm;
    private int nn;
    private float no;
    ImageView o0;
    private final int o00;
    private final int o0m;
    private final int o0n;
    private final int o0o;
    TextView om;
    AnimatorSet on;
    ImageView oo;
    private final int oo0;
    private int oom;
    private final int ooo;

    public GestureNewG2CV2View(Context context) {
        super(context);
        this.n0 = false;
        this.o00 = 80;
        this.o0o = 110;
        this.o0m = -1;
        this.o0n = 10;
        this.oo0 = 11;
        this.ooo = 12;
        this.oom = -1;
    }

    private void o0() {
        if (this.on == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.o0, "translationX", this.m0, -r1);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(2);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.o0, "translationY", 0.0f, (-this.mo) / 2, 0.0f);
            objectAnimatorOfFloat2.setDuration(1000L);
            objectAnimatorOfFloat2.setRepeatCount(-1);
            objectAnimatorOfFloat2.setRepeatMode(2);
            AnimatorSet animatorSet = new AnimatorSet();
            this.on = animatorSet;
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            this.on.start();
        }
    }

    private o0 om() {
        for (ViewParent parent = getParent(); parent.getParent() != null; parent = parent.getParent()) {
            if (parent instanceof o0) {
                return (o0) parent;
            }
        }
        return null;
    }

    private void oo() {
        AnimatorSet animatorSet = this.on;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.on = null;
        }
        if (this.on == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.o0, "translationX", this.m0, -r1);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(2);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.o0, "translationY", 0.0f, (-this.mo) / 2, 0.0f);
            objectAnimatorOfFloat2.setDuration(1000L);
            objectAnimatorOfFloat2.setRepeatCount(-1);
            objectAnimatorOfFloat2.setRepeatMode(2);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.on = animatorSet2;
            animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            this.on.start();
        }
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
        this.mn = o0Var;
        if (o0Var != null) {
            o0Var.setCallback(new n() { // from class: com.thinkup.basead.ui.guidetoclickv2.GestureNewG2CV2View.1
                @Override // com.thinkup.basead.ui.guidetoclickv2.n
                public final boolean o(MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        GestureNewG2CV2View.this.no = motionEvent.getX();
                        return true;
                    }
                    if (action == 1) {
                        if (GestureNewG2CV2View.this.nm <= GestureNewG2CV2View.this.nn) {
                            return false;
                        }
                        m.o oVar = GestureNewG2CV2View.this.n;
                        if (oVar != null) {
                            oVar.o(11, 46);
                        }
                        return true;
                    }
                    if (action != 2) {
                        return false;
                    }
                    GestureNewG2CV2View.m(GestureNewG2CV2View.this, Math.abs(motionEvent.getX() - GestureNewG2CV2View.this.no));
                    GestureNewG2CV2View.this.no = motionEvent.getX();
                    return false;
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o0 o0Var = this.mn;
        if (o0Var != null) {
            o0Var.setCallback(null);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getMeasuredWidth() < o0o.o(getContext(), o.C0510o.m)) {
            n();
            return;
        }
        int measuredHeight = getMeasuredHeight();
        if (measuredHeight < o0o.o(getContext(), o.C0510o.m)) {
            n();
            return;
        }
        if (measuredHeight >= o0o.o(getContext(), o.C0510o.m) && measuredHeight < o0o.o(getContext(), 80.0f)) {
            if (this.oom == 12) {
                return;
            }
            this.oom = 12;
            this.m0 = o0o.o(getContext(), 18.0f);
            this.mo = o0o.o(getContext(), 6.0f);
            ImageView imageView = this.oo;
            if (imageView != null) {
                mon.o(imageView, o0o.o(getContext(), 118.0f), o0o.o(getContext(), 21.0f));
            }
            ImageView imageView2 = this.o0;
            if (imageView2 != null) {
                mon.o(imageView2, o0o.o(getContext(), 18.0f), o0o.o(getContext(), 19.0f));
            }
            TextView textView = this.om;
            if (textView != null) {
                textView.setVisibility(8);
            }
            oo();
            return;
        }
        if (measuredHeight < o0o.o(getContext(), 80.0f) || measuredHeight > o0o.o(getContext(), 110.0f)) {
            if (this.oom == 10) {
                return;
            }
            this.oom = 10;
            TextView textView2 = this.om;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            oo();
            return;
        }
        if (this.oom == 11) {
            return;
        }
        this.oom = 11;
        this.m0 = o0o.o(getContext(), 22.0f);
        this.mo = o0o.o(getContext(), 6.0f);
        ImageView imageView3 = this.oo;
        if (imageView3 != null) {
            mon.o(imageView3, o0o.o(getContext(), 142.0f), o0o.o(getContext(), 24.0f));
        }
        ImageView imageView4 = this.o0;
        if (imageView4 != null) {
            mon.o(imageView4, o0o.o(getContext(), 22.0f), o0o.o(getContext(), 24.0f));
        }
        TextView textView3 = this.om;
        if (textView3 != null) {
            textView3.setVisibility(0);
            if (this.om.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.om.getLayoutParams();
                layoutParams.topMargin = o0o.o(getContext(), 2.0f);
                this.om.setLayoutParams(layoutParams);
            }
        }
        oo();
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        AnimatorSet animatorSet = this.on;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public static /* synthetic */ float m(GestureNewG2CV2View gestureNewG2CV2View, float f) {
        float f2 = gestureNewG2CV2View.nm + f;
        gestureNewG2CV2View.nm = f2;
        return f2;
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void m() {
        super.m();
        AnimatorSet animatorSet = this.on;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_g2c_v2_gesture_v2", "layout"), this);
        this.nn = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.o0 = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_slide_finger", "id"));
        this.oo = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_white_line", "id"));
        this.om = (TextView) findViewById(o0o.o(getContext(), "myoffer_g2c_slide_hint", "id"));
        this.mm = (ViewGroup) findViewById(o0o.o(getContext(), "myoffer_g2c_item_container", "id"));
        this.m0 = o0o.o(getContext(), 32.0f);
        this.mo = o0o.o(getContext(), 10.0f);
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o() {
        super.o();
        AnimatorSet animatorSet = this.on;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }
}
