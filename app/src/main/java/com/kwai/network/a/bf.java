package com.kwai.network.a;

import java.util.List;

/* loaded from: classes6.dex */
public class bf extends cf<Integer> {
    public bf(List<fi<Integer>> list) {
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
            Integer num = (Integer) hiVar.a(fiVar.e, fiVar.f.floatValue(), fiVar.b, fiVar.c, f2, c(), this.d);
            if (num != null) {
                return num;
            }
        } else {
            f2 = f;
        }
        return Integer.valueOf((int) (((Integer) fiVar.b).intValue() + (f2 * (((Integer) fiVar.c).intValue() - r11))));
    }
}
