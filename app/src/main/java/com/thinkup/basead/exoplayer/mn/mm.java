package com.thinkup.basead.exoplayer.mn;

import android.support.v4.media.session.PlaybackStateCompat;

/* loaded from: classes7.dex */
public final class mm {
    public final int m;
    public final long m0;
    public final int n;
    public final int o;
    public final int o0;
    public final int om;
    public final int on;
    public final int oo;

    private mm(byte[] bArr, int i) {
        o0m o0mVar = new o0m(bArr);
        o0mVar.o(i * 8);
        this.o = o0mVar.n(16);
        this.m = o0mVar.n(16);
        this.n = o0mVar.n(24);
        this.o0 = o0mVar.n(24);
        this.oo = o0mVar.n(20);
        this.om = o0mVar.n(3) + 1;
        this.on = o0mVar.n(5) + 1;
        this.m0 = ((o0mVar.n(4) & 15) << 32) | (o0mVar.n(32) & 4294967295L);
    }

    private int m() {
        return this.on * this.oo;
    }

    private long n() {
        return (this.m0 * 1000000) / this.oo;
    }

    private int o() {
        return this.m * this.om * (this.on / 8);
    }

    private long o0() {
        long j;
        long j2;
        int i = this.o0;
        if (i > 0) {
            j = (i + this.n) / 2;
            j2 = 1;
        } else {
            int i2 = this.o;
            j = ((((i2 != this.m || i2 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i2) * this.om) * this.on) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    private long o(long j) {
        return m00.o((j * this.oo) / 1000000, this.m0 - 1);
    }

    private mm(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j) {
        this.o = i;
        this.m = i2;
        this.n = i3;
        this.o0 = i4;
        this.oo = i5;
        this.om = i6;
        this.on = i7;
        this.m0 = j;
    }
}
