package com.thinkup.basead.exoplayer.mm;

import android.net.Uri;
import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public final class oon implements m0 {
    private final com.thinkup.basead.exoplayer.mn.oom m;
    private final int n;
    private final m0 o;

    public oon(m0 m0Var, com.thinkup.basead.exoplayer.mn.oom oomVar, int i) {
        this.o = (m0) com.thinkup.basead.exoplayer.mn.o.o(m0Var);
        this.m = (com.thinkup.basead.exoplayer.mn.oom) com.thinkup.basead.exoplayer.mn.o.o(oomVar);
        this.n = i;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final void m() {
        this.o.m();
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final long o(mn mnVar) {
        this.m.o(this.n);
        return this.o.o(mnVar);
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final int o(byte[] bArr, int i, int i2) {
        this.m.o(this.n);
        return this.o.o(bArr, i, i2);
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    @Nullable
    public final Uri o() {
        return this.o.o();
    }
}
