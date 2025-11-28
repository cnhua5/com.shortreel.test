package com.kwai.network.a;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.kwai.network.a.xe;

/* loaded from: classes6.dex */
public class lf {
    public final Matrix a = new Matrix();
    public final xe<PointF, PointF> b;
    public final xe<?, PointF> c;
    public final xe<ii, ii> d;
    public final xe<Float, Float> e;
    public final xe<Integer, Integer> f;

    @Nullable
    public final xe<?, Float> g;

    @Nullable
    public final xe<?, Float> h;

    public lf(ig igVar) {
        this.b = igVar.b().a();
        this.c = igVar.e().a();
        this.d = igVar.g().a();
        this.e = igVar.f().a();
        this.f = igVar.d().a();
        if (igVar.h() != null) {
            this.g = igVar.h().a();
        } else {
            this.g = null;
        }
        if (igVar.c() != null) {
            this.h = igVar.c().a();
        } else {
            this.h = null;
        }
    }

    public <T> boolean a(T t, @Nullable hi<T> hiVar) {
        xe xeVar;
        xe<?, Float> xeVar2;
        if (t == ae.e) {
            xeVar = this.b;
        } else if (t == ae.f) {
            xeVar = this.c;
        } else if (t == ae.i) {
            xeVar = this.d;
        } else if (t == ae.j) {
            xeVar = this.e;
        } else if (t == ae.c) {
            xeVar = this.f;
        } else {
            if (t == ae.u && (xeVar2 = this.g) != null) {
                xeVar2.a((hi<Float>) hiVar);
                return true;
            }
            if (t != ae.v || (xeVar = this.h) == null) {
                return false;
            }
        }
        xeVar.a(hiVar);
        return true;
    }

    public void a(ch chVar) {
        chVar.t.add(this.b);
        chVar.t.add(this.c);
        chVar.t.add(this.d);
        chVar.t.add(this.e);
        chVar.t.add(this.f);
        xe<?, Float> xeVar = this.g;
        if (xeVar != null) {
            chVar.t.add(xeVar);
        }
        xe<?, Float> xeVar2 = this.h;
        if (xeVar2 != null) {
            chVar.t.add(xeVar2);
        }
    }

    public void a(xe.a aVar) {
        this.b.a.add(aVar);
        this.c.a.add(aVar);
        this.d.a.add(aVar);
        this.e.a.add(aVar);
        this.f.a.add(aVar);
        xe<?, Float> xeVar = this.g;
        if (xeVar != null) {
            xeVar.a.add(aVar);
        }
        xe<?, Float> xeVar2 = this.h;
        if (xeVar2 != null) {
            xeVar2.a.add(aVar);
        }
    }

    public Matrix a() {
        this.a.reset();
        PointF pointFF = this.c.f();
        float f = pointFF.x;
        if (f != 0.0f || pointFF.y != 0.0f) {
            this.a.preTranslate(f, pointFF.y);
        }
        float fFloatValue = this.e.f().floatValue();
        if (fFloatValue != 0.0f) {
            this.a.preRotate(fFloatValue);
        }
        ii iiVarF = this.d.f();
        float f2 = iiVarF.a;
        if (f2 != 1.0f || iiVarF.b != 1.0f) {
            this.a.preScale(f2, iiVarF.b);
        }
        PointF pointFF2 = this.b.f();
        float f3 = pointFF2.x;
        if (f3 != 0.0f || pointFF2.y != 0.0f) {
            this.a.preTranslate(-f3, -pointFF2.y);
        }
        return this.a;
    }

    public Matrix a(float f) {
        PointF pointFF = this.c.f();
        PointF pointFF2 = this.b.f();
        ii iiVarF = this.d.f();
        float fFloatValue = this.e.f().floatValue();
        this.a.reset();
        this.a.preTranslate(pointFF.x * f, pointFF.y * f);
        double d = f;
        this.a.preScale((float) Math.pow(iiVarF.a, d), (float) Math.pow(iiVarF.b, d));
        this.a.preRotate(fFloatValue * f, pointFF2.x, pointFF2.y);
        return this.a;
    }
}
