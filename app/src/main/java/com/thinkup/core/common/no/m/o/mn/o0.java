package com.thinkup.core.common.no.m.o.mn;

import android.support.v4.media.session.PlaybackStateCompat;
import com.thinkup.core.common.no.n.n;
import com.thinkup.core.common.no.n.om;
import com.thinkup.core.common.no.n.om0;
import com.thinkup.core.common.no.n.oom;
import java.io.IOException;
import java.util.Random;

/* loaded from: classes7.dex */
final class o0 {
    final Random m;
    boolean m0;
    private final n.o mm;
    private final byte[] mo;
    final com.thinkup.core.common.no.n.o0 n;
    final boolean o;
    final com.thinkup.core.common.no.n.n o0;
    final com.thinkup.core.common.no.n.n om = new com.thinkup.core.common.no.n.n();
    final o on = new o();
    boolean oo;

    public o0(boolean z, com.thinkup.core.common.no.n.o0 o0Var, Random random) {
        if (o0Var == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.o = z;
        this.n = o0Var;
        this.o0 = o0Var.n();
        this.m = random;
        this.mo = z ? new byte[4] : null;
        this.mm = z ? new n.o() : null;
    }

    public final void m(om omVar) throws IOException {
        m(10, omVar);
    }

    public final void o(om omVar) throws IOException {
        m(9, omVar);
    }

    private void m(int i, om omVar) throws IOException {
        if (this.oo) {
            throw new IOException("closed");
        }
        int iMm = omVar.mm();
        if (iMm > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.o0.n0(i | 128);
        if (this.o) {
            this.o0.n0(iMm | 128);
            this.m.nextBytes(this.mo);
            this.o0.o0(this.mo);
            if (iMm > 0) {
                long jM = this.o0.m();
                this.o0.o0(omVar);
                this.o0.o(this.mm);
                this.mm.o(jM);
                m.o(this.mm, this.mo);
                this.mm.close();
            }
        } else {
            this.o0.n0(iMm);
            this.o0.o0(omVar);
        }
        this.n.flush();
    }

    public final void o(int i, om omVar) {
        om omVarOo0 = om.m;
        if (i != 0 || omVar != null) {
            if (i != 0) {
                m.m(i);
            }
            com.thinkup.core.common.no.n.n nVar = new com.thinkup.core.common.no.n.n();
            nVar.mn(i);
            if (omVar != null) {
                nVar.o0(omVar);
            }
            omVarOo0 = nVar.oo0();
        }
        try {
            m(8, omVarOo0);
        } finally {
            this.oo = true;
        }
    }

    public final class o implements oom {
        long m;
        boolean n;
        int o;
        boolean o0;

        public o() {
        }

        @Override // com.thinkup.core.common.no.n.oom, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.o0) {
                throw new IOException("closed");
            }
            o0 o0Var = o0.this;
            o0Var.o(this.o, o0Var.om.m(), this.n, true);
            this.o0 = true;
            o0.this.m0 = false;
        }

        @Override // com.thinkup.core.common.no.n.oom, java.io.Flushable
        public final void flush() throws IOException {
            if (this.o0) {
                throw new IOException("closed");
            }
            o0 o0Var = o0.this;
            o0Var.o(this.o, o0Var.om.m(), this.n, false);
            this.n = false;
        }

        @Override // com.thinkup.core.common.no.n.oom
        public final void o(com.thinkup.core.common.no.n.n nVar, long j) throws IOException {
            if (this.o0) {
                throw new IOException("closed");
            }
            o0.this.om.o(nVar, j);
            boolean z = this.n && this.m != -1 && o0.this.om.m() > this.m - PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            long jMm = o0.this.om.mm();
            if (jMm <= 0 || z) {
                return;
            }
            o0.this.o(this.o, jMm, this.n, false);
            this.n = false;
        }

        @Override // com.thinkup.core.common.no.n.oom
        public final om0 o() {
            return o0.this.n.o();
        }
    }

    private oom o(int i, long j) {
        if (!this.m0) {
            this.m0 = true;
            o oVar = this.on;
            oVar.o = i;
            oVar.m = j;
            oVar.n = true;
            oVar.o0 = false;
            return oVar;
        }
        throw new IllegalStateException("Another message writer is active. Did you call close()?");
    }

    public final void o(int i, long j, boolean z, boolean z2) throws IOException {
        if (!this.oo) {
            if (!z) {
                i = 0;
            }
            if (z2) {
                i |= 128;
            }
            this.o0.n0(i);
            int i2 = this.o ? 128 : 0;
            if (j <= 125) {
                this.o0.n0(((int) j) | i2);
            } else if (j <= 65535) {
                this.o0.n0(i2 | 126);
                this.o0.mn((int) j);
            } else {
                this.o0.n0(i2 | 127);
                this.o0.o0o(j);
            }
            if (this.o) {
                this.m.nextBytes(this.mo);
                this.o0.o0(this.mo);
                if (j > 0) {
                    long jM = this.o0.m();
                    this.o0.o(this.om, j);
                    this.o0.o(this.mm);
                    this.mm.o(jM);
                    m.o(this.mm, this.mo);
                    this.mm.close();
                }
            } else {
                this.o0.o(this.om, j);
            }
            this.n.om();
            return;
        }
        throw new IOException("closed");
    }
}
