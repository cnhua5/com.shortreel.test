package com.thinkup.basead.exoplayer.mn;

import androidx.core.view.MotionEventCompat;
import kotlin.UByte;

/* loaded from: classes7.dex */
public final class o0m {
    private int m;
    private int n;
    public byte[] o;
    private int o0;

    public o0m() {
    }

    private void o(byte[] bArr) {
        o(bArr, bArr.length);
    }

    private int om() {
        o.m(this.n == 0);
        return this.m;
    }

    private void on() {
        int i;
        int i2 = this.m;
        o.m(i2 >= 0 && (i2 < (i = this.o0) || (i2 == i && this.n == 0)));
    }

    public final int m() {
        return (this.m * 8) + this.n;
    }

    public final void n() {
        int i = this.n + 1;
        this.n = i;
        if (i == 8) {
            this.n = 0;
            this.m++;
        }
        on();
    }

    public final boolean o0() {
        boolean z = (this.o[this.m] & (128 >> this.n)) != 0;
        n();
        return z;
    }

    public final void oo() {
        if (this.n == 0) {
            return;
        }
        this.n = 0;
        this.m++;
        on();
    }

    public o0m(byte[] bArr) {
        this(bArr, bArr.length);
    }

    private void o(o0n o0nVar) {
        o(o0nVar.o, o0nVar.m());
        o(o0nVar.n() * 8);
    }

    public final void m(int i) {
        int i2 = i / 8;
        int i3 = this.m + i2;
        this.m = i3;
        int i4 = this.n + (i - (i2 * 8));
        this.n = i4;
        if (i4 > 7) {
            this.m = i3 + 1;
            this.n = i4 - 8;
        }
        on();
    }

    private o0m(byte[] bArr, int i) {
        this.o = bArr;
        this.o0 = i;
    }

    public final void o0(int i) {
        int i2 = i & 16383;
        int iMin = Math.min(8 - this.n, 14);
        int i3 = this.n;
        int i4 = (8 - i3) - iMin;
        int i5 = (MotionEventCompat.ACTION_POINTER_INDEX_MASK >> i3) | ((1 << i4) - 1);
        byte[] bArr = this.o;
        int i6 = this.m;
        byte b = (byte) (i5 & bArr[i6]);
        bArr[i6] = b;
        int i7 = 14 - iMin;
        bArr[i6] = (byte) (b | ((i2 >>> i7) << i4));
        int i8 = i6 + 1;
        while (i7 > 8) {
            this.o[i8] = (byte) (i2 >>> (i7 - 8));
            i7 -= 8;
            i8++;
        }
        int i9 = 8 - i7;
        byte[] bArr2 = this.o;
        byte b2 = (byte) (bArr2[i8] & ((1 << i9) - 1));
        bArr2[i8] = b2;
        bArr2[i8] = (byte) (((i2 & ((1 << i7) - 1)) << i9) | b2);
        m(14);
        on();
    }

    public final void o(byte[] bArr, int i) {
        this.o = bArr;
        this.m = 0;
        this.n = 0;
        this.o0 = i;
    }

    private void oo(int i) {
        o.m(this.n == 0);
        this.m += i;
        on();
    }

    public final int n(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.n += i;
        int i3 = 0;
        while (true) {
            i2 = this.n;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.n = i4;
            byte[] bArr = this.o;
            int i5 = this.m;
            this.m = i5 + 1;
            i3 |= (bArr[i5] & UByte.MAX_VALUE) << i4;
        }
        byte[] bArr2 = this.o;
        int i6 = this.m;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & UByte.MAX_VALUE) >> (8 - i2)));
        if (i2 == 8) {
            this.n = 0;
            this.m = i6 + 1;
        }
        on();
        return i7;
    }

    private void m(byte[] bArr, int i, int i2) {
        o.m(this.n == 0);
        System.arraycopy(this.o, this.m, bArr, i, i2);
        this.m += i2;
        on();
    }

    public final int o() {
        return ((this.o0 - this.m) * 8) - this.n;
    }

    public final void o(int i) {
        int i2 = i / 8;
        this.m = i2;
        this.n = i - (i2 * 8);
        on();
    }

    private void o(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.o;
            int i4 = this.m;
            int i5 = i4 + 1;
            this.m = i5;
            byte b = bArr2[i4];
            int i6 = this.n;
            byte b2 = (byte) (b << i6);
            bArr[i] = b2;
            bArr[i] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | b2);
            i++;
        }
        int i7 = i2 & 7;
        if (i7 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i3] & (255 >> i7));
        bArr[i3] = b3;
        int i8 = this.n;
        if (i8 + i7 > 8) {
            byte[] bArr3 = this.o;
            int i9 = this.m;
            this.m = i9 + 1;
            bArr[i3] = (byte) (b3 | ((bArr3[i9] & UByte.MAX_VALUE) << i8));
            this.n = i8 - 8;
        }
        int i10 = this.n + i7;
        this.n = i10;
        byte[] bArr4 = this.o;
        int i11 = this.m;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i11]) >> (8 - i10)) << (8 - i7))) | bArr[i3]);
        if (i10 == 8) {
            this.n = 0;
            this.m = i11 + 1;
        }
        on();
    }
}
