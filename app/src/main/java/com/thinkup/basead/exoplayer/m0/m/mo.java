package com.thinkup.basead.exoplayer.m0.m;

import com.thinkup.basead.exoplayer.mm.mn;
import com.thinkup.basead.exoplayer.no;

/* loaded from: classes7.dex */
public abstract class mo extends n {
    public final long mm;

    public mo(com.thinkup.basead.exoplayer.mm.m0 m0Var, mn mnVar, no noVar, int i, Object obj, long j, long j2, long j3) {
        super(m0Var, mnVar, noVar, i, obj, j, j2);
        com.thinkup.basead.exoplayer.mn.o.o(noVar);
        this.mm = j3;
    }

    public abstract boolean om();

    public long oo() {
        long j = this.mm;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }
}
