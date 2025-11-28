package com.thinkup.basead.ui.simpleview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public class SimpleCircleView extends View {
    private Paint m;
    private final long n;
    ValueAnimator o;
    private final float o0;
    private final float oo;

    /* renamed from: com.thinkup.basead.ui.simpleview.SimpleCircleView$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SimpleCircleView.this.setScaleX(0.1f);
            SimpleCircleView.this.setScaleY(0.1f);
            SimpleCircleView.this.o = ValueAnimator.ofFloat(0.1f, Math.max((SimpleCircleView.this.getWidth() <= 0 || SimpleCircleView.this.getHeight() <= 0) ? 3.0f : (float) (Math.hypot(SimpleCircleView.this.getWidth() / 2, SimpleCircleView.this.getHeight() / 2) / (Math.min(SimpleCircleView.this.getWidth(), SimpleCircleView.this.getHeight()) / 2)), 3.0f));
            SimpleCircleView.this.o.setDuration(500L);
            SimpleCircleView.this.o.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.thinkup.basead.ui.simpleview.SimpleCircleView.1.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                    try {
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        SimpleCircleView.this.setScaleX(fFloatValue);
                        SimpleCircleView.this.setScaleY(fFloatValue);
                    } catch (Throwable unused) {
                        SimpleCircleView.this.setScaleX(3.0f);
                        SimpleCircleView.this.setScaleY(3.0f);
                    }
                }
            });
            SimpleCircleView.this.o.start();
        }
    }

    public SimpleCircleView(Context context) {
        this(context, null);
    }

    private void o() {
        Paint paint = new Paint();
        this.m = paint;
        paint.setColor(1711276032);
        this.m.setAntiAlias(true);
        post(new AnonymousClass1());
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2;
        float height = getHeight() / 2;
        canvas.drawCircle(width, height, Math.min(width, height), this.m);
    }

    public SimpleCircleView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SimpleCircleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = 500L;
        this.o0 = 0.1f;
        this.oo = 3.0f;
        Paint paint = new Paint();
        this.m = paint;
        paint.setColor(1711276032);
        this.m.setAntiAlias(true);
        post(new AnonymousClass1());
    }
}
