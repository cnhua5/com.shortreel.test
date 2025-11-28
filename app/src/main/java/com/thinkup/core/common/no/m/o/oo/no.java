package com.thinkup.core.common.no.m.o.oo;

import java.util.Arrays;

/* loaded from: classes7.dex */
public final class no {
    static final int m = 1;
    static final int m0 = 10;
    static final int n = 2;
    static final int o = 65535;
    static final int o0 = 4;
    static final int om = 6;
    static final int on = 7;
    static final int oo = 5;
    private final int[] mm = new int[10];
    private int mo;

    public final int m(int i) {
        return this.mm[i];
    }

    public final int n() {
        if ((this.mo & 2) != 0) {
            return this.mm[1];
        }
        return -1;
    }

    public final void o() {
        this.mo = 0;
        Arrays.fill(this.mm, 0);
    }

    public final int o0() {
        if ((this.mo & 16) != 0) {
            return this.mm[4];
        }
        return Integer.MAX_VALUE;
    }

    public final int oo() {
        if ((this.mo & 128) != 0) {
            return this.mm[7];
        }
        return 65535;
    }

    private int o0(int i) {
        return (this.mo & 64) != 0 ? this.mm[6] : i;
    }

    public final int m() {
        return Integer.bitCount(this.mo);
    }

    public final int n(int i) {
        return (this.mo & 32) != 0 ? this.mm[5] : i;
    }

    public final no o(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.mm;
            if (i < iArr.length) {
                this.mo = (1 << i) | this.mo;
                iArr[i] = i2;
            }
        }
        return this;
    }

    public final boolean o(int i) {
        return ((1 << i) & this.mo) != 0;
    }

    private boolean o(boolean z) {
        return ((this.mo & 4) != 0 ? this.mm[2] : z ? 1 : 0) == 1;
    }

    public final void o(no noVar) {
        for (int i = 0; i < 10; i++) {
            if (noVar.o(i)) {
                o(i, noVar.mm[i]);
            }
        }
    }
}
