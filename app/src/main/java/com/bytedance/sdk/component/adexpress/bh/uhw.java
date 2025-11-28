package com.bytedance.sdk.component.adexpress.bh;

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
import android.widget.ImageView;
import p154OooOoOooOo.C1418oOooOoOooO;

/* loaded from: classes3.dex */
public class uhw extends ImageView {
    private Paint fxn;
    private int gff;
    private Matrix hm;
    private int kg;

    public uhw(Context context) {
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
        Drawable drawable = getDrawable();
        if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(drawable)) {
            super.onDraw(canvas);
            return;
        }
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        Bitmap bitmapFxn = fxn(drawable);
        if (bitmapFxn == null) {
            super.onDraw(canvas);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        BitmapShader bitmapShader = new BitmapShader(bitmapFxn, tileMode, tileMode);
        float fMax = (bitmapFxn.getWidth() == getWidth() && bitmapFxn.getHeight() == getHeight()) ? 1.0f : Math.max((getWidth() * 1.0f) / bitmapFxn.getWidth(), (getHeight() * 1.0f) / bitmapFxn.getHeight());
        this.hm.setScale(fMax, fMax);
        bitmapShader.setLocalMatrix(this.hm);
        this.fxn.setShader(bitmapShader);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.kg, this.gff, this.fxn);
    }

    public void setXRound(int i) {
        this.kg = i;
        postInvalidate();
    }

    public void setYRound(int i) {
        this.gff = i;
        postInvalidate();
    }

    public uhw(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public uhw(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.kg = 25;
        this.gff = 25;
        Paint paint = new Paint();
        this.fxn = paint;
        paint.setAntiAlias(true);
        this.fxn.setFilterBitmap(true);
        this.hm = new Matrix();
    }
}
