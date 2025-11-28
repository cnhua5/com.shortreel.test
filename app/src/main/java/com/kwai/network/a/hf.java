package com.kwai.network.a;

import java.util.List;

/* loaded from: classes6.dex */
public class hf extends cf<ii> {
    public hf(List<fi<ii>> list) {
        super(list);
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
        ii iiVar = (ii) t2;
        ii iiVar2 = (ii) t;
        hi<A> hiVar = this.e;
        if (hiVar != 0) {
            f2 = f;
            ii iiVar3 = (ii) hiVar.a(fiVar.e, fiVar.f.floatValue(), iiVar, iiVar2, f2, c(), this.d);
            if (iiVar3 != null) {
                return iiVar3;
            }
        } else {
            f2 = f;
        }
        return new ii(aa.a(iiVar.a, iiVar2.a, f2), aa.a(iiVar.b, iiVar2.b, f2));
    }
}
