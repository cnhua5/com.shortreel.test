package com.thinkup.basead.exoplayer.m0.m;

import com.thinkup.basead.exoplayer.mm.mn;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.no;

/* loaded from: classes7.dex */
public final class mm extends o {
    private final int mn;
    private final no n0;
    private volatile boolean nm;
    private volatile int no;

    private mm(com.thinkup.basead.exoplayer.mm.m0 m0Var, mn mnVar, no noVar, int i, Object obj, long j, long j2, long j3, int i2, no noVar2) {
        super(m0Var, mnVar, noVar, i, obj, j, j2, -9223372036854775807L, j3);
        this.mn = i2;
        this.n0 = noVar2;
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.n
    public final void m() {
        try {
            long jO = this.mo.o(this.m.o(this.no));
            if (jO != -1) {
                jO += this.no;
            }
            com.thinkup.basead.exoplayer.oo.m mVar = new com.thinkup.basead.exoplayer.oo.m(this.mo, this.no, jO);
            m mVarN = n();
            mVarN.o(0L);
            com.thinkup.basead.exoplayer.oo.no noVarO = mVarN.o(this.mn);
            noVarO.o(this.n0);
            for (int iO = 0; iO != -1; iO = noVarO.o(mVar, Integer.MAX_VALUE, true)) {
                this.no += iO;
            }
            noVarO.o(this.on, 1, this.no, 0, null);
            m00.o(this.mo);
            this.nm = true;
        } catch (Throwable th) {
            m00.o(this.mo);
            throw th;
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.n
    public final void o() {
    }

    @Override // com.thinkup.basead.exoplayer.m0.m.n
    public final long o0() {
        return this.no;
    }

    @Override // com.thinkup.basead.exoplayer.m0.m.mo
    public final boolean om() {
        return this.nm;
    }
}
