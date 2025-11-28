package com.thinkup.basead.ui.guidetoclickv2.picverify;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class TextSeekbar extends SeekBar {
    RectF m;
    float n;
    String o;
    Paint.FontMetrics o0;
    private Paint om;
    private Paint oo;

    public TextSeekbar(Context context) {
        super(context);
    }

    public void hideAll() {
        this.om = null;
        this.oo = null;
        invalidate();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.m == null) {
            this.m = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
        Paint paint = this.om;
        if (paint != null) {
            RectF rectF = this.m;
            float f = this.n;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
        Paint paint2 = this.oo;
        if (paint2 != null) {
            if (this.o0 == null) {
                this.o0 = paint2.getFontMetrics();
            }
            Paint.FontMetrics fontMetrics = this.o0;
            canvas.drawText(this.o, getWidth() / 2, (int) (((getHeight() / 2) - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f)), this.oo);
        }
        super.onDraw(canvas);
    }

    public TextSeekbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TextSeekbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.oo = paint;
        paint.setTextAlign(Paint.Align.CENTER);
        this.oo.setTextSize(o0o.o(context, 12.0f));
        this.oo.setAntiAlias(true);
        this.oo.setColor(Color.parseColor("#FFFFFF"));
        this.o = getContext().getString(o0o.o(o0n.m().on(), "myoffer_g2c_seek_to_click", "string"));
        Paint paint2 = new Paint();
        this.om = paint2;
        paint2.setColor(Color.parseColor("#80000000"));
        this.n = o0o.o(getContext(), 12.0f);
    }
}
