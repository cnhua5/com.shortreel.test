package com.thinkup.basead.exoplayer;

import android.util.Log;
import com.thinkup.basead.exoplayer.m0.m00;

/* loaded from: classes7.dex */
final class o0o {
    private static final String n0 = "MediaPeriodHolder";
    public final Object m;
    public o0m m0;
    public m00 mm;
    public com.thinkup.basead.exoplayer.mo.mo mn;
    public o0o mo;
    public final com.thinkup.basead.exoplayer.m0.omo[] n;
    private final com.thinkup.basead.exoplayer.mo.m0 nm;
    private final com.thinkup.basead.exoplayer.m0.o0n nn;
    private final omm[] no;
    public final com.thinkup.basead.exoplayer.m0.o0m o;
    public final boolean[] o0;
    private com.thinkup.basead.exoplayer.mo.mo o00;
    public boolean om;
    public boolean on;
    public long oo;

    public o0o(omm[] ommVarArr, long j, com.thinkup.basead.exoplayer.mo.m0 m0Var, com.thinkup.basead.exoplayer.mm.m mVar, com.thinkup.basead.exoplayer.m0.o0n o0nVar, Object obj, o0m o0mVar) {
        this.no = ommVarArr;
        this.oo = j - o0mVar.m;
        this.nm = m0Var;
        this.nn = o0nVar;
        this.m = com.thinkup.basead.exoplayer.mn.o.o(obj);
        this.m0 = o0mVar;
        this.n = new com.thinkup.basead.exoplayer.m0.omo[ommVarArr.length];
        this.o0 = new boolean[ommVarArr.length];
        com.thinkup.basead.exoplayer.m0.o0m o0mVarO = o0nVar.o(o0mVar.o, mVar);
        long j2 = o0mVar.n;
        this.o = j2 != Long.MIN_VALUE ? new com.thinkup.basead.exoplayer.m0.o0(o0mVarO, true, 0L, j2) : o0mVarO;
    }

    private long o0() {
        return this.oo;
    }

    private long oo() {
        return this.m0.oo;
    }

    public final long m() {
        if (this.om) {
            return this.o.oo();
        }
        return 0L;
    }

    public final void n() {
        o((com.thinkup.basead.exoplayer.mo.mo) null);
        try {
            if (this.m0.n != Long.MIN_VALUE) {
                this.nn.o(((com.thinkup.basead.exoplayer.m0.o0) this.o).o);
            } else {
                this.nn.o(this.o);
            }
        } catch (RuntimeException e) {
            Log.e(n0, "Period release failed.", e);
        }
    }

    public final boolean o() {
        if (this.om) {
            return !this.on || this.o.o0() == Long.MIN_VALUE;
        }
        return false;
    }

    private void m(float f) {
        this.om = true;
        this.mm = this.o.m();
        o(f);
        long jM = m(this.m0.m);
        long j = this.oo;
        o0m o0mVar = this.m0;
        this.oo = j + (o0mVar.m - jM);
        this.m0 = new o0m(o0mVar.o, jM, o0mVar.n, o0mVar.o0, o0mVar.oo, o0mVar.om, o0mVar.on);
    }

    private long o0(long j) {
        return j - this.oo;
    }

    private void oo(long j) {
        if (this.om) {
            this.o.a_(j - this.oo);
        }
    }

    public final long o(boolean z) {
        if (!this.om) {
            return this.m0.m;
        }
        long jO0 = this.o.o0();
        return (jO0 == Long.MIN_VALUE && z) ? this.m0.oo : jO0;
    }

    private static void n(com.thinkup.basead.exoplayer.mo.mo moVar) {
        for (int i = 0; i < moVar.o; i++) {
            moVar.o(i);
            moVar.n.o(i);
        }
    }

    public final boolean o(float f) {
        com.thinkup.basead.exoplayer.mo.mo moVarO = this.nm.o(this.no, this.mm);
        if (moVarO.o(this.o00)) {
            return false;
        }
        this.mn = moVarO;
        for (com.thinkup.basead.exoplayer.mo.om omVar : moVarO.n.o()) {
            if (omVar != null) {
                omVar.o(f);
            }
        }
        return true;
    }

    private long n(long j) {
        return j + this.oo;
    }

    public final long m(long j) {
        return o(j, false, new boolean[this.no.length]);
    }

    private static void m(com.thinkup.basead.exoplayer.mo.mo moVar) {
        for (int i = 0; i < moVar.o; i++) {
            boolean zO = moVar.o(i);
            com.thinkup.basead.exoplayer.mo.om omVarO = moVar.n.o(i);
            if (zO && omVarO != null) {
                omVarO.o();
            }
        }
    }

    public final long o(long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            com.thinkup.basead.exoplayer.mo.mo moVar = this.mn;
            boolean z2 = true;
            if (i >= moVar.o) {
                break;
            }
            boolean[] zArr2 = this.o0;
            if (z || !moVar.o(this.o00, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        o(this.n);
        o(this.mn);
        com.thinkup.basead.exoplayer.mo.on onVar = this.mn.n;
        long jO = this.o.o(onVar.o(), this.o0, this.n, zArr, j);
        m(this.n);
        this.on = false;
        int i2 = 0;
        while (true) {
            com.thinkup.basead.exoplayer.m0.omo[] omoVarArr = this.n;
            if (i2 >= omoVarArr.length) {
                return jO;
            }
            if (omoVarArr[i2] != null) {
                com.thinkup.basead.exoplayer.mn.o.m(this.mn.o(i2));
                if (this.no[i2].o() != 5) {
                    this.on = true;
                }
            } else {
                com.thinkup.basead.exoplayer.mn.o.m(onVar.o(i2) == null);
            }
            i2++;
        }
    }

    private void m(com.thinkup.basead.exoplayer.m0.omo[] omoVarArr) {
        int i = 0;
        while (true) {
            omm[] ommVarArr = this.no;
            if (i >= ommVarArr.length) {
                return;
            }
            if (ommVarArr[i].o() == 5 && this.mn.o(i)) {
                omoVarArr[i] = new com.thinkup.basead.exoplayer.m0.no();
            }
            i++;
        }
    }

    private void o(com.thinkup.basead.exoplayer.mo.mo moVar) {
        com.thinkup.basead.exoplayer.mo.mo moVar2 = this.o00;
        if (moVar2 != null) {
            n(moVar2);
        }
        this.o00 = moVar;
        if (moVar != null) {
            m(moVar);
        }
    }

    private void o(com.thinkup.basead.exoplayer.m0.omo[] omoVarArr) {
        int i = 0;
        while (true) {
            omm[] ommVarArr = this.no;
            if (i >= ommVarArr.length) {
                return;
            }
            if (ommVarArr[i].o() == 5) {
                omoVarArr[i] = null;
            }
            i++;
        }
    }

    public final void o(long j) {
        this.o.n(j - this.oo);
    }
}
