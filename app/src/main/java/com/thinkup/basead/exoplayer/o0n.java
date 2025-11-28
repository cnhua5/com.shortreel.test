package com.thinkup.basead.exoplayer;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.onn;

/* loaded from: classes7.dex */
final class o0n {
    private static final int o = 100;
    private o0o m0;
    private o0o mm;
    private int mn;
    private o0o mo;
    private Object n0;
    private long no;
    private long o0;
    private int om;
    private boolean on;
    private onn oo;
    private final onn.o m = new onn.o();
    private final onn.m n = new onn.m();

    private boolean mo() {
        o0o o0oVar;
        o0o o0oVarOo = oo();
        if (o0oVarOo == null) {
            return true;
        }
        while (true) {
            int iO = this.oo.o(o0oVarOo.m0.o.o, this.m, this.n, this.om, this.on);
            while (true) {
                o0oVar = o0oVarOo.mo;
                if (o0oVar == null || o0oVarOo.m0.om) {
                    break;
                }
                o0oVarOo = o0oVar;
            }
            if (iO == -1 || o0oVar == null || o0oVar.m0.o.o != iO) {
                break;
            }
            o0oVarOo = o0oVar;
        }
        boolean zO = o(o0oVarOo);
        o0m o0mVar = o0oVarOo.m0;
        o0oVarOo.m0 = o(o0mVar, o0mVar.o);
        return (zO && om()) ? false : true;
    }

    public final o0o m() {
        return this.mm;
    }

    public final o0o m0() {
        o0o o0oVar = this.m0;
        if (o0oVar != null) {
            if (o0oVar == this.mo) {
                this.mo = o0oVar.mo;
            }
            o0oVar.n();
            int i = this.mn - 1;
            this.mn = i;
            if (i == 0) {
                this.mm = null;
                o0o o0oVar2 = this.m0;
                this.n0 = o0oVar2.m;
                this.no = o0oVar2.m0.o.o0;
            }
            this.m0 = this.m0.mo;
        } else {
            o0o o0oVar3 = this.mm;
            this.m0 = o0oVar3;
            this.mo = o0oVar3;
        }
        return this.m0;
    }

    public final o0o n() {
        return this.m0;
    }

    public final void o(onn onnVar) {
        this.oo = onnVar;
    }

    public final o0o o0() {
        return this.mo;
    }

    public final boolean om() {
        return this.m0 != null;
    }

    public final o0o on() {
        o0o o0oVar = this.mo;
        com.thinkup.basead.exoplayer.mn.o.m((o0oVar == null || o0oVar.mo == null) ? false : true);
        o0o o0oVar2 = this.mo.mo;
        this.mo = o0oVar2;
        return o0oVar2;
    }

    public final o0o oo() {
        return om() ? this.m0 : this.mm;
    }

    public final void m(boolean z) {
        o0o o0oVarOo = oo();
        if (o0oVarOo != null) {
            this.n0 = z ? o0oVarOo.m : null;
            this.no = o0oVarOo.m0.o.o0;
            o0oVarOo.n();
            o(o0oVarOo);
        } else if (!z) {
            this.n0 = null;
        }
        this.m0 = null;
        this.mm = null;
        this.mo = null;
        this.mn = 0;
    }

    public final boolean o(int i) {
        this.om = i;
        return mo();
    }

    public final boolean o(boolean z) {
        this.on = z;
        return mo();
    }

    public final boolean o(com.thinkup.basead.exoplayer.m0.o0m o0mVar) {
        o0o o0oVar = this.mm;
        return o0oVar != null && o0oVar.o == o0mVar;
    }

    public final void o(long j) {
        o0o o0oVar = this.mm;
        if (o0oVar == null || !o0oVar.om) {
            return;
        }
        o0oVar.o.a_(j - o0oVar.oo);
    }

    private long m(int i) {
        int iO;
        Object obj = this.oo.o(i, this.m, true).m;
        int i2 = this.m.n;
        Object obj2 = this.n0;
        if (obj2 != null && (iO = this.oo.o(obj2)) != -1 && this.oo.o(iO, this.m, false).n == i2) {
            return this.no;
        }
        for (o0o o0oVarOo = oo(); o0oVarOo != null; o0oVarOo = o0oVarOo.mo) {
            if (o0oVarOo.m.equals(obj)) {
                return o0oVarOo.m0.o.o0;
            }
        }
        for (o0o o0oVarOo2 = oo(); o0oVarOo2 != null; o0oVarOo2 = o0oVarOo2.mo) {
            int iO2 = this.oo.o(o0oVarOo2.m);
            if (iO2 != -1 && this.oo.o(iO2, this.m, false).n == i2) {
                return o0oVarOo2.m0.o.o0;
            }
        }
        long j = this.o0;
        this.o0 = 1 + j;
        return j;
    }

    public final boolean o() {
        o0o o0oVar = this.mm;
        if (o0oVar != null) {
            return !o0oVar.m0.on && o0oVar.o() && this.mm.m0.oo != -9223372036854775807L && this.mn < 100;
        }
        return true;
    }

    @Nullable
    public final o0m o(long j, ooo oooVar) {
        o0o o0oVar = this.mm;
        if (o0oVar == null) {
            return o(oooVar.n, oooVar.oo, oooVar.o0);
        }
        return o(o0oVar, j);
    }

    public final com.thinkup.basead.exoplayer.m0.o0m o(omm[] ommVarArr, com.thinkup.basead.exoplayer.mo.m0 m0Var, com.thinkup.basead.exoplayer.mm.m mVar, com.thinkup.basead.exoplayer.m0.o0n o0nVar, Object obj, o0m o0mVar) {
        o0m o0mVar2;
        long j;
        o0o o0oVar = this.mm;
        if (o0oVar == null) {
            o0mVar2 = o0mVar;
            j = o0mVar2.m;
        } else {
            o0mVar2 = o0mVar;
            j = o0oVar.oo + o0oVar.m0.oo;
        }
        o0o o0oVar2 = new o0o(ommVarArr, j, m0Var, mVar, o0nVar, obj, o0mVar2);
        if (this.mm != null) {
            com.thinkup.basead.exoplayer.mn.o.m(om());
            this.mm.mo = o0oVar2;
        }
        this.n0 = null;
        this.mm = o0oVar2;
        this.mn++;
        return o0oVar2.o;
    }

    public final boolean o(o0o o0oVar) {
        boolean z = false;
        com.thinkup.basead.exoplayer.mn.o.m(o0oVar != null);
        this.mm = o0oVar;
        while (true) {
            o0oVar = o0oVar.mo;
            if (o0oVar != null) {
                if (o0oVar == this.mo) {
                    this.mo = this.m0;
                    z = true;
                }
                o0oVar.n();
                this.mn--;
            } else {
                this.mm.mo = null;
                return z;
            }
        }
    }

    private o0m m(int i, long j, long j2) {
        o0n.o oVar = new o0n.o(i, j2);
        this.oo.o(oVar.o, this.m, false);
        int iM = this.m.m(j);
        long jO = iM == -1 ? Long.MIN_VALUE : this.m.o(iM);
        boolean zM = m(oVar, jO);
        return new o0m(oVar, j, jO, -9223372036854775807L, jO == Long.MIN_VALUE ? this.m.o0 : jO, zM, o(oVar, zM));
    }

    public final boolean o(o0n.o oVar, long j) {
        int i = oVar.o;
        o0o o0oVar = null;
        int iO = i;
        for (o0o o0oVarOo = oo(); o0oVarOo != null; o0oVarOo = o0oVarOo.mo) {
            if (o0oVar == null) {
                o0oVarOo.m0 = o(o0oVarOo.m0, iO);
            } else {
                if (iO == -1 || !o0oVarOo.m.equals(this.oo.o(iO, this.m, true).m)) {
                    return !o(o0oVar);
                }
                o0m o0mVarO = o(o0oVar, j);
                if (o0mVarO == null) {
                    return !o(o0oVar);
                }
                o0m o0mVarO2 = o(o0oVarOo.m0, iO);
                o0oVarOo.m0 = o0mVarO2;
                if (o0mVarO2.m != o0mVarO.m || o0mVarO2.n != o0mVarO.n || !o0mVarO2.o.equals(o0mVarO.o)) {
                    return !o(o0oVar);
                }
            }
            if (o0oVarOo.m0.om) {
                iO = this.oo.o(iO, this.m, this.n, this.om, this.on);
            }
            o0oVar = o0oVarOo;
        }
        return true;
    }

    private boolean m(o0n.o oVar, long j) {
        int iN = this.oo.o(oVar.o, this.m, false).n();
        if (iN == 0) {
            return true;
        }
        int i = iN - 1;
        boolean zO = oVar.o();
        if (this.m.o(i) != Long.MIN_VALUE) {
            return !zO && j == Long.MIN_VALUE;
        }
        int iO0 = this.m.o0(i);
        if (iO0 == -1) {
            return false;
        }
        return (zO && oVar.m == i && oVar.n == iO0 + (-1)) || (!zO && this.m.m(i) == iO0);
    }

    public final o0m o(o0m o0mVar, int i) {
        return o(o0mVar, o0mVar.o.o(i));
    }

    private o0n.o o(int i, long j, long j2) {
        this.oo.o(i, this.m, false);
        int iO = this.m.o(j);
        if (iO == -1) {
            return new o0n.o(i, j2);
        }
        return new o0n.o(i, iO, this.m.m(iO), j2);
    }

    private static boolean o(o0o o0oVar, o0m o0mVar) {
        o0m o0mVar2 = o0oVar.m0;
        return o0mVar2.m == o0mVar.m && o0mVar2.n == o0mVar.n && o0mVar2.o.equals(o0mVar.o);
    }

    private o0m o(ooo oooVar) {
        return o(oooVar.n, oooVar.oo, oooVar.o0);
    }

    @Nullable
    private o0m o(o0o o0oVar, long j) {
        o0m o0mVar = o0oVar.m0;
        if (o0mVar.om) {
            int iO = this.oo.o(o0mVar.o.o, this.m, this.n, this.om, this.on);
            if (iO == -1) {
                return null;
            }
            int i = this.oo.o(iO, this.m, true).n;
            Object obj = this.m.m;
            long j2 = o0mVar.o.o0;
            long jLongValue = 0;
            if (this.oo.o(i, this.n, false).om == iO) {
                Pair<Integer, Long> pairO = this.oo.o(this.n, this.m, i, -9223372036854775807L, Math.max(0L, (o0oVar.oo + o0mVar.oo) - j));
                if (pairO == null) {
                    return null;
                }
                iO = ((Integer) pairO.first).intValue();
                jLongValue = ((Long) pairO.second).longValue();
                o0o o0oVar2 = o0oVar.mo;
                if (o0oVar2 != null && o0oVar2.m.equals(obj)) {
                    j2 = o0oVar.mo.m0.o.o0;
                } else {
                    j2 = this.o0;
                    this.o0 = 1 + j2;
                }
            }
            long j3 = jLongValue;
            return o(o(iO, j3, j2), j3, j3);
        }
        o0n.o oVar = o0mVar.o;
        this.oo.o(oVar.o, this.m, false);
        if (oVar.o()) {
            int i2 = oVar.m;
            int iO0 = this.m.o0(i2);
            if (iO0 == -1) {
                return null;
            }
            int iO2 = this.m.o(i2, oVar.n);
            if (iO2 < iO0) {
                if (this.m.m(i2, iO2)) {
                    return o(oVar.o, i2, iO2, o0mVar.o0, oVar.o0);
                }
                return null;
            }
            return m(oVar.o, o0mVar.o0, oVar.o0);
        }
        long j4 = o0mVar.n;
        if (j4 != Long.MIN_VALUE) {
            int iO3 = this.m.o(j4);
            if (iO3 == -1) {
                return m(oVar.o, o0mVar.n, oVar.o0);
            }
            int iM = this.m.m(iO3);
            if (this.m.m(iO3, iM)) {
                return o(oVar.o, iO3, iM, o0mVar.n, oVar.o0);
            }
            return null;
        }
        int iN = this.m.n();
        if (iN == 0) {
            return null;
        }
        int i3 = iN - 1;
        if (this.m.o(i3) != Long.MIN_VALUE || this.m.n(i3)) {
            return null;
        }
        int iM2 = this.m.m(i3);
        if (!this.m.m(i3, iM2)) {
            return null;
        }
        return o(oVar.o, i3, iM2, this.m.o0, oVar.o0);
    }

    private o0m o(o0m o0mVar, o0n.o oVar) {
        long j;
        long jN;
        long j2 = o0mVar.m;
        long j3 = o0mVar.n;
        boolean zM = m(oVar, j3);
        boolean zO = o(oVar, zM);
        this.oo.o(oVar.o, this.m, false);
        if (oVar.o()) {
            jN = this.m.n(oVar.m, oVar.n);
        } else if (j3 == Long.MIN_VALUE) {
            jN = this.m.o0;
        } else {
            j = j3;
            return new o0m(oVar, j2, j3, o0mVar.o0, j, zM, zO);
        }
        j = jN;
        return new o0m(oVar, j2, j3, o0mVar.o0, j, zM, zO);
    }

    private o0m o(o0n.o oVar, long j, long j2) {
        this.oo.o(oVar.o, this.m, false);
        if (oVar.o()) {
            if (this.m.m(oVar.m, oVar.n)) {
                return o(oVar.o, oVar.m, oVar.n, j, oVar.o0);
            }
            return null;
        }
        return m(oVar.o, j2, oVar.o0);
    }

    private o0m o(int i, int i2, int i3, long j, long j2) {
        o0n.o oVar = new o0n.o(i, i2, i3, j2);
        boolean zM = m(oVar, Long.MIN_VALUE);
        boolean zO = o(oVar, zM);
        return new o0m(oVar, i3 == this.m.m(i2) ? this.m.o0() : 0L, Long.MIN_VALUE, j, this.oo.o(oVar.o, this.m, false).n(oVar.m, oVar.n), zM, zO);
    }

    private boolean o(o0n.o oVar, boolean z) {
        return !this.oo.o(this.oo.o(oVar.o, this.m, false).n, this.n, false).oo && this.oo.m(oVar.o, this.m, this.n, this.om, this.on) && z;
    }

    public final o0n.o o(int i, long j) {
        long j2;
        int iO;
        Object obj = this.oo.o(i, this.m, true).m;
        int i2 = this.m.n;
        Object obj2 = this.n0;
        if (obj2 != null && (iO = this.oo.o(obj2)) != -1 && this.oo.o(iO, this.m, false).n == i2) {
            j2 = this.no;
        } else {
            o0o o0oVarOo = oo();
            while (true) {
                if (o0oVarOo != null) {
                    if (o0oVarOo.m.equals(obj)) {
                        j2 = o0oVarOo.m0.o.o0;
                        break;
                    }
                    o0oVarOo = o0oVarOo.mo;
                } else {
                    o0o o0oVarOo2 = oo();
                    while (true) {
                        if (o0oVarOo2 != null) {
                            int iO2 = this.oo.o(o0oVarOo2.m);
                            if (iO2 != -1 && this.oo.o(iO2, this.m, false).n == i2) {
                                j2 = o0oVarOo2.m0.o.o0;
                                break;
                            }
                            o0oVarOo2 = o0oVarOo2.mo;
                        } else {
                            j2 = this.o0;
                            this.o0 = 1 + j2;
                            break;
                        }
                    }
                }
            }
        }
        return o(i, j, j2);
    }
}
