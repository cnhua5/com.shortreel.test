package com.thinkup.basead.exoplayer.n;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public class oo extends com.thinkup.basead.exoplayer.n.o {
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 0;
    public final m o0 = new m();
    public long om;
    private final int on;
    public ByteBuffer oo;

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    public oo(int i) {
        this.on = i;
    }

    public static oo oo() {
        return new oo(0);
    }

    public final void m0() {
        this.oo.flip();
    }

    @Override // com.thinkup.basead.exoplayer.n.o
    public final void o() {
        super.o();
        ByteBuffer byteBuffer = this.oo;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    public final void o0(int i) {
        ByteBuffer byteBuffer = this.oo;
        if (byteBuffer == null) {
            this.oo = oo(i);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = this.oo.position();
        int i2 = i + iPosition;
        if (iCapacity >= i2) {
            return;
        }
        ByteBuffer byteBufferOo = oo(i2);
        if (iPosition > 0) {
            this.oo.position(0);
            this.oo.limit(iPosition);
            byteBufferOo.put(this.oo);
        }
        this.oo = byteBufferOo;
    }

    public final boolean om() {
        return this.oo == null && this.on == 0;
    }

    public final boolean on() {
        return n(1073741824);
    }

    private ByteBuffer oo(int i) {
        int i2 = this.on;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.oo;
        throw new IllegalStateException("Buffer too small (" + (byteBuffer == null ? 0 : byteBuffer.capacity()) + " < " + i + ")");
    }
}
