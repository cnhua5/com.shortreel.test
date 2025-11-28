package com.thinkup.basead.exoplayer.mo;

import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.omn;

/* loaded from: classes7.dex */
public final class mo {
    public final omn[] m;
    public final on n;
    public final int o;
    public final Object o0;

    public mo(omn[] omnVarArr, om[] omVarArr, Object obj) {
        this.m = omnVarArr;
        this.n = new on(omVarArr);
        this.o0 = obj;
        this.o = omnVarArr.length;
    }

    public final boolean o(int i) {
        return this.m[i] != null;
    }

    public final boolean o(mo moVar) {
        if (moVar == null || moVar.n.o != this.n.o) {
            return false;
        }
        for (int i = 0; i < this.n.o; i++) {
            if (!o(moVar, i)) {
                return false;
            }
        }
        return true;
    }

    public final boolean o(mo moVar, int i) {
        return moVar != null && m00.o(this.m[i], moVar.m[i]) && m00.o(this.n.o(i), moVar.n.o(i));
    }
}
