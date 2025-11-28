package com.thinkup.basead.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.thinkup.basead.ui.WaveAnimImageView;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class GuideToClickV2View extends RelativeLayout {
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

    public GuideToClickV2View(Context context) {
        super(context);
        this.mn = 1000;
        this.n0 = 200;
        this.no = 0.71428573f;
        o(context);
    }

    private void m() {
        ValueAnimator valueAnimator = this.nm;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.nm.removeAllUpdateListeners();
            this.nm.cancel();
        }
        ValueAnimator valueAnimator2 = this.nn;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.nn.removeAllUpdateListeners();
            this.nn.cancel();
        }
        ScaleAnimation scaleAnimation = this.o00;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
        }
    }

    private void o(Context context) {
        LayoutInflater.from(context).inflate(o0o.o(context, "myoffer_guide_to_click_v2", "layout"), this);
        setBackgroundColor(Color.parseColor("#66000000"));
        this.oo = 0.8f;
        this.om = 0.05f;
        this.on = o0o.o(context, 4.0f);
        this.m0 = o0o.o(context, 8.0f);
        this.mo = o0o.o(context, 2.0f);
        this.mm = o0o.o(context, 30.0f);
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
            valueAnimator.removeAllListeners();
            this.nm.removeAllUpdateListeners();
            this.nm.cancel();
        }
        ValueAnimator valueAnimator2 = this.nn;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.nn.removeAllUpdateListeners();
            this.nn.cancel();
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

    public void setFingerViewType(int i) {
        int iO = o0o.o(getContext(), 84.0f);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.o.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.m.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.n.getLayoutParams();
        this.o0.getLayoutParams();
        if (i != 2) {
            if (i == 4 || i == 5 || i == 6) {
                int i2 = (int) (iO * 0.5d);
                this.on = o0o.o(getContext(), 2.0f);
                this.m0 = o0o.o(getContext(), 4.0f);
                this.mm = o0o.o(getContext(), 8.0f);
                layoutParams.width = i2;
                layoutParams.height = i2;
                this.o.setLayoutParams(layoutParams);
                layoutParams2.width = i2;
                layoutParams2.height = i2;
                this.m.setLayoutParams(layoutParams2);
                layoutParams3.width = i2 / 3;
                layoutParams3.height = (int) ((i2 / 3.0d) * 1.1d);
                int i3 = i2 / 2;
                layoutParams3.setMargins(i3, i3, 0, 0);
                this.n.setLayoutParams(layoutParams3);
                this.o0.setVisibility(8);
                return;
            }
            return;
        }
        int i4 = (int) (iO * 0.7d);
        this.on = o0o.o(getContext(), 4.0f);
        this.m0 = o0o.o(getContext(), 4.0f);
        this.mm = o0o.o(getContext(), 14.0f);
        layoutParams.width = i4;
        layoutParams.height = i4;
        this.o.setLayoutParams(layoutParams);
        layoutParams2.width = i4;
        layoutParams2.height = i4;
        this.m.setLayoutParams(layoutParams2);
        int i5 = i4 / 2;
        layoutParams3.width = i5;
        layoutParams3.height = (int) ((i4 / 2.0d) * 1.1d);
        layoutParams3.setMargins((int) (i5 * 0.9d), i5, 0, 0);
        this.n.setLayoutParams(layoutParams3);
        this.o0.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.o0.getLayoutParams();
        layoutParams4.topMargin = o0o.o(getContext(), 6.0f);
        this.o0.setLayoutParams(layoutParams4);
        this.o0.setTextSize(1, 14.0f);
    }

    public void startAnim(ValueAnimator valueAnimator, final WaveAnimImageView waveAnimImageView, long j) {
        if (valueAnimator != null) {
            valueAnimator.setRepeatMode(1);
            valueAnimator.setRepeatCount(-1);
            valueAnimator.setDuration(1400L);
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.thinkup.basead.ui.GuideToClickV2View.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float f;
                    float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    if (fFloatValue > 0.71428573f) {
                        waveAnimImageView.setVisibility(4);
                        return;
                    }
                    float f2 = fFloatValue / 0.71428573f;
                    GuideToClickV2View guideToClickV2View = GuideToClickV2View.this;
                    float f3 = guideToClickV2View.mo;
                    float f4 = ((guideToClickV2View.mm - f3) * f2) + f3;
                    float f5 = guideToClickV2View.on + ((guideToClickV2View.m0 - f3) * f2);
                    double d = f2;
                    if (d < 0.2d) {
                        f = (float) (guideToClickV2View.oo + ((1.0d - ((f2 * 1.0f) / 0.2d)) * (guideToClickV2View.om - r1)));
                    } else {
                        f = (float) (guideToClickV2View.oo + ((((d - 0.2d) * 1.0d) / 0.8d) * (guideToClickV2View.om - r13)));
                    }
                    try {
                        if (guideToClickV2View.getVisibility() == 0) {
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

    public GuideToClickV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mn = 1000;
        this.n0 = 200;
        this.no = 0.71428573f;
        o(context);
    }

    public GuideToClickV2View(Context context, @Nullable AttributeSet attributeSet, int i) {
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
