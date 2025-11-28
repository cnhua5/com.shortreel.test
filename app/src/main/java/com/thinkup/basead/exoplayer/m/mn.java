package com.thinkup.basead.exoplayer.m;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m.om;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes7.dex */
final class mn implements om {
    private int m;
    private ByteBuffer m0;
    private boolean mo;
    private int n;

    @Nullable
    private int[] o0;

    @Nullable
    private int[] om;
    private ByteBuffer on;
    private boolean oo;

    public mn() {
        ByteBuffer byteBuffer = om.o;
        this.on = byteBuffer;
        this.m0 = byteBuffer;
        this.m = -1;
        this.n = -1;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int m() {
        int[] iArr = this.om;
        return iArr == null ? this.m : iArr.length;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void m0() {
        this.m0 = om.o;
        this.mo = false;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void mo() {
        m0();
        this.on = om.o;
        this.m = -1;
        this.n = -1;
        this.om = null;
        this.o0 = null;
        this.oo = false;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int n() {
        return 2;
    }

    public final void o(@Nullable int[] iArr) {
        this.o0 = iArr;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int o0() {
        return this.n;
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
    public final boolean o(int i, int i2, int i3) throws om.o {
        boolean zEquals = Arrays.equals(this.o0, this.om);
        boolean z = !zEquals;
        int[] iArr = this.o0;
        this.om = iArr;
        if (iArr == null) {
            this.oo = false;
            return z;
        }
        if (i3 != 2) {
            throw new om.o(i, i2, i3);
        }
        if (zEquals && this.n == i && this.m == i2) {
            return false;
        }
        this.n = i;
        this.m = i2;
        this.oo = i2 != iArr.length;
        int i4 = 0;
        while (true) {
            int[] iArr2 = this.om;
            if (i4 >= iArr2.length) {
                return true;
            }
            int i5 = iArr2[i4];
            if (i5 >= i2) {
                throw new om.o(i, i2, i3);
            }
            this.oo = (i5 != i4) | this.oo;
            i4++;
        }
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean o() {
        return this.oo;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void o(ByteBuffer byteBuffer) {
        com.thinkup.basead.exoplayer.mn.o.m(this.om != null);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int length = ((iLimit - iPosition) / (this.m * 2)) * this.om.length * 2;
        if (this.on.capacity() < length) {
            this.on = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
        } else {
            this.on.clear();
        }
        while (iPosition < iLimit) {
            for (int i : this.om) {
                this.on.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.m * 2;
        }
        byteBuffer.position(iLimit);
        this.on.flip();
        this.m0 = this.on;
    }
}
