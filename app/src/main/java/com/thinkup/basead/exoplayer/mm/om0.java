package com.thinkup.basead.exoplayer.mm;

import com.thinkup.basead.exoplayer.mm.m0;

/* loaded from: classes7.dex */
public final class om0 implements m0.o {
    private final com.thinkup.basead.exoplayer.mn.oom m;
    private final int n;
    private final m0.o o;

    private om0(m0.o oVar, com.thinkup.basead.exoplayer.mn.oom oomVar, int i) {
        this.o = oVar;
        this.m = oomVar;
        this.n = i;
    }

    private oon m() {
        return new oon(this.o.o(), this.m, this.n);
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0.o
    public final /* synthetic */ m0 o() {
        return new oon(this.o.o(), this.m, this.n);
    }
}
