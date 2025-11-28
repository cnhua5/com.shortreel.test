package com.thinkup.basead.exoplayer.mn;

import java.util.Arrays;

/* loaded from: classes7.dex */
public final class no {
    private static final int o = 32;
    private int m;
    private long[] n;

    public no() {
        this((byte) 0);
    }

    private long[] m() {
        return Arrays.copyOf(this.n, this.m);
    }

    private void o(long j) {
        int i = this.m;
        long[] jArr = this.n;
        if (i == jArr.length) {
            this.n = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.n;
        int i2 = this.m;
        this.m = i2 + 1;
        jArr2[i2] = j;
    }

    private no(byte b) {
        this.n = new long[32];
    }

    private long o(int i) {
        if (i >= 0 && i < this.m) {
            return this.n[i];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.m);
    }

    private int o() {
        return this.m;
    }
}
