package com.thinkup.basead.exoplayer.oo.o;

import com.thinkup.basead.exoplayer.mn.m00;

/* loaded from: classes7.dex */
final class o0 {
    private static final int o = 8192;

    public static final class o {
        public final int[] m;
        public final int n;
        public final long[] o;
        public final long[] o0;
        public final long om;
        public final int[] oo;

        public /* synthetic */ o(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j, byte b) {
            this(jArr, iArr, i, jArr2, iArr2, j);
        }

        private o(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
            this.o = jArr;
            this.m = iArr;
            this.n = i;
            this.o0 = jArr2;
            this.oo = iArr2;
            this.om = j;
        }
    }

    private o0() {
    }

    public static o o(int i, long[] jArr, int[] iArr, long j) {
        int i2 = 8192 / i;
        int iO = 0;
        for (int i3 : iArr) {
            iO += m00.o(i3, i2);
        }
        long[] jArr2 = new long[iO];
        int[] iArr2 = new int[iO];
        long[] jArr3 = new long[iO];
        int[] iArr3 = new int[iO];
        int i4 = 0;
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            long j2 = jArr[i6];
            while (i7 > 0) {
                int iMin = Math.min(i2, i7);
                jArr2[i5] = j2;
                int i8 = i * iMin;
                iArr2[i5] = i8;
                iMax = Math.max(iMax, i8);
                jArr3[i5] = i4 * j;
                iArr3[i5] = 1;
                j2 += iArr2[i5];
                i4 += iMin;
                i7 -= iMin;
                i5++;
            }
        }
        return new o(jArr2, iArr2, iMax, jArr3, iArr3, j * i4, (byte) 0);
    }
}
