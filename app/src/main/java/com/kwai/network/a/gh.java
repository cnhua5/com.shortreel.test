package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;

/* loaded from: classes6.dex */
public class gh extends ch {
    public gh(wd wdVar, fh fhVar) {
        super(wdVar, fhVar);
    }

    @Override // com.kwai.network.a.ch, com.kwai.network.a.je
    public void a(RectF rectF, Matrix matrix) {
        this.m.set(matrix);
        this.m.preConcat(this.u.a());
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.kwai.network.a.ch
    public void b(Canvas canvas, Matrix matrix, int i) {
    }
}
