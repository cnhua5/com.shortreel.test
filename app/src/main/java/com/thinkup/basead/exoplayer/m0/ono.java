package com.thinkup.basead.exoplayer.m0;

import com.thinkup.basead.exoplayer.m0.o0m;
import com.thinkup.basead.exoplayer.m0.oo0;
import com.thinkup.basead.exoplayer.mm.m0;
import com.thinkup.basead.exoplayer.mm.oo0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes7.dex */
final class ono implements o0m, oo0.o<m> {
    private static final int mo = 1024;
    final com.thinkup.basead.exoplayer.no m;
    int m0;
    private final com.thinkup.basead.exoplayer.mm.mn mm;
    private final m0.o mn;
    final boolean n;
    private final int n0;
    private final m00 nm;
    private final oo0.o no;
    boolean o0;
    private final long o00;
    private int o0o;
    boolean om;
    byte[] on;
    boolean oo;
    private final ArrayList<o> nn = new ArrayList<>();
    final com.thinkup.basead.exoplayer.mm.oo0 o = new com.thinkup.basead.exoplayer.mm.oo0("Loader:SingleSampleMediaPeriod");

    public static final class m implements oo0.n {
        private final com.thinkup.basead.exoplayer.mm.m0 m;
        private int n;
        public final com.thinkup.basead.exoplayer.mm.mn o;
        private byte[] o0;

        public m(com.thinkup.basead.exoplayer.mm.mn mnVar, com.thinkup.basead.exoplayer.mm.m0 m0Var) {
            this.o = mnVar;
            this.m = m0Var;
        }

        @Override // com.thinkup.basead.exoplayer.mm.oo0.n
        public final void o() {
        }

        @Override // com.thinkup.basead.exoplayer.mm.oo0.n
        public final void m() {
            int iO = 0;
            this.n = 0;
            try {
                this.m.o(this.o);
                while (iO != -1) {
                    int i = this.n + iO;
                    this.n = i;
                    byte[] bArr = this.o0;
                    if (bArr == null) {
                        this.o0 = new byte[1024];
                    } else if (i == bArr.length) {
                        this.o0 = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    com.thinkup.basead.exoplayer.mm.m0 m0Var = this.m;
                    byte[] bArr2 = this.o0;
                    int i2 = this.n;
                    iO = m0Var.o(bArr2, i2, bArr2.length - i2);
                }
                com.thinkup.basead.exoplayer.mn.m00.o(this.m);
            } catch (Throwable th) {
                com.thinkup.basead.exoplayer.mn.m00.o(this.m);
                throw th;
            }
        }
    }

    public final class o implements omo {
        private static final int m = 0;
        private static final int n = 1;
        private static final int o0 = 2;
        private boolean om;
        private int oo;

        private o() {
        }

        private void o0() {
            if (this.om) {
                return;
            }
            ono.this.no.o(com.thinkup.basead.exoplayer.mn.nn.o0(ono.this.m.m0), ono.this.m, 0, (Object) null, 0L);
            this.om = true;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final boolean m() {
            return ono.this.oo;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final void n() throws IOException {
            ono onoVar = ono.this;
            if (onoVar.n) {
                return;
            }
            onoVar.o.n();
        }

        public final void o() {
            if (this.oo == 2) {
                this.oo = 1;
            }
        }

        public /* synthetic */ o(ono onoVar, byte b) {
            this();
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final int o(com.thinkup.basead.exoplayer.nm nmVar, com.thinkup.basead.exoplayer.n.oo ooVar, boolean z) {
            int i = this.oo;
            if (i == 2) {
                ooVar.m(4);
                return -4;
            }
            if (!z && i != 0) {
                ono onoVar = ono.this;
                if (!onoVar.oo) {
                    return -3;
                }
                if (onoVar.om) {
                    ooVar.om = 0L;
                    ooVar.m(1);
                    ooVar.o0(ono.this.m0);
                    ByteBuffer byteBuffer = ooVar.oo;
                    ono onoVar2 = ono.this;
                    byteBuffer.put(onoVar2.on, 0, onoVar2.m0);
                    o0();
                } else {
                    ooVar.m(4);
                }
                this.oo = 2;
                return -4;
            }
            nmVar.o = ono.this.m;
            this.oo = 1;
            return -5;
        }

        @Override // com.thinkup.basead.exoplayer.m0.omo
        public final int o(long j) {
            if (j <= 0 || this.oo == 2) {
                return 0;
            }
            this.oo = 2;
            o0();
            return 1;
        }
    }

    public ono(com.thinkup.basead.exoplayer.mm.mn mnVar, m0.o oVar, com.thinkup.basead.exoplayer.no noVar, long j, int i, oo0.o oVar2, boolean z) {
        this.mm = mnVar;
        this.mn = oVar;
        this.m = noVar;
        this.o00 = j;
        this.n0 = i;
        this.no = oVar2;
        this.n = z;
        this.nm = new m00(new onn(noVar));
        oVar2.o();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final void a_(long j) {
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final m00 m() {
        return this.nm;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final boolean n(long j) {
        if (this.oo || this.o.o()) {
            return false;
        }
        this.no.o(this.mm, 1, -1, this.m, 0, null, 0L, this.o00, this.o.o(new m(this.mm, this.mn.o()), this, this.n0));
        return true;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long o(long j, com.thinkup.basead.exoplayer.ono onoVar) {
        return j;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final long o0() {
        return this.oo ? Long.MIN_VALUE : 0L;
    }

    public final void om() {
        this.o.o((oo0.o0) null);
        this.no.m();
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m, com.thinkup.basead.exoplayer.m0.omm
    public final long oo() {
        return (this.oo || this.o.o()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long m(long j) {
        for (int i = 0; i < this.nn.size(); i++) {
            this.nn.get(i).o();
        }
        return j;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o() {
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o(long j, boolean z) {
    }

    private void m(m mVar, long j, long j2) {
        this.no.m(mVar.o, 1, -1, null, 0, null, 0L, this.o00, j, j2, mVar.n);
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.o
    public final /* bridge */ /* synthetic */ int o(oo0.n nVar, long j, long j2, IOException iOException) {
        m mVar = (m) nVar;
        int i = this.o0o + 1;
        this.o0o = i;
        boolean z = this.n && i >= this.n0;
        this.no.o(mVar.o, 1, -1, this.m, 0, null, 0L, this.o00, j, j2, mVar.n, iOException, z);
        if (!z) {
            return 0;
        }
        this.oo = true;
        return 2;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long n() {
        if (this.o0) {
            return -9223372036854775807L;
        }
        this.no.n();
        this.o0 = true;
        return -9223372036854775807L;
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.o
    public final /* synthetic */ void o(oo0.n nVar, long j, long j2) {
        m mVar = (m) nVar;
        this.no.o(mVar.o, 1, -1, this.m, 0, null, 0L, this.o00, j, j2, mVar.n);
        this.m0 = mVar.n;
        this.on = mVar.o0;
        this.oo = true;
        this.om = true;
    }

    @Override // com.thinkup.basead.exoplayer.mm.oo0.o
    public final /* synthetic */ void o(oo0.n nVar, long j, long j2, boolean z) {
        this.no.m(((m) nVar).o, 1, -1, null, 0, null, 0L, this.o00, j, j2, r1.n);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final void o(o0m.o oVar, long j) {
        oVar.o((o0m) this);
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0m
    public final long o(com.thinkup.basead.exoplayer.mo.om[] omVarArr, boolean[] zArr, omo[] omoVarArr, boolean[] zArr2, long j) {
        byte b = 0;
        for (int i = 0; i < omVarArr.length; i++) {
            omo omoVar = omoVarArr[i];
            if (omoVar != null && (omVarArr[i] == null || !zArr[i])) {
                this.nn.remove(omoVar);
                omoVarArr[i] = null;
            }
            if (omoVarArr[i] == null && omVarArr[i] != null) {
                o oVar = new o(this, b);
                this.nn.add(oVar);
                omoVarArr[i] = oVar;
                zArr2[i] = true;
            }
        }
        return j;
    }

    private void o(m mVar, long j, long j2) {
        this.no.o(mVar.o, 1, -1, this.m, 0, null, 0L, this.o00, j, j2, mVar.n);
        this.m0 = mVar.n;
        this.on = mVar.o0;
        this.oo = true;
        this.om = true;
    }

    private int o(m mVar, long j, long j2, IOException iOException) {
        int i = this.o0o + 1;
        this.o0o = i;
        boolean z = this.n && i >= this.n0;
        this.no.o(mVar.o, 1, -1, this.m, 0, null, 0L, this.o00, j, j2, mVar.n, iOException, z);
        if (!z) {
            return 0;
        }
        this.oo = true;
        return 2;
    }
}
