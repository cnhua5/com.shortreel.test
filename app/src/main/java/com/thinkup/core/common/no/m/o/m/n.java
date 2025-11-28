package com.thinkup.core.common.no.m.o.m;

import com.thinkup.core.common.no.m.m00;
import com.thinkup.core.common.no.m.m0o;
import com.thinkup.core.common.no.m.o.mn.o;
import com.thinkup.core.common.no.m.o0m;
import com.thinkup.core.common.no.m.onm;
import com.thinkup.core.common.no.m.ooo;
import com.thinkup.core.common.no.n.nm;
import com.thinkup.core.common.no.n.oom;
import com.thinkup.core.common.no.n.oon;
import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes7.dex */
public final class n {
    final com.thinkup.core.common.no.m.oo m;
    final o0m n;
    final mm o;
    final o0 o0;
    private boolean om;
    final com.thinkup.core.common.no.m.o.n.n oo;

    public final class m extends com.thinkup.core.common.no.n.mo {
        private final long m;
        private long n;
        private boolean o0;
        private boolean oo;

        public m(oon oonVar, long j) {
            super(oonVar);
            this.m = j;
            if (j == 0) {
                o(null);
            }
        }

        private IOException o(IOException iOException) {
            if (this.o0) {
                return iOException;
            }
            this.o0 = true;
            return n.this.o(true, false, iOException);
        }

        @Override // com.thinkup.core.common.no.n.mo, com.thinkup.core.common.no.n.oon
        public final long a_(com.thinkup.core.common.no.n.n nVar, long j) throws IOException {
            if (this.oo) {
                throw new IllegalStateException("closed");
            }
            try {
                long jA_ = m().a_(nVar, j);
                if (jA_ == -1) {
                    o(null);
                    return -1L;
                }
                long j2 = this.n + jA_;
                long j3 = this.m;
                if (j3 != -1 && j2 > j3) {
                    throw new ProtocolException("expected " + this.m + " bytes but received " + j2);
                }
                this.n = j2;
                if (j2 == j3) {
                    o(null);
                }
                return jA_;
            } catch (IOException e) {
                throw o(e);
            }
        }

        @Override // com.thinkup.core.common.no.n.mo, com.thinkup.core.common.no.n.oon, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.oo) {
                return;
            }
            this.oo = true;
            try {
                super.close();
                o(null);
            } catch (IOException e) {
                throw o(e);
            }
        }
    }

    public n(mm mmVar, com.thinkup.core.common.no.m.oo ooVar, o0m o0mVar, o0 o0Var, com.thinkup.core.common.no.m.o.n.n nVar) {
        this.o = mmVar;
        this.m = ooVar;
        this.n = o0mVar;
        this.o0 = o0Var;
        this.oo = nVar;
    }

    private static void mn() {
    }

    private static void n0() {
    }

    private void nm() {
        this.oo.oo();
    }

    private void no() {
        this.o.n();
    }

    public final boolean m() {
        return this.om;
    }

    public final void m0() {
        this.oo.o().oo();
    }

    public final void mm() {
        this.o.o(this, true, false, null);
    }

    public final void mo() {
        this.oo.oo();
        this.o.o(this, true, true, null);
    }

    public final void n() throws IOException {
        try {
            this.oo.m();
        } catch (IOException e) {
            o(e);
            throw e;
        }
    }

    public final oo o() {
        return this.oo.o();
    }

    public final void o0() throws IOException {
        try {
            this.oo.n();
        } catch (IOException e) {
            o(e);
            throw e;
        }
    }

    public final o.oo om() {
        this.o.n();
        return this.oo.o().o(this);
    }

    public final void on() {
        o(true, true, null);
    }

    public final ooo oo() {
        return this.oo.o0();
    }

    public final oom m(onm onmVar) {
        this.om = false;
        long jM = onmVar.o0().m();
        return new o(this.oo.o(onmVar, jM), jM);
    }

    public final void o(onm onmVar) throws IOException {
        try {
            this.oo.o(onmVar);
        } catch (IOException e) {
            o(e);
            throw e;
        }
    }

    public final m00.o o(boolean z) throws IOException {
        try {
            m00.o oVarO = this.oo.o(z);
            if (oVarO == null) {
                return oVarO;
            }
            com.thinkup.core.common.no.m.o.o.o.o(oVarO, this);
            return oVarO;
        } catch (IOException e) {
            o(e);
            throw e;
        }
    }

    public final class o extends com.thinkup.core.common.no.n.m0 {
        private boolean m;
        private long n;
        private long o0;
        private boolean oo;

        public o(oom oomVar, long j) {
            super(oomVar);
            this.n = j;
        }

        @Override // com.thinkup.core.common.no.n.m0, com.thinkup.core.common.no.n.oom, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.oo) {
                return;
            }
            this.oo = true;
            long j = this.n;
            if (j != -1 && this.o0 != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                o(null);
            } catch (IOException e) {
                throw o(e);
            }
        }

        @Override // com.thinkup.core.common.no.n.m0, com.thinkup.core.common.no.n.oom, java.io.Flushable
        public final void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e) {
                throw o(e);
            }
        }

        @Override // com.thinkup.core.common.no.n.m0, com.thinkup.core.common.no.n.oom
        public final void o(com.thinkup.core.common.no.n.n nVar, long j) throws IOException {
            if (this.oo) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.n;
            if (j2 == -1 || this.o0 + j <= j2) {
                try {
                    super.o(nVar, j);
                    this.o0 += j;
                    return;
                } catch (IOException e) {
                    throw o(e);
                }
            }
            throw new ProtocolException("expected " + this.n + " bytes but received " + (this.o0 + j));
        }

        private IOException o(IOException iOException) {
            if (this.m) {
                return iOException;
            }
            this.m = true;
            return n.this.o(false, true, iOException);
        }
    }

    public final m0o o(m00 m00Var) throws IOException {
        try {
            String strO = m00Var.o("Content-Type");
            long jO = this.oo.o(m00Var);
            return new com.thinkup.core.common.no.m.o.n.m0(strO, jO, nm.o(new m(this.oo.m(m00Var), jO)));
        } catch (IOException e) {
            o(e);
            throw e;
        }
    }

    private void o(IOException iOException) {
        this.o0.m();
        this.oo.o().o(iOException);
    }

    public final IOException o(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            o(iOException);
        }
        return this.o.o(this, z2, z, iOException);
    }
}
