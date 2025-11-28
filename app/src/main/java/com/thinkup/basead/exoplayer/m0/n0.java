package com.thinkup.basead.exoplayer.m0;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o0m;
import com.thinkup.basead.exoplayer.m0.o0n;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class n0 implements o0m, o0m.o {
    public final o0n.o m;
    private boolean m0;
    private long mo = -9223372036854775807L;
    private final com.thinkup.basead.exoplayer.mm.m n;
    public final o0n o;
    private o0m o0;
    private long om;

    @Nullable
    private o on;
    private o0m.o oo;

    public interface o {
        void o(o0n.o oVar, IOException iOException);
    }

    public n0(o0n o0nVar, o0n.o oVar, com.thinkup.basead.exoplayer.mm.m mVar) {
        this.m = oVar;
        this.n = mVar;
        this.o = o0nVar;
    }

    private void m0() {
        this.oo.o((o0m.o) this);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final void a_(long j) {
        this.o0.a_(j);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final m00 m() {
        return this.o0.m();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long n() {
        return this.o0.n();
    }

    public final void o(o oVar) {
        this.on = oVar;
    }

    public final void o0(long j) {
        if (this.om != 0 || j == 0) {
            return;
        }
        this.mo = j;
        this.om = j;
    }

    public final void om() {
        o0m o0mVarO = this.o.o(this.m, this.n);
        this.o0 = o0mVarO;
        if (this.oo != null) {
            o0mVarO.o(this, this.om);
        }
    }

    public final void on() {
        o0m o0mVar = this.o0;
        if (o0mVar != null) {
            this.o.o(o0mVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final long oo() {
        return this.o0.oo();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long m(long j) {
        return this.o0.m(j);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final boolean n(long j) {
        o0m o0mVar = this.o0;
        return o0mVar != null && o0mVar.n(j);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o(o0m.o oVar, long j) {
        this.oo = oVar;
        this.om = j;
        o0m o0mVar = this.o0;
        if (o0mVar != null) {
            o0mVar.o(this, j);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final long o0() {
        return this.o0.o0();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o() throws IOException {
        try {
            o0m o0mVar = this.o0;
            if (o0mVar != null) {
                o0mVar.o();
            } else {
                this.o.m();
            }
        } catch (IOException e) {
            o oVar = this.on;
            if (oVar != null) {
                if (this.m0) {
                    return;
                }
                this.m0 = true;
                oVar.o(this.m, e);
                return;
            }
            throw e;
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long o(com.thinkup.basead.exoplayer.mo.om[] omVarArr, boolean[] zArr, omo[] omoVarArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.mo;
        if (j3 == -9223372036854775807L || j != 0) {
            j2 = j;
        } else {
            this.mo = -9223372036854775807L;
            j2 = j3;
        }
        return this.o0.o(omVarArr, zArr, omoVarArr, zArr2, j2);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o(long j, boolean z) {
        this.o0.o(j, z);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long o(long j, com.thinkup.basead.exoplayer.ono onoVar) {
        return this.o0.o(j, onoVar);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m.o
    public final void o(o0m o0mVar) {
        this.oo.o((o0m) this);
    }

    @Override // com.thinkup.basead.exoplayer.m0.omm.o
    public final /* bridge */ /* synthetic */ void o(omm ommVar) {
        this.oo.o((o0m.o) this);
    }
}
