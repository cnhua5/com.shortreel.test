package com.thinkup.core.basead.ui.web;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;

/* loaded from: classes7.dex */
public class WebProgressBarView extends View {
    int m;
    Paint n;
    int o;

    public WebProgressBarView(Context context) {
        super(context);
        o();
    }

    private void o() {
        this.m = -14522893;
        Paint paint = new Paint();
        this.n = paint;
        paint.setColor(this.m);
        this.n.setAntiAlias(true);
        this.n.setDither(true);
        this.o = 0;
        setBackgroundColor(ViewCompat.MEASURED_SIZE_MASK);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.drawRect(0.0f, 0.0f, (getWidth() * this.o) / 100, getHeight(), this.n);
        canvas.restore();
    }

    public void setProgress(int i) {
        this.o = i;
        postInvalidate();
    }

    public WebProgressBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o();
    }

    public WebProgressBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        o();
    }
}
