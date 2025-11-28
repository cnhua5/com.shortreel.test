package com.thinkup.expressad.foundation.webview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.webview.m;

/* loaded from: classes7.dex */
public class ProgressBar extends View implements m {
    private static final boolean m0 = false;
    private static final long mom = 25;
    private static final long om0 = 2000;
    private static final float omo = 0.2f;
    private static final String on = "ProgressBar";
    private static final float ono = 1200.0f;
    private static final float oo0 = 0.05f;
    private static final float oom = 0.4f;
    private static final float oon = 1.0f;
    private static final float ooo = 0.2f;
    private Drawable m00;
    private Drawable m0m;
    private boolean m0n;
    private Drawable m0o;
    private float mm;
    private boolean mm0;
    private float mn;
    private Rect mo;
    private m.o mo0;
    private boolean mon;
    private Handler moo;
    private long n0;
    private boolean nm;
    private float nn;
    private float no;
    private float o00;
    private long o0m;
    private int o0n;
    private float o0o;
    Runnable om;
    private int omm;
    private int omn;
    private int on0;
    private long onm;
    private Drawable onn;

    public ProgressBar(Context context) {
        super(context);
        this.mo = new Rect();
        this.mn = 0.95f;
        this.onm = mom;
        this.m0n = false;
        this.moo = new Handler(Looper.getMainLooper());
        this.om = new Runnable() { // from class: com.thinkup.expressad.foundation.webview.ProgressBar.1
            @Override // java.lang.Runnable
            public final void run() {
                ProgressBar.this.invalidate();
            }
        };
        this.mm0 = false;
        setWillNotDraw(false);
    }

    private float m() {
        if (this.nm) {
            if (this.mon) {
                return 1.0f;
            }
            return oom;
        }
        if (this.o0m < 2000) {
            if (this.omn == 1) {
                if (this.mon) {
                    return 1.0f;
                }
                return oom;
            }
            if (this.omm == 1) {
                if (this.mon) {
                    return oom;
                }
                return 0.2f;
            }
            if (this.mon) {
                return 0.2f;
            }
        }
        return oo0;
    }

    private void o() {
        setWillNotDraw(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r12) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.webview.ProgressBar.draw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public Bitmap getDrawingCache(boolean z) {
        return null;
    }

    @Override // com.thinkup.expressad.foundation.webview.m
    public float getProgress() {
        return this.o00;
    }

    @Override // com.thinkup.expressad.foundation.webview.m
    public void initResource(boolean z) throws Resources.NotFoundException {
        if (z || (this.m0m == null && this.onn == null && this.m00 == null && this.m0o == null)) {
            Drawable drawable = getResources().getDrawable(mn.o(getContext(), "thinkup_cm_highlight", mn.n));
            this.m0m = drawable;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.m0m.getIntrinsicHeight());
            }
            Drawable drawable2 = getResources().getDrawable(mn.o(getContext(), "thinkup_cm_head", mn.n));
            this.onn = drawable2;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.onn.getIntrinsicHeight());
            }
            this.m00 = getResources().getDrawable(mn.o(getContext(), "thinkup_cm_tail", mn.n));
            this.m0o = getResources().getDrawable(mn.o(getContext(), "thinkup_cm_end_animation", mn.n));
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mm = getMeasuredWidth();
    }

    @Override // com.thinkup.expressad.foundation.webview.m
    public void onThemeChange() throws Resources.NotFoundException {
        if (this.m0n) {
            initResource(true);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        Drawable drawable = this.m0m;
        if (drawable != null) {
            drawable.setBounds(0, 0, (int) (drawable.getIntrinsicWidth() * 1.5d), getHeight());
        }
        Drawable drawable2 = this.onn;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override // com.thinkup.expressad.foundation.webview.m
    public void setPaused(boolean z) {
        this.mm0 = z;
        if (z) {
            return;
        }
        this.n0 = System.currentTimeMillis();
    }

    @Override // com.thinkup.expressad.foundation.webview.m
    public void setProgress(float f, boolean z) {
        if (!z || f < 1.0f) {
            return;
        }
        startEndAnimation();
    }

    @Override // com.thinkup.expressad.foundation.webview.m
    public void setProgressBarListener(m.o oVar) {
        this.mo0 = oVar;
    }

    @Override // com.thinkup.expressad.foundation.webview.m
    public void setProgressState(int i) {
        if (i == 5) {
            this.omm = 1;
            this.omn = 0;
            this.on0 = 0;
            this.o0m = 0L;
            return;
        }
        if (i == 6) {
            this.omn = 1;
            if (this.on0 == 1) {
                startEndAnimation();
            }
            this.o0m = 0L;
            return;
        }
        if (i == 7) {
            startEndAnimation();
        } else {
            if (i != 8) {
                return;
            }
            this.on0 = 1;
            if (this.omn == 1) {
                startEndAnimation();
            }
        }
    }

    @Override // android.view.View, com.thinkup.expressad.foundation.webview.m
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // com.thinkup.expressad.foundation.webview.m
    public void setVisible(boolean z) {
        if (!z) {
            setVisibility(4);
            return;
        }
        this.mon = true;
        this.n0 = System.currentTimeMillis();
        this.no = 0.0f;
        this.o0m = 0L;
        this.nm = false;
        this.nn = 0.0f;
        this.o00 = 0.0f;
        this.mm = getMeasuredWidth();
        this.mm0 = false;
        this.omm = 0;
        this.omn = 0;
        this.on0 = 0;
        Drawable drawable = this.m0m;
        if (drawable != null) {
            this.o0n = -drawable.getIntrinsicWidth();
        } else {
            this.o0n = 0;
        }
        Drawable drawable2 = this.m00;
        if (drawable2 != null) {
            drawable2.setAlpha(255);
        }
        Drawable drawable3 = this.m0o;
        if (drawable3 != null) {
            drawable3.setAlpha(255);
        }
        Drawable drawable4 = this.onn;
        if (drawable4 != null) {
            drawable4.setAlpha(255);
        }
        setVisibility(0);
        invalidate();
    }

    @Override // com.thinkup.expressad.foundation.webview.m
    public void startEndAnimation() {
        if (this.nm) {
            return;
        }
        this.nm = true;
        this.nn = 0.0f;
    }

    private void o(Canvas canvas, float f) {
        Drawable drawable;
        Drawable drawable2;
        if (this.nm) {
            float f2 = this.nn;
            float f3 = this.mm;
            int i = (int) ((1.0f - (f2 / (f3 * 0.5f))) * 255.0f);
            if (i < 0) {
                i = 0;
            }
            if (f2 > f3 * 0.5f) {
                setVisible(false);
            }
            Drawable drawable3 = this.m00;
            if (drawable3 != null) {
                drawable3.setAlpha(i);
            }
            Drawable drawable4 = this.m0o;
            if (drawable4 != null) {
                drawable4.setAlpha(i);
            }
            Drawable drawable5 = this.onn;
            if (drawable5 != null) {
                drawable5.setAlpha(i);
            }
            canvas.save();
            canvas.translate(this.nn, 0.0f);
        }
        if (this.m00 != null && this.onn != null) {
            int iWidth = (int) (this.mo.width() - (this.onn.getIntrinsicWidth() * oo0));
            Drawable drawable6 = this.m00;
            drawable6.setBounds(0, 0, iWidth, drawable6.getIntrinsicHeight());
            this.m00.draw(canvas);
        }
        if (this.nm && (drawable2 = this.m0o) != null && this.onn != null) {
            int intrinsicWidth = drawable2.getIntrinsicWidth();
            Drawable drawable7 = this.m0o;
            drawable7.setBounds(0, 0, intrinsicWidth, drawable7.getIntrinsicHeight());
            canvas.save();
            canvas.translate(-intrinsicWidth, 0.0f);
            this.m0o.draw(canvas);
            canvas.restore();
        }
        if (this.onn != null) {
            canvas.save();
            canvas.translate(this.mo.width() - getWidth(), 0.0f);
            this.onn.draw(canvas);
            canvas.restore();
        }
        if (!this.nm && Math.abs(this.o00 - this.mn) < 1.0E-5f && (drawable = this.m0m) != null) {
            int i2 = (int) (this.o0n + (f * 0.2f * this.mm));
            this.o0n = i2;
            if (i2 + drawable.getIntrinsicWidth() >= this.mo.width()) {
                this.o0n = -this.m0m.getIntrinsicWidth();
            }
            canvas.save();
            canvas.translate(this.o0n, 0.0f);
            this.m0m.draw(canvas);
            canvas.restore();
        }
        if (this.nm) {
            canvas.restore();
        }
    }

    public ProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mo = new Rect();
        this.mn = 0.95f;
        this.onm = mom;
        this.m0n = false;
        this.moo = new Handler(Looper.getMainLooper());
        this.om = new Runnable() { // from class: com.thinkup.expressad.foundation.webview.ProgressBar.1
            @Override // java.lang.Runnable
            public final void run() {
                ProgressBar.this.invalidate();
            }
        };
        this.mm0 = false;
        setWillNotDraw(false);
    }
}
