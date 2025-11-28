package com.thinkup.basead.exoplayer.mn;

/* loaded from: classes7.dex */
public final class omm implements nm {
    private boolean m;
    private long n;
    private final n o;
    private long o0;
    private com.thinkup.basead.exoplayer.oom oo = com.thinkup.basead.exoplayer.oom.o;

    public omm(n nVar) {
        this.o = nVar;
    }

    public final void m() {
        if (this.m) {
            o(o0());
            this.m = false;
        }
    }

    public final void o() {
        if (this.m) {
            return;
        }
        this.o0 = this.o.o();
        this.m = true;
    }

    @Override // com.thinkup.basead.exoplayer.mn.nm
    public final long o0() {
        long j = this.n;
        if (!this.m) {
            return j;
        }
        long jO = this.o.o() - this.o0;
        com.thinkup.basead.exoplayer.oom oomVar = this.oo;
        return j + (oomVar.m == 1.0f ? com.thinkup.basead.exoplayer.m.m(jO) : oomVar.o(jO));
    }

    @Override // com.thinkup.basead.exoplayer.mn.nm
    public final com.thinkup.basead.exoplayer.oom oo() {
        return this.oo;
    }

    public final void o(long j) {
        this.n = j;
        if (this.m) {
            this.o0 = this.o.o();
        }
    }

    @Override // com.thinkup.basead.exoplayer.mn.nm
    public final com.thinkup.basead.exoplayer.oom o(com.thinkup.basead.exoplayer.oom oomVar) {
        if (this.m) {
            o(o0());
        }
        this.oo = oomVar;
        return oomVar;
    }
}
