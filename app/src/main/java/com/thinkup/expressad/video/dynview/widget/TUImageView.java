package com.thinkup.expressad.video.dynview.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public class TUImageView extends ImageView {
    private static final String o = "TUImageView";
    private Xfermode m;
    private int m0;
    private int mm;
    private int mn;
    private int mo;
    private int n;
    private float[] n0;
    private RectF nm;
    private RectF nn;
    private float[] no;
    private int o0;
    private boolean o00;
    private Path o0m;
    private Paint o0n;
    private boolean o0o;
    private int om;
    private int on;
    private int oo;

    public TUImageView(Context context) {
        this(context, null);
    }

    private void m() {
        int i;
        int i2;
        int i3;
        try {
            if (this.n0 == null || this.no == null) {
                return;
            }
            int i4 = 0;
            while (true) {
                i = 2;
                if (i4 >= 2) {
                    break;
                }
                float[] fArr = this.n0;
                int i5 = this.om;
                fArr[i4] = i5;
                this.no[i4] = i5 - (this.mm / 2.0f);
                i4++;
            }
            while (true) {
                i2 = 4;
                if (i >= 4) {
                    break;
                }
                float[] fArr2 = this.n0;
                int i6 = this.on;
                fArr2[i] = i6;
                this.no[i] = i6 - (this.mm / 2.0f);
                i++;
            }
            while (true) {
                if (i2 >= 6) {
                    break;
                }
                float[] fArr3 = this.n0;
                int i7 = this.m0;
                fArr3[i2] = i7;
                this.no[i2] = i7 - (this.mm / 2.0f);
                i2++;
            }
            for (i3 = 6; i3 < 8; i3++) {
                float[] fArr4 = this.n0;
                int i8 = this.mo;
                fArr4[i3] = i8;
                this.no[i3] = i8 - (this.mm / 2.0f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void n() {
        RectF rectF = this.nn;
        if (rectF != null) {
            int i = this.mm;
            rectF.set(i / 2.0f, i / 2.0f, this.n - (i / 2.0f), this.o0 - (i / 2.0f));
        }
    }

    private void o(Canvas canvas) {
        o(canvas, this.mm, this.mn, this.nn, this.n0);
    }

    private void o0() {
        RectF rectF = this.nm;
        if (rectF != null) {
            rectF.set(0.0f, 0.0f, this.n, this.o0);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        try {
            canvas.saveLayer(this.nm, null, 31);
            int i = this.n;
            int i2 = this.mm;
            int i3 = this.o0;
            canvas.scale(((i - (i2 * 2)) * 1.0f) / i, ((i3 - (i2 * 2)) * 1.0f) / i3, i / 2.0f, i3 / 2.0f);
            super.onDraw(canvas);
            Paint paint = this.o0n;
            if (paint != null) {
                paint.reset();
                this.o0n.setAntiAlias(true);
                this.o0n.setStyle(Paint.Style.FILL);
                this.o0n.setXfermode(this.m);
            }
            Path path = this.o0m;
            if (path != null) {
                path.reset();
                this.o0m.addRoundRect(this.nm, this.no, Path.Direction.CCW);
            }
            canvas.drawPath(this.o0m, this.o0n);
            Paint paint2 = this.o0n;
            if (paint2 != null) {
                paint2.setXfermode(null);
            }
            canvas.restore();
            if (this.o00) {
                o(canvas, this.mm, this.mn, this.nn, this.n0);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        super.onSizeChanged(i, i2, i3, i4);
        this.n = i;
        this.o0 = i2;
        int i8 = 0;
        if (this.o0o) {
            try {
                if (this.n0 != null && this.no != null) {
                    while (true) {
                        i5 = 2;
                        if (i8 >= 2) {
                            break;
                        }
                        float[] fArr = this.n0;
                        int i9 = this.om;
                        fArr[i8] = i9;
                        this.no[i8] = i9 - (this.mm / 2.0f);
                        i8++;
                    }
                    while (true) {
                        i6 = 4;
                        if (i5 >= 4) {
                            break;
                        }
                        float[] fArr2 = this.n0;
                        int i10 = this.on;
                        fArr2[i5] = i10;
                        this.no[i5] = i10 - (this.mm / 2.0f);
                        i5++;
                    }
                    while (true) {
                        if (i6 >= 6) {
                            break;
                        }
                        float[] fArr3 = this.n0;
                        int i11 = this.m0;
                        fArr3[i6] = i11;
                        this.no[i6] = i11 - (this.mm / 2.0f);
                        i6++;
                    }
                    for (i7 = 6; i7 < 8; i7++) {
                        float[] fArr4 = this.n0;
                        int i12 = this.mo;
                        fArr4[i7] = i12;
                        this.no[i7] = i12 - (this.mm / 2.0f);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (this.n0 != null && this.no != null) {
            while (true) {
                try {
                    float[] fArr5 = this.n0;
                    if (i8 >= fArr5.length) {
                        break;
                    }
                    int i13 = this.oo;
                    fArr5[i8] = i13;
                    this.no[i8] = i13 - (this.mm / 2.0f);
                    i8++;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        RectF rectF = this.nn;
        if (rectF != null) {
            int i14 = this.mm;
            rectF.set(i14 / 2.0f, i14 / 2.0f, this.n - (i14 / 2.0f), this.o0 - (i14 / 2.0f));
        }
        RectF rectF2 = this.nm;
        if (rectF2 != null) {
            rectF2.set(0.0f, 0.0f, this.n, this.o0);
        }
    }

    public void setBorder(int i, int i2, int i3) {
        this.o00 = true;
        this.mm = i2;
        this.mn = i3;
        this.oo = i;
    }

    public void setCornerRadius(int i) {
        this.oo = i;
    }

    public void setCustomBorder(int i, int i2, int i3, int i4, int i5, int i6) {
        this.o00 = true;
        this.o0o = true;
        this.mm = i5;
        this.mn = i6;
        this.om = i;
        this.m0 = i3;
        this.on = i2;
        this.mo = i4;
    }

    public TUImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void o(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        try {
            o(i, i2);
            Path path = this.o0m;
            if (path != null) {
                path.addRoundRect(rectF, fArr, Path.Direction.CCW);
            }
            if (canvas != null) {
                canvas.drawPath(this.o0m, this.o0n);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TUImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0m = new Path();
        this.o0n = new Paint();
        this.n0 = new float[8];
        this.no = new float[8];
        this.nn = new RectF();
        this.nm = new RectF();
        this.m = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    private void o(int i, int i2) {
        Path path = this.o0m;
        if (path != null) {
            path.reset();
        }
        Paint paint = this.o0n;
        if (paint != null) {
            paint.setStrokeWidth(i);
            this.o0n.setColor(i2);
            this.o0n.setStyle(Paint.Style.STROKE);
        }
    }

    private void o() {
        if (this.n0 == null || this.no == null) {
            return;
        }
        int i = 0;
        while (true) {
            try {
                float[] fArr = this.n0;
                if (i >= fArr.length) {
                    return;
                }
                int i2 = this.oo;
                fArr[i] = i2;
                this.no[i] = i2 - (this.mm / 2.0f);
                i++;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }
}
