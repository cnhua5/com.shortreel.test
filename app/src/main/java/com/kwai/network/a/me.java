package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.kwai.network.a.xe;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class me implements je, xe.a, pe {

    @NonNull
    public final String a;
    public final ch b;
    public final LongSparseArray<LinearGradient> c = new LongSparseArray<>();
    public final LongSparseArray<RadialGradient> d = new LongSparseArray<>();
    public final Matrix e = new Matrix();
    public final Path f;
    public final Paint g;
    public final RectF h;
    public final List<qe> i;
    public final qg j;
    public final xe<ng, ng> k;
    public final xe<Integer, Integer> l;
    public final xe<PointF, PointF> m;
    public final xe<PointF, PointF> n;

    @Nullable
    public xe<ColorFilter, ColorFilter> o;
    public final wd p;
    public final int q;

    public me(wd wdVar, ch chVar, og ogVar) {
        Path path = new Path();
        this.f = path;
        this.g = new Paint(1);
        this.h = new RectF();
        this.i = new ArrayList();
        this.b = chVar;
        this.a = ogVar.e();
        this.p = wdVar;
        this.j = ogVar.d();
        path.setFillType(ogVar.b());
        this.q = (int) (wdVar.b().a() / 32.0f);
        xe<ng, ng> xeVarA = ogVar.c().a();
        this.k = xeVarA;
        xeVarA.a(this);
        chVar.a(xeVarA);
        xe<Integer, Integer> xeVarA2 = ogVar.f().a();
        this.l = xeVarA2;
        xeVarA2.a(this);
        chVar.a(xeVarA2);
        xe<PointF, PointF> xeVarA3 = ogVar.g().a();
        this.m = xeVarA3;
        xeVarA3.a(this);
        chVar.a(xeVarA3);
        xe<PointF, PointF> xeVarA4 = ogVar.a().a();
        this.n = xeVarA4;
        xeVarA4.a(this);
        chVar.a(xeVarA4);
    }

    @Override // com.kwai.network.a.xe.a
    public void a() {
        this.p.invalidateSelf();
    }

    public final int c() {
        int iRound = Math.round(this.m.d * this.q);
        int iRound2 = Math.round(this.n.d * this.q);
        int iRound3 = Math.round(this.k.d * this.q);
        int i = iRound != 0 ? iRound * TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    @Override // com.kwai.network.a.he
    public String getName() {
        return this.a;
    }

    @Override // com.kwai.network.a.je
    public void a(RectF rectF, Matrix matrix) {
        this.f.reset();
        for (int i = 0; i < this.i.size(); i++) {
            this.f.addPath(this.i.get(i).b(), matrix);
        }
        this.f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.kwai.network.a.uf
    public void a(tf tfVar, int i, List<tf> list, tf tfVar2) {
        aa.a(tfVar, i, list, tfVar2, this);
    }

    @Override // com.kwai.network.a.uf
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        if (t == ae.x) {
            if (hiVar == null) {
                this.o = null;
                return;
            }
            mf mfVar = new mf(hiVar);
            this.o = mfVar;
            mfVar.a.add(this);
            ch chVar = this.b;
            chVar.t.add(this.o);
        }
    }

    @Override // com.kwai.network.a.he
    public void a(List<he> list, List<he> list2) {
        for (int i = 0; i < list2.size(); i++) {
            he heVar = list2.get(i);
            if (heVar instanceof qe) {
                this.i.add((qe) heVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.je
    public void a(Canvas canvas, Matrix matrix, int i) {
        RadialGradient radialGradient;
        Shader radialGradient2;
        rd.a("GradientFillContent#draw");
        this.f.reset();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.f.addPath(this.i.get(i2).b(), matrix);
        }
        this.f.computeBounds(this.h, false);
        if (this.j == qg.Linear) {
            long jC = c();
            radialGradient = this.c.get(jC);
            if (radialGradient == null) {
                PointF pointFF = this.m.f();
                PointF pointFF2 = this.n.f();
                ng ngVarF = this.k.f();
                radialGradient2 = new LinearGradient(pointFF.x, pointFF.y, pointFF2.x, pointFF2.y, ngVarF.b, ngVarF.a, Shader.TileMode.CLAMP);
                this.c.put(jC, radialGradient2);
                radialGradient = radialGradient2;
            }
        } else {
            long jC2 = c();
            radialGradient = this.d.get(jC2);
            if (radialGradient == null) {
                PointF pointFF3 = this.m.f();
                PointF pointFF4 = this.n.f();
                ng ngVarF2 = this.k.f();
                int[] iArr = ngVarF2.b;
                float[] fArr = ngVarF2.a;
                radialGradient2 = new RadialGradient(pointFF3.x, pointFF3.y, (float) Math.hypot(pointFF4.x - r10, pointFF4.y - r11), iArr, fArr, Shader.TileMode.CLAMP);
                this.d.put(jC2, radialGradient2);
                radialGradient = radialGradient2;
            }
        }
        this.e.set(matrix);
        radialGradient.setLocalMatrix(this.e);
        this.g.setShader(radialGradient);
        xe<ColorFilter, ColorFilter> xeVar = this.o;
        if (xeVar != null) {
            this.g.setColorFilter(xeVar.f());
        }
        this.g.setAlpha(Math.max(0, Math.min(255, (int) ((((i / 255.0f) * this.l.f().intValue()) / 100.0f) * 255.0f))));
        canvas.drawPath(this.f, this.g);
        rd.c("GradientFillContent#draw");
    }
}
