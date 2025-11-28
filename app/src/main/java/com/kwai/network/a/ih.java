package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class ih extends ch {
    public final fh A;

    @Nullable
    public xe<ColorFilter, ColorFilter> B;
    public final RectF w;
    public final Paint x;
    public final float[] y;
    public final Path z;

    public ih(wd wdVar, fh fhVar) {
        super(wdVar, fhVar);
        this.w = new RectF();
        Paint paint = new Paint();
        this.x = paint;
        this.y = new float[8];
        this.z = new Path();
        this.A = fhVar;
        paint.setAlpha(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(fhVar.h());
    }

    @Override // com.kwai.network.a.ch, com.kwai.network.a.uf
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        this.u.a(t, hiVar);
        if (t == ae.x) {
            this.B = hiVar == null ? null : new mf(hiVar);
        }
    }

    @Override // com.kwai.network.a.ch
    public void b(Canvas canvas, Matrix matrix, int i) {
        int iAlpha = Color.alpha(this.A.l);
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * this.u.f.f().intValue()) / 100.0f) * 255.0f);
        this.x.setAlpha(iIntValue);
        xe<ColorFilter, ColorFilter> xeVar = this.B;
        if (xeVar != null) {
            this.x.setColorFilter(xeVar.f());
        }
        if (iIntValue > 0) {
            float[] fArr = this.y;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fh fhVar = this.A;
            float f = fhVar.j;
            fArr[2] = f;
            fArr[3] = 0.0f;
            fArr[4] = f;
            float f2 = fhVar.k;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = f2;
            matrix.mapPoints(fArr);
            this.z.reset();
            Path path = this.z;
            float[] fArr2 = this.y;
            path.moveTo(fArr2[0], fArr2[1]);
            Path path2 = this.z;
            float[] fArr3 = this.y;
            path2.lineTo(fArr3[2], fArr3[3]);
            Path path3 = this.z;
            float[] fArr4 = this.y;
            path3.lineTo(fArr4[4], fArr4[5]);
            Path path4 = this.z;
            float[] fArr5 = this.y;
            path4.lineTo(fArr5[6], fArr5[7]);
            Path path5 = this.z;
            float[] fArr6 = this.y;
            path5.lineTo(fArr6[0], fArr6[1]);
            this.z.close();
            canvas.drawPath(this.z, this.x);
        }
    }

    @Override // com.kwai.network.a.ch, com.kwai.network.a.je
    public void a(RectF rectF, Matrix matrix) {
        this.m.set(matrix);
        this.m.preConcat(this.u.a());
        RectF rectF2 = this.w;
        fh fhVar = this.A;
        rectF2.set(0.0f, 0.0f, fhVar.j, fhVar.k);
        this.m.mapRect(this.w);
        rectF.set(this.w);
    }
}
