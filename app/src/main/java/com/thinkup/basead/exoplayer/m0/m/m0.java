package com.thinkup.basead.exoplayer.m0.m;

import com.thinkup.basead.exoplayer.mm.mn;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.no;

/* loaded from: classes7.dex */
public final class m0 extends o {
    private final int mn;
    private final long n0;
    private volatile int nm;
    private volatile boolean nn;
    private final o0 no;
    private volatile boolean o00;

    private m0(com.thinkup.basead.exoplayer.mm.m0 m0Var, mn mnVar, no noVar, int i, Object obj, long j, long j2, long j3, long j4, int i2, long j5, o0 o0Var) {
        super(m0Var, mnVar, noVar, i, obj, j, j2, j3, j4);
        this.mn = i2;
        this.n0 = j5;
        this.no = o0Var;
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.n
    public final void m() {
        mn mnVarO = this.m.o(this.nm);
        try {
            com.thinkup.basead.exoplayer.mm.m0 m0Var = this.mo;
            com.thinkup.basead.exoplayer.oo.m mVar = new com.thinkup.basead.exoplayer.oo.m(m0Var, mnVarO.oo, m0Var.o(mnVarO));
            if (this.nm == 0) {
                m mVarN = n();
                mVarN.o(this.n0);
                o0 o0Var = this.no;
                long j = this.o;
                o0Var.o(mVarN, j == -9223372036854775807L ? 0L : j - this.n0);
            }
            try {
                com.thinkup.basead.exoplayer.oo.oo ooVar = this.no.o;
                int iO = 0;
                while (iO == 0 && !this.nn) {
                    iO = ooVar.o(mVar, (com.thinkup.basead.exoplayer.oo.mm) null);
                }
                com.thinkup.basead.exoplayer.mn.o.m(iO != 1);
                this.nm = (int) (mVar.n() - this.m.oo);
                m00.o(this.mo);
                this.o00 = true;
            } catch (Throwable th) {
                this.nm = (int) (mVar.n() - this.m.oo);
                throw th;
            }
        } catch (Throwable th2) {
            m00.o(this.mo);
            throw th2;
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.n
    public final void o() {
        this.nn = true;
    }

    @Override // com.thinkup.basead.exoplayer.m0.m.n
    public final long o0() {
        return this.nm;
    }

    @Override // com.thinkup.basead.exoplayer.m0.m.mo
    public final boolean om() {
        return this.o00;
    }

    @Override // com.thinkup.basead.exoplayer.m0.m.mo
    public final long oo() {
        return this.mm + this.mn;
    }
}
