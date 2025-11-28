package com.thinkup.basead.exoplayer;

import com.thinkup.basead.exoplayer.m0.o0n;

/* loaded from: classes7.dex */
final class o0m {
    public final long m;
    public final long n;
    public final o0n.o o;
    public final long o0;
    public final boolean om;
    public final boolean on;
    public final long oo;

    public o0m(o0n.o oVar, long j, long j2, long j3, long j4, boolean z, boolean z2) {
        this.o = oVar;
        this.m = j;
        this.n = j2;
        this.o0 = j3;
        this.oo = j4;
        this.om = z;
        this.on = z2;
    }

    public final o0m o() {
        return new o0m(this.o.o(-1), this.m, this.n, this.o0, this.oo, this.om, this.on);
    }

    private o0m o(long j) {
        return new o0m(this.o, j, this.n, this.o0, this.oo, this.om, this.on);
    }
}
