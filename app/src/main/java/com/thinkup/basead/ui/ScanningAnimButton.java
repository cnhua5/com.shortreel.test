package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import com.thinkup.basead.ui.o.o.o0;
import com.thinkup.basead.ui.o.o.om;
import com.thinkup.basead.ui.o.o.oo;

/* loaded from: classes7.dex */
public class ScanningAnimButton extends Button {
    private volatile boolean m;
    private int n;
    private com.thinkup.basead.ui.o.m o;

    public ScanningAnimButton(Context context) {
        this(context, null);
    }

    private void m() {
        com.thinkup.basead.ui.o.m mVar = this.o;
        if (mVar != null) {
            mVar.m();
        }
    }

    private void n() {
        com.thinkup.basead.ui.o.m mVar = this.o;
        if (mVar != null) {
            mVar.n();
        }
    }

    private void o() {
        setGravity(17);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.n;
        if (i != 0) {
            startAnimation(i);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        com.thinkup.basead.ui.o.m mVar = this.o;
        if (mVar != null) {
            mVar.o(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        com.thinkup.basead.ui.o.m mVar = this.o;
        if (mVar != null) {
            mVar.o(getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.thinkup.basead.ui.o.m mVar = this.o;
        if (mVar != null) {
            mVar.o(i, i2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            com.thinkup.basead.ui.o.m mVar = this.o;
            if (mVar != null) {
                mVar.n();
                return;
            }
            return;
        }
        com.thinkup.basead.ui.o.m mVar2 = this.o;
        if (mVar2 != null) {
            mVar2.m();
        }
    }

    public void startAnimation(int i) {
        this.n = i;
        if (this.m) {
            return;
        }
        this.m = true;
        com.thinkup.basead.ui.o.m mVar = this.o;
        if (mVar != null) {
            mVar.o0();
        }
        com.thinkup.basead.ui.o.m ooVar = i != 2 ? i != 3 ? i != 4 ? i != 5 ? new oo(this) : new com.thinkup.basead.ui.o.o.m(this) : new com.thinkup.basead.ui.o.o.n(this) : new o0(this) : new om(this);
        this.o = ooVar;
        ooVar.o();
    }

    public void stopAnimation() {
        com.thinkup.basead.ui.o.m mVar = this.o;
        if (mVar != null) {
            mVar.o0();
        }
        this.m = false;
    }

    public ScanningAnimButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScanningAnimButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = 0;
        setGravity(17);
    }
}
