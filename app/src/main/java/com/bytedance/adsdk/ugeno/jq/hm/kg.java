package com.bytedance.adsdk.ugeno.jq.hm;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import java.util.HashSet;
import p154OooOoOooOo.C1418oOooOoOooO;

/* loaded from: classes3.dex */
public class kg extends Drawable {
    private final int bh;
    private float ckl;
    private final RectF dgx;
    private ImageView.ScaleType dx;
    private final RectF gff;
    private final Matrix hie;
    private final Bitmap hm;
    private float je;
    private final Paint jq;
    private Shader.TileMode mvp;
    private final Paint rb;
    private Shader.TileMode rlu;
    private boolean rmu;

    /* renamed from: sg, reason: collision with root package name */
    private final int f19932sg;
    private final RectF tw;
    private ColorStateList ud;
    private final boolean[] xdg;
    private boolean zu;
    private final RectF fxn = new RectF();
    private final RectF kg = new RectF();

    /* renamed from: com.bytedance.adsdk.ugeno.jq.hm.kg$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] fxn;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            fxn = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                fxn[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                fxn[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                fxn[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                fxn[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                fxn[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                fxn[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public kg(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.gff = rectF;
        this.tw = new RectF();
        this.hie = new Matrix();
        this.dgx = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.mvp = tileMode;
        this.rlu = tileMode;
        this.zu = true;
        this.ckl = 0.0f;
        this.xdg = new boolean[]{true, true, true, true};
        this.rmu = false;
        this.je = 0.0f;
        this.ud = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.dx = ImageView.ScaleType.FIT_CENTER;
        this.hm = bitmap;
        int width = bitmap.getWidth();
        this.bh = width;
        int height = bitmap.getHeight();
        this.f19932sg = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.rb = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.jq = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.ud.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        paint2.setStrokeWidth(this.je);
    }

    public static kg fxn(Bitmap bitmap) {
        if (bitmap != null) {
            return new kg(bitmap);
        }
        return null;
    }

    public static Bitmap kg(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.zu) {
            BitmapShader bitmapShader = new BitmapShader(this.hm, this.mvp, this.rlu);
            Shader.TileMode tileMode = this.mvp;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.rlu == tileMode2) {
                bitmapShader.setLocalMatrix(this.hie);
            }
            this.rb.setShader(bitmapShader);
            this.zu = false;
        }
        if (this.rmu) {
            if (this.je <= 0.0f) {
                canvas.drawOval(this.kg, this.rb);
                return;
            } else {
                canvas.drawOval(this.kg, this.rb);
                canvas.drawOval(this.tw, this.jq);
                return;
            }
        }
        if (!fxn(this.xdg)) {
            canvas.drawRect(this.kg, this.rb);
            if (this.je > 0.0f) {
                canvas.drawRect(this.tw, this.jq);
                return;
            }
            return;
        }
        float f = this.ckl;
        if (this.je <= 0.0f) {
            canvas.drawRoundRect(this.kg, f, f, this.rb);
            fxn(canvas);
        } else {
            canvas.drawRoundRect(this.kg, f, f, this.rb);
            canvas.drawRoundRect(this.tw, f, f, this.jq);
            fxn(canvas);
            kg(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.rb.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.rb.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f19932sg;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.bh;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.ud.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.fxn.set(rect);
        fxn();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState = this.ud.getColorForState(iArr, 0);
        if (this.jq.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.jq.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.rb.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.rb.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.rb.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.rb.setFilterBitmap(z);
        invalidateSelf();
    }

    public static Drawable fxn(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof kg) {
                return drawable;
            }
            if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(drawable)) {
                return drawable;
            }
            if (drawable instanceof LayerDrawable) {
                Drawable.ConstantState constantState = drawable.mutate().getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i), fxn(layerDrawable.getDrawable(i)));
                }
                return layerDrawable;
            }
        }
        Bitmap bitmapKg = kg(drawable);
        return bitmapKg != null ? new kg(bitmapKg) : drawable;
    }

    private void kg(Canvas canvas) {
        float f;
        float f2;
        if (kg(this.xdg) || this.ckl == 0.0f) {
            return;
        }
        RectF rectF = this.kg;
        float f3 = rectF.left;
        float f4 = rectF.top;
        float fWidth = rectF.width() + f3;
        float fHeight = f4 + this.kg.height();
        float f5 = this.ckl;
        float f6 = this.je / 2.0f;
        if (this.xdg[0]) {
            f = f4;
        } else {
            f = f4;
            canvas.drawLine(f3 - f6, f4, f3 + f5, f, this.jq);
            canvas.drawLine(f3, f - f6, f3, f + f5, this.jq);
        }
        if (!this.xdg[1]) {
            float f7 = f;
            canvas.drawLine((fWidth - f5) - f6, f7, fWidth, f, this.jq);
            canvas.drawLine(fWidth, f7 - f6, fWidth, f7 + f5, this.jq);
            fWidth = fWidth;
        }
        if (this.xdg[2]) {
            f2 = fHeight;
        } else {
            canvas.drawLine((fWidth - f5) - f6, fHeight, fWidth + f6, fHeight, this.jq);
            float f8 = fWidth;
            canvas.drawLine(f8, fHeight - f5, fWidth, fHeight, this.jq);
            f2 = fHeight;
        }
        if (this.xdg[3]) {
            return;
        }
        canvas.drawLine(f3 - f6, f2, f3 + f5, f2, this.jq);
        canvas.drawLine(f3, f2 - f5, f3, f2, this.jq);
    }

    private void fxn() {
        float fWidth;
        float fHeight;
        int i = AnonymousClass1.fxn[this.dx.ordinal()];
        if (i == 1) {
            this.tw.set(this.fxn);
            RectF rectF = this.tw;
            float f = this.je;
            rectF.inset(f / 2.0f, f / 2.0f);
            this.hie.reset();
            this.hie.setTranslate((int) (((this.tw.width() - this.bh) * 0.5f) + 0.5f), (int) (((this.tw.height() - this.f19932sg) * 0.5f) + 0.5f));
        } else if (i == 2) {
            this.tw.set(this.fxn);
            RectF rectF2 = this.tw;
            float f2 = this.je;
            rectF2.inset(f2 / 2.0f, f2 / 2.0f);
            this.hie.reset();
            float fWidth2 = 0.0f;
            if (this.bh * this.tw.height() > this.tw.width() * this.f19932sg) {
                fWidth = this.tw.height() / this.f19932sg;
                fHeight = 0.0f;
                fWidth2 = (this.tw.width() - (this.bh * fWidth)) * 0.5f;
            } else {
                fWidth = this.tw.width() / this.bh;
                fHeight = (this.tw.height() - (this.f19932sg * fWidth)) * 0.5f;
            }
            this.hie.setScale(fWidth, fWidth);
            Matrix matrix = this.hie;
            float f3 = this.je;
            matrix.postTranslate(((int) (fWidth2 + 0.5f)) + (f3 / 2.0f), ((int) (fHeight + 0.5f)) + (f3 / 2.0f));
        } else if (i == 3) {
            this.hie.reset();
            float fMin = (((float) this.bh) > this.fxn.width() || ((float) this.f19932sg) > this.fxn.height()) ? Math.min(this.fxn.width() / this.bh, this.fxn.height() / this.f19932sg) : 1.0f;
            float fWidth3 = (int) (((this.fxn.width() - (this.bh * fMin)) * 0.5f) + 0.5f);
            float fHeight2 = (int) (((this.fxn.height() - (this.f19932sg * fMin)) * 0.5f) + 0.5f);
            this.hie.setScale(fMin, fMin);
            this.hie.postTranslate(fWidth3, fHeight2);
            this.tw.set(this.gff);
            this.hie.mapRect(this.tw);
            RectF rectF3 = this.tw;
            float f4 = this.je;
            rectF3.inset(f4 / 2.0f, f4 / 2.0f);
            this.hie.setRectToRect(this.gff, this.tw, Matrix.ScaleToFit.FILL);
        } else if (i == 5) {
            this.tw.set(this.gff);
            this.hie.setRectToRect(this.gff, this.fxn, Matrix.ScaleToFit.END);
            this.hie.mapRect(this.tw);
            RectF rectF4 = this.tw;
            float f5 = this.je;
            rectF4.inset(f5 / 2.0f, f5 / 2.0f);
            this.hie.setRectToRect(this.gff, this.tw, Matrix.ScaleToFit.FILL);
        } else if (i == 6) {
            this.tw.set(this.gff);
            this.hie.setRectToRect(this.gff, this.fxn, Matrix.ScaleToFit.START);
            this.hie.mapRect(this.tw);
            RectF rectF5 = this.tw;
            float f6 = this.je;
            rectF5.inset(f6 / 2.0f, f6 / 2.0f);
            this.hie.setRectToRect(this.gff, this.tw, Matrix.ScaleToFit.FILL);
        } else if (i != 7) {
            this.tw.set(this.gff);
            this.hie.setRectToRect(this.gff, this.fxn, Matrix.ScaleToFit.CENTER);
            this.hie.mapRect(this.tw);
            RectF rectF6 = this.tw;
            float f7 = this.je;
            rectF6.inset(f7 / 2.0f, f7 / 2.0f);
            this.hie.setRectToRect(this.gff, this.tw, Matrix.ScaleToFit.FILL);
        } else {
            this.tw.set(this.fxn);
            RectF rectF7 = this.tw;
            float f8 = this.je;
            rectF7.inset(f8 / 2.0f, f8 / 2.0f);
            this.hie.reset();
            this.hie.setRectToRect(this.gff, this.tw, Matrix.ScaleToFit.FILL);
        }
        this.kg.set(this.tw);
        this.zu = true;
    }

    public kg kg(Shader.TileMode tileMode) {
        if (this.rlu != tileMode) {
            this.rlu = tileMode;
            this.zu = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean kg(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return false;
            }
        }
        return true;
    }

    private void fxn(Canvas canvas) {
        if (kg(this.xdg) || this.ckl == 0.0f) {
            return;
        }
        RectF rectF = this.kg;
        float f = rectF.left;
        float f2 = rectF.top;
        float fWidth = rectF.width() + f;
        float fHeight = this.kg.height() + f2;
        float f3 = this.ckl;
        if (!this.xdg[0]) {
            this.dgx.set(f, f2, f + f3, f2 + f3);
            canvas.drawRect(this.dgx, this.rb);
        }
        if (!this.xdg[1]) {
            this.dgx.set(fWidth - f3, f2, fWidth, f3);
            canvas.drawRect(this.dgx, this.rb);
        }
        if (!this.xdg[2]) {
            this.dgx.set(fWidth - f3, fHeight - f3, fWidth, fHeight);
            canvas.drawRect(this.dgx, this.rb);
        }
        if (this.xdg[3]) {
            return;
        }
        this.dgx.set(f, fHeight - f3, f3 + f, fHeight);
        canvas.drawRect(this.dgx, this.rb);
    }

    public kg fxn(float f, float f2, float f3, float f4) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f));
        hashSet.add(Float.valueOf(f2));
        hashSet.add(Float.valueOf(f3));
        hashSet.add(Float.valueOf(f4));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() <= 1) {
            if (!hashSet.isEmpty()) {
                float fFloatValue = ((Float) hashSet.iterator().next()).floatValue();
                if (!Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue) && fFloatValue >= 0.0f) {
                    this.ckl = fFloatValue;
                } else {
                    throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(fFloatValue)));
                }
            } else {
                this.ckl = 0.0f;
            }
            boolean[] zArr = this.xdg;
            zArr[0] = f > 0.0f;
            zArr[1] = f2 > 0.0f;
            zArr[2] = f3 > 0.0f;
            zArr[3] = f4 > 0.0f;
            return this;
        }
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    public kg fxn(float f) {
        this.je = f;
        this.jq.setStrokeWidth(f);
        return this;
    }

    public kg fxn(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.ud = colorStateList;
        this.jq.setColor(colorStateList.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        return this;
    }

    public kg fxn(boolean z) {
        this.rmu = z;
        return this;
    }

    public kg fxn(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.dx != scaleType) {
            this.dx = scaleType;
            fxn();
        }
        return this;
    }

    public kg fxn(Shader.TileMode tileMode) {
        if (this.mvp != tileMode) {
            this.mvp = tileMode;
            this.zu = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean fxn(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return true;
            }
        }
        return false;
    }
}
