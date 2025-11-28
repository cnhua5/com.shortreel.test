package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public class hh extends ch {
    public final ie w;

    public hh(wd wdVar, fh fhVar) {
        super(wdVar, fhVar);
        ie ieVar = new ie(wdVar, this, new yg("__container", fhVar.g()));
        this.w = ieVar;
        List<he> list = Collections.EMPTY_LIST;
        ieVar.a(list, list);
    }

    @Override // com.kwai.network.a.ch, com.kwai.network.a.je
    public void a(RectF rectF, Matrix matrix) {
        this.m.set(matrix);
        this.m.preConcat(this.u.a());
        this.w.a(rectF, this.m);
    }

    @Override // com.kwai.network.a.ch
    public void b(@NonNull Canvas canvas, Matrix matrix, int i) {
        this.w.a(canvas, matrix, i);
    }

    @Override // com.kwai.network.a.ch
    public void b(tf tfVar, int i, List<tf> list, tf tfVar2) {
        this.w.a(tfVar, i, list, tfVar2);
    }
}
