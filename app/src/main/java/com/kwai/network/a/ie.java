package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.kwai.network.a.xe;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class ie implements je, qe, xe.a, uf {
    public final Matrix a;
    public final Path b;
    public final RectF c;
    public final String d;
    public final List<he> e;
    public final wd f;

    @Nullable
    public lf g;

    public ie(wd wdVar, ch chVar, yg ygVar) {
        this(wdVar, chVar, ygVar.b(), a(wdVar, chVar, ygVar.a()), a(ygVar.a()));
    }

    @Nullable
    public static ig a(List<mg> list) {
        for (int i = 0; i < list.size(); i++) {
            mg mgVar = list.get(i);
            if (mgVar instanceof ig) {
                return (ig) mgVar;
            }
        }
        return null;
    }

    @Override // com.kwai.network.a.qe
    public Path b() {
        this.a.reset();
        lf lfVar = this.g;
        if (lfVar != null) {
            this.a.set(lfVar.a());
        }
        this.b.reset();
        for (int size = this.e.size() - 1; size >= 0; size--) {
            he heVar = this.e.get(size);
            if (heVar instanceof qe) {
                this.b.addPath(((qe) heVar).b(), this.a);
            }
        }
        return this.b;
    }

    @Override // com.kwai.network.a.he
    public String getName() {
        return this.d;
    }

    public ie(wd wdVar, ch chVar, String str, List<he> list, @Nullable ig igVar) {
        this.a = new Matrix();
        this.b = new Path();
        this.c = new RectF();
        this.d = str;
        this.f = wdVar;
        this.e = list;
        if (igVar != null) {
            lf lfVarA = igVar.a();
            this.g = lfVarA;
            lfVarA.a(chVar);
            this.g.a(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            he heVar = list.get(size);
            if (heVar instanceof oe) {
                arrayList.add((oe) heVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((oe) arrayList.get(size2)).a(list.listIterator(list.size()));
        }
    }

    public static List<he> a(wd wdVar, ch chVar, List<mg> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            he heVarA = list.get(i).a(wdVar, chVar);
            if (heVarA != null) {
                arrayList.add(heVarA);
            }
        }
        return arrayList;
    }

    @Override // com.kwai.network.a.xe.a
    public void a() {
        this.f.invalidateSelf();
    }

    @Override // com.kwai.network.a.je
    public void a(RectF rectF, Matrix matrix) {
        this.a.set(matrix);
        lf lfVar = this.g;
        if (lfVar != null) {
            this.a.preConcat(lfVar.a());
        }
        this.c.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.e.size() - 1; size >= 0; size--) {
            he heVar = this.e.get(size);
            if (heVar instanceof je) {
                ((je) heVar).a(this.c, this.a);
                if (rectF.isEmpty()) {
                    rectF.set(this.c);
                } else {
                    rectF.set(Math.min(rectF.left, this.c.left), Math.min(rectF.top, this.c.top), Math.max(rectF.right, this.c.right), Math.max(rectF.bottom, this.c.bottom));
                }
            }
        }
    }

    @Override // com.kwai.network.a.uf
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        lf lfVar = this.g;
        if (lfVar != null) {
            lfVar.a(t, hiVar);
        }
    }

    @Override // com.kwai.network.a.he
    public void a(List<he> list, List<he> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.e.size());
        arrayList.addAll(list);
        for (int size = this.e.size() - 1; size >= 0; size--) {
            he heVar = this.e.get(size);
            heVar.a(arrayList, this.e.subList(0, size));
            arrayList.add(heVar);
        }
    }

    @Override // com.kwai.network.a.je
    public void a(Canvas canvas, Matrix matrix, int i) {
        this.a.set(matrix);
        lf lfVar = this.g;
        if (lfVar != null) {
            this.a.preConcat(lfVar.a());
            i = (int) ((((this.g.f.f().intValue() / 100.0f) * i) / 255.0f) * 255.0f);
        }
        for (int size = this.e.size() - 1; size >= 0; size--) {
            he heVar = this.e.get(size);
            if (heVar instanceof je) {
                ((je) heVar).a(canvas, this.a, i);
            }
        }
    }

    @Override // com.kwai.network.a.uf
    public void a(tf tfVar, int i, List<tf> list, tf tfVar2) {
        if (tfVar.c(this.d, i)) {
            if (!"__container".equals(this.d)) {
                tfVar2 = tfVar2.a(this.d);
                if (tfVar.a(this.d, i)) {
                    list.add(tfVar2.a(this));
                }
            }
            if (tfVar.d(this.d, i)) {
                int iB = i + tfVar.b(this.d, i);
                for (int i2 = 0; i2 < this.e.size(); i2++) {
                    he heVar = this.e.get(i2);
                    if (heVar instanceof uf) {
                        ((uf) heVar).a(tfVar, iB, list, tfVar2);
                    }
                }
            }
        }
    }
}
