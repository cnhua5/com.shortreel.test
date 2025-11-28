package com.kwai.network.a;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes6.dex */
public class gf extends cf<PointF> {
    public final PointF g;

    public gf(List<fi<PointF>> list) {
        super(list);
        this.g = new PointF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.xe
    public Object a(fi fiVar, float f) {
        T t;
        float f2;
        T t2 = fiVar.b;
        if (t2 == 0 || (t = fiVar.c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) t2;
        PointF pointF2 = (PointF) t;
        hi<A> hiVar = this.e;
        if (hiVar != 0) {
            f2 = f;
            PointF pointF3 = (PointF) hiVar.a(fiVar.e, fiVar.f.floatValue(), pointF, pointF2, f2, c(), this.d);
            if (pointF3 != null) {
                return pointF3;
            }
        } else {
            f2 = f;
        }
        PointF pointF4 = this.g;
        float f3 = pointF.x;
        float f4 = f3 + ((pointF2.x - f3) * f2);
        float f5 = pointF.y;
        pointF4.set(f4, f5 + ((pointF2.y - f5) * f2));
        return this.g;
    }
}
