package com.thinkup.basead.exoplayer.on.o;

import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.o0n;
import com.thinkup.basead.exoplayer.on.oo;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class m implements com.thinkup.basead.exoplayer.on.m {
    @Override // com.thinkup.basead.exoplayer.on.m
    public final com.thinkup.basead.exoplayer.on.o o(oo ooVar) {
        ByteBuffer byteBuffer = ooVar.oo;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        o0n o0nVar = new o0n(bArrArray, iLimit);
        String strO00 = o0nVar.o00();
        String strO002 = o0nVar.o00();
        long jM0 = o0nVar.m0();
        return new com.thinkup.basead.exoplayer.on.o(new o(strO00, strO002, m00.o(o0nVar.m0(), 1000L, jM0), o0nVar.m0(), Arrays.copyOfRange(bArrArray, o0nVar.n(), iLimit), m00.o(o0nVar.m0(), 1000000L, jM0)));
    }
}
