package com.bytedance.adsdk.ugeno.jq.bh;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Log;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.fxn.sg;
import com.bytedance.adsdk.ugeno.fxn.tw;
import com.bytedance.adsdk.ugeno.hm;

/* loaded from: classes3.dex */
public class fxn extends TextView implements IAnimation, sg {
    private float bh;
    private hm fxn;
    private tw gff;
    private float hm;
    private float kg;
    private float rb;

    /* renamed from: sg, reason: collision with root package name */
    private float f19930sg;

    public fxn(Context context) {
        super(context);
        this.hm = -1.0f;
        this.bh = 1.0f;
        this.f19930sg = 0.0f;
        this.gff = new tw(this);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        hm hmVar = this.fxn;
        if (hmVar != null) {
            hmVar.kg(canvas);
        }
    }

    public void fxn(hm hmVar) {
        this.fxn = hmVar;
    }

    public float getBorderRadius() {
        return this.gff.fxn();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation, com.bytedance.adsdk.ugeno.fxn.sg
    public float getRipple() {
        return this.kg;
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.sg
    public float getRubIn() {
        return this.gff.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.sg
    public float getShine() {
        return this.gff.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.sg
    public float getStretch() {
        return this.gff.getStretch();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        hm hmVar = this.fxn;
        if (hmVar != null) {
            hmVar.sg();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hm hmVar = this.fxn;
        if (hmVar != null) {
            hmVar.tw();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        hm hmVar = this.fxn;
        if (hmVar != null) {
            hmVar.fxn(canvas, this);
            this.fxn.fxn(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hm hmVar = this.fxn;
        if (hmVar != null) {
            hmVar.fxn(i, i2, i3, i4);
        }
        if (z && this.hm > 0.0f) {
            fxn(((i3 - i) - getCompoundPaddingLeft()) - getCompoundPaddingRight(), ((i4 - i2) - getCompoundPaddingBottom()) - getCompoundPaddingTop());
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        hm hmVar = this.fxn;
        if (hmVar == null) {
            super.onMeasure(i, i2);
        } else {
            int[] iArrFxn = hmVar.fxn(i, i2);
            super.onMeasure(iArrFxn[0], iArrFxn[1]);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        hm hmVar = this.fxn;
        if (hmVar != null) {
            hmVar.kg(i, i2, i3, i3);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.gff.fxn(i);
    }

    public void setBorderRadius(float f) {
        tw twVar = this.gff;
        if (twVar != null) {
            twVar.fxn(f);
        }
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.bh = f2;
        this.f19930sg = f;
    }

    public void setMinTextSize(float f) {
        this.hm = f;
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f) {
        this.kg = f;
        tw twVar = this.gff;
        if (twVar != null) {
            twVar.kg(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        tw twVar = this.gff;
        if (twVar != null) {
            twVar.rb(f);
        }
    }

    public void setShine(float f) {
        tw twVar = this.gff;
        if (twVar != null) {
            twVar.gff(f);
        }
    }

    public void setStretch(float f) {
        tw twVar = this.gff;
        if (twVar != null) {
            twVar.hm(f);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        this.rb = getTextSize();
    }

    private void fxn(int i, int i2) {
        CharSequence text = getText();
        if (text == null || text.length() == 0 || i2 <= 0 || i <= 0 || this.rb == 0.0f) {
            return;
        }
        TextPaint paint = getPaint();
        float fMax = this.rb;
        int iFxn = fxn(text, paint, i, fMax);
        while (iFxn > i2 && fMax > this.hm) {
            Log.d("UGTextView", "resizeText: targetSize=" + fMax + "; mMinTextSize=" + this.hm);
            fMax = Math.max(fMax - 1.0f, this.hm);
            iFxn = fxn(text, paint, i, fMax);
        }
        Log.d("UGTextView", "resizeText: targetSize: ".concat(String.valueOf(fMax)));
        setTextSize(0, fMax);
        setLineSpacing(this.f19930sg, this.bh);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.rb = getTextSize();
    }

    private int fxn(CharSequence charSequence, TextPaint textPaint, int i, float f) {
        TextPaint textPaint2 = new TextPaint(textPaint);
        textPaint2.setTextSize(f);
        return new StaticLayout(charSequence, textPaint2, i, Layout.Alignment.ALIGN_NORMAL, this.bh, this.f19930sg, true).getHeight();
    }
}
