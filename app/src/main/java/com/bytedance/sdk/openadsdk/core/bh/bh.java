package com.bytedance.sdk.openadsdk.core.bh;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes4.dex */
public class bh extends FrameLayout {
    private boolean bh;
    private int fxn;
    private Drawable gff;
    private Drawable hm;
    private int kg;
    private Drawable rb;

    /* renamed from: sg, reason: collision with root package name */
    private ValueAnimator f20103sg;
    private boolean tw;

    public bh(Context context) {
        super(context);
        this.fxn = 100;
    }

    private void fxn() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 10000);
        this.f20103sg = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(2000L);
        this.f20103sg.setRepeatCount(-1);
        this.f20103sg.setInterpolator(new LinearInterpolator());
        this.f20103sg.setRepeatMode(1);
        this.f20103sg.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.bh.bh.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                bh.this.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.f20103sg.start();
        setMax(10000);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.bh = true;
        if (this.rb != null) {
            fxn();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.bh = false;
        ValueAnimator valueAnimator = this.f20103sg;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f20103sg.removeAllUpdateListeners();
            this.f20103sg = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            ValueAnimator valueAnimator = this.f20103sg;
            if (valueAnimator == null || this.tw) {
                return;
            }
            this.tw = true;
            valueAnimator.pause();
            return;
        }
        if (this.tw) {
            this.tw = false;
            ValueAnimator valueAnimator2 = this.f20103sg;
            if (valueAnimator2 != null) {
                valueAnimator2.resume();
            } else {
                fxn();
            }
        }
    }

    public void setIndeterminateDrawable(Drawable drawable) {
        this.rb = drawable;
        setProgressDrawable(drawable);
        if (this.bh && this.f20103sg == null) {
            fxn();
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(jq.fxn(this, layoutParams));
    }

    public void setMax(int i) {
        this.fxn = i;
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
    }

    public void setProgress(int i) {
        this.kg = i;
        Drawable drawable = this.gff;
        if (drawable != null) {
            drawable.setLevel((int) ((i * 10000.0f) / this.fxn));
        }
    }

    public void setProgressDrawable(Drawable drawable) {
        this.hm = drawable;
        setBackground(drawable);
        Drawable drawable2 = this.hm;
        if (drawable2 instanceof LayerDrawable) {
            int numberOfLayers = ((LayerDrawable) drawable2).getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                Drawable drawable3 = ((LayerDrawable) this.hm).getDrawable(i);
                if ((drawable3 instanceof ScaleDrawable) || (drawable3 instanceof ClipDrawable)) {
                    this.gff = drawable3;
                }
            }
        }
        Drawable drawable4 = this.hm;
        if (drawable4 instanceof RotateDrawable) {
            this.gff = drawable4;
        }
    }

    public bh(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.fxn = 100;
    }
}
