package com.thinkup.expressad.video.dynview.widget;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes7.dex */
public class TURotationView extends FrameLayout {
    private Camera m;
    private int m0;
    private int mm;
    private int mn;
    private int mo;
    private Matrix n;
    private float n0;
    private boolean nm;
    private boolean nn;
    private float no;
    Runnable o;
    private int o0;
    private boolean o00;
    private int om;
    private int on;
    private int oo;

    public TURotationView(Context context) {
        super(context);
        this.om = 40;
        this.on = 20;
        this.m0 = 0;
        this.mo = 0;
        this.mn = 0;
        this.n0 = 0.5f;
        this.no = 0.9f;
        this.nm = true;
        this.nn = false;
        this.o00 = false;
        this.o = new Runnable() { // from class: com.thinkup.expressad.video.dynview.widget.TURotationView.1
            @Override // java.lang.Runnable
            public final void run() {
                TURotationView.o(TURotationView.this);
            }
        };
        o();
    }

    private void m(Canvas canvas) {
        int height = getHeight() / 2;
        int i = ((this.m0 * this.o0) / 2) / this.om;
        o(canvas, i, height, 0);
        o(canvas, i, height, 1);
        if (Math.abs(this.m0) > this.om / 2) {
            o(canvas, i, height, 3);
            o(canvas, i, height, 2);
        } else {
            o(canvas, i, height, 2);
            o(canvas, i, height, 3);
        }
    }

    private void n(int i) {
        this.mo = i;
        int iO = Math.abs(this.m0) > this.om / 2 ? o(2) : o(3);
        if (this.mn != iO) {
            this.mn = iO;
        }
    }

    private void o() {
        this.m = new Camera();
        this.n = new Matrix();
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (getChildCount() == 0) {
            return;
        }
        if (this.nn) {
            int height = getHeight() / 2;
            int i = ((this.m0 * this.o0) / 2) / this.om;
            o(canvas, i, height, 0);
            o(canvas, i, height, 1);
            if (Math.abs(this.m0) > this.om / 2) {
                o(canvas, i, height, 3);
                o(canvas, i, height, 2);
                return;
            } else {
                o(canvas, i, height, 2);
                o(canvas, i, height, 3);
                return;
            }
        }
        int width = getWidth() / 2;
        int i2 = ((this.m0 * this.oo) / 2) / this.om;
        m(canvas, i2, width, 0);
        m(canvas, i2, width, 1);
        if (Math.abs(this.m0) > this.om / 2) {
            m(canvas, i2, width, 3);
            m(canvas, i2, width, 2);
        } else {
            m(canvas, i2, width, 2);
            m(canvas, i2, width, 3);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        float f = i5;
        float f2 = this.n0;
        int i6 = (int) (((1.0f - f2) * f) / 2.0f);
        int i7 = i4 - i2;
        float f3 = i7;
        float f4 = this.no;
        int i8 = (int) (((1.0f - f4) * f3) / 2.0f);
        this.o0 = (int) (f3 * f4);
        this.oo = (int) (f * f2);
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            childAt.layout(i6, i8, i5 - i6, i7 - i8);
            childAt.setClickable(true);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            int i10 = layoutParams.width;
            int i11 = this.oo;
            if (i10 != i11) {
                layoutParams.width = i11;
                layoutParams.height = this.o0;
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public void setAutoscroll(boolean z) {
        if (z) {
            postDelayed(this.o, 1000 / this.on);
        }
        this.nm = z;
    }

    public void setHeightRatio(float f) {
        this.no = f;
    }

    public void setRotateV(boolean z) {
        this.nn = z;
        invalidate();
    }

    public void setWidthRatio(float f) {
        this.n0 = f;
    }

    private void o(Canvas canvas) {
        int width = getWidth() / 2;
        int i = ((this.m0 * this.oo) / 2) / this.om;
        m(canvas, i, width, 0);
        m(canvas, i, width, 1);
        if (Math.abs(this.m0) > this.om / 2) {
            m(canvas, i, width, 3);
            m(canvas, i, width, 2);
        } else {
            m(canvas, i, width, 2);
            m(canvas, i, width, 3);
        }
    }

    private void m() {
        int iO;
        if (getChildCount() == 0) {
            return;
        }
        int i = this.m0 - 1;
        this.m0 = i;
        int i2 = this.mo;
        this.mm = i2;
        int i3 = this.om;
        int i4 = i2 - (i / i3);
        int i5 = i % i3;
        this.m0 = i5;
        this.mo = i4;
        if (Math.abs(i5) > this.om / 2) {
            iO = o(2);
        } else {
            iO = o(3);
        }
        if (this.mn != iO) {
            this.mn = iO;
        }
        invalidate();
        if (this.nm) {
            postDelayed(this.o, 1000 / this.on);
        }
    }

    private void o(int i, int i2, int i3) {
        float f = (-i) / 2.0f;
        if (i3 == 0) {
            this.m.translate(0.0f, f, 0.0f);
            float f2 = -i2;
            this.m.rotateX(f2);
            this.m.translate(0.0f, f, 0.0f);
            this.m.translate(0.0f, f, 0.0f);
            this.m.rotateX(f2);
            this.m.translate(0.0f, f, 0.0f);
            return;
        }
        if (i3 == 1) {
            this.m.translate(0.0f, f, 0.0f);
            this.m.rotateX(i2);
            this.m.translate(0.0f, f, 0.0f);
        } else if (i3 != 2) {
            if (i3 != 3) {
                return;
            }
            this.m.rotateX(0.0f);
        } else {
            this.m.translate(0.0f, f, 0.0f);
            this.m.rotateX(-i2);
            this.m.translate(0.0f, f, 0.0f);
        }
    }

    public TURotationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.om = 40;
        this.on = 20;
        this.m0 = 0;
        this.mo = 0;
        this.mn = 0;
        this.n0 = 0.5f;
        this.no = 0.9f;
        this.nm = true;
        this.nn = false;
        this.o00 = false;
        this.o = new Runnable() { // from class: com.thinkup.expressad.video.dynview.widget.TURotationView.1
            @Override // java.lang.Runnable
            public final void run() {
                TURotationView.o(TURotationView.this);
            }
        };
        o();
    }

    private void m(int i) {
        int iO;
        int i2 = this.om;
        int i3 = this.mm - (i / i2);
        int i4 = i % i2;
        this.m0 = i4;
        this.mo = i3;
        if (Math.abs(i4) > this.om / 2) {
            iO = o(2);
        } else {
            iO = o(3);
        }
        if (this.mn != iO) {
            this.mn = iO;
        }
        invalidate();
    }

    private void o(Canvas canvas, int i, int i2, int i3) {
        canvas.save();
        this.m.save();
        this.n.reset();
        float f = i;
        this.m.translate(0.0f, f, 0.0f);
        this.m.rotateX(this.m0);
        this.m.translate(0.0f, f, 0.0f);
        if (i == 0) {
            if (this.o00) {
                o(this.o0, this.om, i3);
            } else {
                o(-this.o0, -this.om, i3);
            }
        } else if (i > 0) {
            o(this.o0, this.om, i3);
        } else if (i < 0) {
            o(-this.o0, -this.om, i3);
        }
        this.m.getMatrix(this.n);
        this.m.restore();
        this.n.preTranslate((-getWidth()) / 2, -i2);
        this.n.postTranslate(getWidth() / 2, i2);
        canvas.concat(this.n);
        View childAt = getChildAt(o(i3));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    public TURotationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.om = 40;
        this.on = 20;
        this.m0 = 0;
        this.mo = 0;
        this.mn = 0;
        this.n0 = 0.5f;
        this.no = 0.9f;
        this.nm = true;
        this.nn = false;
        this.o00 = false;
        this.o = new Runnable() { // from class: com.thinkup.expressad.video.dynview.widget.TURotationView.1
            @Override // java.lang.Runnable
            public final void run() {
                TURotationView.o(TURotationView.this);
            }
        };
        o();
    }

    private void m(int i, int i2, int i3) {
        if (i3 == 0) {
            float f = (-i) / 2;
            this.m.translate(f, 0.0f, 0.0f);
            float f2 = -i2;
            this.m.rotateY(f2);
            this.m.translate(f, 0.0f, 0.0f);
            this.m.translate(f, 0.0f, 0.0f);
            this.m.rotateY(f2);
            this.m.translate(f, 0.0f, 0.0f);
            return;
        }
        if (i3 == 1) {
            float f3 = i / 2;
            this.m.translate(f3, 0.0f, 0.0f);
            this.m.rotateY(i2);
            this.m.translate(f3, 0.0f, 0.0f);
            return;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                return;
            }
            this.m.rotateY(0.0f);
        } else {
            float f4 = (-i) / 2;
            this.m.translate(f4, 0.0f, 0.0f);
            this.m.rotateY(-i2);
            this.m.translate(f4, 0.0f, 0.0f);
        }
    }

    private int o(int i) {
        int i2;
        int i3;
        int i4;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    i2 = i != 3 ? 0 : this.mo;
                } else if (this.o00) {
                    i3 = this.mo;
                    i2 = i3 - 1;
                } else {
                    i4 = this.mo;
                    i2 = i4 + 1;
                }
            } else if (this.o00) {
                i4 = this.mo;
                i2 = i4 + 1;
            } else {
                i3 = this.mo;
                i2 = i3 - 1;
            }
        } else if (this.o00) {
            i2 = this.mo - 2;
        } else {
            i2 = this.mo + 2;
        }
        int childCount = i2 % getChildCount();
        return childCount >= 0 ? childCount : childCount + getChildCount();
    }

    private void m(Canvas canvas, int i, int i2, int i3) {
        canvas.save();
        this.m.save();
        this.n.reset();
        float f = i;
        this.m.translate(f, 0.0f, 0.0f);
        this.m.rotateY(this.m0);
        this.m.translate(f, 0.0f, 0.0f);
        if (i == 0) {
            if (this.o00) {
                m(this.oo, this.om, i3);
            } else {
                m(-this.oo, -this.om, i3);
            }
        } else if (i > 0) {
            m(this.oo, this.om, i3);
        } else if (i < 0) {
            m(-this.oo, -this.om, i3);
        }
        this.m.getMatrix(this.n);
        this.m.restore();
        this.n.preTranslate(-i2, (-getHeight()) / 2);
        this.n.postTranslate(i2, getHeight() / 2);
        canvas.concat(this.n);
        View childAt = getChildAt(o(i3));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    public static /* synthetic */ void o(TURotationView tURotationView) {
        int iO;
        if (tURotationView.getChildCount() != 0) {
            int i = tURotationView.m0 - 1;
            tURotationView.m0 = i;
            int i2 = tURotationView.mo;
            tURotationView.mm = i2;
            int i3 = tURotationView.om;
            int i4 = i2 - (i / i3);
            int i5 = i % i3;
            tURotationView.m0 = i5;
            tURotationView.mo = i4;
            if (Math.abs(i5) > tURotationView.om / 2) {
                iO = tURotationView.o(2);
            } else {
                iO = tURotationView.o(3);
            }
            if (tURotationView.mn != iO) {
                tURotationView.mn = iO;
            }
            tURotationView.invalidate();
            if (tURotationView.nm) {
                tURotationView.postDelayed(tURotationView.o, 1000 / tURotationView.on);
            }
        }
    }
}
