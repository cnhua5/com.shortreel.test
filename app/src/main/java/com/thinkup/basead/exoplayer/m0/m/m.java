package com.thinkup.basead.exoplayer.m0.m;

import android.util.Log;
import com.thinkup.basead.exoplayer.m0.m.o0;
import com.thinkup.basead.exoplayer.m0.om0;
import com.thinkup.basead.exoplayer.oo.no;

/* loaded from: classes7.dex */
public final class m implements o0.m {
    private static final String o = "BaseMediaChunkOutput";
    private final int[] m;
    private final om0[] n;

    public m(int[] iArr, om0[] om0VarArr) {
        this.m = iArr;
        this.n = om0VarArr;
    }

    @Override // com.thinkup.basead.exoplayer.m0.m.o0.m
    public final no o(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = this.m;
            if (i2 >= iArr.length) {
                Log.e(o, "Unmatched track of type: ".concat(String.valueOf(i)));
                return new com.thinkup.basead.exoplayer.oo.o0();
            }
            if (i == iArr[i2]) {
                return this.n[i2];
            }
            i2++;
        }
    }

    public final int[] o() {
        int[] iArr = new int[this.n.length];
        int i = 0;
        while (true) {
            om0[] om0VarArr = this.n;
            if (i >= om0VarArr.length) {
                return iArr;
            }
            om0 om0Var = om0VarArr[i];
            if (om0Var != null) {
                iArr[i] = om0Var.m();
            }
            i++;
        }
    }

    public final void o(long j) {
        for (om0 om0Var : this.n) {
            if (om0Var != null) {
                om0Var.o(j);
            }
        }
    }
}
