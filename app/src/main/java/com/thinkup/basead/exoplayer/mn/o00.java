package com.thinkup.basead.exoplayer.mn;

import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.UByte;

/* loaded from: classes7.dex */
public final class o00 {
    public static final int m = 255;
    private static final String o0 = "NalUnitUtil";
    private static final int om = 7;
    private static final int on = 39;
    private static final int oo = 6;
    public static final byte[] o = {0, 0, 0, 1};
    public static final float[] n = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object m0 = new Object();
    private static int[] mo = new int[10];

    public static final class m {
        public final int m;
        public final int m0;
        public final boolean mm;
        public final int mo;
        public final int n;
        public final int o;
        public final float o0;
        public final boolean om;
        public final int on;
        public final boolean oo;

        public m(int i, int i2, int i3, float f, boolean z, boolean z2, int i4, int i5, int i6, boolean z3) {
            this.o = i;
            this.m = i2;
            this.n = i3;
            this.o0 = f;
            this.oo = z;
            this.om = z2;
            this.on = i4;
            this.m0 = i5;
            this.mo = i6;
            this.mm = z3;
        }
    }

    public static final class o {
        public final int m;
        public final boolean n;
        public final int o;

        public o(int i, int i2, boolean z) {
            this.o = i;
            this.m = i2;
            this.n = z;
        }
    }

    private o00() {
    }

    private static int m(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    private static int n(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    public static int o(byte[] bArr, int i) {
        int i2;
        synchronized (m0) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    try {
                        if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArr = mo;
                    if (iArr.length <= i4) {
                        mo = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    mo[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = mo[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i9 + 2;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }

    private static o m(byte[] bArr, int i, int i2) {
        oo0 oo0Var = new oo0(bArr, i, i2);
        oo0Var.o(8);
        int iN = oo0Var.n();
        int iN2 = oo0Var.n();
        oo0Var.o();
        return new o(iN, iN2, oo0Var.m());
    }

    private static int n(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static void o(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 < iPosition) {
                int i4 = byteBuffer.get(i) & UByte.MAX_VALUE;
                if (i2 == 3) {
                    if (i4 == 1 && (byteBuffer.get(i3) & 31) == 7) {
                        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                        byteBufferDuplicate.position(i - 3);
                        byteBufferDuplicate.limit(iPosition);
                        byteBuffer.position(0);
                        byteBuffer.put(byteBufferDuplicate);
                        return;
                    }
                } else if (i4 == 0) {
                    i2++;
                }
                if (i4 != 0) {
                    i2 = 0;
                }
                i = i3;
            } else {
                byteBuffer.clear();
                return;
            }
        }
    }

    public static boolean o(String str, byte b) {
        return ("video/avc".equals(str) && (b & 31) == 6) || ("video/hevc".equals(str) && ((b & 126) >> 1) == 39);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.thinkup.basead.exoplayer.mn.o00.m o(byte[] r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mn.o00.o(byte[], int, int):com.thinkup.basead.exoplayer.mn.o00$m");
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0079, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int o(byte[] r8, int r9, int r10, boolean[] r11) {
        /*
            Method dump skipped, instructions count: 188
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mn.o00.o(byte[], int, int, boolean[]):int");
    }

    private static void o(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    private static void o(oo0 oo0Var, int i) {
        int iO0 = 8;
        int i2 = 8;
        for (int i3 = 0; i3 < i; i3++) {
            if (iO0 != 0) {
                iO0 = ((oo0Var.o0() + i2) + 256) % 256;
            }
            if (iO0 != 0) {
                i2 = iO0;
            }
        }
    }
}
