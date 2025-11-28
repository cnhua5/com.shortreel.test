package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import p154OooOoOooOo.C1418oOooOoOooO;

/* loaded from: classes4.dex */
public class rmu extends com.bytedance.sdk.openadsdk.core.bh.hm {
    private BitmapShader bh;
    private final Paint fxn;
    private int gff;
    private final Matrix hm;
    private int kg;
    private final RectF rb;

    public rmu(Context context) {
        this(context, null);
    }

    private Bitmap fxn(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = drawable.getIntrinsicWidth() <= 0 ? getWidth() : drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight() <= 0 ? getHeight() : drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmapFxn;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(drawable)) {
            super.onDraw(canvas);
            return;
        }
        if (this.bh == null && (bitmapFxn = fxn(drawable)) != null) {
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.bh = new BitmapShader(bitmapFxn, tileMode, tileMode);
            float fMax = (bitmapFxn.getWidth() == getWidth() && bitmapFxn.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / bitmapFxn.getWidth(), (getHeight() * 1.0f) / bitmapFxn.getHeight());
            this.hm.setScale(fMax, fMax);
            this.bh.setLocalMatrix(this.hm);
        }
        BitmapShader bitmapShader = this.bh;
        if (bitmapShader == null) {
            super.onDraw(canvas);
        } else {
            this.fxn.setShader(bitmapShader);
            canvas.drawRoundRect(this.rb, this.kg, this.gff, this.fxn);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.rb.set(0.0f, 0.0f, i, i2);
    }

    public void setXRound(int i) {
        this.kg = i;
        postInvalidate();
    }

    public void setYRound(int i) {
        this.gff = i;
        postInvalidate();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        this.bh = null;
    }

    public rmu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public rmu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.kg = 25;
        this.gff = 25;
        this.rb = new RectF();
        Paint paint = new Paint();
        this.fxn = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        this.hm = new Matrix();
    }
}
