package com.thinkup.expressad.videocommon.view;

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
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.widget.TUImageView;

/* loaded from: classes7.dex */
public class RoundImageView extends TUImageView {
    private static final int n = 0;
    private static final String nm = "state_type";
    private static final String nn = "state_border_radius";
    private static final String no = "state_instance";
    private static final String o = "RoundImageView";
    private static final int o0 = 1;
    private static final int oo = 5;
    private int m;
    private int m0;
    private BitmapShader mm;
    private int mn;
    private Matrix mo;
    private RectF n0;
    private int om;
    private Paint on;

    public RoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mo = new Matrix();
        Paint paint = new Paint();
        this.on = paint;
        paint.setAntiAlias(true);
        this.om = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.m = 1;
    }

    private void o() {
        Bitmap bitmapO;
        try {
            Drawable drawable = getDrawable();
            if (drawable == null || (bitmapO = o(drawable)) == null || bitmapO.isRecycled()) {
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.mm = new BitmapShader(bitmapO, tileMode, tileMode);
            int i = this.m;
            float fMax = 1.0f;
            if (i == 0) {
                fMax = (this.mn * 1.0f) / Math.min(bitmapO.getWidth(), bitmapO.getHeight());
            } else if (i == 1) {
                fMax = Math.max((getWidth() * 1.0f) / bitmapO.getWidth(), (getHeight() * 1.0f) / bitmapO.getHeight());
            }
            this.mo.setScale(fMax, fMax);
            this.mm.setLocalMatrix(this.mo);
            this.on.setShader(this.mm);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.widget.TUImageView, android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmapO;
        try {
            if (getDrawable() == null) {
                return;
            }
            try {
                Drawable drawable = getDrawable();
                if (drawable != null && (bitmapO = o(drawable)) != null && !bitmapO.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.mm = new BitmapShader(bitmapO, tileMode, tileMode);
                    int i = this.m;
                    float fMax = 1.0f;
                    if (i == 0) {
                        fMax = (this.mn * 1.0f) / Math.min(bitmapO.getWidth(), bitmapO.getHeight());
                    } else if (i == 1) {
                        fMax = Math.max((getWidth() * 1.0f) / bitmapO.getWidth(), (getHeight() * 1.0f) / bitmapO.getHeight());
                    }
                    this.mo.setScale(fMax, fMax);
                    this.mm.setLocalMatrix(this.mo);
                    this.on.setShader(this.mm);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            if (this.m != 1) {
                int i2 = this.m0;
                canvas.drawCircle(i2, i2, i2, this.on);
            } else {
                RectF rectF = this.n0;
                int i3 = this.om;
                canvas.drawRoundRect(rectF, i3, i3, this.on);
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.m == 0) {
            int iMin = Math.min(getMeasuredWidth(), getMeasuredHeight());
            this.mn = iMin;
            this.m0 = iMin / 2;
            setMeasuredDimension(iMin, iMin);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable(no);
        if (parcelable2 == null) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        super.onRestoreInstanceState(parcelable2);
        this.m = bundle.getInt(nm);
        this.om = bundle.getInt(nn);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(no, super.onSaveInstanceState());
        bundle.putInt(nm, this.m);
        bundle.putInt(nn, this.om);
        return bundle;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.m == 1) {
            this.n0 = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public void setBorderRadius(int i) {
        int iM = oom.m(getContext(), i);
        if (this.om != iM) {
            this.om = iM;
            invalidate();
        }
    }

    public void setType(int i) {
        if (this.m != i) {
            this.m = i;
            if (i != 1 && i != 0) {
                this.m = 0;
            }
            requestLayout();
        }
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mo = new Matrix();
        Paint paint = new Paint();
        this.on = paint;
        paint.setAntiAlias(true);
        this.om = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.m = 1;
    }

    public RoundImageView(Context context) {
        super(context);
        this.mo = new Matrix();
        Paint paint = new Paint();
        this.on = paint;
        paint.setAntiAlias(true);
        this.om = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.m = 1;
    }

    private static Bitmap o(Drawable drawable) {
        try {
            if (drawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }
}
