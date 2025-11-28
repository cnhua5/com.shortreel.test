package com.thinkup.basead.exoplayer.oo;

import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.oo.mn;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class o implements mn {
    public final int[] m;
    public final long[] n;
    public final int o;
    public final long[] o0;
    private final long om;
    public final long[] oo;

    public o(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.m = iArr;
        this.n = jArr;
        this.o0 = jArr2;
        this.oo = jArr3;
        int length = iArr.length;
        this.o = length;
        if (length > 0) {
            this.om = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.om = 0L;
        }
    }

    private int m(long j) {
        return m00.o(this.oo, j, true);
    }

    @Override // com.thinkup.basead.exoplayer.oo.mn
    public final boolean o() {
        return true;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.o + ", sizes=" + Arrays.toString(this.m) + ", offsets=" + Arrays.toString(this.n) + ", timeUs=" + Arrays.toString(this.oo) + ", durationsUs=" + Arrays.toString(this.o0) + ")";
    }

    @Override // com.thinkup.basead.exoplayer.oo.mn
    public final long m() {
        return this.om;
    }

    @Override // com.thinkup.basead.exoplayer.oo.mn
    public final mn.o o(long j) {
        int iO = m00.o(this.oo, j, true);
        n0 n0Var = new n0(this.oo[iO], this.n[iO]);
        if (n0Var.m >= j || iO == this.o - 1) {
            return new mn.o(n0Var);
        }
        int i = iO + 1;
        return new mn.o(n0Var, new n0(this.oo[i], this.n[i]));
    }
}
