package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.collection.LongSparseArray;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class dh extends ch {

    @Nullable
    public xe<Float, Float> w;
    public final List<ch> x;
    public final RectF y;
    public final RectF z;

    public dh(wd wdVar, fh fhVar, List<fh> list, ud udVar) {
        int i;
        ch chVar;
        super(wdVar, fhVar);
        this.x = new ArrayList();
        this.y = new RectF();
        this.z = new RectF();
        yf yfVarK = fhVar.k();
        if (yfVarK != null) {
            xe<Float, Float> xeVarA = yfVarK.a();
            this.w = xeVarA;
            a(xeVarA);
            this.w.a(this);
        } else {
            this.w = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(udVar.c().size());
        int size = list.size() - 1;
        ch chVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            fh fhVar2 = list.get(size);
            ch chVarA = ch.a(fhVar2, wdVar, udVar);
            if (chVarA != null) {
                longSparseArray.put(chVarA.c().b(), chVarA);
                if (chVar2 != null) {
                    chVar2.a(chVarA);
                    chVar2 = null;
                } else {
                    this.x.add(0, chVarA);
                    int iOrdinal = fhVar2.d().ordinal();
                    if (iOrdinal == 1 || iOrdinal == 2) {
                        chVar2 = chVarA;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            ch chVar3 = (ch) longSparseArray.get(longSparseArray.keyAt(i));
            if (chVar3 != null && (chVar = (ch) longSparseArray.get(chVar3.c().f())) != null) {
                chVar3.b(chVar);
            }
        }
    }

    @Override // com.kwai.network.a.ch, com.kwai.network.a.uf
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        this.u.a(t, hiVar);
        if (t == ae.w) {
            if (hiVar == null) {
                this.w = null;
                return;
            }
            mf mfVar = new mf(hiVar);
            this.w = mfVar;
            this.t.add(mfVar);
        }
    }

    @Override // com.kwai.network.a.ch
    public void b(tf tfVar, int i, List<tf> list, tf tfVar2) {
        for (int i2 = 0; i2 < this.x.size(); i2++) {
            this.x.get(i2).a(tfVar, i, list, tfVar2);
        }
    }

    @Override // com.kwai.network.a.ch
    public void b(Canvas canvas, Matrix matrix, int i) {
        rd.a("CompositionLayer#draw");
        canvas.save();
        RectF rectF = this.z;
        fh fhVar = this.o;
        rectF.set(0.0f, 0.0f, fhVar.o, fhVar.p);
        matrix.mapRect(this.z);
        for (int size = this.x.size() - 1; size >= 0; size--) {
            if (!this.z.isEmpty() ? canvas.clipRect(this.z) : true) {
                this.x.get(size).a(canvas, matrix, i);
            }
        }
        canvas.restore();
        rd.c("CompositionLayer#draw");
    }

    @Override // com.kwai.network.a.ch, com.kwai.network.a.je
    public void a(RectF rectF, Matrix matrix) {
        this.m.set(matrix);
        this.m.preConcat(this.u.a());
        this.y.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.x.size() - 1; size >= 0; size--) {
            this.x.get(size).a(this.y, this.m);
            if (rectF.isEmpty()) {
                rectF.set(this.y);
            } else {
                rectF.set(Math.min(rectF.left, this.y.left), Math.min(rectF.top, this.y.top), Math.max(rectF.right, this.y.right), Math.max(rectF.bottom, this.y.bottom));
            }
        }
    }

    @Override // com.kwai.network.a.ch
    public void b(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        super.b(f);
        if (this.w != null) {
            f = ((long) (this.w.f().floatValue() * 1000.0f)) / this.n.b.a();
        }
        fh fhVar = this.o;
        float f2 = fhVar.m;
        if (f2 != 0.0f) {
            f /= f2;
        }
        float fB = f - (fhVar.n / fhVar.b.b());
        for (int size = this.x.size() - 1; size >= 0; size--) {
            this.x.get(size).b(fB);
        }
    }
}
