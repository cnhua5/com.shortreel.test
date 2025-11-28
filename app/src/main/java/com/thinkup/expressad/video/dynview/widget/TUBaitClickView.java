package com.thinkup.expressad.video.dynview.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.C;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.on.o0.m;
import com.thinkup.expressad.foundation.on.o0.n;

/* loaded from: classes7.dex */
public class TUBaitClickView extends RelativeLayout {
    public static final int ANIMATION_TYPE_DOUBLE_CLICK = 4;
    public static final int ANIMATION_TYPE_FAST_SCALE = 1;
    public static final int ANIMATION_TYPE_ROTATE = 5;
    public static final int ANIMATION_TYPE_SLOW_SCALE = 2;
    public static final int ANIMATION_TYPE_SLOW_SCALE_WITH_PAUSE = 3;
    private static final String o = "MBridgeAnimationClickView";
    private TUImageView m;
    private int m0;
    private Animation mm;
    private Animation mn;
    private int mo;
    private TUImageView n;
    private Animation n0;
    private Animation no;
    private TextView o0;
    private String om;
    private String on;
    private String oo;

    /* renamed from: com.thinkup.expressad.video.dynview.widget.TUBaitClickView$3, reason: invalid class name */
    public class AnonymousClass3 implements Animation.AnimationListener {
        public AnonymousClass3() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            if (TUBaitClickView.this.n != null) {
                TUBaitClickView.this.n.setVisibility(4);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            if (TUBaitClickView.this.n != null) {
                TUBaitClickView.this.n.setVisibility(0);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.dynview.widget.TUBaitClickView$4, reason: invalid class name */
    public class AnonymousClass4 implements Animation.AnimationListener {
        final /* synthetic */ AnimationSet o;

        public AnonymousClass4(AnimationSet animationSet) {
            this.o = animationSet;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            TUBaitClickView.this.postDelayed(new Runnable() { // from class: com.thinkup.expressad.video.dynview.widget.TUBaitClickView.4.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (TUBaitClickView.this.m != null) {
                        TUBaitClickView.this.m.startAnimation(TUBaitClickView.this.mm);
                    }
                }
            }, 1000L);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            TUBaitClickView.this.postDelayed(new Runnable() { // from class: com.thinkup.expressad.video.dynview.widget.TUBaitClickView.4.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (TUBaitClickView.this.n != null) {
                        TUBaitClickView.this.n.startAnimation(AnonymousClass4.this.o);
                    }
                }
            }, 550L);
        }
    }

    /* renamed from: com.thinkup.expressad.video.dynview.widget.TUBaitClickView$5, reason: invalid class name */
    public class AnonymousClass5 implements Animation.AnimationListener {
        public AnonymousClass5() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            TUBaitClickView.this.postDelayed(new Runnable() { // from class: com.thinkup.expressad.video.dynview.widget.TUBaitClickView.5.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (TUBaitClickView.this.m != null) {
                        TUBaitClickView.this.m.startAnimation(TUBaitClickView.this.mm);
                    }
                }
            }, 1000L);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public TUBaitClickView(@NonNull Context context) {
        super(context);
        this.oo = "";
        this.om = "";
        this.on = "Click now for details";
        this.m0 = 1;
        this.mo = C.ENCODING_PCM_24BIT_BIG_ENDIAN;
    }

    private void o0() {
        TUImageView tUImageView = this.n;
        if (tUImageView != null) {
            tUImageView.setVisibility(4);
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        this.mm = scaleAnimation;
        scaleAnimation.setDuration(500L);
        this.mm.setRepeatCount(1);
        this.mm.setRepeatMode(2);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.5f, 0.0f, 1.5f, 1, 0.5f, 1, 0.5f);
        this.mn = scaleAnimation2;
        scaleAnimation2.setDuration(1000L);
        this.mn.setRepeatCount(0);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        this.n0 = alphaAnimation;
        alphaAnimation.setDuration(1000L);
        this.n0.setRepeatCount(0);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(this.mn);
        animationSet.addAnimation(this.n0);
        this.mn.setAnimationListener(new AnonymousClass3());
        this.mm.setAnimationListener(new AnonymousClass4(animationSet));
        TUImageView tUImageView2 = this.m;
        if (tUImageView2 != null) {
            tUImageView2.startAnimation(this.mm);
        }
    }

    private void om() {
        RotateAnimation rotateAnimation = new RotateAnimation(-10.0f, 30.0f, 1, 0.5f, 1, 0.5f);
        this.no = rotateAnimation;
        rotateAnimation.setDuration(300L);
        this.no.setRepeatMode(2);
        this.no.setRepeatCount(-1);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
        this.mn = scaleAnimation;
        scaleAnimation.setDuration(600L);
        this.mn.setRepeatCount(-1);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        this.n0 = alphaAnimation;
        alphaAnimation.setDuration(600L);
        this.n0.setRepeatCount(-1);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(this.mn);
        animationSet.addAnimation(this.n0);
        TUImageView tUImageView = this.m;
        if (tUImageView != null) {
            tUImageView.startAnimation(this.no);
        }
        TUImageView tUImageView2 = this.n;
        if (tUImageView2 != null) {
            tUImageView2.startAnimation(animationSet);
        }
    }

    private void oo() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        this.mm = scaleAnimation;
        scaleAnimation.setDuration(200L);
        this.mm.setRepeatCount(1);
        this.mm.setAnimationListener(new AnonymousClass5());
        TUImageView tUImageView = this.m;
        if (tUImageView != null) {
            tUImageView.startAnimation(this.mm);
        }
    }

    public void init(int i) {
        this.m0 = i;
        init();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearAnimation();
        Animation animation = this.mm;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.mn;
        if (animation2 != null) {
            animation2.cancel();
        }
        Animation animation3 = this.n0;
        if (animation3 != null) {
            animation3.cancel();
        }
        Animation animation4 = this.no;
        if (animation4 != null) {
            animation4.cancel();
        }
    }

    public void startAnimation() {
        int i = this.m0;
        if (i == 2) {
            this.n.setVisibility(4);
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            this.mm = scaleAnimation;
            scaleAnimation.setDuration(500L);
            this.mm.setRepeatCount(-1);
            this.mm.setRepeatMode(2);
            TUImageView tUImageView = this.m;
            if (tUImageView != null) {
                tUImageView.startAnimation(this.mm);
                return;
            }
            return;
        }
        if (i == 3) {
            TUImageView tUImageView2 = this.n;
            if (tUImageView2 != null) {
                tUImageView2.setVisibility(4);
            }
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            this.mm = scaleAnimation2;
            scaleAnimation2.setDuration(500L);
            this.mm.setRepeatCount(1);
            this.mm.setRepeatMode(2);
            ScaleAnimation scaleAnimation3 = new ScaleAnimation(0.0f, 1.5f, 0.0f, 1.5f, 1, 0.5f, 1, 0.5f);
            this.mn = scaleAnimation3;
            scaleAnimation3.setDuration(1000L);
            this.mn.setRepeatCount(0);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            this.n0 = alphaAnimation;
            alphaAnimation.setDuration(1000L);
            this.n0.setRepeatCount(0);
            AnimationSet animationSet = new AnimationSet(true);
            animationSet.addAnimation(this.mn);
            animationSet.addAnimation(this.n0);
            this.mn.setAnimationListener(new AnonymousClass3());
            this.mm.setAnimationListener(new AnonymousClass4(animationSet));
            TUImageView tUImageView3 = this.m;
            if (tUImageView3 != null) {
                tUImageView3.startAnimation(this.mm);
                return;
            }
            return;
        }
        if (i == 4) {
            this.n.setVisibility(4);
            ScaleAnimation scaleAnimation4 = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
            this.mm = scaleAnimation4;
            scaleAnimation4.setDuration(200L);
            this.mm.setRepeatCount(1);
            this.mm.setAnimationListener(new AnonymousClass5());
            TUImageView tUImageView4 = this.m;
            if (tUImageView4 != null) {
                tUImageView4.startAnimation(this.mm);
                return;
            }
            return;
        }
        if (i != 5) {
            ScaleAnimation scaleAnimation5 = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            this.mm = scaleAnimation5;
            scaleAnimation5.setDuration(200L);
            this.mm.setRepeatCount(-1);
            this.mm.setRepeatMode(2);
            TUImageView tUImageView5 = this.m;
            if (tUImageView5 != null) {
                tUImageView5.startAnimation(this.mm);
            }
            ScaleAnimation scaleAnimation6 = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
            this.mn = scaleAnimation6;
            scaleAnimation6.setDuration(400L);
            this.mn.setRepeatCount(-1);
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.3f);
            this.n0 = alphaAnimation2;
            alphaAnimation2.setDuration(400L);
            this.n0.setRepeatCount(-1);
            AnimationSet animationSet2 = new AnimationSet(true);
            animationSet2.addAnimation(this.mn);
            animationSet2.addAnimation(this.n0);
            TUImageView tUImageView6 = this.n;
            if (tUImageView6 != null) {
                tUImageView6.startAnimation(animationSet2);
                return;
            }
            return;
        }
        RotateAnimation rotateAnimation = new RotateAnimation(-10.0f, 30.0f, 1, 0.5f, 1, 0.5f);
        this.no = rotateAnimation;
        rotateAnimation.setDuration(300L);
        this.no.setRepeatMode(2);
        this.no.setRepeatCount(-1);
        ScaleAnimation scaleAnimation7 = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
        this.mn = scaleAnimation7;
        scaleAnimation7.setDuration(600L);
        this.mn.setRepeatCount(-1);
        AlphaAnimation alphaAnimation3 = new AlphaAnimation(1.0f, 0.0f);
        this.n0 = alphaAnimation3;
        alphaAnimation3.setDuration(600L);
        this.n0.setRepeatCount(-1);
        AnimationSet animationSet3 = new AnimationSet(true);
        animationSet3.addAnimation(this.mn);
        animationSet3.addAnimation(this.n0);
        TUImageView tUImageView7 = this.m;
        if (tUImageView7 != null) {
            tUImageView7.startAnimation(this.no);
        }
        TUImageView tUImageView8 = this.n;
        if (tUImageView8 != null) {
            tUImageView8.startAnimation(animationSet3);
        }
    }

    private void m() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        this.mm = scaleAnimation;
        scaleAnimation.setDuration(200L);
        this.mm.setRepeatCount(-1);
        this.mm.setRepeatMode(2);
        TUImageView tUImageView = this.m;
        if (tUImageView != null) {
            tUImageView.startAnimation(this.mm);
        }
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
        this.mn = scaleAnimation2;
        scaleAnimation2.setDuration(400L);
        this.mn.setRepeatCount(-1);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.3f);
        this.n0 = alphaAnimation;
        alphaAnimation.setDuration(400L);
        this.n0.setRepeatCount(-1);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(this.mn);
        animationSet.addAnimation(this.n0);
        TUImageView tUImageView2 = this.n;
        if (tUImageView2 != null) {
            tUImageView2.startAnimation(animationSet);
        }
    }

    private void n() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
        this.mm = scaleAnimation;
        scaleAnimation.setDuration(500L);
        this.mm.setRepeatCount(-1);
        this.mm.setRepeatMode(2);
        TUImageView tUImageView = this.m;
        if (tUImageView != null) {
            tUImageView.startAnimation(this.mm);
        }
    }

    private void o() {
        try {
            this.on = getContext().getString(mn.o(getContext(), "thinkup_cm_click_for_detail", "string"));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void init(int i, int i2) {
        this.mo = i;
        this.m0 = i2;
        init();
    }

    public void init(int i, int i2, String str, String str2, String str3) {
        this.mo = i;
        this.m0 = i2;
        this.oo = str;
        this.om = str2;
        this.on = str3;
        init();
    }

    public TUBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.oo = "";
        this.om = "";
        this.on = "Click now for details";
        this.m0 = 1;
        this.mo = C.ENCODING_PCM_24BIT_BIG_ENDIAN;
    }

    public void init() {
        try {
            setBackgroundColor(this.mo);
            try {
                this.on = getContext().getString(mn.o(getContext(), "thinkup_cm_click_for_detail", "string"));
            } catch (Throwable th) {
                th.getMessage();
            }
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            int iM = oom.m(getContext(), 55.0f);
            int iM2 = oom.m(getContext(), 33.0f);
            this.n = new TUImageView(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM, iM);
            layoutParams.setMargins(iM2, iM2, 0, 0);
            this.n.setLayoutParams(layoutParams);
            final int iO = mn.o(getContext(), "thinkup_icon_click_circle", mn.n);
            if (TextUtils.isEmpty(this.om)) {
                this.n.setImageResource(iO);
            } else {
                m.o(o0n.m().on()).o(this.oo, new n() { // from class: com.thinkup.expressad.video.dynview.widget.TUBaitClickView.1
                    @Override // com.thinkup.expressad.foundation.on.o0.n
                    public final void o(Bitmap bitmap, String str) {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        TUBaitClickView.this.n.setImageBitmap(bitmap);
                    }

                    @Override // com.thinkup.expressad.foundation.on.o0.n
                    public final void o(String str, String str2) {
                        TUBaitClickView.this.n.setImageResource(iO);
                    }
                });
            }
            int iM3 = oom.m(getContext(), 108.0f);
            int iM4 = oom.m(getContext(), 35.0f);
            int iM5 = oom.m(getContext(), 43.0f);
            this.m = new TUImageView(getContext());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iM3, iM3);
            layoutParams2.setMargins(iM4, iM5, 0, 0);
            this.m.setLayoutParams(layoutParams2);
            final int iO2 = mn.o(getContext(), "thinkup_icon_click_hand", mn.n);
            if (TextUtils.isEmpty(this.oo)) {
                this.m.setImageResource(iO2);
            } else {
                m.o(o0n.m().on()).o(this.oo, new n() { // from class: com.thinkup.expressad.video.dynview.widget.TUBaitClickView.2
                    @Override // com.thinkup.expressad.foundation.on.o0.n
                    public final void o(Bitmap bitmap, String str) {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        TUBaitClickView.this.m.setImageBitmap(bitmap);
                    }

                    @Override // com.thinkup.expressad.foundation.on.o0.n
                    public final void o(String str, String str2) {
                        TUBaitClickView.this.m.setImageResource(iO2);
                    }
                });
            }
            relativeLayout.addView(this.n);
            relativeLayout.addView(this.m);
            LinearLayout linearLayout = new LinearLayout(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(13);
            linearLayout.setLayoutParams(layoutParams3);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.addView(relativeLayout);
            this.o0 = new TextView(getContext());
            this.o0.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            this.o0.setText(this.on);
            this.o0.setTextColor(-1);
            this.o0.setGravity(14);
            linearLayout.addView(this.o0);
            addView(linearLayout);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public TUBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.oo = "";
        this.om = "";
        this.on = "Click now for details";
        this.m0 = 1;
        this.mo = C.ENCODING_PCM_24BIT_BIG_ENDIAN;
    }

    @RequiresApi(api = 21)
    public TUBaitClickView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.oo = "";
        this.om = "";
        this.on = "Click now for details";
        this.m0 = 1;
        this.mo = C.ENCODING_PCM_24BIT_BIG_ENDIAN;
    }
}
