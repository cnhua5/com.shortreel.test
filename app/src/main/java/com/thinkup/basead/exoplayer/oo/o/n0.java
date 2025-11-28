package com.thinkup.basead.exoplayer.oo.o;

import com.thinkup.basead.exoplayer.mn.o0n;

/* loaded from: classes7.dex */
final class n0 {
    public long m;
    public int[] m0;
    public int[] mm;
    public long[] mn;
    public int[] mo;
    public long n;
    public boolean[] n0;
    public boolean[] nm;
    public mn nn;
    public boolean no;
    public n o;
    public long o0;
    public int o00;
    public boolean o0m;
    public long o0n;
    public o0n o0o;
    public int om;
    public long[] on;
    public int oo;

    public final long m(int i) {
        return this.mn[i] + this.mm[i];
    }

    public final void o() {
        this.oo = 0;
        this.o0n = 0L;
        this.no = false;
        this.o0m = false;
        this.nn = null;
    }

    public final void o(int i, int i2) {
        this.oo = i;
        this.om = i2;
        int[] iArr = this.m0;
        if (iArr == null || iArr.length < i) {
            this.on = new long[i];
            this.m0 = new int[i];
        }
        int[] iArr2 = this.mo;
        if (iArr2 == null || iArr2.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.mo = new int[i3];
            this.mm = new int[i3];
            this.mn = new long[i3];
            this.n0 = new boolean[i3];
            this.nm = new boolean[i3];
        }
    }

    public final void o(int i) {
        o0n o0nVar = this.o0o;
        if (o0nVar == null || o0nVar.m() < i) {
            this.o0o = new o0n(i);
        }
        this.o00 = i;
        this.no = true;
        this.o0m = true;
    }

    private void o(com.thinkup.basead.exoplayer.oo.om omVar) {
        omVar.m(this.o0o.o, 0, this.o00);
        this.o0o.n(0);
        this.o0m = false;
    }

    public final void o(o0n o0nVar) {
        o0nVar.o(this.o0o.o, 0, this.o00);
        this.o0o.n(0);
        this.o0m = false;
    }
}
