package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.RelativeLayout;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.mon;

/* loaded from: classes7.dex */
public abstract class BaseEndCardView extends RelativeLayout {
    protected ooo m;
    public o mListener;
    protected oom n;
    protected String o;
    protected oon o0;
    private boolean oo;

    public interface m extends o {
        void m();
    }

    public interface o {
        void o();

        void o(int i);
    }

    public BaseEndCardView(Context context, ooo oooVar, oom oomVar) {
        super(context);
        this.o = getClass().getSimpleName();
        super.setWillNotDraw(false);
        this.m = oooVar;
        this.n = oomVar;
        this.o0 = oomVar.nn;
    }

    private static RectF o(int i, int i2) {
        int i3 = i / 2;
        float f = i2;
        int i4 = (int) (1.0f * f);
        RectF rectF = new RectF();
        rectF.left = i3 - i4;
        rectF.top = i2 - (i4 * 2);
        rectF.right = i3 + i4;
        rectF.bottom = f;
        return rectF;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Canvas canvas2;
        if (this.oo) {
            canvas2 = canvas;
            try {
                int iSaveLayer = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
                super.draw(canvas2);
                int width = getWidth();
                int height = getHeight();
                int width2 = getWidth();
                int i = width2 / 2;
                float height2 = getHeight();
                int i2 = (int) (1.0f * height2);
                RectF rectF = new RectF();
                rectF.left = i - i2;
                rectF.top = r4 - (i2 * 2);
                rectF.right = i + i2;
                rectF.bottom = height2;
                mon.o(canvas2, width, height, rectF);
                canvas2.restoreToCount(iSaveLayer);
                return;
            } catch (Exception unused) {
            }
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
    }

    public Drawable m() {
        return null;
    }

    public abstract void o();

    public void setNeedArc(boolean z) {
        this.oo = z;
        postInvalidate();
    }
}
