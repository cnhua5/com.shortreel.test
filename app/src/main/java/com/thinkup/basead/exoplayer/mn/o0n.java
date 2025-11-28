package com.thinkup.basead.exoplayer.mn;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.UByte;

/* loaded from: classes7.dex */
public final class o0n {
    private int m;
    private int n;
    public byte[] o;

    public o0n() {
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m00() {
        /*
            r6 = this;
            int r0 = r6.o()
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            int r0 = r6.m
        La:
            int r1 = r6.n
            if (r0 >= r1) goto L1b
            byte[] r1 = r6.o
            r1 = r1[r0]
            boolean r1 = com.thinkup.basead.exoplayer.mn.m00.o(r1)
            if (r1 != 0) goto L1b
            int r0 = r0 + 1
            goto La
        L1b:
            int r1 = r6.m
            int r2 = r0 - r1
            r3 = 3
            if (r2 < r3) goto L3d
            byte[] r2 = r6.o
            r4 = r2[r1]
            r5 = -17
            if (r4 != r5) goto L3d
            int r4 = r1 + 1
            r4 = r2[r4]
            r5 = -69
            if (r4 != r5) goto L3d
            int r4 = r1 + 2
            r2 = r2[r4]
            r4 = -65
            if (r2 != r4) goto L3d
            int r1 = r1 + r3
            r6.m = r1
        L3d:
            byte[] r1 = r6.o
            int r2 = r6.m
            int r3 = r0 - r2
            java.lang.String r1 = com.thinkup.basead.exoplayer.mn.m00.o(r1, r2, r3)
            r6.m = r0
            int r2 = r6.n
            if (r0 != r2) goto L4e
            goto L69
        L4e:
            byte[] r3 = r6.o
            r4 = r3[r0]
            r5 = 13
            if (r4 != r5) goto L5d
            int r0 = r0 + 1
            r6.m = r0
            if (r0 != r2) goto L5d
            goto L69
        L5d:
            int r0 = r6.m
            r2 = r3[r0]
            r3 = 10
            if (r2 != r3) goto L69
            int r0 = r0 + 1
            r6.m = r0
        L69:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mn.o0n.m00():java.lang.String");
    }

    private long m0o() {
        int i;
        int i2;
        long j = this.o[this.m];
        int i3 = 7;
        while (true) {
            if (i3 < 0) {
                break;
            }
            if (((1 << i3) & j) != 0) {
                i3--;
            } else if (i3 < 6) {
                j &= r6 - 1;
                i2 = 7 - i3;
            } else if (i3 == 7) {
                i2 = 1;
            }
        }
        i2 = 0;
        if (i2 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: ".concat(String.valueOf(j)));
        }
        for (i = 1; i < i2; i++) {
            if ((this.o[this.m + i] & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: ".concat(String.valueOf(j)));
            }
            j = (j << 6) | (r3 & 63);
        }
        this.m += i2;
        return j;
    }

    private int o0m() {
        byte[] bArr = this.o;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    private int o0n() {
        return this.o[this.m] & UByte.MAX_VALUE;
    }

    private void o0o() {
        this.m = 0;
        this.n = 0;
    }

    private int om0() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = bArr[i] & UByte.MAX_VALUE;
        int i4 = i + 2;
        this.m = i4;
        int i5 = ((bArr[i2] & UByte.MAX_VALUE) << 8) | i3;
        this.m = i + 3;
        return ((bArr[i4] & UByte.MAX_VALUE) << 16) | i5;
    }

    private long omm() {
        byte[] bArr = this.o;
        int i = this.m;
        this.m = i + 1;
        this.m = i + 2;
        this.m = i + 3;
        long j = (bArr[i] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.m = i + 4;
        return ((bArr[r4] & 255) << 24) | j;
    }

    private int omn() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = bArr[i] & UByte.MAX_VALUE;
        int i4 = i + 2;
        this.m = i4;
        int i5 = ((bArr[i2] & UByte.MAX_VALUE) << 8) | i3;
        int i6 = i + 3;
        this.m = i6;
        int i7 = i5 | ((bArr[i4] & UByte.MAX_VALUE) << 16);
        this.m = i + 4;
        return ((bArr[i6] & UByte.MAX_VALUE) << 24) | i7;
    }

    private int omo() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = bArr[i] & UByte.MAX_VALUE;
        int i4 = i + 2;
        this.m = i4;
        int i5 = ((bArr[i2] & UByte.MAX_VALUE) << 8) | i3;
        this.m = i + 3;
        return ((bArr[i4] & UByte.MAX_VALUE) << 16) | i5;
    }

    private long on0() {
        byte[] bArr = this.o;
        int i = this.m;
        this.m = i + 1;
        this.m = i + 2;
        this.m = i + 3;
        long j = (bArr[i] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.m = i + 4;
        long j2 = j | ((bArr[r8] & 255) << 24);
        this.m = i + 5;
        long j3 = j2 | ((bArr[r7] & 255) << 32);
        this.m = i + 6;
        long j4 = j3 | ((bArr[r8] & 255) << 40);
        this.m = i + 7;
        long j5 = j4 | ((bArr[r7] & 255) << 48);
        this.m = i + 8;
        return ((bArr[r8] & 255) << 56) | j5;
    }

    private float onm() {
        return Float.intBitsToFloat(mo());
    }

    private double onn() {
        return Double.longBitsToDouble(mm());
    }

    private int ono() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = bArr[i] & UByte.MAX_VALUE;
        int i4 = i + 2;
        this.m = i4;
        int i5 = ((bArr[i2] & UByte.MAX_VALUE) << 8) | i3;
        int i6 = i + 3;
        this.m = i6;
        int i7 = i5 | ((bArr[i4] & UByte.MAX_VALUE) << 16);
        this.m = i + 4;
        int i8 = ((bArr[i6] & UByte.MAX_VALUE) << 24) | i7;
        if (i8 >= 0) {
            return i8;
        }
        throw new IllegalStateException("Top bit not zero: ".concat(String.valueOf(i8)));
    }

    private char oo0() {
        byte[] bArr = this.o;
        int i = this.m;
        return (char) ((bArr[i + 1] & UByte.MAX_VALUE) | ((bArr[i] & UByte.MAX_VALUE) << 8));
    }

    private short oom() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = bArr[i] & UByte.MAX_VALUE;
        this.m = i + 2;
        return (short) (((bArr[i2] & UByte.MAX_VALUE) << 8) | i3);
    }

    private int oon() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = ((bArr[i] & UByte.MAX_VALUE) << 24) >> 8;
        int i4 = i + 2;
        this.m = i4;
        int i5 = ((bArr[i2] & UByte.MAX_VALUE) << 8) | i3;
        this.m = i + 3;
        return (bArr[i4] & UByte.MAX_VALUE) | i5;
    }

    private int ooo() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = bArr[i] & UByte.MAX_VALUE;
        this.m = i + 2;
        return ((bArr[i2] & UByte.MAX_VALUE) << 8) | i3;
    }

    public final int m() {
        return this.n;
    }

    public final long m0() {
        byte[] bArr = this.o;
        int i = this.m;
        this.m = i + 1;
        this.m = i + 2;
        this.m = i + 3;
        long j = ((bArr[i] & 255) << 24) | ((bArr[r2] & 255) << 16) | ((bArr[r7] & 255) << 8);
        this.m = i + 4;
        return (bArr[r4] & 255) | j;
    }

    public final long mm() {
        byte[] bArr = this.o;
        int i = this.m;
        this.m = i + 1;
        this.m = i + 2;
        this.m = i + 3;
        long j = ((bArr[i] & 255) << 56) | ((bArr[r2] & 255) << 48) | ((bArr[r7] & 255) << 40);
        this.m = i + 4;
        long j2 = j | ((bArr[r4] & 255) << 32);
        this.m = i + 5;
        long j3 = j2 | ((bArr[r7] & 255) << 24);
        this.m = i + 6;
        long j4 = j3 | ((bArr[r4] & 255) << 16);
        this.m = i + 7;
        long j5 = j4 | ((bArr[r7] & 255) << 8);
        this.m = i + 8;
        return (bArr[r4] & 255) | j5;
    }

    public final int mn() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = (bArr[i] & UByte.MAX_VALUE) << 8;
        this.m = i + 2;
        int i4 = (bArr[i2] & UByte.MAX_VALUE) | i3;
        this.m = i + 4;
        return i4;
    }

    public final int mo() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = (bArr[i] & UByte.MAX_VALUE) << 24;
        int i4 = i + 2;
        this.m = i4;
        int i5 = ((bArr[i2] & UByte.MAX_VALUE) << 16) | i3;
        int i6 = i + 3;
        this.m = i6;
        int i7 = i5 | ((bArr[i4] & UByte.MAX_VALUE) << 8);
        this.m = i + 4;
        return (bArr[i6] & UByte.MAX_VALUE) | i7;
    }

    public final int n() {
        return this.m;
    }

    public final int n0() {
        return (o0() << 21) | (o0() << 14) | (o0() << 7) | o0();
    }

    public final long nm() {
        long jMm = mm();
        if (jMm >= 0) {
            return jMm;
        }
        throw new IllegalStateException("Top bit not zero: ".concat(String.valueOf(jMm)));
    }

    public final String nn() {
        String str = new String(this.o, this.m, 4, Charset.forName("UTF-8"));
        this.m += 4;
        return str;
    }

    public final int no() {
        int iMo = mo();
        if (iMo >= 0) {
            return iMo;
        }
        throw new IllegalStateException("Top bit not zero: ".concat(String.valueOf(iMo)));
    }

    public final void o(byte[] bArr, int i) {
        this.o = bArr;
        this.n = i;
        this.m = 0;
    }

    public final void o0(int i) {
        n(this.m + i);
    }

    public final String o00() {
        if (o() == 0) {
            return null;
        }
        int i = this.m;
        while (i < this.n && this.o[i] != 0) {
            i++;
        }
        byte[] bArr = this.o;
        int i2 = this.m;
        String strO = m00.o(bArr, i2, i - i2);
        this.m = i;
        if (i < this.n) {
            this.m = i + 1;
        }
        return strO;
    }

    public final short om() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = (bArr[i] & UByte.MAX_VALUE) << 8;
        this.m = i + 2;
        return (short) ((bArr[i2] & UByte.MAX_VALUE) | i3);
    }

    public final int on() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = (bArr[i] & UByte.MAX_VALUE) << 16;
        int i4 = i + 2;
        this.m = i4;
        int i5 = ((bArr[i2] & UByte.MAX_VALUE) << 8) | i3;
        this.m = i + 3;
        return (bArr[i4] & UByte.MAX_VALUE) | i5;
    }

    public final int oo() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = (bArr[i] & UByte.MAX_VALUE) << 8;
        this.m = i + 2;
        return (bArr[i2] & UByte.MAX_VALUE) | i3;
    }

    public o0n(int i) {
        this.o = new byte[i];
        this.n = i;
    }

    public final void m(int i) {
        o.o(i >= 0 && i <= this.o.length);
        this.n = i;
    }

    public final void n(int i) {
        o.o(i >= 0 && i <= this.n);
        this.m = i;
    }

    public final int o0() {
        byte[] bArr = this.o;
        int i = this.m;
        this.m = i + 1;
        return bArr[i] & UByte.MAX_VALUE;
    }

    public final String oo(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.m;
        int i3 = (i2 + i) - 1;
        String strO = m00.o(this.o, i2, (i3 >= this.n || this.o[i3] != 0) ? i : i - 1);
        this.m += i;
        return strO;
    }

    public final int o() {
        return this.n - this.m;
    }

    public o0n(byte[] bArr) {
        this.o = bArr;
        this.n = bArr.length;
    }

    private void o(o0m o0mVar, int i) {
        o(o0mVar.o, 0, i);
        o0mVar.o(0);
    }

    public final void o(byte[] bArr, int i, int i2) {
        System.arraycopy(this.o, this.m, bArr, i, i2);
        this.m += i2;
    }

    public o0n(byte[] bArr, int i) {
        this.o = bArr;
        this.n = i;
    }

    private void o(ByteBuffer byteBuffer, int i) {
        byteBuffer.put(this.o, this.m, i);
        this.m += i;
    }

    private String o(Charset charset) {
        String str = new String(this.o, this.m, 4, charset);
        this.m += 4;
        return str;
    }

    public final void o(int i) {
        byte[] bArr = this.o;
        if ((bArr == null ? 0 : bArr.length) < i) {
            bArr = new byte[i];
        }
        o(bArr, i);
    }
}
