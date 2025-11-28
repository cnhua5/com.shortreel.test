package com.thinkup.basead.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.thinkup.basead.ui.WaveAnimImageView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;

/* loaded from: classes7.dex */
public class GuideToClickView extends RelativeLayout {
    WaveAnimImageView m;
    float m0;
    float mm;
    final int mn;
    float mo;
    ImageView n;
    final int n0;
    ValueAnimator nm;
    ValueAnimator nn;
    final float no;
    WaveAnimImageView o;
    TextView o0;
    ScaleAnimation o00;
    float om;
    float on;
    float oo;

    public static class o {
        public static final int m = 502;
        public static final int n = 503;
        public static final int o = 501;
        public static final int o0 = 504;
        public static final int om = 506;
        public static final int on = 507;
        public static final int oo = 505;
    }

    public GuideToClickView(Context context) {
        super(context);
        this.mn = 1000;
        this.n0 = 200;
        this.no = 0.71428573f;
        o(context);
    }

    private void m() {
        ValueAnimator valueAnimator = this.nm;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.nn;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ScaleAnimation scaleAnimation = this.o00;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
        }
    }

    private void o(Context context) {
        LayoutInflater.from(context).inflate(o0o.o(context, "myoffer_guide_to_click", "layout"), this);
        setBackgroundColor(Color.parseColor("#66000000"));
        this.oo = 0.8f;
        this.om = 0.05f;
        this.on = o0o.o(context, 4.0f);
        this.m0 = o0o.o(context, 18.0f);
        this.mo = o0o.o(context, 2.0f);
        this.mm = o0o.o(context, 40.0f);
        this.o = (WaveAnimImageView) findViewById(o0o.o(context, "myoffer_wave_anim_image", "id"));
        this.m = (WaveAnimImageView) findViewById(o0o.o(context, "myoffer_wave_anim_image2", "id"));
        this.nm = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.nn = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = (ImageView) findViewById(o0o.o(context, "myoffer_guide_to_click_finger", "id"));
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f);
        this.o00 = scaleAnimation;
        scaleAnimation.setRepeatMode(2);
        this.o00.setRepeatCount(-1);
        this.o00.setDuration(333L);
        this.o0 = (TextView) findViewById(o0o.o(context, "myoffer_guide_to_click_hint", "id"));
        String strO = on.o().o(m.o0.mo);
        if (TextUtils.isEmpty(strO)) {
            return;
        }
        com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO), new m.o() { // from class: com.thinkup.basead.ui.GuideToClickView.1
            @Override // com.thinkup.core.common.res.m.o
            public final void onFail(String str, String str2) {
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onSuccess(String str, Bitmap bitmap) {
                ImageView imageView = GuideToClickView.this.n;
                if (imageView != null) {
                    imageView.setImageBitmap(bitmap);
                }
            }
        });
    }

    public void hideBackground() {
        setBackgroundColor(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        startAnim(this.nm, this.o, 0L);
        startAnim(this.nn, this.m, 800L);
        this.n.startAnimation(this.o00);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.nm;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.nn;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ScaleAnimation scaleAnimation = this.o00;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
        }
    }

    public void setFingerImageResource(Bitmap bitmap) {
        ImageView imageView = this.n;
        if (imageView == null || bitmap == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }

    public void setFingerViewMode(int i) {
        int iO;
        int iO2;
        hideBackground();
        o0o.o(getContext(), 200.0f);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.o.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.m.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.n.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.o0.getLayoutParams();
        switch (i) {
            case 501:
            case 507:
                layoutParams.addRule(14);
                layoutParams.addRule(13, 0);
                this.o.setLayoutParams(layoutParams);
                layoutParams2.addRule(14);
                layoutParams2.addRule(13, 0);
                this.m.setLayoutParams(layoutParams2);
                break;
            case 502:
            case 503:
                if (i == 502) {
                    iO = o0o.o(getContext(), 100.0f);
                    this.o0.setTextSize(1, 14.0f);
                    this.m0 = o0o.o(getContext(), 12.0f);
                    this.mm = o0o.o(getContext(), 30.0f);
                } else {
                    iO = o0o.o(getContext(), 160.0f);
                    this.o0.setTextSize(1, 16.0f);
                }
                layoutParams.width = iO;
                layoutParams.height = iO;
                layoutParams.addRule(14);
                layoutParams.addRule(13, 0);
                layoutParams2.width = iO;
                layoutParams2.height = iO;
                layoutParams2.addRule(14);
                layoutParams2.addRule(13, 0);
                int i2 = iO / 2;
                layoutParams3.width = i2;
                layoutParams3.height = (int) ((iO / 2.0d) * 1.1d);
                layoutParams3.setMargins(i2, i2, 0, 0);
                break;
            case 504:
            case 505:
            case 506:
                if (i == 505 || i == 504) {
                    iO2 = o0o.o(getContext(), 50.0f);
                    this.m0 = o0o.o(getContext(), 6.0f);
                    this.mm = o0o.o(getContext(), 18.0f);
                } else {
                    iO2 = o0o.o(getContext(), 120.0f);
                    this.m0 = o0o.o(getContext(), 8.0f);
                    this.mm = o0o.o(getContext(), 24.0f);
                }
                layoutParams.width = iO2;
                layoutParams.height = iO2;
                layoutParams.addRule(15);
                layoutParams.addRule(13, 0);
                this.o.setLayoutParams(layoutParams);
                layoutParams2.width = iO2;
                layoutParams2.height = iO2;
                layoutParams2.addRule(15);
                layoutParams2.addRule(13, 0);
                this.m.setLayoutParams(layoutParams2);
                int i3 = iO2 / 2;
                layoutParams3.width = i3;
                layoutParams3.height = (int) ((iO2 / 2.0d) * 1.1d);
                layoutParams3.setMargins(i3, i3, 0, 0);
                this.n.setLayoutParams(layoutParams3);
                layoutParams4.addRule(14, 0);
                layoutParams4.addRule(3, 0);
                layoutParams4.addRule(15);
                layoutParams4.addRule(1, this.o.getId());
                layoutParams4.setMargins(o0o.o(getContext(), 6.0f), 0, o0o.o(getContext(), 10.0f), 0);
                this.o0.setLayoutParams(layoutParams4);
                this.o0.setTextSize(1, 12.0f);
                break;
        }
    }

    public void startAnim(ValueAnimator valueAnimator, final WaveAnimImageView waveAnimImageView, long j) {
        if (valueAnimator != null) {
            valueAnimator.setRepeatMode(1);
            valueAnimator.setRepeatCount(-1);
            valueAnimator.setDuration(1400L);
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.thinkup.basead.ui.GuideToClickView.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float f;
                    float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    if (fFloatValue > 0.71428573f) {
                        waveAnimImageView.setVisibility(4);
                        return;
                    }
                    float f2 = fFloatValue / 0.71428573f;
                    GuideToClickView guideToClickView = GuideToClickView.this;
                    float f3 = guideToClickView.mo;
                    float f4 = ((guideToClickView.mm - f3) * f2) + f3;
                    float f5 = guideToClickView.on + ((guideToClickView.m0 - f3) * f2);
                    double d = f2;
                    if (d < 0.2d) {
                        f = (float) (guideToClickView.oo + ((1.0d - ((f2 * 1.0f) / 0.2d)) * (guideToClickView.om - r1)));
                    } else {
                        f = (float) (guideToClickView.oo + ((((d - 0.2d) * 1.0d) / 0.8d) * (guideToClickView.om - r13)));
                    }
                    try {
                        if (guideToClickView.getVisibility() == 0) {
                            waveAnimImageView.setWaveAnimParams(new WaveAnimImageView.o(f4, f5, f));
                            if (waveAnimImageView.getVisibility() != 0) {
                                waveAnimImageView.setVisibility(0);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
            valueAnimator.setStartDelay(j);
            valueAnimator.start();
        }
    }

    public GuideToClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mn = 1000;
        this.n0 = 200;
        this.no = 0.71428573f;
        o(context);
    }

    public GuideToClickView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mn = 1000;
        this.n0 = 200;
        this.no = 0.71428573f;
        o(context);
    }

    private void o() {
        startAnim(this.nm, this.o, 0L);
        startAnim(this.nn, this.m, 800L);
        this.n.startAnimation(this.o00);
    }
}
