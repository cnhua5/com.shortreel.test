package com.bytedance.sdk.shortplay.api.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.shortplay.a.p;

/* loaded from: classes4.dex */
public class PSPlayLoadingView extends View {
    private LoadingDrawable a;

    public static class LoadingDrawable extends Drawable implements Animatable {
        private final Context a;
        private final int k;
        private boolean l;
        private Paint m;
        private float n;
        private float r;
        private float s;
        private float t;
        private float u;
        private final float b = 0.25f;
        private final float c = 0.375f;
        private final float d = 0.16f;
        private final float e = 0.32f;
        private final float f = 400.0f;
        private final long g = 17;
        private final PorterDuffXfermode h = new PorterDuffXfermode(PorterDuff.Mode.XOR);
        private int o = 0;
        private long p = -1;
        private int q = -1;
        private final int i = Color.parseColor("#FE2C55");
        private final int j = Color.parseColor("#25F4EE");

        public LoadingDrawable(Context context) {
            this.a = context;
            this.k = p.a(context, 36);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            if (isRunning()) {
                long jNanoTime = System.nanoTime() / 1000000;
                if (this.p < 0) {
                    this.p = jNanoTime;
                }
                float f = (jNanoTime - this.p) / 400.0f;
                this.n = f;
                int i = (int) f;
                boolean z = ((this.o + i) & 1) == 1;
                float f2 = f - i;
                this.n = f2;
                float f3 = ((double) f2) < 0.5d ? f2 * 2.0f * f2 : ((f2 * 2.0f) * (2.0f - f2)) - 1.0f;
                int i2 = this.q;
                int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, i2, i2, this.m, 31);
                float f4 = (this.u * f3) + this.t;
                double d = f3;
                float f5 = f3 * 2.0f;
                if (d >= 0.5d) {
                    f5 = 2.0f - f5;
                }
                float f6 = this.s;
                float f7 = (0.25f * f5 * f6) + f6;
                this.m.setColor(z ? this.j : this.i);
                canvas.drawCircle(f4, this.r, f7, this.m);
                float f8 = this.q - f4;
                float f9 = this.s;
                float f10 = f9 - ((f5 * 0.375f) * f9);
                this.m.setColor(z ? this.i : this.j);
                this.m.setXfermode(this.h);
                canvas.drawCircle(f8, this.r, f10, this.m);
                this.m.setXfermode(null);
                canvas.restoreToCount(iSaveLayer);
                Drawable.Callback callback = getCallback();
                if (callback != null) {
                    callback.invalidateDrawable(this);
                }
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.k;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.k;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -1;
        }

        @Override // android.graphics.drawable.Animatable
        public boolean isRunning() {
            return this.l;
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(@NonNull Rect rect) {
            super.onBoundsChange(rect);
            setProgressBarInfo(Math.max(rect.width(), rect.height()));
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            Paint paint = this.m;
            if (paint != null) {
                paint.setAlpha(i);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
            Paint paint = this.m;
            if (paint != null) {
                paint.setColorFilter(colorFilter);
            }
        }

        public void setProgressBarInfo(int i) {
            this.q = i;
            this.r = i / 2.0f;
            float f = (i >> 1) * 0.32f;
            this.s = f;
            float f2 = (i * 0.16f) + f;
            this.t = f2;
            this.u = i - (f2 * 2.0f);
        }

        @Override // android.graphics.drawable.Animatable
        public void start() {
            this.p = -1L;
            if (this.m == null) {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setDither(true);
                paint.setStyle(Paint.Style.FILL);
                this.m = paint;
            }
            this.l = true;
            Drawable.Callback callback = getCallback();
            if (callback != null) {
                callback.invalidateDrawable(this);
            }
        }

        @Override // android.graphics.drawable.Animatable
        public void stop() {
            this.l = false;
            this.n = 0.0f;
        }
    }

    public PSPlayLoadingView(Context context) {
        super(context);
        a();
    }

    private void a() {
        LoadingDrawable loadingDrawable = new LoadingDrawable(getContext());
        this.a = loadingDrawable;
        setBackground(loadingDrawable);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.stop();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            this.a.start();
        } else {
            this.a.stop();
        }
    }

    public PSPlayLoadingView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public PSPlayLoadingView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
