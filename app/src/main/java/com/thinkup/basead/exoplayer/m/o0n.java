package com.thinkup.basead.exoplayer.m;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* loaded from: classes7.dex */
final class o0n {
    private static final int m = 400;
    private static final int n = 4000;
    private static final int o = 65;
    private final float m0;
    private final int mm;
    private final int mn;
    private final int mo;
    private final short[] n0;
    private int nm;
    private short[] nn;
    private short[] no;
    private final int o0;
    private int o00;
    private int o0m;
    private int o0n;
    private short[] o0o;
    private final float om;
    private int om0;
    private int omo;
    private final float on;
    private final int oo;
    private int oo0;
    private int oom;
    private int oon;
    private int ooo;

    public o0n(int i, int i2, float f, float f2, int i3) {
        this.o0 = i;
        this.oo = i2;
        this.om = f;
        this.on = f2;
        this.m0 = i / i3;
        this.mo = i / 400;
        int i4 = i / 65;
        this.mm = i4;
        int i5 = i4 * 2;
        this.mn = i5;
        this.n0 = new short[i5];
        this.no = new short[i5 * i2];
        this.nn = new short[i5 * i2];
        this.o0o = new short[i5 * i2];
    }

    private void o0(int i) {
        if (i == 0) {
            return;
        }
        short[] sArr = this.o0o;
        int i2 = this.oo;
        System.arraycopy(sArr, i * i2, sArr, 0, (this.o0m - i) * i2);
        this.o0m -= i;
    }

    public final void m(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.oo, this.o00);
        shortBuffer.put(this.nn, 0, this.oo * iMin);
        int i = this.o00 - iMin;
        this.o00 = i;
        short[] sArr = this.nn;
        int i2 = this.oo;
        System.arraycopy(sArr, iMin * i2, sArr, 0, i * i2);
    }

    public final int n() {
        return this.o00;
    }

    public final void o(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i = this.oo;
        int i2 = iRemaining / i;
        short[] sArrO = o(this.no, this.nm, i2);
        this.no = sArrO;
        shortBuffer.get(sArrO, this.nm * this.oo, ((i * i2) * 2) / 2);
        this.nm += i2;
        o0();
    }

    private void n(short[] sArr, int i, int i2) {
        int i3 = this.mn / i2;
        int i4 = this.oo;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.n0[i7] = (short) (i8 / i5);
        }
    }

    private void o0() {
        int i = this.o00;
        float f = this.om;
        float f2 = this.on;
        float f3 = f / f2;
        float f4 = this.m0 * f2;
        double d = f3;
        if (d <= 1.00001d && d >= 0.99999d) {
            m(this.no, 0, this.nm);
            this.nm = 0;
        } else {
            o(f3);
        }
        if (f4 != 1.0f) {
            o(f4, i);
        }
    }

    public final void m() {
        this.nm = 0;
        this.o00 = 0;
        this.o0m = 0;
        this.o0n = 0;
        this.oo0 = 0;
        this.ooo = 0;
        this.oom = 0;
        this.oon = 0;
        this.om0 = 0;
        this.omo = 0;
    }

    public final void o() {
        int i;
        int i2 = this.nm;
        float f = this.om;
        float f2 = this.on;
        int i3 = this.o00 + ((int) ((((i2 / (f / f2)) + this.o0m) / (this.m0 * f2)) + 0.5f));
        this.no = o(this.no, i2, (this.mn * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.mn;
            int i5 = this.oo;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.no[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.nm += i * 2;
        o0();
        if (this.o00 > i3) {
            this.o00 = i3;
        }
        this.nm = 0;
        this.ooo = 0;
        this.o0m = 0;
    }

    private void n(int i) {
        int i2 = this.o00 - i;
        short[] sArrO = o(this.o0o, this.o0m, i2);
        this.o0o = sArrO;
        short[] sArr = this.nn;
        int i3 = this.oo;
        System.arraycopy(sArr, i * i3, sArrO, this.o0m * i3, i3 * i2);
        this.o00 = i;
        this.o0m += i2;
    }

    private void m(short[] sArr, int i, int i2) {
        short[] sArrO = o(this.nn, this.o00, i2);
        this.nn = sArrO;
        int i3 = this.oo;
        System.arraycopy(sArr, i * i3, sArrO, this.o00 * i3, i3 * i2);
        this.o00 += i2;
    }

    private int m(int i) {
        int iMin = Math.min(this.mn, this.ooo);
        m(this.no, i, iMin);
        this.ooo -= iMin;
        return iMin;
    }

    private short m(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.oo];
        int i4 = this.oo0 * i2;
        int i5 = this.o0n;
        int i6 = i5 * i3;
        int i7 = (i5 + 1) * i3;
        int i8 = i7 - i4;
        int i9 = i7 - i6;
        return (short) (((s * i8) + ((i9 - i8) * s2)) / i9);
    }

    private short[] o(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.oo;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    private void o(int i) {
        int i2 = this.nm - i;
        short[] sArr = this.no;
        int i3 = this.oo;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.nm = i2;
    }

    private int m(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.ooo = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        short[] sArrO = o(this.nn, this.o00, i4);
        this.nn = sArrO;
        int i5 = this.oo;
        System.arraycopy(sArr, i * i5, sArrO, this.o00 * i5, i5 * i2);
        o(i3, this.oo, this.nn, this.o00 + i2, sArr, i + i2, sArr, i);
        this.o00 += i4;
        return i3;
    }

    private int o(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.oo;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                iAbs += Math.abs(sArr[i4 + i9] - sArr[(i4 + i2) + i9]);
            }
            if (iAbs * i7 < i6 * i2) {
                i7 = i2;
                i6 = iAbs;
            }
            if (iAbs * i5 > i8 * i2) {
                i5 = i2;
                i8 = iAbs;
            }
            i2++;
        }
        this.om0 = i6 / i7;
        this.omo = i8 / i5;
        return i7;
    }

    private boolean o(int i, int i2) {
        return i != 0 && this.oom != 0 && i2 <= i * 3 && i * 2 > this.oon * 3;
    }

    private int o(short[] sArr, int i) {
        int iO;
        int i2;
        int i3 = this.o0;
        int i4 = i3 > 4000 ? i3 / 4000 : 1;
        if (this.oo == 1 && i4 == 1) {
            iO = o(sArr, i, this.mo, this.mm);
        } else {
            n(sArr, i, i4);
            int iO2 = o(this.n0, 0, this.mo / i4, this.mm / i4);
            if (i4 != 1) {
                int i5 = iO2 * i4;
                int i6 = i4 * 4;
                int i7 = i5 - i6;
                int i8 = i5 + i6;
                int i9 = this.mo;
                if (i7 < i9) {
                    i7 = i9;
                }
                int i10 = this.mm;
                if (i8 > i10) {
                    i8 = i10;
                }
                if (this.oo == 1) {
                    iO = o(sArr, i, i7, i8);
                } else {
                    n(sArr, i, 1);
                    iO = o(this.n0, 0, i7, i8);
                }
            } else {
                iO = iO2;
            }
        }
        int i11 = this.om0;
        int i12 = this.omo;
        if (i11 == 0 || (i2 = this.oom) == 0 || i12 > i11 * 3 || i11 * 2 <= this.oon * 3) {
            i2 = iO;
        }
        this.oon = i11;
        this.oom = iO;
        return i2;
    }

    private void o(float f, int i) {
        int i2;
        int i3;
        int i4;
        if (this.o00 == i) {
            return;
        }
        int i5 = this.o0;
        int i6 = (int) (i5 / f);
        while (true) {
            if (i6 <= 16384 && i5 <= 16384) {
                break;
            }
            i6 /= 2;
            i5 /= 2;
        }
        int i7 = this.o00 - i;
        short[] sArrO = o(this.o0o, this.o0m, i7);
        this.o0o = sArrO;
        short[] sArr = this.nn;
        int i8 = this.oo;
        System.arraycopy(sArr, i * i8, sArrO, this.o0m * i8, i8 * i7);
        this.o00 = i;
        this.o0m += i7;
        int i9 = 0;
        while (true) {
            i2 = this.o0m;
            if (i9 >= i2 - 1) {
                break;
            }
            while (true) {
                i3 = this.o0n;
                int i10 = (i3 + 1) * i6;
                i4 = this.oo0;
                if (i10 <= i4 * i5) {
                    break;
                }
                this.nn = o(this.nn, this.o00, 1);
                int i11 = 0;
                while (true) {
                    int i12 = this.oo;
                    if (i11 < i12) {
                        short[] sArr2 = this.nn;
                        int i13 = (this.o00 * i12) + i11;
                        short[] sArr3 = this.o0o;
                        int i14 = (i9 * i12) + i11;
                        short s = sArr3[i14];
                        short s2 = sArr3[i14 + i12];
                        int i15 = this.oo0 * i5;
                        int i16 = this.o0n;
                        int i17 = i16 * i6;
                        int i18 = (i16 + 1) * i6;
                        int i19 = i18 - i15;
                        int i20 = i18 - i17;
                        sArr2[i13] = (short) (((s * i19) + ((i20 - i19) * s2)) / i20);
                        i11++;
                    }
                }
                this.oo0++;
                this.o00++;
            }
            int i21 = i3 + 1;
            this.o0n = i21;
            if (i21 == i5) {
                this.o0n = 0;
                com.thinkup.basead.exoplayer.mn.o.m(i4 == i6);
                this.oo0 = 0;
            }
            i9++;
        }
        int i22 = i2 - 1;
        if (i22 != 0) {
            short[] sArr4 = this.o0o;
            int i23 = this.oo;
            System.arraycopy(sArr4, i22 * i23, sArr4, 0, (i2 - i22) * i23);
            this.o0m -= i22;
        }
    }

    private int o(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.ooo = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        short[] sArrO = o(this.nn, this.o00, i3);
        this.nn = sArrO;
        o(i3, this.oo, sArrO, this.o00, sArr, i, sArr, i + i2);
        this.o00 += i3;
        return i3;
    }

    private void o(float f) {
        int iO;
        int iMin;
        int i;
        int i2;
        int i3 = this.nm;
        if (i3 < this.mn) {
            return;
        }
        int i4 = 0;
        do {
            int i5 = this.ooo;
            if (i5 > 0) {
                iMin = Math.min(this.mn, i5);
                m(this.no, i4, iMin);
                this.ooo -= iMin;
            } else {
                short[] sArr = this.no;
                int i6 = this.o0;
                int i7 = i6 > 4000 ? i6 / 4000 : 1;
                if (this.oo == 1 && i7 == 1) {
                    iO = o(sArr, i4, this.mo, this.mm);
                } else {
                    n(sArr, i4, i7);
                    int iO2 = o(this.n0, 0, this.mo / i7, this.mm / i7);
                    if (i7 != 1) {
                        int i8 = iO2 * i7;
                        int i9 = i7 * 4;
                        int i10 = i8 - i9;
                        int i11 = i8 + i9;
                        int i12 = this.mo;
                        if (i10 < i12) {
                            i10 = i12;
                        }
                        int i13 = this.mm;
                        if (i11 > i13) {
                            i11 = i13;
                        }
                        if (this.oo == 1) {
                            iO = o(sArr, i4, i10, i11);
                        } else {
                            n(sArr, i4, 1);
                            iO = o(this.n0, 0, i10, i11);
                        }
                    } else {
                        iO = iO2;
                    }
                }
                int i14 = this.om0;
                int i15 = (i14 == 0 || (i2 = this.oom) == 0 || this.omo > i14 * 3 || i14 * 2 <= this.oon * 3) ? iO : i2;
                this.oon = i14;
                this.oom = iO;
                if (f > 1.0d) {
                    short[] sArr2 = this.no;
                    if (f >= 2.0f) {
                        i = (int) (i15 / (f - 1.0f));
                    } else {
                        this.ooo = (int) ((i15 * (2.0f - f)) / (f - 1.0f));
                        i = i15;
                    }
                    short[] sArrO = o(this.nn, this.o00, i);
                    this.nn = sArrO;
                    o(i, this.oo, sArrO, this.o00, sArr2, i4, sArr2, i4 + i15);
                    this.o00 += i;
                    i4 += i15 + i;
                } else {
                    short[] sArr3 = this.no;
                    if (f < 0.5f) {
                        iMin = (int) ((i15 * f) / (1.0f - f));
                    } else {
                        this.ooo = (int) ((i15 * ((2.0f * f) - 1.0f)) / (1.0f - f));
                        iMin = i15;
                    }
                    int i16 = i15 + iMin;
                    short[] sArrO2 = o(this.nn, this.o00, i16);
                    this.nn = sArrO2;
                    int i17 = this.oo;
                    System.arraycopy(sArr3, i4 * i17, sArrO2, this.o00 * i17, i17 * i15);
                    int i18 = i4;
                    o(iMin, this.oo, this.nn, this.o00 + i15, sArr3, i4 + i15, sArr3, i18);
                    i4 = i18;
                    this.o00 += i16;
                }
            }
            i4 += iMin;
        } while (this.mn + i4 <= i3);
        int i19 = this.nm - i4;
        short[] sArr4 = this.no;
        int i20 = this.oo;
        System.arraycopy(sArr4, i4 * i20, sArr4, 0, i20 * i19);
        this.nm = i19;
    }

    private static void o(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i9] * (i - i10)) + (sArr3[i8] * i10)) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }
}
