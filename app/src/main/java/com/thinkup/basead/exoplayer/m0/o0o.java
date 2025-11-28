package com.thinkup.basead.exoplayer.m0;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.m0.omn;

/* loaded from: classes7.dex */
public final class o0o extends om<Void> {
    private final int m;
    private int n;
    private final o0n o;

    public static final class m extends com.thinkup.basead.exoplayer.m0.o {
        private final com.thinkup.basead.exoplayer.onn m;
        private final int n;
        private final int o0;
        private final int oo;

        public m(com.thinkup.basead.exoplayer.onn onnVar, int i) {
            super(false, new omn.m(i));
            this.m = onnVar;
            int iN = onnVar.n();
            this.n = iN;
            this.o0 = onnVar.m();
            this.oo = i;
            if (iN > 0) {
                com.thinkup.basead.exoplayer.mn.o.m(i <= Integer.MAX_VALUE / iN, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final int m() {
            return this.o0 * this.oo;
        }

        @Override // com.thinkup.basead.exoplayer.onn
        public final int n() {
            return this.n * this.oo;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final int o(int i) {
            return i / this.n;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final int o0(int i) {
            return i * this.n;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final Object om(int i) {
            return Integer.valueOf(i);
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final int oo(int i) {
            return i * this.o0;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final int m(int i) {
            return i / this.o0;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final com.thinkup.basead.exoplayer.onn n(int i) {
            return this.m;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o
        public final int m(Object obj) {
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return -1;
        }
    }

    public static final class o extends o00 {
        public o(com.thinkup.basead.exoplayer.onn onnVar) {
            super(onnVar);
        }

        @Override // com.thinkup.basead.exoplayer.m0.o00, com.thinkup.basead.exoplayer.onn
        public final int m(int i, int i2, boolean z) {
            int iM = this.m.m(i, i2, z);
            return iM == -1 ? o(z) : iM;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o00, com.thinkup.basead.exoplayer.onn
        public final int o(int i, int i2, boolean z) {
            int iO = this.m.o(i, i2, z);
            return iO == -1 ? m(z) : iO;
        }
    }

    private o0o(o0n o0nVar) {
        this(o0nVar, (byte) 0);
    }

    private void m(com.thinkup.basead.exoplayer.onn onnVar, @Nullable Object obj) {
        this.n = onnVar.n();
        o(this.m != Integer.MAX_VALUE ? new m(onnVar, this.m) : new o(onnVar), obj);
    }

    @Override // com.thinkup.basead.exoplayer.m0.om, com.thinkup.basead.exoplayer.m0.n
    public final void o(com.thinkup.basead.exoplayer.m0 m0Var, boolean z) {
        super.o(m0Var, z);
        o((o0o) null, this.o);
    }

    private o0o(o0n o0nVar, byte b) {
        com.thinkup.basead.exoplayer.mn.o.o(true);
        this.o = o0nVar;
        this.m = Integer.MAX_VALUE;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final o0m o(o0n.o oVar, com.thinkup.basead.exoplayer.mm.m mVar) {
        if (this.m != Integer.MAX_VALUE) {
            return this.o.o(oVar.o(oVar.o % this.n), mVar);
        }
        return this.o.o(oVar, mVar);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void o(o0m o0mVar) {
        this.o.o(o0mVar);
    }

    @Override // com.thinkup.basead.exoplayer.m0.om, com.thinkup.basead.exoplayer.m0.n
    public final void o() {
        super.o();
        this.n = 0;
    }

    @Override // com.thinkup.basead.exoplayer.m0.om
    public final /* synthetic */ void o(Void r1, o0n o0nVar, com.thinkup.basead.exoplayer.onn onnVar, @Nullable Object obj) {
        com.thinkup.basead.exoplayer.onn oVar;
        this.n = onnVar.n();
        if (this.m != Integer.MAX_VALUE) {
            oVar = new m(onnVar, this.m);
        } else {
            oVar = new o(onnVar);
        }
        o(oVar, obj);
    }
}
