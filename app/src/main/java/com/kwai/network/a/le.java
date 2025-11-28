package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.kwai.network.a.xe;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class le implements je, xe.a, pe {
    public final Path a;
    public final Paint b;
    public final ch c;
    public final String d;
    public final List<qe> e;
    public final xe<Integer, Integer> f;
    public final xe<Integer, Integer> g;

    @Nullable
    public xe<ColorFilter, ColorFilter> h;
    public final wd i;

    public le(wd wdVar, ch chVar, xg xgVar) {
        Path path = new Path();
        this.a = path;
        this.b = new Paint(1);
        this.e = new ArrayList();
        this.c = chVar;
        this.d = xgVar.c();
        this.i = wdVar;
        if (xgVar.a() == null || xgVar.d() == null) {
            this.f = null;
            this.g = null;
            return;
        }
        path.setFillType(xgVar.b());
        xe<Integer, Integer> xeVarA = xgVar.a().a();
        this.f = xeVarA;
        xeVarA.a(this);
        chVar.a(xeVarA);
        xe<Integer, Integer> xeVarA2 = xgVar.d().a();
        this.g = xeVarA2;
        xeVarA2.a(this);
        chVar.a(xeVarA2);
    }

    @Override // com.kwai.network.a.xe.a
    public void a() {
        this.i.invalidateSelf();
    }

    @Override // com.kwai.network.a.he
    public String getName() {
        return this.d;
    }

    @Override // com.kwai.network.a.je
    public void a(RectF rectF, Matrix matrix) {
        this.a.reset();
        for (int i = 0; i < this.e.size(); i++) {
            this.a.addPath(this.e.get(i).b(), matrix);
        }
        this.a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.kwai.network.a.uf
    public void a(tf tfVar, int i, List<tf> list, tf tfVar2) {
        aa.a(tfVar, i, list, tfVar2, this);
    }

    @Override // com.kwai.network.a.uf
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        if (t == ae.a) {
            this.f.a((hi<Integer>) hiVar);
            return;
        }
        if (t == ae.d) {
            this.g.a((hi<Integer>) hiVar);
            return;
        }
        if (t == ae.x) {
            if (hiVar == null) {
                this.h = null;
                return;
            }
            mf mfVar = new mf(hiVar);
            this.h = mfVar;
            mfVar.a.add(this);
            ch chVar = this.c;
            chVar.t.add(this.h);
        }
    }

    @Override // com.kwai.network.a.he
    public void a(List<he> list, List<he> list2) {
        for (int i = 0; i < list2.size(); i++) {
            he heVar = list2.get(i);
            if (heVar instanceof qe) {
                this.e.add((qe) heVar);
            }
        }
    }

    @Override // com.kwai.network.a.je
    public void a(Canvas canvas, Matrix matrix, int i) {
        rd.a("FillContent#draw");
        this.b.setColor(this.f.f().intValue());
        this.b.setAlpha(Math.max(0, Math.min(255, (int) ((((i / 255.0f) * this.g.f().intValue()) / 100.0f) * 255.0f))));
        xe<ColorFilter, ColorFilter> xeVar = this.h;
        if (xeVar != null) {
            this.b.setColorFilter(xeVar.f());
        }
        this.a.reset();
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            this.a.addPath(this.e.get(i2).b(), matrix);
        }
        canvas.drawPath(this.a, this.b);
        rd.c("FillContent#draw");
    }
}
