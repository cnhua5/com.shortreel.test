package com.thinkup.basead.exoplayer.m0.o;

import com.thinkup.basead.exoplayer.m0.o00;
import com.thinkup.basead.exoplayer.onn;

/* loaded from: classes7.dex */
final class o0 extends o00 {
    private final o n;

    public o0(onn onnVar, o oVar) {
        super(onnVar);
        com.thinkup.basead.exoplayer.mn.o.m(onnVar.n() == 1);
        com.thinkup.basead.exoplayer.mn.o.m(onnVar.m() == 1);
        this.n = oVar;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o00, com.thinkup.basead.exoplayer.onn
    public final onn.o o(int i, onn.o oVar, boolean z) {
        this.m.o(i, oVar, z);
        oVar.o(oVar.o, oVar.m, oVar.n, oVar.o0, oVar.m(), this.n);
        return oVar;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o00, com.thinkup.basead.exoplayer.onn
    public final onn.m o(int i, onn.m mVar, boolean z, long j) {
        onn.m mVarO = super.o(i, mVar, z, j);
        if (mVarO.mo == -9223372036854775807L) {
            mVarO.mo = this.n.mn;
        }
        return mVarO;
    }
}
