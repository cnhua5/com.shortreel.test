package com.thinkup.basead.exoplayer.oo.o;

import com.thinkup.basead.exoplayer.mn.m00;

/* loaded from: classes7.dex */
final class no {
    public final int m;
    public final long m0;
    public final long[] n;
    public final mm o;
    public final int[] o0;
    public final long[] om;
    public final int[] on;
    public final int oo;

    public no(mm mmVar, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        com.thinkup.basead.exoplayer.mn.o.o(iArr.length == jArr2.length);
        com.thinkup.basead.exoplayer.mn.o.o(jArr.length == jArr2.length);
        com.thinkup.basead.exoplayer.mn.o.o(iArr2.length == jArr2.length);
        this.o = mmVar;
        this.n = jArr;
        this.o0 = iArr;
        this.oo = i;
        this.om = jArr2;
        this.on = iArr2;
        this.m0 = j;
        this.m = jArr.length;
    }

    public final int m(long j) {
        for (int iO = m00.o(this.om, j, true, false); iO < this.om.length; iO++) {
            if ((this.on[iO] & 1) != 0) {
                return iO;
            }
        }
        return -1;
    }

    public final int o(long j) {
        for (int iO = m00.o(this.om, j, false); iO >= 0; iO--) {
            if ((this.on[iO] & 1) != 0) {
                return iO;
            }
        }
        return -1;
    }
}
