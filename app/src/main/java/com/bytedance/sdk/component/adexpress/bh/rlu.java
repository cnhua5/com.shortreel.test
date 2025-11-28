package com.bytedance.sdk.component.adexpress.bh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes3.dex */
public class rlu extends ImageView {
    private boolean bh;
    private int dgx;
    private Movie fxn;
    private int gff;
    private int hie;
    private AnimatedImageDrawable hm;
    private float jq;
    private long kg;
    private volatile boolean mvp;
    private boolean rb;
    private boolean rlu;

    /* renamed from: sg, reason: collision with root package name */
    private float f19956sg;
    private float tw;
    private boolean zu;

    public rlu(Context context) {
        super(context);
        this.rb = Build.VERSION.SDK_INT >= 28;
        this.bh = false;
        this.rlu = true;
        this.zu = true;
        fxn();
    }

    private void gff() {
        if (this.fxn == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.kg == 0) {
            this.kg = jUptimeMillis;
        }
        int iDuration = this.fxn.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        if (this.zu || Math.abs(iDuration - this.gff) >= 60) {
            this.gff = (int) ((jUptimeMillis - this.kg) % iDuration);
        } else {
            this.gff = iDuration;
            this.mvp = true;
        }
    }

    private void kg() {
        if (this.fxn == null || this.rb || !this.rlu) {
            return;
        }
        postInvalidateOnAnimation();
    }

    private void setDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        setImageDrawable(drawable);
        if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(drawable)) {
            AnimatedImageDrawable animatedImageDrawableM3993oOooOoOooO = C1419oOooooOooo.m3993oOooOoOooO(drawable);
            this.hm = animatedImageDrawableM3993oOooOoOooO;
            if (!this.mvp) {
                animatedImageDrawableM3993oOooOoOooO.start();
            }
            if (!this.zu) {
                animatedImageDrawableM3993oOooOoOooO.setRepeatCount(0);
            }
        }
        kg();
    }

    public void fxn() {
        if (this.rb) {
            return;
        }
        setLayerType(1, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.fxn == null || this.rb) {
            super.onDraw(canvas);
            return;
        }
        try {
            if (this.mvp) {
                fxn(canvas);
                return;
            }
            gff();
            fxn(canvas);
            kg();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.fxn != null && !this.rb) {
            this.f19956sg = (getWidth() - this.hie) / 2.0f;
            this.tw = (getHeight() - this.dgx) / 2.0f;
        }
        this.rlu = getVisibility() == 0;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        Movie movie;
        int size;
        int size2;
        super.onMeasure(i, i2);
        if (this.rb || (movie = this.fxn) == null) {
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.fxn.height();
        float fMax = 1.0f / Math.max((View.MeasureSpec.getMode(i) == 0 || iWidth <= (size2 = View.MeasureSpec.getSize(i))) ? 1.0f : iWidth / size2, (View.MeasureSpec.getMode(i2) == 0 || iHeight <= (size = View.MeasureSpec.getSize(i2))) ? 1.0f : iHeight / size);
        this.jq = fMax;
        int i3 = (int) (iWidth * fMax);
        this.hie = i3;
        int i4 = (int) (iHeight * fMax);
        this.dgx = i4;
        setMeasuredDimension(i3, i4);
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (this.fxn != null) {
            this.rlu = i == 1;
            kg();
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (this.fxn != null) {
            this.rlu = i == 0;
            kg();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.fxn != null) {
            this.rlu = i == 0;
            kg();
        }
    }

    public void setRepeatConfig(boolean z) {
        AnimatedImageDrawable animatedImageDrawable;
        this.zu = z;
        if (z) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 28 || (animatedImageDrawable = this.hm) == null) {
                return;
            }
            animatedImageDrawable.setRepeatCount(0);
        } catch (Exception unused) {
        }
    }

    private void fxn(Canvas canvas) {
        Movie movie = this.fxn;
        if (movie == null) {
            return;
        }
        movie.setTime(this.gff);
        float f = this.jq;
        if (f == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.fxn.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f, f);
            Movie movie2 = this.fxn;
            float f2 = this.f19956sg;
            float f3 = this.jq;
            movie2.draw(canvas, f2 / f3, this.tw / f3);
        }
        canvas.restore();
    }
}
