package com.bytedance.adsdk.kg.gff.gff;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes3.dex */
public class tw extends fxn {
    private final rb dgx;
    private final Path hie;
    private final float[] jq;
    private com.bytedance.adsdk.kg.fxn.kg.fxn<ColorFilter, ColorFilter> mvp;

    /* renamed from: sg, reason: collision with root package name */
    private final RectF f19895sg;
    private final Paint tw;

    public tw(com.bytedance.adsdk.kg.jq jqVar, rb rbVar) {
        super(jqVar, rbVar);
        this.f19895sg = new RectF();
        com.bytedance.adsdk.kg.fxn.fxn fxnVar = new com.bytedance.adsdk.kg.fxn.fxn();
        this.tw = fxnVar;
        this.jq = new float[8];
        this.hie = new Path();
        this.dgx = rbVar;
        fxnVar.setAlpha(0);
        fxnVar.setStyle(Paint.Style.FILL);
        fxnVar.setColor(rbVar.xdg());
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn, com.bytedance.adsdk.kg.fxn.fxn.rb
    public void fxn(RectF rectF, Matrix matrix, boolean z) {
        super.fxn(rectF, matrix, z);
        this.f19895sg.set(0.0f, 0.0f, this.dgx.je(), this.dgx.rmu());
        this.fxn.mapRect(this.f19895sg);
        rectF.set(this.f19895sg);
    }

    @Override // com.bytedance.adsdk.kg.gff.gff.fxn
    public void kg(Canvas canvas, Matrix matrix, int i) {
        super.kg(canvas, matrix, i);
        int iAlpha = Color.alpha(this.dgx.xdg());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * (this.hm.fxn() == null ? 100 : this.hm.fxn().sg().intValue())) / 100.0f) * 255.0f);
        this.tw.setAlpha(iIntValue);
        com.bytedance.adsdk.kg.fxn.kg.fxn<ColorFilter, ColorFilter> fxnVar = this.mvp;
        if (fxnVar != null) {
            this.tw.setColorFilter(fxnVar.sg());
        }
        if (iIntValue > 0) {
            float[] fArr = this.jq;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.dgx.je();
            float[] fArr2 = this.jq;
            fArr2[3] = 0.0f;
            fArr2[4] = this.dgx.je();
            this.jq[5] = this.dgx.rmu();
            float[] fArr3 = this.jq;
            fArr3[6] = 0.0f;
            fArr3[7] = this.dgx.rmu();
            matrix.mapPoints(this.jq);
            this.hie.reset();
            Path path = this.hie;
            float[] fArr4 = this.jq;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.hie;
            float[] fArr5 = this.jq;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.hie;
            float[] fArr6 = this.jq;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.hie;
            float[] fArr7 = this.jq;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.hie;
            float[] fArr8 = this.jq;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.hie.close();
            canvas.drawPath(this.hie, this.tw);
        }
    }
}
