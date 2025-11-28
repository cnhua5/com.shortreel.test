package com.bytedance.adsdk.kg.gff.gff;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* loaded from: classes3.dex */
public class hie extends hm {
    private int hie;
    private int jq;
    private Path tw;

    public hie(com.bytedance.adsdk.kg.jq jqVar, rb rbVar, Context context) {
        super(jqVar, rbVar);
        this.tw = null;
        this.jq = -1;
        this.hie = -1;
        if (((hm) this).f19888sg != null) {
            float fFxn = com.bytedance.adsdk.kg.bh.bh.fxn();
            this.jq = (int) (((hm) this).f19888sg.fxn() * fFxn);
            this.hie = (int) (((hm) this).f19888sg.kg() * fFxn);
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, this.jq, this.hie);
            Path path = new Path();
            this.tw = path;
            float f = fFxn * 40.0f;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        }
    }

    private static void fxn(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.hm, com.bytedance.adsdk.kg.gff.gff.fxn
    public void kg(Canvas canvas, Matrix matrix, int i) {
        View viewFxn = this.kg.fxn();
        if (this.jq <= 0 || viewFxn == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        fxn(i);
        float fBh = bh();
        fxn(viewFxn, this.jq, this.hie);
        viewFxn.setAlpha(fBh);
        canvas.clipPath(this.tw);
        viewFxn.draw(canvas);
        canvas.restore();
    }
}
