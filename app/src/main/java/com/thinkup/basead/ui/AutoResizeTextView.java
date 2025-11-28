package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes7.dex */
public class AutoResizeTextView extends TextView {
    private static final int m = 5;
    private static final int o = 1000;
    private TextPaint n;
    private float o0;
    private boolean om;
    private boolean on;
    private float oo;

    public AutoResizeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = 1.0f;
        this.oo = 0.0f;
        this.om = false;
        this.on = false;
        o();
    }

    private void m() {
        CharSequence text = getText();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        if (width == 0 || height == 0 || TextUtils.isEmpty(text)) {
            return;
        }
        this.on = true;
        int textSize = (int) getTextSize();
        while (textSize >= 5) {
            this.n.setTextSize(textSize);
            int iMeasureText = (int) this.n.measureText(text, 0, text.length());
            int height2 = new StaticLayout(text, this.n, width, Layout.Alignment.ALIGN_NORMAL, this.o0, this.oo, true).getHeight();
            if (iMeasureText < width && height2 < height) {
                break;
            } else {
                textSize--;
            }
        }
        setTextSize(0, textSize);
        this.on = false;
        this.om = false;
        invalidate();
    }

    private void o() {
        this.n = new TextPaint();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.on) {
            return;
        }
        if (!this.om) {
            super.onDraw(canvas);
            return;
        }
        CharSequence text = getText();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        if (width == 0 || height == 0 || TextUtils.isEmpty(text)) {
            return;
        }
        this.on = true;
        int textSize = (int) getTextSize();
        while (textSize >= 5) {
            this.n.setTextSize(textSize);
            int iMeasureText = (int) this.n.measureText(text, 0, text.length());
            int height2 = new StaticLayout(text, this.n, width, Layout.Alignment.ALIGN_NORMAL, this.o0, this.oo, true).getHeight();
            if (iMeasureText < width && height2 < height) {
                break;
            } else {
                textSize--;
            }
        }
        setTextSize(0, textSize);
        this.on = false;
        this.om = false;
        invalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.om = true;
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.om = true;
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.o0 = f2;
        this.oo = f;
    }

    private int o(CharSequence charSequence, int i) {
        return new StaticLayout(charSequence, this.n, i, Layout.Alignment.ALIGN_NORMAL, this.o0, this.oo, true).getHeight();
    }

    public AutoResizeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0 = 1.0f;
        this.oo = 0.0f;
        this.om = false;
        this.on = false;
        o();
    }

    public AutoResizeTextView(Context context) {
        super(context);
        this.o0 = 1.0f;
        this.oo = 0.0f;
        this.om = false;
        this.on = false;
        o();
    }
}
