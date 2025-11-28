package com.bytedance.adsdk.kg.gff.gff;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes3.dex */
public class hm extends fxn {
    private com.bytedance.adsdk.kg.fxn.kg.fxn<ColorFilter, ColorFilter> dgx;
    private final Rect hie;
    private final Rect jq;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Bitmap, Bitmap> mvp;

    /* renamed from: sg, reason: collision with root package name */
    protected final com.bytedance.adsdk.kg.hie f19888sg;
    private final Paint tw;

    public hm(com.bytedance.adsdk.kg.jq jqVar, rb rbVar) {
        super(jqVar, rbVar);
        this.tw = new com.bytedance.adsdk.kg.fxn.fxn(3);
        this.jq = new Rect();
        this.hie = new Rect();
        this.f19888sg = jqVar.bh(rbVar.sg());
    }

    private Bitmap mvp() {
        Bitmap bitmapSg;
        com.bytedance.adsdk.kg.fxn.kg.fxn<Bitmap, Bitmap> fxnVar = this.mvp;
        if (fxnVar != null && (bitmapSg = fxnVar.sg()) != null) {
            return bitmapSg;
        }
        Bitmap bitmapRb = this.kg.rb(this.gff.sg());
        if (bitmapRb != null) {
            return bitmapRb;
        }
        com.bytedance.adsdk.kg.hie hieVar = this.f19888sg;
        if (hieVar != null) {
            return hieVar.dgx();
        }
        return null;
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn, com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(RectF rectF, Matrix matrix, boolean z) {
        super.fxn(rectF, matrix, z);
        if (this.f19888sg != null) {
            float fFxn = com.bytedance.adsdk.kg.bh.bh.fxn();
            rectF.set(0.0f, 0.0f, this.f19888sg.fxn() * fFxn, this.f19888sg.kg() * fFxn);
            this.fxn.mapRect(rectF);
        }
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn
    public void kg(Canvas canvas, Matrix matrix, int i) {
        super.kg(canvas, matrix, i);
        Bitmap bitmapMvp = mvp();
        if (bitmapMvp == null || bitmapMvp.isRecycled() || this.f19888sg == null) {
            return;
        }
        float fFxn = com.bytedance.adsdk.kg.bh.bh.fxn();
        this.tw.setAlpha(i);
        com.bytedance.adsdk.kg.fxn.kg.fxn<ColorFilter, ColorFilter> fxnVar = this.dgx;
        if (fxnVar != null) {
            this.tw.setColorFilter(fxnVar.sg());
        }
        canvas.save();
        canvas.concat(matrix);
        this.jq.set(0, 0, bitmapMvp.getWidth(), bitmapMvp.getHeight());
        if (this.kg.rb()) {
            this.hie.set(0, 0, (int) (this.f19888sg.fxn() * fFxn), (int) (this.f19888sg.kg() * fFxn));
        } else {
            this.hie.set(0, 0, (int) (bitmapMvp.getWidth() * fFxn), (int) (bitmapMvp.getHeight() * fFxn));
        }
        canvas.drawBitmap(bitmapMvp, this.jq, this.hie, this.tw);
        canvas.restore();
    }
}
