package com.kwai.network.a;

import java.util.List;

/* loaded from: classes6.dex */
public class ye extends cf<Integer> {
    public ye(List<fi<Integer>> list) {
        super(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.xe
    public Object a(fi fiVar, float f) {
        float f2;
        T t = fiVar.b;
        if (t == 0 || fiVar.c == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        Integer num = (Integer) t;
        int iIntValue = num.intValue();
        Integer num2 = (Integer) fiVar.c;
        int iIntValue2 = num2.intValue();
        hi<A> hiVar = this.e;
        if (hiVar != 0) {
            f2 = f;
            Integer num3 = (Integer) hiVar.a(fiVar.e, fiVar.f.floatValue(), num, num2, f2, c(), this.d);
            if (num3 != null) {
                return num3;
            }
        } else {
            f2 = f;
        }
        return Integer.valueOf(aa.a(f2, iIntValue, iIntValue2));
    }
}
