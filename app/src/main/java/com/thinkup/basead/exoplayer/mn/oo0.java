package com.thinkup.basead.exoplayer.mn;

import kotlin.UByte;

/* loaded from: classes7.dex */
public final class oo0 {
    private int m;
    private int n;
    private byte[] o;
    private int o0 = 0;

    public oo0(byte[] bArr, int i, int i2) {
        this.o = bArr;
        this.n = i;
        this.m = i2;
        on();
    }

    private boolean n(int i) {
        int i2 = this.n;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.o0 + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.m) {
                break;
            }
            if (o0(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.m;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    private void o(byte[] bArr, int i, int i2) {
        this.o = bArr;
        this.n = i;
        this.m = i2;
        this.o0 = 0;
        on();
    }

    private int om() {
        int i = 0;
        while (!m()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? m(i) : 0);
    }

    private void on() {
        int i;
        int i2 = this.n;
        o.m(i2 >= 0 && (i2 < (i = this.m) || (i2 == i && this.o0 == 0)));
    }

    private boolean oo() {
        int i = this.n;
        int i2 = this.o0;
        int i3 = 0;
        while (this.n < this.m && !m()) {
            i3++;
        }
        boolean z = this.n == this.m;
        this.n = i;
        this.o0 = i2;
        if (!z) {
            int i4 = (i3 * 2) + 1;
            int i5 = i4 / 8;
            int i6 = i + i5;
            int i7 = (i2 + i4) - (i5 * 8);
            if (i7 > 7) {
                i6++;
                i7 -= 8;
            }
            while (true) {
                i++;
                if (i > i6 || i6 >= this.m) {
                    break;
                }
                if (o0(i)) {
                    i6++;
                    i += 2;
                }
            }
            int i8 = this.m;
            if (i6 < i8 || (i6 == i8 && i7 == 0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean m() {
        boolean z = (this.o[this.n] & (128 >> this.o0)) != 0;
        o();
        return z;
    }

    public final int o0() {
        int iOm = om();
        return (iOm % 2 == 0 ? -1 : 1) * ((iOm + 1) / 2);
    }

    private boolean o0(int i) {
        if (2 > i || i >= this.m) {
            return false;
        }
        byte[] bArr = this.o;
        return bArr[i] == 3 && bArr[i + (-2)] == 0 && bArr[i - 1] == 0;
    }

    public final int m(int i) {
        int i2;
        this.o0 += i;
        int i3 = 0;
        while (true) {
            i2 = this.o0;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.o0 = i4;
            byte[] bArr = this.o;
            int i5 = this.n;
            i3 |= (bArr[i5] & UByte.MAX_VALUE) << i4;
            if (!o0(i5 + 1)) {
                i = 1;
            }
            this.n = i5 + i;
        }
        byte[] bArr2 = this.o;
        int i6 = this.n;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & UByte.MAX_VALUE) >> (8 - i2)));
        if (i2 == 8) {
            this.o0 = 0;
            this.n = i6 + (o0(i6 + 1) ? 2 : 1);
        }
        on();
        return i7;
    }

    public final void o() {
        int i = this.o0 + 1;
        this.o0 = i;
        if (i == 8) {
            this.o0 = 0;
            int i2 = this.n;
            this.n = i2 + (o0(i2 + 1) ? 2 : 1);
        }
        on();
    }

    public final int n() {
        return om();
    }

    public final void o(int i) {
        int i2 = this.n;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.n = i4;
        int i5 = this.o0 + (i - (i3 * 8));
        this.o0 = i5;
        if (i5 > 7) {
            this.n = i4 + 1;
            this.o0 = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 <= this.n) {
                if (o0(i2)) {
                    this.n++;
                    i2 += 2;
                }
            } else {
                on();
                return;
            }
        }
    }
}
