package com.thinkup.basead.exoplayer.n;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes7.dex */
public final class m0 extends om {
    public ByteBuffer n;
    private final on<?, m0, ?> o0;

    private m0(on<?, m0, ?> onVar) {
        this.o0 = onVar;
    }

    private ByteBuffer o(long j, int i) {
        ((om) this).o = j;
        ByteBuffer byteBuffer = this.n;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.n = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        }
        this.n.position(0);
        this.n.limit(i);
        return this.n;
    }

    @Override // com.thinkup.basead.exoplayer.n.om
    public final void oo() {
        this.o0.o((on<?, m0, ?>) this);
    }

    @Override // com.thinkup.basead.exoplayer.n.o
    public final void o() {
        super.o();
        ByteBuffer byteBuffer = this.n;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }
}
