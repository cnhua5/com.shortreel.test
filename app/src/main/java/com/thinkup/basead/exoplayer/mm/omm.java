package com.thinkup.basead.exoplayer.mm;

import android.net.Uri;

/* loaded from: classes7.dex */
public final class omm implements m0 {
    private final on m;
    private boolean n;
    private final m0 o;
    private long o0;

    public omm(m0 m0Var, on onVar) {
        this.o = (m0) com.thinkup.basead.exoplayer.mn.o.o(m0Var);
        this.m = (on) com.thinkup.basead.exoplayer.mn.o.o(onVar);
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final void m() {
        try {
            this.o.m();
        } finally {
            if (this.n) {
                this.n = false;
                this.m.o();
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final long o(mn mnVar) {
        long jO = this.o.o(mnVar);
        this.o0 = jO;
        if (jO == 0) {
            return 0L;
        }
        if (mnVar.on == -1 && jO != -1) {
            mnVar = new mn(mnVar.n, mnVar.oo, mnVar.om, jO, mnVar.m0, mnVar.mo);
        }
        this.n = true;
        this.m.o(mnVar);
        return this.o0;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final int o(byte[] bArr, int i, int i2) {
        if (this.o0 == 0) {
            return -1;
        }
        int iO = this.o.o(bArr, i, i2);
        if (iO > 0) {
            this.m.o(bArr, i, iO);
            long j = this.o0;
            if (j != -1) {
                this.o0 = j - iO;
            }
        }
        return iO;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final Uri o() {
        return this.o.o();
    }
}
