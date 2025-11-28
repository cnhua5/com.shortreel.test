package com.thinkup.basead.exoplayer.m;

import com.thinkup.basead.exoplayer.m.om;
import com.thinkup.basead.exoplayer.mn.m00;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes7.dex */
final class ooo implements om {
    private boolean m;
    private ByteBuffer m0;
    private byte[] mm;
    private int mn;
    private ByteBuffer mo;
    private int n;
    private boolean n0;
    private int o0;
    private int om;
    private int on;
    private int oo;

    public ooo() {
        ByteBuffer byteBuffer = om.o;
        this.m0 = byteBuffer;
        this.mo = byteBuffer;
        this.oo = -1;
        this.om = -1;
        this.mm = new byte[0];
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int m() {
        return this.oo;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void m0() {
        this.mo = om.o;
        this.n0 = false;
        this.on = 0;
        this.mn = 0;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void mo() {
        m0();
        this.m0 = om.o;
        this.oo = -1;
        this.om = -1;
        this.mm = new byte[0];
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int n() {
        return 2;
    }

    public final void o(int i, int i2) {
        this.n = i;
        this.o0 = i2;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int o0() {
        return this.om;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final ByteBuffer om() {
        ByteBuffer byteBuffer = this.mo;
        this.mo = om.o;
        return byteBuffer;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean on() {
        return this.n0 && this.mo == om.o;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void oo() {
        this.n0 = true;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean o(int i, int i2, int i3) throws om.o {
        if (i3 == 2) {
            this.oo = i2;
            this.om = i;
            int i4 = this.o0;
            this.mm = new byte[i4 * i2 * 2];
            this.mn = 0;
            int i5 = this.n;
            this.on = i2 * i5 * 2;
            boolean z = this.m;
            boolean z2 = (i5 == 0 && i4 == 0) ? false : true;
            this.m = z2;
            return z != z2;
        }
        throw new om.o(i, i2, i3);
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean o() {
        return this.m;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void o(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        int iMin = Math.min(i, this.on);
        this.on -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.on > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.mn + i2) - this.mm.length;
        if (this.m0.capacity() < length) {
            this.m0 = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
        } else {
            this.m0.clear();
        }
        int iO = m00.o(length, 0, this.mn);
        this.m0.put(this.mm, 0, iO);
        int iO2 = m00.o(length - iO, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iO2);
        this.m0.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iO2;
        int i4 = this.mn - iO;
        this.mn = i4;
        byte[] bArr = this.mm;
        System.arraycopy(bArr, iO, bArr, 0, i4);
        byteBuffer.get(this.mm, this.mn, i3);
        this.mn += i3;
        this.m0.flip();
        this.mo = this.m0;
    }
}
