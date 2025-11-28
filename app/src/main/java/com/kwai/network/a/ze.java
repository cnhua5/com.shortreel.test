package com.kwai.network.a;

import java.util.List;

/* loaded from: classes6.dex */
public class ze extends cf<Float> {
    public ze(List<fi<Float>> list) {
        super(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.xe
    public Object a(fi fiVar, float f) {
        float f2;
        if (fiVar.b == 0 || fiVar.c == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        hi<A> hiVar = this.e;
        if (hiVar != 0) {
            f2 = f;
            Float f3 = (Float) hiVar.a(fiVar.e, fiVar.f.floatValue(), fiVar.b, fiVar.c, f2, c(), this.d);
            if (f3 != null) {
                return f3;
            }
        } else {
            f2 = f;
        }
        return Float.valueOf(aa.a(((Float) fiVar.b).floatValue(), ((Float) fiVar.c).floatValue(), f2));
    }
}
