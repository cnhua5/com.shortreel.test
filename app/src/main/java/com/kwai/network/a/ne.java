package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* loaded from: classes6.dex */
public class ne extends ge {
    public final String o;
    public final LongSparseArray<LinearGradient> p;
    public final LongSparseArray<RadialGradient> q;
    public final RectF r;
    public final qg s;
    public final int t;
    public final xe<ng, ng> u;
    public final xe<PointF, PointF> v;
    public final xe<PointF, PointF> w;

    public ne(wd wdVar, ch chVar, pg pgVar) {
        super(wdVar, chVar, pgVar.a().a(), pgVar.f().a(), pgVar.h(), pgVar.j(), pgVar.l(), pgVar.g(), pgVar.b());
        this.p = new LongSparseArray<>();
        this.q = new LongSparseArray<>();
        this.r = new RectF();
        this.o = pgVar.i();
        this.s = pgVar.e();
        this.t = (int) (wdVar.b().a() / 32.0f);
        xe<ng, ng> xeVarA = pgVar.d().a();
        this.u = xeVarA;
        xeVarA.a(this);
        chVar.a(xeVarA);
        xe<PointF, PointF> xeVarA2 = pgVar.k().a();
        this.v = xeVarA2;
        xeVarA2.a(this);
        chVar.a(xeVarA2);
        xe<PointF, PointF> xeVarA3 = pgVar.c().a();
        this.w = xeVarA3;
        xeVarA3.a(this);
        chVar.a(xeVarA3);
    }

    @Override // com.kwai.network.a.ge, com.kwai.network.a.je
    public void a(Canvas canvas, Matrix matrix, int i) {
        a(this.r, matrix);
        if (this.s == qg.Linear) {
            Paint paint = this.i;
            long jC = c();
            LinearGradient linearGradient = this.p.get(jC);
            if (linearGradient == null) {
                PointF pointFF = this.v.f();
                PointF pointFF2 = this.w.f();
                ng ngVarF = this.u.f();
                int[] iArr = ngVarF.b;
                float[] fArr = ngVarF.a;
                RectF rectF = this.r;
                int iWidth = (int) (rectF.left + (rectF.width() / 2.0f) + pointFF.x);
                RectF rectF2 = this.r;
                int iHeight = (int) (rectF2.top + (rectF2.height() / 2.0f) + pointFF.y);
                RectF rectF3 = this.r;
                int iWidth2 = (int) (rectF3.left + (rectF3.width() / 2.0f) + pointFF2.x);
                RectF rectF4 = this.r;
                LinearGradient linearGradient2 = new LinearGradient(iWidth, iHeight, iWidth2, (int) (rectF4.top + (rectF4.height() / 2.0f) + pointFF2.y), iArr, fArr, Shader.TileMode.CLAMP);
                this.p.put(jC, linearGradient2);
                linearGradient = linearGradient2;
            }
            paint.setShader(linearGradient);
        } else {
            Paint paint2 = this.i;
            long jC2 = c();
            RadialGradient radialGradient = this.q.get(jC2);
            if (radialGradient == null) {
                PointF pointFF3 = this.v.f();
                PointF pointFF4 = this.w.f();
                ng ngVarF2 = this.u.f();
                int[] iArr2 = ngVarF2.b;
                float[] fArr2 = ngVarF2.a;
                RectF rectF5 = this.r;
                int iWidth3 = (int) (rectF5.left + (rectF5.width() / 2.0f) + pointFF3.x);
                RectF rectF6 = this.r;
                int iHeight2 = (int) (rectF6.top + (rectF6.height() / 2.0f) + pointFF3.y);
                RectF rectF7 = this.r;
                int iWidth4 = (int) (rectF7.left + (rectF7.width() / 2.0f) + pointFF4.x);
                RectF rectF8 = this.r;
                RadialGradient radialGradient2 = new RadialGradient(iWidth3, iHeight2, (float) Math.hypot(iWidth4 - iWidth3, ((int) ((rectF8.top + (rectF8.height() / 2.0f)) + pointFF4.y)) - iHeight2), iArr2, fArr2, Shader.TileMode.CLAMP);
                this.q.put(jC2, radialGradient2);
                radialGradient = radialGradient2;
            }
            paint2.setShader(radialGradient);
        }
        super.a(canvas, matrix, i);
    }

    public final int c() {
        int iRound = Math.round(this.v.d * this.t);
        int iRound2 = Math.round(this.w.d * this.t);
        int iRound3 = Math.round(this.u.d * this.t);
        int i = iRound != 0 ? iRound * TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    @Override // com.kwai.network.a.he
    public String getName() {
        return this.o;
    }
}
