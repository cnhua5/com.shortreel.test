package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;

/* loaded from: classes4.dex */
public class ckl extends com.bytedance.sdk.openadsdk.core.bh.tw {
    private Paint fxn;
    private int gff;
    private RectF kg;

    public ckl(Context context) {
        this(context, null);
    }

    private void fxn() {
        setTextColor(-1);
        Paint paint = new Paint();
        this.fxn = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.fxn.setColor(Color.parseColor("#99333333"));
        this.fxn.setAntiAlias(true);
        this.fxn.setStrokeWidth(0.0f);
        this.kg = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.kg;
        float f = rectF.bottom;
        canvas.drawRoundRect(rectF, f / 2.0f, f / 2.0f, this.fxn);
        canvas.translate((this.kg.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bh.tw, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            this.kg.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        int iMeasureText = (int) getPaint().measureText("00");
        this.gff = iMeasureText;
        if (measuredWidth < iMeasureText) {
            measuredWidth = iMeasureText;
        }
        int i3 = measuredWidth + ((measuredHeight / 2) * 2);
        setMeasuredDimension(i3, measuredHeight);
        this.kg.set(0.0f, 0.0f, i3, measuredHeight);
    }

    public ckl(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ckl(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.gff = 0;
        fxn();
    }
}
