package com.thinkup.basead.exoplayer.m0.m;

import android.util.SparseArray;
import com.thinkup.basead.exoplayer.mn.o0n;
import com.thinkup.basead.exoplayer.no;
import com.thinkup.basead.exoplayer.oo.mn;
import com.thinkup.basead.exoplayer.oo.no;

/* loaded from: classes7.dex */
public final class o0 implements com.thinkup.basead.exoplayer.oo.on {
    private final int m;
    private no[] m0;
    private final no n;
    public final com.thinkup.basead.exoplayer.oo.oo o;
    private final SparseArray<o> o0 = new SparseArray<>();
    private m om;
    private mn on;
    private boolean oo;

    public interface m {
        com.thinkup.basead.exoplayer.oo.no o(int i);
    }

    private o0(com.thinkup.basead.exoplayer.oo.oo ooVar, int i, no noVar) {
        this.o = ooVar;
        this.m = i;
        this.n = noVar;
    }

    private mn m() {
        return this.on;
    }

    private no[] n() {
        return this.m0;
    }

    @Override // com.thinkup.basead.exoplayer.oo.on
    public final void c_() {
        no[] noVarArr = new no[this.o0.size()];
        for (int i = 0; i < this.o0.size(); i++) {
            noVarArr[i] = this.o0.valueAt(i).o;
        }
        this.m0 = noVarArr;
    }

    public final void o(m mVar, long j) {
        this.om = mVar;
        if (!this.oo) {
            this.o.o(this);
            if (j != -9223372036854775807L) {
                this.o.o(0L, j);
            }
            this.oo = true;
            return;
        }
        com.thinkup.basead.exoplayer.oo.oo ooVar = this.o;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        ooVar.o(0L, j);
        for (int i = 0; i < this.o0.size(); i++) {
            this.o0.valueAt(i).o(mVar);
        }
    }

    public static final class o implements com.thinkup.basead.exoplayer.oo.no {
        private final int m;
        private final int n;
        public no o;
        private final no o0;
        private com.thinkup.basead.exoplayer.oo.no oo;

        public o(int i, int i2, no noVar) {
            this.m = i;
            this.n = i2;
            this.o0 = noVar;
        }

        public final void o(m mVar) {
            if (mVar == null) {
                this.oo = new com.thinkup.basead.exoplayer.oo.o0();
                return;
            }
            com.thinkup.basead.exoplayer.oo.no noVarO = mVar.o(this.n);
            this.oo = noVarO;
            no noVar = this.o;
            if (noVar != null) {
                noVarO.o(noVar);
            }
        }

        @Override // com.thinkup.basead.exoplayer.oo.no
        public final void o(no noVar) {
            no noVar2 = this.o0;
            if (noVar2 != null) {
                noVar = noVar.o(noVar2);
            }
            this.o = noVar;
            this.oo.o(noVar);
        }

        @Override // com.thinkup.basead.exoplayer.oo.no
        public final int o(com.thinkup.basead.exoplayer.oo.om omVar, int i, boolean z) {
            return this.oo.o(omVar, i, z);
        }

        @Override // com.thinkup.basead.exoplayer.oo.no
        public final void o(o0n o0nVar, int i) {
            this.oo.o(o0nVar, i);
        }

        @Override // com.thinkup.basead.exoplayer.oo.no
        public final void o(long j, int i, int i2, int i3, no.o oVar) {
            this.oo.o(j, i, i2, i3, oVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oo.on
    public final com.thinkup.basead.exoplayer.oo.no o(int i, int i2) {
        o oVar = this.o0.get(i);
        if (oVar == null) {
            com.thinkup.basead.exoplayer.mn.o.m(this.m0 == null);
            oVar = new o(i, i2, i2 == this.m ? this.n : null);
            oVar.o(this.om);
            this.o0.put(i, oVar);
        }
        return oVar;
    }

    @Override // com.thinkup.basead.exoplayer.oo.on
    public final void o(mn mnVar) {
        this.on = mnVar;
    }
}
