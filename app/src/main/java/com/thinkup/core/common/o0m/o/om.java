package com.thinkup.core.common.o0m.o;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kotlin.UByte;

/* loaded from: classes7.dex */
final class om {
    private static final int n = 2048;
    private static final String o0 = "Invalid String";
    public int m;
    public byte[] o;
    private char[] oo;

    public om(int i) {
        this(new byte[i], 0);
    }

    private char[] m0(int i) {
        char[] cArr = this.oo;
        if (cArr == null) {
            char[] cArr2 = i <= 256 ? new char[256] : new char[2048];
            this.oo = cArr2;
            return cArr2;
        }
        if (cArr.length >= i) {
            return cArr;
        }
        char[] cArr3 = new char[2048];
        this.oo = cArr3;
        return cArr3;
    }

    private static int om(int i) {
        if ((i >> 7) == 0) {
            return 1;
        }
        if ((i >> 14) == 0) {
            return 2;
        }
        if ((i >> 21) == 0) {
            return 3;
        }
        return (i >> 28) == 0 ? 4 : 5;
    }

    private byte[] on(int i) {
        byte[] bArr = new byte[i];
        System.arraycopy(this.o, this.m, bArr, 0, i);
        this.m += i;
        return bArr;
    }

    private int oo() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        byte b = bArr[i];
        if ((b >> 7) == 0) {
            return b;
        }
        int i3 = i + 2;
        this.m = i3;
        int i4 = (bArr[i2] << 7) | (b & 127);
        if ((i4 >> 14) == 0) {
            return i4;
        }
        int i5 = i + 3;
        this.m = i5;
        int i6 = (i4 & 16383) | (bArr[i3] << 14);
        if ((i6 >> 21) == 0) {
            return i6;
        }
        int i7 = i + 4;
        this.m = i7;
        int i8 = (i6 & 2097151) | (bArr[i5] << 21);
        if ((i8 >> 28) == 0) {
            return i8;
        }
        this.m = i + 5;
        return (bArr[i7] << 28) | (i8 & 268435455);
    }

    public final short m() {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        int i3 = bArr[i] & UByte.MAX_VALUE;
        this.m = i + 2;
        return (short) ((bArr[i2] << 8) | i3);
    }

    public final int n() {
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
        return (bArr[i6] << 24) | i7;
    }

    public final byte o() {
        byte[] bArr = this.o;
        int i = this.m;
        this.m = i + 1;
        return bArr[i];
    }

    public final long o0() {
        long jN = n(this.m);
        this.m += 8;
        return jN;
    }

    public om(byte[] bArr) {
        this(bArr, 0);
    }

    private int n(int i, int i2) {
        while ((i2 & (-128)) != 0) {
            this.o[i] = (byte) ((i2 & 127) | 128);
            i2 >>>= 7;
            i++;
        }
        int i3 = i + 1;
        this.o[i] = (byte) i2;
        return i3;
    }

    public final void m(int i) {
        byte[] bArr = this.o;
        int i2 = this.m;
        int i3 = i2 + 1;
        this.m = i3;
        bArr[i2] = (byte) i;
        int i4 = i2 + 2;
        this.m = i4;
        bArr[i3] = (byte) (i >> 8);
        int i5 = i2 + 3;
        this.m = i5;
        bArr[i4] = (byte) (i >> 16);
        this.m = i2 + 4;
        bArr[i5] = (byte) (i >> 24);
    }

    public final void o(byte b) {
        byte[] bArr = this.o;
        int i = this.m;
        this.m = i + 1;
        bArr[i] = b;
    }

    public om(byte[] bArr, int i) {
        this.oo = null;
        this.o = bArr;
        this.m = i;
    }

    private double o0(com.thinkup.core.common.o0m.o.o.o oVar) {
        return Double.longBitsToDouble(m(oVar));
    }

    public final void o(short s) {
        byte[] bArr = this.o;
        int i = this.m;
        int i2 = i + 1;
        this.m = i2;
        bArr[i] = (byte) s;
        this.m = i + 2;
        bArr[i2] = (byte) (s >> 8);
    }

    public final long n(int i) {
        byte[] bArr = this.o;
        int i2 = i + 6;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i2] & 255) << 48) | (bArr[i + 7] << 56);
    }

    public final String o0(int i) {
        if (i < 0) {
            return null;
        }
        if (i == 0) {
            return "";
        }
        String str = i > 2048 ? new String(this.o, this.m, i, StandardCharsets.UTF_8) : o(this.o, this.m, i);
        this.m += i;
        return str;
    }

    private float n(com.thinkup.core.common.o0m.o.o.o oVar) {
        return Float.intBitsToFloat(o(oVar));
    }

    public final int o(int i) {
        byte[] bArr = this.o;
        int i2 = ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | (bArr[i] & UByte.MAX_VALUE);
        return (bArr[i + 3] << 24) | i2 | ((bArr[i + 2] & UByte.MAX_VALUE) << 16);
    }

    private void n(String str) {
        byte[] bArr = this.o;
        int i = this.m;
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                bArr[i] = (byte) cCharAt;
                i++;
            } else if (cCharAt < 2048) {
                int i4 = i + 1;
                bArr[i] = (byte) ((cCharAt >>> 6) | 192);
                i += 2;
                bArr[i4] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt >= 55296 && cCharAt <= 57343) {
                i2 += 2;
                int iCharAt = ((cCharAt << '\n') + str.charAt(i3)) - 56613888;
                bArr[i] = (byte) ((iCharAt >>> 18) | 240);
                bArr[i + 1] = (byte) (((iCharAt >>> 12) & 63) | 128);
                int i5 = i + 3;
                bArr[i + 2] = (byte) (((iCharAt >>> 6) & 63) | 128);
                i += 4;
                bArr[i5] = (byte) ((iCharAt & 63) | 128);
            } else {
                bArr[i] = (byte) ((cCharAt >>> '\f') | 224);
                int i6 = i + 2;
                bArr[i + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                i += 3;
                bArr[i6] = (byte) ((cCharAt & '?') | 128);
            }
            i2 = i3;
        }
        this.m = i;
    }

    private void oo(int i) {
        int i2 = this.m;
        while ((i & (-128)) != 0) {
            this.o[i2] = (byte) ((i & 127) | 128);
            i >>>= 7;
            i2++;
        }
        this.o[i2] = (byte) i;
        this.m = i2 + 1;
    }

    public final long m(com.thinkup.core.common.o0m.o.o.o oVar) {
        return oVar != null ? oVar.om() : o0();
    }

    public final int o(com.thinkup.core.common.o0m.o.o.o oVar) {
        return oVar != null ? oVar.o0() : n();
    }

    public static int m(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                i2++;
            } else if (cCharAt < 2048) {
                i2 += 2;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                i2 += 3;
            } else {
                i += 2;
                i2 += 4;
            }
            i = i3;
        }
        return i2;
    }

    public final void o(int i, int i2) {
        byte[] bArr = this.o;
        bArr[i] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >> 8);
        bArr[i + 2] = (byte) (i2 >> 16);
        bArr[i + 3] = (byte) (i2 >> 24);
    }

    public final long m(int i, int i2) {
        long jN = 0;
        if (i2 <= 0) {
            return 0L;
        }
        int i3 = i2 >> 3;
        int i4 = i2 & 7;
        int i5 = 0;
        int i6 = i;
        for (int i7 = 0; i7 < i3; i7++) {
            jN ^= n(i6);
            i6 += 8;
        }
        while (i5 < (i4 << 3)) {
            jN ^= (this.o[i6] & 255) << i5;
            i5 += 8;
            i6++;
        }
        int i8 = (i & 7) << 3;
        return (jN >>> (64 - i8)) | (jN << i8);
    }

    private byte[] m(com.thinkup.core.common.o0m.o.o.o oVar, int i) {
        byte[] bArr = new byte[i];
        System.arraycopy(this.o, this.m, bArr, 0, i);
        this.m += i;
        return oVar != null ? oVar.m() : bArr;
    }

    public final void o(int i, long j) {
        byte[] bArr = this.o;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
    }

    public final void o(long j) {
        o(this.m, j);
        this.m += 8;
    }

    public final void o(byte[] bArr) {
        int length = bArr.length;
        if (length > 0) {
            System.arraycopy(bArr, 0, this.o, this.m, length);
            this.m += length;
        }
    }

    public final String o(com.thinkup.core.common.o0m.o.o.o oVar, int i) {
        String str;
        if (oVar != null && i > 0) {
            byte[] bArr = this.o;
            int i2 = this.m;
            Arrays.copyOfRange(bArr, i2, i2 + i);
            byte[] bArrM = oVar.m();
            if (bArrM == null) {
                str = null;
            } else {
                str = bArrM.length > 2048 ? new String(bArrM, StandardCharsets.UTF_8) : o(bArrM, 0, bArrM.length);
            }
            this.m += i;
            return str;
        }
        return o0(i);
    }

    public final void o(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        byte[] bArr = this.o;
        int i = this.m;
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                bArr[i] = (byte) cCharAt;
                i++;
            } else if (cCharAt < 2048) {
                int i4 = i + 1;
                bArr[i] = (byte) ((cCharAt >>> 6) | 192);
                i += 2;
                bArr[i4] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt >= 55296 && cCharAt <= 57343) {
                i2 += 2;
                int iCharAt = ((cCharAt << '\n') + str.charAt(i3)) - 56613888;
                bArr[i] = (byte) ((iCharAt >>> 18) | 240);
                bArr[i + 1] = (byte) (((iCharAt >>> 12) & 63) | 128);
                int i5 = i + 3;
                bArr[i + 2] = (byte) (((iCharAt >>> 6) & 63) | 128);
                i += 4;
                bArr[i5] = (byte) ((iCharAt & 63) | 128);
            } else {
                bArr[i] = (byte) ((cCharAt >>> '\f') | 224);
                int i6 = i + 2;
                bArr[i + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                i += 3;
                bArr[i6] = (byte) ((cCharAt & '?') | 128);
            }
            i2 = i3;
        }
        this.m = i;
    }

    public final synchronized String o(byte[] bArr, int i, int i2) {
        char[] cArr;
        int i3;
        int i4;
        try {
            cArr = this.oo;
            if (cArr == null) {
                if (i2 <= 256) {
                    cArr = new char[256];
                } else {
                    cArr = new char[2048];
                }
                this.oo = cArr;
            } else if (cArr.length < i2) {
                cArr = new char[2048];
                this.oo = cArr;
            }
            int i5 = i2 + i;
            i3 = 0;
            while (i < i5) {
                int i6 = i + 1;
                byte b = bArr[i];
                if (b > 0) {
                    cArr[i3] = (char) b;
                    i3++;
                    i = i6;
                } else {
                    if (b < -32) {
                        i += 2;
                        byte b2 = bArr[i6];
                        if (b >= -62 && b2 <= -65) {
                            i4 = i3 + 1;
                            cArr[i3] = (char) ((b2 & 63) | ((b & 31) << 6));
                        } else {
                            throw new IllegalArgumentException(o0);
                        }
                    } else if (b < -16) {
                        int i7 = i + 2;
                        byte b3 = bArr[i6];
                        i += 3;
                        byte b4 = bArr[i7];
                        if ((b != -32 || b3 >= -96) && ((b != -19 || b3 < -96) && b3 <= -65 && b4 <= -65)) {
                            i4 = i3 + 1;
                            cArr[i3] = (char) (((b3 & 63) << 6) | ((b & 15) << 12) | (b4 & 63));
                        } else {
                            throw new IllegalArgumentException(o0);
                        }
                    } else {
                        byte b5 = bArr[i6];
                        int i8 = i + 3;
                        byte b6 = bArr[i + 2];
                        i += 4;
                        byte b7 = bArr[i8];
                        if (b5 <= -65 && (((b << 28) + (b5 + 112)) >> 30) == 0 && b6 <= -65 && b7 <= -65) {
                            int i9 = ((b5 & 63) << 12) | ((b & 7) << 18) | ((b6 & 63) << 6) | (b7 & 63);
                            int i10 = i3 + 1;
                            cArr[i3] = (char) ((i9 >>> 10) + 55232);
                            i3 += 2;
                            cArr[i10] = (char) ((i9 & 1023) + 56320);
                        } else {
                            throw new IllegalArgumentException(o0);
                        }
                    }
                    i3 = i4;
                }
            }
            if (i <= i5) {
            } else {
                throw new IllegalArgumentException(o0);
            }
        } finally {
        }
        return new String(cArr, 0, i3);
    }
}
