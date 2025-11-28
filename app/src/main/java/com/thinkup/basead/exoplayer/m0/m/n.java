package com.thinkup.basead.exoplayer.m0.m;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mm.mn;
import com.thinkup.basead.exoplayer.mm.oo0;
import com.thinkup.basead.exoplayer.no;

/* loaded from: classes7.dex */
public abstract class n implements oo0.n {
    public final mn m;
    public final long m0;
    protected final com.thinkup.basead.exoplayer.mm.m0 mo;
    public final int n = 1;
    public final no o0;

    @Nullable
    public final Object om;
    public final long on;
    public final int oo;

    public n(com.thinkup.basead.exoplayer.mm.m0 m0Var, mn mnVar, no noVar, int i, @Nullable Object obj, long j, long j2) {
        this.mo = (com.thinkup.basead.exoplayer.mm.m0) com.thinkup.basead.exoplayer.mn.o.o(m0Var);
        this.m = (mn) com.thinkup.basead.exoplayer.mn.o.o(mnVar);
        this.o0 = noVar;
        this.oo = i;
        this.om = obj;
        this.on = j;
        this.m0 = j2;
    }

    private long n() {
        return this.m0 - this.on;
    }

    public abstract long o0();
}
