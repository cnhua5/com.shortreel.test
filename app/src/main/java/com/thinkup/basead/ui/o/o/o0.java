package com.thinkup.basead.ui.o.o;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewCompat;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class o0 extends o {
    private Paint m0;
    private RectF mm;
    private Bitmap mn;
    private Canvas mo;
    private int n0;
    private int nm;
    private int nn;
    private int no;
    private int o00;
    private int o0o;
    private Paint om;
    private Paint on;
    private int oo;

    public o0(View view) {
        super(view);
        if (view == null) {
            return;
        }
        this.o0o = o0o.o(view.getContext(), 5.0f);
        this.n0 = o0o.o(view.getContext(), 24.0f);
        this.nn = o0o.o(view.getContext(), 30.0f);
        this.oo = 20;
        Paint paint = new Paint(1);
        this.om = paint;
        paint.setColor(Color.parseColor("#cfffffff"));
        Paint paint2 = new Paint(1);
        this.on = paint2;
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.on.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        Paint paint3 = new Paint(1);
        this.m0 = paint3;
        paint3.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.om.setStrokeWidth(this.o0o);
        this.om.setMaskFilter(new BlurMaskFilter(this.oo, BlurMaskFilter.Blur.NORMAL));
        int i = -this.o0o;
        this.no = i;
        this.nm = i - this.nn;
    }

    @Override // com.thinkup.basead.ui.o.o.o
    public final void om() {
        super.om();
        if (this.o == null || this.n == 0 || this.o0 == 0) {
            return;
        }
        try {
            int i = (int) (this.n * 0.1d);
            this.nn = i;
            this.nm = this.no - i;
            RectF rectF = new RectF();
            this.mm = rectF;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            int i2 = this.n;
            rectF.right = i2;
            int i3 = this.o0;
            rectF.bottom = i3;
            this.mn = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            this.mo = new Canvas(this.mn);
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.basead.ui.o.o.o
    public final ValueAnimator oo() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1200L);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.thinkup.basead.ui.o.o.o0.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                View view = o0.this.o;
                if (view == null || view.getVisibility() != 0) {
                    return;
                }
                if (o0.this.mn == null && o0.this.mo == null) {
                    return;
                }
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o0 o0Var = o0.this;
                o0.this.o00 = (int) ((o0Var.n + o0Var.nn + (o0.this.o0o * 2)) * fFloatValue);
                o0.this.o.postInvalidate();
            }
        });
        return valueAnimatorOfFloat;
    }

    @Override // com.thinkup.basead.ui.o.o.o, com.thinkup.basead.ui.o.m
    public void o(int i, int i2) {
        if (this.n != i || this.o0 != i2) {
            om();
        }
        super.o(i, i2);
    }

    @Override // com.thinkup.basead.ui.o.o.o, com.thinkup.basead.ui.o.m
    public void o(Canvas canvas) {
        ValueAnimator valueAnimator;
        super.o(canvas);
        View view = this.o;
        if (view == null || view.getVisibility() != 0 || (valueAnimator = this.m) == null || !valueAnimator.isStarted() || this.mn == null || this.mo == null) {
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.n, this.o0, null, 31);
        this.mn.eraseColor(0);
        int i = this.no;
        int i2 = this.o00;
        canvas.drawLine(i + i2, 0.0f, this.nm + i2, this.o0, this.om);
        Canvas canvas2 = this.mo;
        RectF rectF = this.mm;
        int i3 = this.n0;
        canvas2.drawRoundRect(rectF, i3, i3, this.m0);
        canvas.drawBitmap(this.mn, 0.0f, 0.0f, this.on);
        canvas.restoreToCount(iSaveLayer);
    }
}
