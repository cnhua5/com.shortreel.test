package com.thinkup.basead.exoplayer.m0;

import com.thinkup.basead.exoplayer.oo.no;

/* loaded from: classes7.dex */
final class oon {
    private static final int o = 1000;
    private int mm;
    private int mn;
    private int n0;
    private int no;
    private com.thinkup.basead.exoplayer.no o0m;
    private int o0n;
    private int m = 1000;
    private int[] n = new int[1000];
    private long[] o0 = new long[1000];
    private long[] on = new long[1000];
    private int[] om = new int[1000];
    private int[] oo = new int[1000];
    private no.o[] m0 = new no.o[1000];
    private com.thinkup.basead.exoplayer.no[] mo = new com.thinkup.basead.exoplayer.no[1000];
    private long nm = Long.MIN_VALUE;
    private long nn = Long.MIN_VALUE;
    private boolean o0o = true;
    private boolean o00 = true;

    public static final class o {
        public long m;
        public no.o n;
        public int o;
    }

    public final int m() {
        return this.mn + this.mm;
    }

    public final synchronized long m0() {
        return this.nn;
    }

    public final synchronized void mm() {
        this.no = 0;
    }

    public final synchronized int mn() {
        int i;
        int i2 = this.mm;
        i = i2 - this.no;
        this.no = i2;
        return i;
    }

    public final synchronized long mo() {
        if (this.mm == 0) {
            return Long.MIN_VALUE;
        }
        return this.on[this.n0];
    }

    public final int n() {
        return this.mn;
    }

    public final synchronized long n0() {
        int i = this.no;
        if (i == 0) {
            return -1L;
        }
        return o0(i);
    }

    public final synchronized long no() {
        int i = this.mm;
        if (i == 0) {
            return -1L;
        }
        return o0(i);
    }

    public final void o() {
        this.mm = 0;
        this.mn = 0;
        this.n0 = 0;
        this.no = 0;
        this.o00 = true;
        this.nm = Long.MIN_VALUE;
        this.nn = Long.MIN_VALUE;
    }

    public final int o0() {
        return this.mn + this.no;
    }

    public final synchronized boolean om() {
        return this.no != this.mm;
    }

    public final synchronized com.thinkup.basead.exoplayer.no on() {
        if (this.o0o) {
            return null;
        }
        return this.o0m;
    }

    public final int oo() {
        return om() ? this.n[om(this.no)] : this.o0n;
    }

    private long o0(int i) {
        this.nm = Math.max(this.nm, oo(i));
        int i2 = this.mm - i;
        this.mm = i2;
        this.mn += i;
        int i3 = this.n0 + i;
        this.n0 = i3;
        int i4 = this.m;
        if (i3 >= i4) {
            this.n0 = i3 - i4;
        }
        int i5 = this.no - i;
        this.no = i5;
        if (i5 < 0) {
            this.no = 0;
        }
        if (i2 != 0) {
            return this.o0[this.n0];
        }
        int i6 = this.n0;
        if (i6 != 0) {
            i4 = i6;
        }
        return this.o0[i4 - 1] + this.oo[r2];
    }

    private int om(int i) {
        int i2 = this.n0 + i;
        int i3 = this.m;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final void m(int i) {
        this.o0n = i;
    }

    public final synchronized boolean n(int i) {
        int i2 = this.mn;
        if (i2 > i || i > this.mm + i2) {
            return false;
        }
        this.no = i - i2;
        return true;
    }

    private synchronized void m(long j) {
        this.nn = Math.max(this.nn, j);
    }

    private long oo(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iOm = om(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.on[iOm]);
            if ((this.om[iOm] & 1) != 0) {
                break;
            }
            iOm--;
            if (iOm == -1) {
                iOm = this.m - 1;
            }
        }
        return jMax;
    }

    public final long o(int i) {
        int iM = m() - i;
        com.thinkup.basead.exoplayer.mn.o.o(iM >= 0 && iM <= this.mm - this.no);
        int i2 = this.mm - iM;
        this.mm = i2;
        this.nn = Math.max(this.nm, oo(i2));
        int i3 = this.mm;
        if (i3 == 0) {
            return 0L;
        }
        return this.o0[om(i3 - 1)] + this.oo[r6];
    }

    public final synchronized int o(com.thinkup.basead.exoplayer.nm nmVar, com.thinkup.basead.exoplayer.n.oo ooVar, boolean z, boolean z2, com.thinkup.basead.exoplayer.no noVar, o oVar) {
        if (!om()) {
            if (z2) {
                ooVar.o(4);
                return -4;
            }
            com.thinkup.basead.exoplayer.no noVar2 = this.o0m;
            if (noVar2 == null || (!z && noVar2 == noVar)) {
                return -3;
            }
            nmVar.o = noVar2;
            return -5;
        }
        int iOm = om(this.no);
        if (!z && this.mo[iOm] == noVar) {
            if (ooVar.om()) {
                return -3;
            }
            ooVar.om = this.on[iOm];
            ooVar.o(this.om[iOm]);
            oVar.o = this.oo[iOm];
            oVar.m = this.o0[iOm];
            oVar.n = this.m0[iOm];
            this.no++;
            return -4;
        }
        nmVar.o = this.mo[iOm];
        return -5;
    }

    public final synchronized int o(long j, boolean z) throws Throwable {
        try {
            try {
                int iOm = om(this.no);
                if (!om() || j < this.on[iOm] || (j > this.nn && !z)) {
                    return -1;
                }
                int iO = o(iOm, this.mm - this.no, j, true);
                if (iO == -1) {
                    return -1;
                }
                this.no += iO;
                return iO;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized long o(long j, boolean z, boolean z2) throws Throwable {
        Throwable th;
        try {
            try {
                int i = this.mm;
                if (i != 0) {
                    long[] jArr = this.on;
                    int i2 = this.n0;
                    if (j >= jArr[i2]) {
                        if (z2) {
                            try {
                                int i3 = this.no;
                                if (i3 != i) {
                                    i = i3 + 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        int iO = o(i2, i, j, z);
                        if (iO == -1) {
                            return -1L;
                        }
                        return o0(iO);
                    }
                }
                return -1L;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    public final synchronized boolean o(com.thinkup.basead.exoplayer.no noVar) {
        if (noVar == null) {
            this.o0o = true;
            return false;
        }
        this.o0o = false;
        if (com.thinkup.basead.exoplayer.mn.m00.o(noVar, this.o0m)) {
            return false;
        }
        this.o0m = noVar;
        return true;
    }

    public final synchronized void o(long j, int i, long j2, int i2, no.o oVar) {
        try {
            if (this.o00) {
                if ((i & 1) == 0) {
                    return;
                } else {
                    this.o00 = false;
                }
            }
            com.thinkup.basead.exoplayer.mn.o.m(!this.o0o);
            m(j);
            int iOm = om(this.mm);
            this.on[iOm] = j;
            long[] jArr = this.o0;
            jArr[iOm] = j2;
            this.oo[iOm] = i2;
            this.om[iOm] = i;
            this.m0[iOm] = oVar;
            this.mo[iOm] = this.o0m;
            this.n[iOm] = this.o0n;
            int i3 = this.mm + 1;
            this.mm = i3;
            int i4 = this.m;
            if (i3 == i4) {
                int i5 = i4 + 1000;
                int[] iArr = new int[i5];
                long[] jArr2 = new long[i5];
                long[] jArr3 = new long[i5];
                int[] iArr2 = new int[i5];
                int[] iArr3 = new int[i5];
                no.o[] oVarArr = new no.o[i5];
                com.thinkup.basead.exoplayer.no[] noVarArr = new com.thinkup.basead.exoplayer.no[i5];
                int i6 = this.n0;
                int i7 = i4 - i6;
                System.arraycopy(jArr, i6, jArr2, 0, i7);
                System.arraycopy(this.on, this.n0, jArr3, 0, i7);
                System.arraycopy(this.om, this.n0, iArr2, 0, i7);
                System.arraycopy(this.oo, this.n0, iArr3, 0, i7);
                System.arraycopy(this.m0, this.n0, oVarArr, 0, i7);
                System.arraycopy(this.mo, this.n0, noVarArr, 0, i7);
                System.arraycopy(this.n, this.n0, iArr, 0, i7);
                int i8 = this.n0;
                System.arraycopy(this.o0, 0, jArr2, i7, i8);
                System.arraycopy(this.on, 0, jArr3, i7, i8);
                System.arraycopy(this.om, 0, iArr2, i7, i8);
                System.arraycopy(this.oo, 0, iArr3, i7, i8);
                System.arraycopy(this.m0, 0, oVarArr, i7, i8);
                System.arraycopy(this.mo, 0, noVarArr, i7, i8);
                System.arraycopy(this.n, 0, iArr, i7, i8);
                this.o0 = jArr2;
                this.on = jArr3;
                this.om = iArr2;
                this.oo = iArr3;
                this.m0 = oVarArr;
                this.mo = noVarArr;
                this.n = iArr;
                this.n0 = 0;
                this.mm = this.m;
                this.m = i5;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean o(long j) {
        if (this.mm == 0) {
            return j > this.nm;
        }
        if (Math.max(this.nm, oo(this.no)) >= j) {
            return false;
        }
        int i = this.mm;
        int iOm = om(i - 1);
        while (i > this.no && this.on[iOm] >= j) {
            i--;
            iOm--;
            if (iOm == -1) {
                iOm = this.m - 1;
            }
        }
        o(this.mn + i);
        return true;
    }

    private int o(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2 && this.on[i] <= j; i4++) {
            if (!z || (this.om[i] & 1) != 0) {
                i3 = i4;
            }
            i++;
            if (i == this.m) {
                i = 0;
            }
        }
        return i3;
    }
}
