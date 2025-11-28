package com.thinkup.basead.ui.o.o;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.view.View;

/* loaded from: classes7.dex */
public abstract class o implements com.thinkup.basead.ui.o.m {
    protected ValueAnimator m;
    protected int n;
    protected View o;
    protected int o0;

    public o(View view) {
        this.o = view;
    }

    @Override // com.thinkup.basead.ui.o.m
    public void m() {
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            try {
                valueAnimator.pause();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.thinkup.basead.ui.o.m
    public void n() {
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            try {
                valueAnimator.resume();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.thinkup.basead.ui.o.m
    public void o(Canvas canvas) {
    }

    @Override // com.thinkup.basead.ui.o.m
    public void o0() {
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            try {
                valueAnimator.cancel();
                this.m = null;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public void om() {
        View view = this.o;
        if (view == null) {
            return;
        }
        if (this.n == 0 || this.o0 == 0) {
            this.n = view.getWidth();
            this.o0 = this.o.getHeight();
        }
    }

    public ValueAnimator oo() {
        return null;
    }

    @Override // com.thinkup.basead.ui.o.m
    public void o(int i, int i2) {
        this.n = i;
        this.o0 = i2;
    }

    @Override // com.thinkup.basead.ui.o.m
    public synchronized void o() {
        if (this.o == null) {
            return;
        }
        o0();
        ValueAnimator valueAnimatorOo = oo();
        this.m = valueAnimatorOo;
        if (valueAnimatorOo != null) {
            this.o.post(new Runnable() { // from class: com.thinkup.basead.ui.o.o.o.1
                @Override // java.lang.Runnable
                public final void run() {
                    ValueAnimator valueAnimator = o.this.m;
                    if (valueAnimator == null || valueAnimator.isStarted()) {
                        return;
                    }
                    o.this.om();
                    try {
                        o.this.m.start();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
