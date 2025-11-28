package com.thinkup.basead.exoplayer.m;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m.om;
import com.thinkup.basead.exoplayer.mn.m00;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* loaded from: classes7.dex */
public final class oo0 implements om {
    public static final float m = 8.0f;
    private static final int m0 = 1024;
    public static final float n = 0.1f;
    public static final float o0 = 8.0f;
    public static final int om = -1;
    private static final float on = 0.01f;
    public static final float oo = 0.1f;
    private int nm;

    @Nullable
    private o0n nn;
    private ByteBuffer o00;
    private ByteBuffer o0m;
    private long o0n;
    private ShortBuffer o0o;
    private long oo0;
    private boolean ooo;
    private float mn = 1.0f;
    private float n0 = 1.0f;
    private int mo = -1;
    private int mm = -1;
    private int no = -1;

    public oo0() {
        ByteBuffer byteBuffer = om.o;
        this.o00 = byteBuffer;
        this.o0o = byteBuffer.asShortBuffer();
        this.o0m = byteBuffer;
        this.nm = -1;
    }

    public final float m(float f) {
        float fO = m00.o(f);
        if (this.n0 != fO) {
            this.n0 = fO;
            this.nn = null;
        }
        m0();
        return fO;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void m0() {
        if (o()) {
            o0n o0nVar = this.nn;
            if (o0nVar == null) {
                this.nn = new o0n(this.mm, this.mo, this.mn, this.n0, this.no);
            } else {
                o0nVar.m();
            }
        }
        this.o0m = om.o;
        this.o0n = 0L;
        this.oo0 = 0L;
        this.ooo = false;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void mo() {
        this.mn = 1.0f;
        this.n0 = 1.0f;
        this.mo = -1;
        this.mm = -1;
        this.no = -1;
        ByteBuffer byteBuffer = om.o;
        this.o00 = byteBuffer;
        this.o0o = byteBuffer.asShortBuffer();
        this.o0m = byteBuffer;
        this.nm = -1;
        this.nn = null;
        this.o0n = 0L;
        this.oo0 = 0L;
        this.ooo = false;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int n() {
        return 2;
    }

    public final float o(float f) {
        float fO = m00.o(f);
        if (this.mn != fO) {
            this.mn = fO;
            this.nn = null;
        }
        m0();
        return fO;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int o0() {
        return this.no;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final ByteBuffer om() {
        ByteBuffer byteBuffer = this.o0m;
        this.o0m = om.o;
        return byteBuffer;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean on() {
        if (!this.ooo) {
            return false;
        }
        o0n o0nVar = this.nn;
        return o0nVar == null || o0nVar.n() == 0;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void oo() {
        com.thinkup.basead.exoplayer.mn.o.m(this.nn != null);
        this.nn.o();
        this.ooo = true;
    }

    private void o(int i) {
        this.nm = i;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int m() {
        return this.mo;
    }

    public final long o(long j) {
        long j2 = this.oo0;
        if (j2 >= 1024) {
            int i = this.no;
            int i2 = this.mm;
            if (i == i2) {
                return m00.o(j, this.o0n, j2);
            }
            return m00.o(j, this.o0n * i, j2 * i2);
        }
        return (long) (this.mn * j);
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean o(int i, int i2, int i3) throws om.o {
        if (i3 == 2) {
            int i4 = this.nm;
            if (i4 == -1) {
                i4 = i;
            }
            if (this.mm == i && this.mo == i2 && this.no == i4) {
                return false;
            }
            this.mm = i;
            this.mo = i2;
            this.no = i4;
            this.nn = null;
            return true;
        }
        throw new om.o(i, i2, i3);
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean o() {
        if (this.mm != -1) {
            return Math.abs(this.mn - 1.0f) >= on || Math.abs(this.n0 - 1.0f) >= on || this.no != this.mm;
        }
        return false;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void o(ByteBuffer byteBuffer) {
        com.thinkup.basead.exoplayer.mn.o.m(this.nn != null);
        if (byteBuffer.hasRemaining()) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.o0n += iRemaining;
            this.nn.o(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
        int iN = this.nn.n() * this.mo * 2;
        if (iN > 0) {
            if (this.o00.capacity() < iN) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iN).order(ByteOrder.nativeOrder());
                this.o00 = byteBufferOrder;
                this.o0o = byteBufferOrder.asShortBuffer();
            } else {
                this.o00.clear();
                this.o0o.clear();
            }
            this.nn.m(this.o0o);
            this.oo0 += iN;
            this.o00.limit(iN);
            this.o0m = this.o00;
        }
    }
}
