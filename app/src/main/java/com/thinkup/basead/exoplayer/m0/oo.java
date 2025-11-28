package com.thinkup.basead.exoplayer.m0;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.onn;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class oo extends om<Void> {
    private final long m;
    private final onn.m m0;
    private o mm;
    private m mn;

    @Nullable
    private Object mo;
    private final long n;
    private long n0;
    private long no;
    private final o0n o;
    private final boolean o0;
    private final boolean om;
    private final ArrayList<o0> on;
    private final boolean oo;

    public static final class m extends IOException {
        public static final int m = 1;
        public static final int n = 2;
        public static final int o = 0;
        public final int o0;

        @Retention(RetentionPolicy.SOURCE)
        public @interface o {
        }

        public m(int i) {
            StringBuilder sb = new StringBuilder("Illegal clipping: ");
            sb.append(i != 0 ? i != 1 ? i != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count");
            super(sb.toString());
            this.o0 = i;
        }

        private static String o(int i) {
            return i != 0 ? i != 1 ? i != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    private oo(o0n o0nVar, long j, long j2) {
        this(o0nVar, j, j2, true, false);
    }

    @Override // com.thinkup.basead.exoplayer.m0.om, com.thinkup.basead.exoplayer.m0.o0n
    public final void m() throws m {
        m mVar = this.mn;
        if (mVar != null) {
            throw mVar;
        }
        super.m();
    }

    @Override // com.thinkup.basead.exoplayer.m0.om, com.thinkup.basead.exoplayer.m0.n
    public final void o(com.thinkup.basead.exoplayer.m0 m0Var, boolean z) {
        super.o(m0Var, z);
        o((oo) null, this.o);
    }

    @Deprecated
    private oo(o0n o0nVar, long j, long j2, boolean z) {
        this(o0nVar, j, j2, z, false);
    }

    private oo(o0n o0nVar, long j) {
        this(o0nVar, 0L, j, true, true);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final o0m o(o0n.o oVar, com.thinkup.basead.exoplayer.mm.m mVar) {
        o0 o0Var = new o0(this.o.o(oVar, mVar), this.o0, this.n0, this.no);
        this.on.add(o0Var);
        return o0Var;
    }

    private oo(o0n o0nVar, long j, long j2, boolean z, boolean z2) {
        com.thinkup.basead.exoplayer.mn.o.o(j >= 0);
        this.o = (o0n) com.thinkup.basead.exoplayer.mn.o.o(o0nVar);
        this.m = j;
        this.n = j2;
        this.o0 = z;
        this.oo = false;
        this.om = z2;
        this.on = new ArrayList<>();
        this.m0 = new onn.m();
    }

    private void m(com.thinkup.basead.exoplayer.onn onnVar, @Nullable Object obj) {
        if (this.mn != null) {
            return;
        }
        this.mo = obj;
        o(onnVar);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void o(o0m o0mVar) {
        com.thinkup.basead.exoplayer.mn.o.m(this.on.remove(o0mVar));
        this.o.o(((o0) o0mVar).o);
        if (!this.on.isEmpty() || this.oo) {
            return;
        }
        o(this.mm.m);
    }

    private long m(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jO = com.thinkup.basead.exoplayer.m.o(this.m);
        long jMax = Math.max(0L, j - jO);
        long j2 = this.n;
        return j2 != Long.MIN_VALUE ? Math.min(com.thinkup.basead.exoplayer.m.o(j2) - jO, jMax) : jMax;
    }

    @Override // com.thinkup.basead.exoplayer.m0.om, com.thinkup.basead.exoplayer.m0.n
    public final void o() {
        super.o();
        this.mn = null;
        this.mm = null;
    }

    private void o(com.thinkup.basead.exoplayer.onn onnVar) {
        long j;
        long j2;
        long j3;
        onnVar.o(0, this.m0, false);
        long j4 = this.m0.mm;
        if (this.mm != null && !this.on.isEmpty() && !this.oo) {
            long j5 = this.n0 - j4;
            j3 = this.n != Long.MIN_VALUE ? this.no - j4 : Long.MIN_VALUE;
            j2 = j5;
        } else {
            long j6 = this.m;
            long j7 = this.n;
            if (this.om) {
                long j8 = this.m0.m0;
                j6 += j8;
                j = j8 + j7;
            } else {
                j = j7;
            }
            this.n0 = j4 + j6;
            this.no = j7 != Long.MIN_VALUE ? j4 + j : Long.MIN_VALUE;
            int size = this.on.size();
            for (int i = 0; i < size; i++) {
                this.on.get(i).o(this.n0, this.no);
            }
            j2 = j6;
            j3 = j;
        }
        try {
            o oVar = new o(onnVar, j2, j3);
            this.mm = oVar;
            o(oVar, this.mo);
        } catch (m e) {
            this.mn = e;
        }
    }

    public static final class o extends o00 {
        private final long n;
        private final long o0;
        private final boolean om;
        private final long oo;

        public o(com.thinkup.basead.exoplayer.onn onnVar, long j, long j2) throws m {
            super(onnVar);
            boolean z = false;
            if (onnVar.n() != 1) {
                throw new m(0);
            }
            onn.m mVarO = onnVar.o(0, new onn.m(), false);
            long jMax = Math.max(0L, j);
            long jMax2 = j2 == Long.MIN_VALUE ? mVarO.mo : Math.max(0L, j2);
            long j3 = mVarO.mo;
            if (j3 != -9223372036854775807L) {
                jMax2 = jMax2 > j3 ? j3 : jMax2;
                if (jMax != 0 && !mVarO.o0) {
                    throw new m(1);
                }
                if (jMax > jMax2) {
                    throw new m(2);
                }
            }
            this.n = jMax;
            this.o0 = jMax2;
            this.oo = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (mVarO.oo && (jMax2 == -9223372036854775807L || (j3 != -9223372036854775807L && jMax2 == j3))) {
                z = true;
            }
            this.om = z;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o00, com.thinkup.basead.exoplayer.onn
        public final onn.m o(int i, onn.m mVar, boolean z, long j) {
            this.m.o(0, mVar, z, 0L);
            long j2 = mVar.mm;
            long j3 = this.n;
            mVar.mm = j2 + j3;
            mVar.mo = this.oo;
            mVar.oo = this.om;
            long j4 = mVar.m0;
            if (j4 != -9223372036854775807L) {
                long jMax = Math.max(j4, j3);
                mVar.m0 = jMax;
                long j5 = this.o0;
                if (j5 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j5);
                }
                mVar.m0 = jMax - this.n;
            }
            long jO = com.thinkup.basead.exoplayer.m.o(this.n);
            long j6 = mVar.m;
            if (j6 != -9223372036854775807L) {
                mVar.m = j6 + jO;
            }
            long j7 = mVar.n;
            if (j7 != -9223372036854775807L) {
                mVar.n = j7 + jO;
            }
            return mVar;
        }

        @Override // com.thinkup.basead.exoplayer.m0.o00, com.thinkup.basead.exoplayer.onn
        public final onn.o o(int i, onn.o oVar, boolean z) {
            this.m.o(0, oVar, z);
            long jM = oVar.m() - this.n;
            long j = this.oo;
            return oVar.o(oVar.o, oVar.m, j != -9223372036854775807L ? j - jM : -9223372036854775807L, jM);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0.om
    public final /* synthetic */ long o(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jO = com.thinkup.basead.exoplayer.m.o(this.m);
        long jMax = Math.max(0L, j - jO);
        long j2 = this.n;
        return j2 != Long.MIN_VALUE ? Math.min(com.thinkup.basead.exoplayer.m.o(j2) - jO, jMax) : jMax;
    }

    @Override // com.thinkup.basead.exoplayer.m0.om
    public final /* bridge */ /* synthetic */ void o(Void r1, o0n o0nVar, com.thinkup.basead.exoplayer.onn onnVar, @Nullable Object obj) {
        if (this.mn == null) {
            this.mo = obj;
            o(onnVar);
        }
    }
}
