package com.thinkup.basead.exoplayer.m;

import com.thinkup.basead.exoplayer.m.om;
import com.thinkup.basead.exoplayer.mn.m00;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.UByte;

/* loaded from: classes7.dex */
final class nm implements om {
    private static final int m = Float.floatToIntBits(Float.NaN);
    private static final double n = 4.656612875245797E-10d;
    private ByteBuffer m0;
    private boolean mo;
    private ByteBuffer on;
    private int o0 = -1;
    private int oo = -1;
    private int om = 0;

    public nm() {
        ByteBuffer byteBuffer = om.o;
        this.on = byteBuffer;
        this.m0 = byteBuffer;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int m() {
        return this.oo;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void m0() {
        this.m0 = om.o;
        this.mo = false;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void mo() {
        m0();
        this.o0 = -1;
        this.oo = -1;
        this.om = 0;
        this.on = om.o;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int n() {
        return 4;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean o(int i, int i2, int i3) throws om.o {
        if (!m00.n(i3)) {
            throw new om.o(i, i2, i3);
        }
        if (this.o0 == i && this.oo == i2 && this.om == i3) {
            return false;
        }
        this.o0 = i;
        this.oo = i2;
        this.om = i3;
        return true;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int o0() {
        return this.o0;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final ByteBuffer om() {
        ByteBuffer byteBuffer = this.m0;
        this.m0 = om.o;
        return byteBuffer;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean on() {
        return this.mo && this.m0 == om.o;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void oo() {
        this.mo = true;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean o() {
        return m00.n(this.om);
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void o(ByteBuffer byteBuffer) {
        boolean z = this.om == 1073741824;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (!z) {
            i = (i / 3) * 4;
        }
        if (this.on.capacity() < i) {
            this.on = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.on.clear();
        }
        if (z) {
            while (iPosition < iLimit) {
                o((byteBuffer.get(iPosition) & UByte.MAX_VALUE) | ((byteBuffer.get(iPosition + 1) & UByte.MAX_VALUE) << 8) | ((byteBuffer.get(iPosition + 2) & UByte.MAX_VALUE) << 16) | ((byteBuffer.get(iPosition + 3) & UByte.MAX_VALUE) << 24), this.on);
                iPosition += 4;
            }
        } else {
            while (iPosition < iLimit) {
                o(((byteBuffer.get(iPosition) & UByte.MAX_VALUE) << 8) | ((byteBuffer.get(iPosition + 1) & UByte.MAX_VALUE) << 16) | ((byteBuffer.get(iPosition + 2) & UByte.MAX_VALUE) << 24), this.on);
                iPosition += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.on.flip();
        this.m0 = this.on;
    }

    private static void o(int i, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (i * n));
        if (iFloatToIntBits == m) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }
}
