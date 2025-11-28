package com.thinkup.basead.exoplayer;

import com.thinkup.basead.exoplayer.mn.m00;

/* loaded from: classes7.dex */
public final class o0 implements o00 {
    public static final int m = 50000;
    public static final int n = 2500;
    public static final int o = 15000;
    public static final int o0 = 5000;
    public static final boolean om = true;
    public static final int oo = -1;
    private final long m0;
    private final long mm;
    private final long mn;
    private final long mo;
    private final int n0;
    private final com.thinkup.basead.exoplayer.mn.oom nm;
    private int nn;
    private final boolean no;
    private boolean o00;
    private final com.thinkup.basead.exoplayer.mm.n0 on;

    public static final class o {
        private com.thinkup.basead.exoplayer.mm.n0 o = null;
        private int m = 15000;
        private int n = 50000;
        private int o0 = 2500;
        private int oo = 5000;
        private int om = -1;
        private boolean on = true;
        private com.thinkup.basead.exoplayer.mn.oom m0 = null;

        private o o(com.thinkup.basead.exoplayer.mm.n0 n0Var) {
            this.o = n0Var;
            return this;
        }

        private o o(int i, int i2, int i3, int i4) {
            this.m = i;
            this.n = i2;
            this.o0 = i3;
            this.oo = i4;
            return this;
        }

        private o o(int i) {
            this.om = i;
            return this;
        }

        private o o(boolean z) {
            this.on = z;
            return this;
        }

        private o o(com.thinkup.basead.exoplayer.mn.oom oomVar) {
            this.m0 = oomVar;
            return this;
        }

        private o0 o() {
            if (this.o == null) {
                this.o = new com.thinkup.basead.exoplayer.mm.n0((byte) 0);
            }
            return new o0(this.o, this.m, this.n, this.o0, this.oo, this.om, this.on, this.m0);
        }
    }

    public o0() {
        this(new com.thinkup.basead.exoplayer.mm.n0((byte) 0));
    }

    @Override // com.thinkup.basead.exoplayer.o00
    public final void m() {
        o(true);
    }

    @Override // com.thinkup.basead.exoplayer.o00
    public final void n() {
        o(true);
    }

    @Override // com.thinkup.basead.exoplayer.o00
    public final void o() {
        o(false);
    }

    @Override // com.thinkup.basead.exoplayer.o00
    public final com.thinkup.basead.exoplayer.mm.m o0() {
        return this.on;
    }

    @Override // com.thinkup.basead.exoplayer.o00
    public final boolean om() {
        return false;
    }

    @Override // com.thinkup.basead.exoplayer.o00
    public final long oo() {
        return 0L;
    }

    @Deprecated
    private o0(com.thinkup.basead.exoplayer.mm.n0 n0Var) {
        this(n0Var, (byte) 0);
    }

    private static int m(omo[] omoVarArr, com.thinkup.basead.exoplayer.mo.on onVar) {
        int iOn = 0;
        for (int i = 0; i < omoVarArr.length; i++) {
            if (onVar.o(i) != null) {
                iOn += m00.on(omoVarArr[i].o());
            }
        }
        return iOn;
    }

    @Override // com.thinkup.basead.exoplayer.o00
    public final void o(omo[] omoVarArr, com.thinkup.basead.exoplayer.mo.on onVar) {
        int i = this.n0;
        if (i == -1) {
            int iOn = 0;
            for (int i2 = 0; i2 < omoVarArr.length; i2++) {
                if (onVar.o(i2) != null) {
                    iOn += m00.on(omoVarArr[i2].o());
                }
            }
            i = iOn;
        }
        this.nn = i;
        this.on.o(i);
    }

    @Deprecated
    private o0(com.thinkup.basead.exoplayer.mm.n0 n0Var, byte b) {
        this(n0Var, 15000, 50000, 2500, 5000, -1, true, null);
    }

    @Deprecated
    public o0(com.thinkup.basead.exoplayer.mm.n0 n0Var, int i, int i2, int i3, int i4, int i5, boolean z, com.thinkup.basead.exoplayer.mn.oom oomVar) {
        o(i3, 0, "bufferForPlaybackMs", "0");
        o(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        o(i, i3, "minBufferMs", "bufferForPlaybackMs");
        o(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        o(i2, i, "maxBufferMs", "minBufferMs");
        this.on = n0Var;
        this.m0 = i * 1000;
        this.mo = i2 * 1000;
        this.mm = i3 * 1000;
        this.mn = i4 * 1000;
        this.n0 = i5;
        this.no = z;
        this.nm = oomVar;
    }

    @Override // com.thinkup.basead.exoplayer.o00
    public final boolean o(long j, float f) {
        boolean z;
        boolean z2 = true;
        boolean z3 = this.on.n() >= this.nn;
        boolean z4 = this.o00;
        long jMin = this.m0;
        if (f > 1.0f) {
            jMin = Math.min(m00.o(jMin, f), this.mo);
        }
        if (j < jMin) {
            if (!this.no && z3) {
                z2 = false;
            }
            this.o00 = z2;
        } else if (j > this.mo || z3) {
            this.o00 = false;
        }
        com.thinkup.basead.exoplayer.mn.oom oomVar = this.nm;
        if (oomVar != null && (z = this.o00) != z4) {
            if (z) {
                oomVar.o();
            } else {
                oomVar.n();
            }
        }
        return this.o00;
    }

    @Override // com.thinkup.basead.exoplayer.o00
    public final boolean o(long j, float f, boolean z) {
        long jM = m00.m(j, f);
        long j2 = z ? this.mn : this.mm;
        if (j2 <= 0 || jM >= j2) {
            return true;
        }
        return !this.no && this.on.n() >= this.nn;
    }

    private void o(boolean z) {
        this.nn = 0;
        com.thinkup.basead.exoplayer.mn.oom oomVar = this.nm;
        if (oomVar != null && this.o00) {
            oomVar.n();
        }
        this.o00 = false;
        if (z) {
            this.on.oo();
        }
    }

    private static void o(int i, int i2, String str, String str2) {
        com.thinkup.basead.exoplayer.mn.o.o(i >= i2, str + " cannot be less than " + str2);
    }
}
