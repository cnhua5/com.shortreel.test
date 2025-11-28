package com.kwai.network.a;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* loaded from: classes6.dex */
public class ff extends cf<PointF> {
    public final PointF g;
    public final float[] h;
    public ef i;
    public PathMeasure j;

    public ff(List<? extends fi<PointF>> list) {
        super(list);
        this.g = new PointF();
        this.h = new float[2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.xe
    public Object a(fi fiVar, float f) {
        float f2;
        ef efVar = (ef) fiVar;
        Path path = efVar.k;
        if (path == null) {
            return (PointF) fiVar.b;
        }
        hi<A> hiVar = this.e;
        if (hiVar != 0) {
            f2 = f;
            PointF pointF = (PointF) hiVar.a(efVar.e, efVar.f.floatValue(), efVar.b, efVar.c, c(), f2, this.d);
            if (pointF != null) {
                return pointF;
            }
        } else {
            f2 = f;
        }
        if (this.i != efVar) {
            this.j = new PathMeasure(path, false);
            this.i = efVar;
        }
        PathMeasure pathMeasure = this.j;
        pathMeasure.getPosTan(pathMeasure.getLength() * f2, this.h, null);
        PointF pointF2 = this.g;
        float[] fArr = this.h;
        pointF2.set(fArr[0], fArr[1]);
        return this.g;
    }
}
