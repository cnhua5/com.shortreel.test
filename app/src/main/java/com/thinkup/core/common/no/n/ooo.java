package com.thinkup.core.common.no.n;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes7.dex */
final class ooo extends om {
    final transient byte[][] om;
    final transient int[] on;

    public ooo(n nVar, int i) {
        super(null);
        omo.o(nVar.n, 0L, i);
        o0n o0nVar = nVar.m;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = o0nVar.oo;
            int i6 = o0nVar.o0;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            o0nVar = o0nVar.m0;
        }
        this.om = new byte[i4][];
        this.on = new int[i4 * 2];
        o0n o0nVar2 = nVar.m;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.om;
            bArr[i7] = o0nVar2.n;
            int i8 = o0nVar2.oo;
            int i9 = o0nVar2.o0;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.on;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            o0nVar2.om = true;
            i7++;
            o0nVar2 = o0nVar2.m0;
        }
    }

    private om nm() {
        return new om(mn());
    }

    private Object nn() {
        return nm();
    }

    @Override // com.thinkup.core.common.no.n.om
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof om) {
            om omVar = (om) obj;
            if (omVar.mm() == mm() && o(0, omVar, 0, mm())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.thinkup.core.common.no.n.om
    public final int hashCode() {
        int i = this.o0;
        if (i != 0) {
            return i;
        }
        int length = this.om.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.om[i2];
            int[] iArr = this.on;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.o0 = i3;
        return i3;
    }

    @Override // com.thinkup.core.common.no.n.om
    public final String m() {
        return nm().m();
    }

    @Override // com.thinkup.core.common.no.n.om
    public final om m0() {
        return nm().m0();
    }

    @Override // com.thinkup.core.common.no.n.om
    public final int mm() {
        return this.on[this.om.length - 1];
    }

    @Override // com.thinkup.core.common.no.n.om
    public final byte[] mn() {
        int[] iArr = this.on;
        byte[][] bArr = this.om;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.on;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.om[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.thinkup.core.common.no.n.om
    public final om mo() {
        return nm().mo();
    }

    @Override // com.thinkup.core.common.no.n.om
    public final om n() {
        return nm().n();
    }

    @Override // com.thinkup.core.common.no.n.om
    public final byte[] n0() {
        return mn();
    }

    @Override // com.thinkup.core.common.no.n.om
    public final ByteBuffer no() {
        return ByteBuffer.wrap(mn()).asReadOnlyBuffer();
    }

    @Override // com.thinkup.core.common.no.n.om
    public final String o() {
        return nm().o();
    }

    @Override // com.thinkup.core.common.no.n.om
    public final om o0() {
        return nm().o0();
    }

    @Override // com.thinkup.core.common.no.n.om
    public final String om() {
        return nm().om();
    }

    @Override // com.thinkup.core.common.no.n.om
    public final String on() {
        return nm().on();
    }

    @Override // com.thinkup.core.common.no.n.om
    public final om oo() {
        return nm().oo();
    }

    @Override // com.thinkup.core.common.no.n.om
    public final String toString() {
        return nm().toString();
    }

    private int n(int i) {
        int iBinarySearch = Arrays.binarySearch(this.on, 0, this.om.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.thinkup.core.common.no.n.om
    public final om m(om omVar) {
        return nm().m(omVar);
    }

    @Override // com.thinkup.core.common.no.n.om
    public final String o(Charset charset) {
        return nm().o(charset);
    }

    @Override // com.thinkup.core.common.no.n.om
    public final byte m(int i) {
        omo.o(this.on[this.om.length - 1], i, 1L);
        int iN = n(i);
        int i2 = iN == 0 ? 0 : this.on[iN - 1];
        int[] iArr = this.on;
        byte[][] bArr = this.om;
        return bArr[iN][(i - i2) + iArr[bArr.length + iN]];
    }

    @Override // com.thinkup.core.common.no.n.om
    public final om o(om omVar) {
        return nm().o(omVar);
    }

    @Override // com.thinkup.core.common.no.n.om
    public final om o(int i) {
        return nm().o(i);
    }

    @Override // com.thinkup.core.common.no.n.om
    public final om o(int i, int i2) {
        return nm().o(i, i2);
    }

    @Override // com.thinkup.core.common.no.n.om
    public final void o(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            int length = this.om.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int[] iArr = this.on;
                int i3 = iArr[length + i];
                int i4 = iArr[i];
                outputStream.write(this.om[i], i3, i4 - i2);
                i++;
                i2 = i4;
            }
            return;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // com.thinkup.core.common.no.n.om
    public final int m(byte[] bArr, int i) {
        return nm().m(bArr, i);
    }

    @Override // com.thinkup.core.common.no.n.om
    public final void o(n nVar) {
        int length = this.om.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.on;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            o0n o0nVar = new o0n(this.om[i], i3, (i3 + i4) - i2, true, false);
            o0n o0nVar2 = nVar.m;
            if (o0nVar2 == null) {
                o0nVar.mo = o0nVar;
                o0nVar.m0 = o0nVar;
                nVar.m = o0nVar;
            } else {
                o0nVar2.mo.o(o0nVar);
            }
            i++;
            i2 = i4;
        }
        nVar.n += i2;
    }

    @Override // com.thinkup.core.common.no.n.om
    public final boolean o(int i, om omVar, int i2, int i3) {
        if (i < 0 || i > mm() - i3) {
            return false;
        }
        int iN = n(i);
        while (i3 > 0) {
            int i4 = iN == 0 ? 0 : this.on[iN - 1];
            int iMin = Math.min(i3, ((this.on[iN] - i4) + i4) - i);
            int[] iArr = this.on;
            byte[][] bArr = this.om;
            if (!omVar.o(i2, bArr[iN], (i - i4) + iArr[bArr.length + iN], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iN++;
        }
        return true;
    }

    @Override // com.thinkup.core.common.no.n.om
    public final boolean o(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > mm() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iN = n(i);
        while (i3 > 0) {
            int i4 = iN == 0 ? 0 : this.on[iN - 1];
            int iMin = Math.min(i3, ((this.on[iN] - i4) + i4) - i);
            int[] iArr = this.on;
            byte[][] bArr2 = this.om;
            if (!omo.o(bArr2[iN], (i - i4) + iArr[bArr2.length + iN], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iN++;
        }
        return true;
    }

    @Override // com.thinkup.core.common.no.n.om
    public final int o(byte[] bArr, int i) {
        return nm().o(bArr, i);
    }
}
