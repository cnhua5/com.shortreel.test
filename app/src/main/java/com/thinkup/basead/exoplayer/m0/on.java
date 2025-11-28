package com.thinkup.basead.exoplayer.m0;

/* loaded from: classes7.dex */
public final class on implements omm {
    protected final omm[] o;

    public on(omm[] ommVarArr) {
        this.o = ommVarArr;
    }

    @Override // com.thinkup.basead.exoplayer.m0.omm
    public final void a_(long j) {
        for (omm ommVar : this.o) {
            ommVar.a_(j);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.omm
    public final boolean n(long j) {
        boolean zN;
        boolean z = false;
        do {
            long jOo = oo();
            if (jOo == Long.MIN_VALUE) {
                return z;
            }
            zN = false;
            for (omm ommVar : this.o) {
                long jOo2 = ommVar.oo();
                boolean z2 = jOo2 != Long.MIN_VALUE && jOo2 <= j;
                if (jOo2 == jOo || z2) {
                    zN |= ommVar.n(j);
                }
            }
            z |= zN;
        } while (zN);
        return z;
    }

    @Override // com.thinkup.basead.exoplayer.m0.omm
    public final long o0() {
        long jMin = Long.MAX_VALUE;
        for (omm ommVar : this.o) {
            long jO0 = ommVar.o0();
            if (jO0 != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jO0);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.thinkup.basead.exoplayer.m0.omm
    public final long oo() {
        long jMin = Long.MAX_VALUE;
        for (omm ommVar : this.o) {
            long jOo = ommVar.oo();
            if (jOo != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jOo);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }
}
