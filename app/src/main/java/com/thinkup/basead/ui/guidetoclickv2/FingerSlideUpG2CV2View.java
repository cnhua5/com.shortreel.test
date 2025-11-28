package com.thinkup.basead.ui.guidetoclickv2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class FingerSlideUpG2CV2View extends BaseG2CV2View {
    private int m0;
    private ImageView mm;
    private ImageView mn;
    private int mo;
    private AnimatorSet n0;
    private ObjectAnimator nm;
    private ObjectAnimator no;
    float o0;
    int om;
    float on;
    float oo;

    public FingerSlideUpG2CV2View(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void m() {
        super.m();
        AnimatorSet animatorSet = this.n0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o(int i, int i2) {
        this.m0 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (i == 2) {
            LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_g2c_v2_finger_slide_up_s", "layout"), this);
            this.mo = o0o.o(getContext(), 44.0f);
            int i3 = this.om;
            if (i3 > 0) {
                setPadding(0, 0, 0, i3);
            }
        } else {
            LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_g2c_v2_finger_slide_up", "layout"), this);
            this.mo = o0o.o(getContext(), 178.0f);
            int iO = o0o.o(getContext(), 192.0f);
            this.om = iO;
            setPadding(0, 0, 0, iO);
        }
        this.mn = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_item_finger", "id"));
        this.mm = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_item_point", "id"));
        startAnim();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (o(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredHeight() > 0) {
            this.on = r1 - this.om;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (o(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        ObjectAnimator objectAnimator = this.no;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.no.cancel();
        }
        ObjectAnimator objectAnimator2 = this.nm;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllListeners();
            this.nm.cancel();
        }
        AnimatorSet animatorSet = this.n0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.n0.cancel();
            this.n0 = null;
        }
    }

    public void startAnim() {
        if (this.n0 == null) {
            ImageView imageView = this.mn;
            int i = this.mo;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationY", 0.0f, -i, -i);
            this.no = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(com.thinkup.expressad.om.o.m.oo0o);
            this.no.setRepeatCount(-1);
            ImageView imageView2 = this.mm;
            int i2 = this.mo;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView2, "translationY", 0.0f, -i2, -i2);
            this.nm = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(com.thinkup.expressad.om.o.m.oo0o);
            this.nm.setRepeatCount(-1);
            AnimatorSet animatorSet = new AnimatorSet();
            this.n0 = animatorSet;
            animatorSet.playTogether(this.no, this.nm);
            this.n0.start();
        }
    }

    public void updateIsEmptyHalfInterLayout() {
        this.om = o0o.o(getContext(), 80.0f);
    }

    public FingerSlideUpG2CV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    public FingerSlideUpG2CV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o() {
        super.o();
        AnimatorSet animatorSet = this.n0;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    private boolean o(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (motionEvent.getY() > this.on) {
                return false;
            }
            this.o0 = motionEvent.getY();
            return true;
        }
        if (action != 1) {
            if (action != 2) {
                return false;
            }
            this.oo += Math.abs(motionEvent.getY() - this.o0);
            this.o0 = motionEvent.getY();
            return false;
        }
        if (this.oo <= this.m0) {
            return false;
        }
        m.o oVar = this.n;
        if (oVar != null) {
            oVar.o(11, 48);
        }
        return true;
    }
}
