package com.thinkup.basead.exoplayer.oo;

import com.thinkup.basead.exoplayer.mn.o0n;
import com.thinkup.basead.exoplayer.oo.no;
import java.io.EOFException;

/* loaded from: classes7.dex */
public final class o0 implements no {
    @Override // com.thinkup.basead.exoplayer.oo.no
    public final void o(long j, int i, int i2, int i3, no.o oVar) {
    }

    @Override // com.thinkup.basead.exoplayer.oo.no
    public final void o(com.thinkup.basead.exoplayer.no noVar) {
    }

    @Override // com.thinkup.basead.exoplayer.oo.no
    public final int o(om omVar, int i, boolean z) throws EOFException {
        int iO = omVar.o(i);
        if (iO != -1) {
            return iO;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.thinkup.basead.exoplayer.oo.no
    public final void o(o0n o0nVar, int i) {
        o0nVar.o0(i);
    }
}
