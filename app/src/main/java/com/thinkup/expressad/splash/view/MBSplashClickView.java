package com.thinkup.expressad.splash.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.oom;

/* loaded from: classes7.dex */
public class MBSplashClickView extends RelativeLayout {
    private static final String o = "MBSplashClickView";
    public final int TYPE_SPLASH_BTN_CLICK;
    public final int TYPE_SPLASH_BTN_GO;
    public final int TYPE_SPLASH_BTN_OPEN;
    private String m;
    private final String m0;
    private String mm;
    private int mn;
    private final String mo;
    private String n;
    private ImageView n0;
    private final RectF nm;
    private final Paint nn;
    private ImageView no;
    private String o0;
    private final Paint o00;
    private final String om;
    private final String on;
    private final String oo;

    /* renamed from: com.thinkup.expressad.splash.view.MBSplashClickView$1, reason: invalid class name */
    public class AnonymousClass1 implements Animation.AnimationListener {
        final /* synthetic */ ScaleAnimation o;

        public AnonymousClass1(ScaleAnimation scaleAnimation) {
            this.o = scaleAnimation;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            MBSplashClickView.this.no.setVisibility(4);
            MBSplashClickView.this.no.postDelayed(new Runnable() { // from class: com.thinkup.expressad.splash.view.MBSplashClickView.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    MBSplashClickView.this.no.startAnimation(AnonymousClass1.this.o);
                }
            }, 700L);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            MBSplashClickView.this.no.setVisibility(0);
        }
    }

    /* renamed from: com.thinkup.expressad.splash.view.MBSplashClickView$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ ScaleAnimation o;

        public AnonymousClass2(ScaleAnimation scaleAnimation) {
            this.o = scaleAnimation;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MBSplashClickView.this.no.startAnimation(this.o);
        }
    }

    /* renamed from: com.thinkup.expressad.splash.view.MBSplashClickView$3, reason: invalid class name */
    public class AnonymousClass3 implements Animation.AnimationListener {
        public AnonymousClass3() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(final Animation animation) {
            MBSplashClickView.this.n0.setVisibility(4);
            MBSplashClickView.this.n0.postDelayed(new Runnable() { // from class: com.thinkup.expressad.splash.view.MBSplashClickView.3.1
                @Override // java.lang.Runnable
                public final void run() {
                    MBSplashClickView.this.n0.startAnimation(animation);
                }
            }, 2000L);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            MBSplashClickView.this.n0.setVisibility(0);
        }
    }

    public MBSplashClickView(Context context) {
        super(context);
        this.m = "";
        this.n = "";
        this.o0 = "";
        this.oo = "thinkup_splash_btn_arrow_right";
        this.om = "thinkup_splash_btn_circle";
        this.on = "thinkup_splash_btn_finger";
        this.m0 = "thinkup_splash_btn_go";
        this.mo = "thinkup_splash_btn_light";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.nm = new RectF();
        this.nn = new Paint();
        this.o00 = new Paint();
        o();
    }

    private void n() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(400L);
        scaleAnimation.setRepeatCount(-1);
        scaleAnimation.setRepeatMode(2);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 0.5f, 0.0f, 0.5f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration(200L);
        scaleAnimation2.setAnimationListener(new AnonymousClass1(scaleAnimation2));
        this.no.setVisibility(4);
        this.n0.startAnimation(scaleAnimation);
        this.no.postDelayed(new AnonymousClass2(scaleAnimation2), 500L);
    }

    private void o0() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0, -100.0f, 0, 1000.0f, 0, 0.0f, 0, 0.0f);
        translateAnimation.setDuration(1000L);
        translateAnimation.setAnimationListener(new AnonymousClass3());
        this.n0.startAnimation(translateAnimation);
    }

    private void oo() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(500L);
        scaleAnimation.setRepeatCount(-1);
        scaleAnimation.setRepeatMode(2);
        this.n0.startAnimation(scaleAnimation);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.nm, this.o00, 31);
        canvas.drawRoundRect(this.nm, 200.0f, 200.0f, this.o00);
        canvas.saveLayer(this.nm, this.nn, 31);
        super.draw(canvas);
        canvas.restore();
    }

    public void initView(String str) {
        RelativeLayout.LayoutParams layoutParams;
        int iO;
        this.mm = str;
        if (TextUtils.equals(str, this.m)) {
            this.mn = 2;
        } else if (TextUtils.equals(str, this.o0)) {
            this.mn = 3;
        } else if (TextUtils.equals(str, this.n)) {
            this.mn = 1;
        } else {
            if (TextUtils.isEmpty(this.mm)) {
                this.mm = this.m;
            }
            this.mn = 2;
        }
        int i = this.mn;
        int color = Color.parseColor("#666666");
        int color2 = Color.parseColor("#8FC31F");
        int color3 = Color.parseColor("#000000");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (i == 2) {
            gradientDrawable.setColor(color2);
        } else {
            gradientDrawable.setColor(color3);
            gradientDrawable.setStroke(2, color);
        }
        gradientDrawable.setCornerRadius(200.0f);
        setBackgroundDrawable(gradientDrawable);
        TextView textView = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(15);
        textView.setLayoutParams(layoutParams2);
        textView.setGravity(17);
        textView.setTextSize(20.0f);
        textView.setTextColor(-1);
        textView.setText(this.mm);
        this.n0 = new ImageView(getContext());
        int i2 = this.mn;
        if (i2 == 2) {
            iO = mn.o(getContext(), "thinkup_splash_btn_go", mn.n);
            layoutParams = new RelativeLayout.LayoutParams(oom.m(getContext(), 35.0f), oom.m(getContext(), 35.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(15);
            layoutParams.rightMargin = oom.m(getContext(), 10.0f);
        } else if (i2 == 1) {
            iO = mn.o(getContext(), "thinkup_splash_btn_light", mn.n);
            layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.leftMargin = 20;
            layoutParams.rightMargin = 20;
            ImageView imageView = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams3.addRule(11);
            layoutParams3.addRule(15);
            layoutParams3.rightMargin = oom.m(getContext(), 50.0f);
            imageView.setImageResource(mn.o(getContext(), "thinkup_splash_btn_arrow_right", mn.n));
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setLayoutParams(layoutParams3);
            addView(imageView);
        } else if (i2 == 3) {
            iO = mn.o(getContext(), "thinkup_splash_btn_finger", mn.n);
            layoutParams = new RelativeLayout.LayoutParams(oom.m(getContext(), 25.0f), oom.m(getContext(), 25.0f));
            layoutParams.addRule(11);
            layoutParams.rightMargin = oom.m(getContext(), 50.0f);
            layoutParams.topMargin = oom.m(getContext(), 18.0f);
            this.no = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(oom.m(getContext(), 30.0f), oom.m(getContext(), 30.0f));
            layoutParams4.addRule(11);
            layoutParams4.rightMargin = oom.m(getContext(), 50.0f);
            layoutParams4.topMargin = oom.m(getContext(), 5.0f);
            this.no.setLayoutParams(layoutParams4);
            this.no.setImageResource(mn.o(getContext(), "thinkup_splash_btn_circle", mn.n));
            addView(this.no);
        } else {
            layoutParams = null;
            iO = 0;
        }
        this.n0.setLayoutParams(layoutParams);
        this.n0.setImageResource(iO);
        addView(textView);
        addView(this.n0);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.mn;
        if (i == 2) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(500L);
            scaleAnimation.setRepeatCount(-1);
            scaleAnimation.setRepeatMode(2);
            this.n0.startAnimation(scaleAnimation);
            return;
        }
        if (i == 1) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0, -100.0f, 0, 1000.0f, 0, 0.0f, 0, 0.0f);
            translateAnimation.setDuration(1000L);
            translateAnimation.setAnimationListener(new AnonymousClass3());
            this.n0.startAnimation(translateAnimation);
            return;
        }
        if (i == 3) {
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            scaleAnimation2.setDuration(400L);
            scaleAnimation2.setRepeatCount(-1);
            scaleAnimation2.setRepeatMode(2);
            ScaleAnimation scaleAnimation3 = new ScaleAnimation(0.0f, 0.5f, 0.0f, 0.5f, 1, 0.5f, 1, 0.5f);
            scaleAnimation3.setDuration(200L);
            scaleAnimation3.setAnimationListener(new AnonymousClass1(scaleAnimation3));
            this.no.setVisibility(4);
            this.n0.startAnimation(scaleAnimation2);
            this.no.postDelayed(new AnonymousClass2(scaleAnimation3), 500L);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.nm.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    private void m() {
        RelativeLayout.LayoutParams layoutParams;
        int iO;
        String str = this.mm;
        if (TextUtils.equals(str, this.m)) {
            this.mn = 2;
        } else if (TextUtils.equals(str, this.o0)) {
            this.mn = 3;
        } else if (TextUtils.equals(str, this.n)) {
            this.mn = 1;
        } else {
            if (TextUtils.isEmpty(this.mm)) {
                this.mm = this.m;
            }
            this.mn = 2;
        }
        int i = this.mn;
        int color = Color.parseColor("#666666");
        int color2 = Color.parseColor("#8FC31F");
        int color3 = Color.parseColor("#000000");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (i == 2) {
            gradientDrawable.setColor(color2);
        } else {
            gradientDrawable.setColor(color3);
            gradientDrawable.setStroke(2, color);
        }
        gradientDrawable.setCornerRadius(200.0f);
        setBackgroundDrawable(gradientDrawable);
        TextView textView = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(15);
        textView.setLayoutParams(layoutParams2);
        textView.setGravity(17);
        textView.setTextSize(20.0f);
        textView.setTextColor(-1);
        textView.setText(this.mm);
        this.n0 = new ImageView(getContext());
        int i2 = this.mn;
        if (i2 == 2) {
            iO = mn.o(getContext(), "thinkup_splash_btn_go", mn.n);
            layoutParams = new RelativeLayout.LayoutParams(oom.m(getContext(), 35.0f), oom.m(getContext(), 35.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(15);
            layoutParams.rightMargin = oom.m(getContext(), 10.0f);
        } else if (i2 == 1) {
            iO = mn.o(getContext(), "thinkup_splash_btn_light", mn.n);
            layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.leftMargin = 20;
            layoutParams.rightMargin = 20;
            ImageView imageView = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams3.addRule(11);
            layoutParams3.addRule(15);
            layoutParams3.rightMargin = oom.m(getContext(), 50.0f);
            imageView.setImageResource(mn.o(getContext(), "thinkup_splash_btn_arrow_right", mn.n));
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setLayoutParams(layoutParams3);
            addView(imageView);
        } else if (i2 == 3) {
            iO = mn.o(getContext(), "thinkup_splash_btn_finger", mn.n);
            layoutParams = new RelativeLayout.LayoutParams(oom.m(getContext(), 25.0f), oom.m(getContext(), 25.0f));
            layoutParams.addRule(11);
            layoutParams.rightMargin = oom.m(getContext(), 50.0f);
            layoutParams.topMargin = oom.m(getContext(), 18.0f);
            this.no = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(oom.m(getContext(), 30.0f), oom.m(getContext(), 30.0f));
            layoutParams4.addRule(11);
            layoutParams4.rightMargin = oom.m(getContext(), 50.0f);
            layoutParams4.topMargin = oom.m(getContext(), 5.0f);
            this.no.setLayoutParams(layoutParams4);
            this.no.setImageResource(mn.o(getContext(), "thinkup_splash_btn_circle", mn.n));
            addView(this.no);
        } else {
            layoutParams = null;
            iO = 0;
        }
        this.n0.setLayoutParams(layoutParams);
        this.n0.setImageResource(iO);
        addView(textView);
        addView(this.n0);
        invalidate();
    }

    private void o() {
        this.nn.setAntiAlias(true);
        this.nn.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.o00.setAntiAlias(true);
        this.o00.setColor(-1);
        this.m = getContext().getString(mn.o(getContext(), "thinkup_cm_shake_view_click_default_view", "string"));
        this.n = getContext().getString(mn.o(getContext(), "thinkup_cm_shake_view_click_default_open", "string"));
        this.o0 = getContext().getString(mn.o(getContext(), "thinkup_cm_shake_view_click_default_inst", "string"));
    }

    private void o(int i) {
        int color = Color.parseColor("#666666");
        int color2 = Color.parseColor("#8FC31F");
        int color3 = Color.parseColor("#000000");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (i == 2) {
            gradientDrawable.setColor(color2);
        } else {
            gradientDrawable.setColor(color3);
            gradientDrawable.setStroke(2, color);
        }
        gradientDrawable.setCornerRadius(200.0f);
        setBackgroundDrawable(gradientDrawable);
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = "";
        this.n = "";
        this.o0 = "";
        this.oo = "thinkup_splash_btn_arrow_right";
        this.om = "thinkup_splash_btn_circle";
        this.on = "thinkup_splash_btn_finger";
        this.m0 = "thinkup_splash_btn_go";
        this.mo = "thinkup_splash_btn_light";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.nm = new RectF();
        this.nn = new Paint();
        this.o00 = new Paint();
        o();
    }

    private boolean o(String str) {
        if (TextUtils.equals(str, this.m)) {
            this.mn = 2;
            return true;
        }
        if (TextUtils.equals(str, this.o0)) {
            this.mn = 3;
            return true;
        }
        if (!TextUtils.equals(str, this.n)) {
            return false;
        }
        this.mn = 1;
        return true;
    }

    public MBSplashClickView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = "";
        this.n = "";
        this.o0 = "";
        this.oo = "thinkup_splash_btn_arrow_right";
        this.om = "thinkup_splash_btn_circle";
        this.on = "thinkup_splash_btn_finger";
        this.m0 = "thinkup_splash_btn_go";
        this.mo = "thinkup_splash_btn_light";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.nm = new RectF();
        this.nn = new Paint();
        this.o00 = new Paint();
        o();
    }

    @RequiresApi(api = 21)
    public MBSplashClickView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.m = "";
        this.n = "";
        this.o0 = "";
        this.oo = "thinkup_splash_btn_arrow_right";
        this.om = "thinkup_splash_btn_circle";
        this.on = "thinkup_splash_btn_finger";
        this.m0 = "thinkup_splash_btn_go";
        this.mo = "thinkup_splash_btn_light";
        this.TYPE_SPLASH_BTN_OPEN = 1;
        this.TYPE_SPLASH_BTN_GO = 2;
        this.TYPE_SPLASH_BTN_CLICK = 3;
        this.nm = new RectF();
        this.nn = new Paint();
        this.o00 = new Paint();
    }
}
