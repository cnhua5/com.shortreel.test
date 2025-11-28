package com.thinkup.basead.ui.guidetoclickv2;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public class GestureG2CV2View extends BaseG2CV2View {
    int m0;
    o0 mm;
    private boolean mn;
    RelativeLayout mo;
    private float n0;
    private int nm;
    private float no;
    ImageView o0;
    TextView om;
    Animation on;
    ImageView oo;

    public GestureG2CV2View(Context context) {
        super(context);
        this.mn = false;
    }

    private void o0() {
        if (this.on == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -this.m0, 0.0f, 0.0f);
            this.on = translateAnimation;
            translateAnimation.setDuration(1000L);
            this.on.setRepeatCount(-1);
            this.on.setRepeatMode(2);
            this.o0.startAnimation(this.on);
        }
    }

    private o0 oo() {
        for (ViewParent parent = getParent(); parent.getParent() != null; parent = parent.getParent()) {
            if (parent instanceof o0) {
                return (o0) parent;
            }
        }
        return null;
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
        this.mm = o0Var;
        if (o0Var != null) {
            o0Var.setCallback(new n() { // from class: com.thinkup.basead.ui.guidetoclickv2.GestureG2CV2View.2
                @Override // com.thinkup.basead.ui.guidetoclickv2.n
                public final boolean o(MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        GestureG2CV2View.this.n0 = motionEvent.getX();
                        return true;
                    }
                    if (action == 1) {
                        if (GestureG2CV2View.this.no <= GestureG2CV2View.this.nm) {
                            return false;
                        }
                        m.o oVar = GestureG2CV2View.this.n;
                        if (oVar != null) {
                            oVar.o(11, 15);
                        }
                        return true;
                    }
                    if (action != 2) {
                        return false;
                    }
                    GestureG2CV2View.m(GestureG2CV2View.this, Math.abs(motionEvent.getX() - GestureG2CV2View.this.n0));
                    GestureG2CV2View.this.n0 = motionEvent.getX();
                    return false;
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o0 o0Var = this.mm;
        if (o0Var != null) {
            o0Var.setCallback(null);
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        Animation animation = this.on;
        if (animation != null) {
            animation.cancel();
        }
    }

    public void setVerticalLandscape(boolean z) {
        this.mn = z;
    }

    public static /* synthetic */ float m(GestureG2CV2View gestureG2CV2View, float f) {
        float f2 = gestureG2CV2View.no + f;
        gestureG2CV2View.no = f2;
        return f2;
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void m() {
        super.m();
        Animation animation = this.on;
        if (animation != null) {
            animation.cancel();
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_g2c_v2_gesture", "layout"), this);
        this.nm = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.o0 = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_slide_finger", "id"));
        this.oo = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_white_line", "id"));
        this.om = (TextView) findViewById(o0o.o(getContext(), "myoffer_g2c_slide_hint", "id"));
        this.mo = (RelativeLayout) findViewById(o0o.o(getContext(), "myoffer_g2c_item_container", "id"));
        this.m0 = o0o.o(getContext(), 36.0f);
        if (i == 1 || i == 3) {
            this.mo.setBackgroundResource(o0o.o(getContext(), "myoffer_g2c_gesture_bg", mn.n));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(o0o.o(getContext(), 270.0f), o0o.o(getContext(), 100.0f));
            layoutParams.addRule(13);
            this.mo.setLayoutParams(layoutParams);
            this.oo.setVisibility(0);
        } else if (i == 2) {
            this.mo.setBackgroundColor(Color.parseColor("#80000000"));
            this.oo.setVisibility(0);
            if (this.mn) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.oo.getLayoutParams();
                layoutParams2.width = o0o.o(getContext(), 240.0f);
                this.oo.setLayoutParams(layoutParams2);
            }
        } else {
            ViewGroup.LayoutParams layoutParams3 = this.o0.getLayoutParams();
            layoutParams3.height = o0o.o(getContext(), 24.0f);
            layoutParams3.width = o0o.o(getContext(), 24.0f);
            this.m0 = o0o.o(getContext(), 24.0f);
            this.o0.setLayoutParams(layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.oo.getLayoutParams();
            layoutParams4.width = o0o.o(getContext(), 150.0f);
            layoutParams4.height = o0o.o(getContext(), 4.0f);
            layoutParams4.setMargins(layoutParams4.leftMargin, layoutParams4.topMargin, layoutParams4.rightMargin, o0o.o(getContext(), 8.0f));
            this.oo.setLayoutParams(layoutParams4);
            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.om.getLayoutParams();
            layoutParams5.setMargins(o0o.o(getContext(), 8.0f), layoutParams5.topMargin, layoutParams5.rightMargin, layoutParams5.bottomMargin);
            this.om.setTextSize(1, 10.0f);
            setBackgroundColor(Color.parseColor("#80000000"));
            post(new Runnable() { // from class: com.thinkup.basead.ui.guidetoclickv2.GestureG2CV2View.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (GestureG2CV2View.this.getMeasuredWidth() < o0o.o(GestureG2CV2View.this.getContext(), 182.0f)) {
                        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) GestureG2CV2View.this.oo.getLayoutParams();
                        layoutParams6.width = -1;
                        GestureG2CV2View.this.oo.setLayoutParams(layoutParams6);
                    }
                    GestureG2CV2View.this.oo.setVisibility(0);
                }
            });
        }
        if (this.on == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -this.m0, 0.0f, 0.0f);
            this.on = translateAnimation;
            translateAnimation.setDuration(1000L);
            this.on.setRepeatCount(-1);
            this.on.setRepeatMode(2);
            this.o0.startAnimation(this.on);
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o() {
        super.o();
        Animation animation = this.on;
        if (animation != null) {
            animation.start();
        }
    }
}
