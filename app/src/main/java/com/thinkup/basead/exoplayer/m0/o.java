package com.thinkup.basead.exoplayer.m0;

import android.util.Pair;
import com.thinkup.basead.exoplayer.onn;

/* loaded from: classes7.dex */
abstract class o extends com.thinkup.basead.exoplayer.onn {
    private final int m;
    private final omn n;
    private final boolean o0;

    public o(boolean z, omn omnVar) {
        this.o0 = z;
        this.n = omnVar;
        this.m = omnVar.o();
    }

    public abstract int m(int i);

    @Override // com.thinkup.basead.exoplayer.onn
    public final int m(int i, int i2, boolean z) {
        if (this.o0) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iM = m(i);
        int iOo = oo(iM);
        int iM2 = n(iM).m(i - iOo, i2 != 2 ? i2 : 0, z);
        if (iM2 != -1) {
            return iOo + iM2;
        }
        int iM3 = m(iM, z);
        while (iM3 != -1 && n(iM3).o()) {
            iM3 = m(iM3, z);
        }
        if (iM3 != -1) {
            return oo(iM3) + n(iM3).o(z);
        }
        if (i2 == 2) {
            return o(z);
        }
        return -1;
    }

    public abstract int m(Object obj);

    public abstract com.thinkup.basead.exoplayer.onn n(int i);

    public abstract int o(int i);

    @Override // com.thinkup.basead.exoplayer.onn
    public final int o(int i, int i2, boolean z) {
        if (this.o0) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iM = m(i);
        int iOo = oo(iM);
        int iO = n(iM).o(i - iOo, i2 != 2 ? i2 : 0, z);
        if (iO != -1) {
            return iOo + iO;
        }
        int iO2 = o(iM, z);
        while (iO2 != -1 && n(iO2).o()) {
            iO2 = o(iO2, z);
        }
        if (iO2 != -1) {
            return oo(iO2) + n(iO2).m(z);
        }
        if (i2 == 2) {
            return m(z);
        }
        return -1;
    }

    public abstract int o0(int i);

    public abstract Object om(int i);

    public abstract int oo(int i);

    @Override // com.thinkup.basead.exoplayer.onn
    public final int m(boolean z) {
        if (this.m == 0) {
            return -1;
        }
        if (this.o0) {
            z = false;
        }
        int iN = z ? this.n.n() : 0;
        while (n(iN).o()) {
            iN = o(iN, z);
            if (iN == -1) {
                return -1;
            }
        }
        return oo(iN) + n(iN).m(z);
    }

    @Override // com.thinkup.basead.exoplayer.onn
    public final int o(boolean z) {
        int i = this.m;
        if (i == 0) {
            return -1;
        }
        if (this.o0) {
            z = false;
        }
        int iM = z ? this.n.m() : i - 1;
        while (n(iM).o()) {
            iM = m(iM, z);
            if (iM == -1) {
                return -1;
            }
        }
        return oo(iM) + n(iM).o(z);
    }

    private int m(int i, boolean z) {
        if (z) {
            return this.n.m(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    @Override // com.thinkup.basead.exoplayer.onn
    public final onn.m o(int i, onn.m mVar, boolean z, long j) {
        int iM = m(i);
        int iOo = oo(iM);
        int iO0 = o0(iM);
        n(iM).o(i - iOo, mVar, z, j);
        mVar.om += iO0;
        mVar.on += iO0;
        return mVar;
    }

    @Override // com.thinkup.basead.exoplayer.onn
    public final onn.o o(int i, onn.o oVar, boolean z) {
        int iO = o(i);
        int iOo = oo(iO);
        n(iO).o(i - o0(iO), oVar, z);
        oVar.n += iOo;
        if (z) {
            oVar.m = Pair.create(om(iO), oVar.m);
        }
        return oVar;
    }

    @Override // com.thinkup.basead.exoplayer.onn
    public final int o(Object obj) {
        int iO;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iM = m(obj2);
        if (iM == -1 || (iO = n(iM).o(obj3)) == -1) {
            return -1;
        }
        return o0(iM) + iO;
    }

    private int o(int i, boolean z) {
        if (z) {
            return this.n.o(i);
        }
        if (i < this.m - 1) {
            return i + 1;
        }
        return -1;
    }
}
