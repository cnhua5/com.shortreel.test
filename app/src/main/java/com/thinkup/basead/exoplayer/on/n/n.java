package com.thinkup.basead.exoplayer.on.n;

import com.thinkup.basead.exoplayer.mn.o0m;
import com.thinkup.basead.exoplayer.mn.o0n;
import com.thinkup.basead.exoplayer.mn.ono;
import com.thinkup.basead.exoplayer.on.o;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class n implements com.thinkup.basead.exoplayer.on.m {
    private static final int m = 4;
    private static final int n = 5;
    private static final int o = 0;
    private static final int o0 = 6;
    private static final int oo = 255;
    private ono m0;
    private final o0n om = new o0n();
    private final o0m on = new o0m();

    @Override // com.thinkup.basead.exoplayer.on.m
    public final com.thinkup.basead.exoplayer.on.o o(com.thinkup.basead.exoplayer.on.oo ooVar) {
        ono onoVar = this.m0;
        if (onoVar == null || ooVar.on != onoVar.o()) {
            ono onoVar2 = new ono(ooVar.om);
            this.m0 = onoVar2;
            onoVar2.m(ooVar.om - ooVar.on);
        }
        ByteBuffer byteBuffer = ooVar.oo;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.om.o(bArrArray, iLimit);
        this.on.o(bArrArray, iLimit);
        this.on.m(39);
        long jN = (this.on.n(1) << 32) | this.on.n(32);
        this.on.m(20);
        int iN = this.on.n(12);
        int iN2 = this.on.n(8);
        this.om.o0(14);
        o.InterfaceC0479o interfaceC0479oO = iN2 != 0 ? iN2 != 255 ? iN2 != 4 ? iN2 != 5 ? iN2 != 6 ? null : on.o(this.om, jN, this.m0) : o0.o(this.om, jN, this.m0) : om.o(this.om) : o.o(this.om, iN, jN) : new oo();
        return interfaceC0479oO == null ? new com.thinkup.basead.exoplayer.on.o(new o.InterfaceC0479o[0]) : new com.thinkup.basead.exoplayer.on.o(interfaceC0479oO);
    }
}
