package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.kwai.network.a.xe;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes6.dex */
public class te implements je, qe, oe, xe.a, pe {
    public final Matrix a = new Matrix();
    public final Path b = new Path();
    public final wd c;
    public final ch d;
    public final String e;
    public final xe<Float, Float> f;
    public final xe<Float, Float> g;
    public final lf h;
    public ie i;

    public te(wd wdVar, ch chVar, vg vgVar) {
        this.c = wdVar;
        this.d = chVar;
        this.e = vgVar.b();
        xe<Float, Float> xeVarA = vgVar.a().a();
        this.f = xeVarA;
        chVar.a(xeVarA);
        xeVarA.a(this);
        xe<Float, Float> xeVarA2 = vgVar.c().a();
        this.g = xeVarA2;
        chVar.a(xeVarA2);
        xeVarA2.a(this);
        lf lfVarA = vgVar.d().a();
        this.h = lfVarA;
        lfVarA.a(chVar);
        lfVarA.a(this);
    }

    @Override // com.kwai.network.a.xe.a
    public void a() {
        this.c.invalidateSelf();
    }

    @Override // com.kwai.network.a.qe
    public Path b() {
        Path pathB = this.i.b();
        this.b.reset();
        float fFloatValue = this.f.f().floatValue();
        float fFloatValue2 = this.g.f().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.a.set(this.h.a(i + fFloatValue2));
            this.b.addPath(pathB, this.a);
        }
        return this.b;
    }

    @Override // com.kwai.network.a.he
    public String getName() {
        return this.e;
    }

    @Override // com.kwai.network.a.je
    public void a(RectF rectF, Matrix matrix) {
        this.i.a(rectF, matrix);
    }

    @Override // com.kwai.network.a.uf
    public void a(tf tfVar, int i, List<tf> list, tf tfVar2) {
        aa.a(tfVar, i, list, tfVar2, this);
    }

    @Override // com.kwai.network.a.uf
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        xe<Float, Float> xeVar;
        if (this.h.a(t, hiVar)) {
            return;
        }
        if (t == ae.m) {
            xeVar = this.f;
        } else if (t != ae.n) {
            return;
        } else {
            xeVar = this.g;
        }
        xeVar.a((hi<Float>) hiVar);
    }

    @Override // com.kwai.network.a.he
    public void a(List<he> list, List<he> list2) {
        this.i.a(list, list2);
    }

    @Override // com.kwai.network.a.oe
    public void a(ListIterator<he> listIterator) {
        if (this.i != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.i = new ie(this.c, this.d, "Repeater", arrayList, null);
    }

    @Override // com.kwai.network.a.je
    public void a(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.f.f().floatValue();
        float fFloatValue2 = this.g.f().floatValue();
        float fFloatValue3 = this.h.g.f().floatValue() / 100.0f;
        float fFloatValue4 = this.h.h.f().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.a.set(matrix);
            float f = i2;
            this.a.preConcat(this.h.a(f + fFloatValue2));
            this.i.a(canvas, this.a, (int) (i * aa.a(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }
}
