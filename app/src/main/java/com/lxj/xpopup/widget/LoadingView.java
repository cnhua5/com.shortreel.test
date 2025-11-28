package com.lxj.xpopup.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.lxj.xpopup.util.O000oO000o;

/* loaded from: classes6.dex */
public class LoadingView extends View {
    private ArgbEvaluator argbEvaluator;
    float avgAngle;
    float centerX;
    float centerY;
    private int endColor;
    float endX;
    private Runnable increaseTask;
    int lineCount;
    private Paint paint;
    private float radius;
    private float radiusOffset;
    private int startColor;
    float startX;
    private float stokeWidth;
    int time;

    public LoadingView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        start();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.increaseTask);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.lineCount - 1;
        while (i >= 0) {
            int iAbs = Math.abs(this.time + i);
            this.paint.setColor(((Integer) this.argbEvaluator.evaluate((((iAbs % r2) + 1) * 1.0f) / this.lineCount, Integer.valueOf(this.startColor), Integer.valueOf(this.endColor))).intValue());
            float f = this.startX;
            float f2 = this.centerY;
            Canvas canvas2 = canvas;
            canvas2.drawLine(f, f2, this.endX, f2, this.paint);
            canvas2.drawCircle(this.startX, this.centerY, this.stokeWidth / 2.0f, this.paint);
            canvas2.drawCircle(this.endX, this.centerY, this.stokeWidth / 2.0f, this.paint);
            canvas2.rotate(this.avgAngle, this.centerX, this.centerY);
            i--;
            canvas = canvas2;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        this.radius = measuredWidth;
        this.radiusOffset = measuredWidth / 2.5f;
        this.centerX = getMeasuredWidth() / 2.0f;
        this.centerY = getMeasuredHeight() / 2.0f;
        float fM12062O0o00O0o00 = O000oO000o.m12062O0o00O0o00(getContext(), 2.0f);
        this.stokeWidth = fM12062O0o00O0o00;
        this.paint.setStrokeWidth(fM12062O0o00O0o00);
        float f = this.centerX + this.radiusOffset;
        this.startX = f;
        this.endX = f + (this.radius / 3.0f);
    }

    public void start() {
        removeCallbacks(this.increaseTask);
        postDelayed(this.increaseTask, 80L);
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.stokeWidth = 2.0f;
        this.argbEvaluator = new ArgbEvaluator();
        this.startColor = Color.parseColor("#EEEEEE");
        this.endColor = Color.parseColor("#111111");
        this.lineCount = 10;
        this.avgAngle = 360.0f / 10;
        this.time = 0;
        this.increaseTask = new Runnable() { // from class: com.lxj.xpopup.widget.LoadingView.1
            @Override // java.lang.Runnable
            public void run() {
                LoadingView loadingView = LoadingView.this;
                loadingView.time++;
                loadingView.postInvalidate(0, 0, loadingView.getMeasuredWidth(), LoadingView.this.getMeasuredHeight());
                LoadingView loadingView2 = LoadingView.this;
                loadingView2.postDelayed(loadingView2.increaseTask, 80L);
            }
        };
        this.paint = new Paint(1);
        float fM12062O0o00O0o00 = O000oO000o.m12062O0o00O0o00(context, this.stokeWidth);
        this.stokeWidth = fM12062O0o00O0o00;
        this.paint.setStrokeWidth(fM12062O0o00O0o00);
    }
}
