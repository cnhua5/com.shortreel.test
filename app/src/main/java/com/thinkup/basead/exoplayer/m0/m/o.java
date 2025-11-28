package com.thinkup.basead.exoplayer.m0.m;

import com.thinkup.basead.exoplayer.mm.mn;
import com.thinkup.basead.exoplayer.no;

/* loaded from: classes7.dex */
public abstract class o extends mo {
    private m mn;
    private int[] n0;
    public final long o;

    public o(com.thinkup.basead.exoplayer.mm.m0 m0Var, mn mnVar, no noVar, int i, Object obj, long j, long j2, long j3, long j4) {
        super(m0Var, mnVar, noVar, i, obj, j, j2, j4);
        this.o = j3;
    }

    public final m n() {
        return this.mn;
    }

    public final void o(m mVar) {
        this.mn = mVar;
        this.n0 = mVar.o();
    }

    public final int o(int i) {
        return this.n0[i];
    }
}
