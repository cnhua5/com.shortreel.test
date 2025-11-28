package com.thinkup.basead.exoplayer;

import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
final class oo implements com.thinkup.basead.exoplayer.mn.nm {
    private final o m;

    @Nullable
    private omo n;
    private final com.thinkup.basead.exoplayer.mn.omm o;

    @Nullable
    private com.thinkup.basead.exoplayer.mn.nm o0;

    public interface o {
        void o(oom oomVar);
    }

    public oo(o oVar, com.thinkup.basead.exoplayer.mn.n nVar) {
        this.m = oVar;
        this.o = new com.thinkup.basead.exoplayer.mn.omm(nVar);
    }

    private void om() {
        this.o.o(this.o0.o0());
        oom oomVarOo = this.o0.oo();
        if (oomVarOo.equals(this.o.oo())) {
            return;
        }
        this.o.o(oomVarOo);
        this.m.o(oomVarOo);
    }

    private boolean on() {
        omo omoVar = this.n;
        if (omoVar == null || omoVar.oom()) {
            return false;
        }
        return this.n.ooo() || !this.n.on();
    }

    public final void m() {
        this.o.m();
    }

    public final long n() {
        if (!on()) {
            return this.o.o0();
        }
        om();
        return this.o0.o0();
    }

    public final void o() {
        this.o.o();
    }

    @Override // com.thinkup.basead.exoplayer.mn.nm
    public final long o0() {
        return on() ? this.o0.o0() : this.o.o0();
    }

    @Override // com.thinkup.basead.exoplayer.mn.nm
    public final oom oo() {
        com.thinkup.basead.exoplayer.mn.nm nmVar = this.o0;
        return nmVar != null ? nmVar.oo() : this.o.oo();
    }

    public final void m(omo omoVar) {
        if (omoVar == this.n) {
            this.o0 = null;
            this.n = null;
        }
    }

    public final void o(long j) {
        this.o.o(j);
    }

    public final void o(omo omoVar) throws on {
        com.thinkup.basead.exoplayer.mn.nm nmVar;
        com.thinkup.basead.exoplayer.mn.nm nmVarN = omoVar.n();
        if (nmVarN == null || nmVarN == (nmVar = this.o0)) {
            return;
        }
        if (nmVar == null) {
            this.o0 = nmVarN;
            this.n = omoVar;
            nmVarN.o(this.o.oo());
            om();
            return;
        }
        throw on.o(new IllegalStateException("Multiple renderer media clocks enabled."));
    }

    @Override // com.thinkup.basead.exoplayer.mn.nm
    public final oom o(oom oomVar) {
        com.thinkup.basead.exoplayer.mn.nm nmVar = this.o0;
        if (nmVar != null) {
            oomVar = nmVar.o(oomVar);
        }
        this.o.o(oomVar);
        this.m.o(oomVar);
        return oomVar;
    }
}
