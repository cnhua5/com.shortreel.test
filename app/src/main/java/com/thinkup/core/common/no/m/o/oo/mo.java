package com.thinkup.core.common.no.m.o.oo;

import com.thinkup.core.common.no.m.ooo;
import com.thinkup.core.common.no.n.om0;
import com.thinkup.core.common.no.n.oom;
import com.thinkup.core.common.no.n.oon;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* loaded from: classes7.dex */
public final class mo {
    static final /* synthetic */ boolean mm = true;
    long m;
    com.thinkup.core.common.no.m.o.oo.m m0;
    private final Deque<ooo> mn;
    IOException mo;
    final int n;
    private boolean n0;
    private final m no;
    long o = 0;
    final om o0;
    final n om;
    final n on;
    final o oo;

    public final class m implements oon {
        static final /* synthetic */ boolean n = true;
        boolean m;
        private ooo m0;
        boolean o;
        private final long on;
        private final com.thinkup.core.common.no.n.n oo = new com.thinkup.core.common.no.n.n();
        private final com.thinkup.core.common.no.n.n om = new com.thinkup.core.common.no.n.n();

        public m(long j) {
            this.on = j;
        }

        /* JADX WARN: Removed duplicated region for block: B:97:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x0096  */
        @Override // com.thinkup.core.common.no.n.oon
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final long a_(com.thinkup.core.common.no.n.n r12, long r13) throws java.lang.Throwable {
            /*
                r11 = this;
                r0 = 0
                int r2 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
                if (r2 < 0) goto Lac
            L6:
                com.thinkup.core.common.no.m.o.oo.mo r2 = com.thinkup.core.common.no.m.o.oo.mo.this
                monitor-enter(r2)
                com.thinkup.core.common.no.m.o.oo.mo r3 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L83
                com.thinkup.core.common.no.m.o.oo.mo$n r3 = r3.om     // Catch: java.lang.Throwable -> L83
                r3.n()     // Catch: java.lang.Throwable -> L83
                com.thinkup.core.common.no.m.o.oo.mo r3 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.common.no.m.o.oo.m r4 = r3.m0     // Catch: java.lang.Throwable -> L25
                if (r4 == 0) goto L28
                java.io.IOException r3 = r3.mo     // Catch: java.lang.Throwable -> L25
                if (r3 == 0) goto L1b
                goto L29
            L1b:
                com.thinkup.core.common.no.m.o.oo.nm r3 = new com.thinkup.core.common.no.m.o.oo.nm     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.common.no.m.o.oo.mo r4 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.common.no.m.o.oo.m r4 = r4.m0     // Catch: java.lang.Throwable -> L25
                r3.<init>(r4)     // Catch: java.lang.Throwable -> L25
                goto L29
            L25:
                r12 = move-exception
                goto La2
            L28:
                r3 = 0
            L29:
                boolean r4 = r11.o     // Catch: java.lang.Throwable -> L25
                if (r4 != 0) goto L9a
                com.thinkup.core.common.no.n.n r4 = r11.om     // Catch: java.lang.Throwable -> L25
                long r4 = r4.m()     // Catch: java.lang.Throwable -> L25
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                r5 = -1
                if (r4 <= 0) goto L6f
                com.thinkup.core.common.no.n.n r4 = r11.om     // Catch: java.lang.Throwable -> L25
                long r7 = r4.m()     // Catch: java.lang.Throwable -> L25
                long r13 = java.lang.Math.min(r13, r7)     // Catch: java.lang.Throwable -> L25
                long r12 = r4.a_(r12, r13)     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.common.no.m.o.oo.mo r14 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L25
                long r7 = r14.o     // Catch: java.lang.Throwable -> L25
                long r7 = r7 + r12
                r14.o = r7     // Catch: java.lang.Throwable -> L25
                if (r3 != 0) goto L86
                com.thinkup.core.common.no.m.o.oo.om r14 = r14.o0     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.common.no.m.o.oo.no r14 = r14.nn     // Catch: java.lang.Throwable -> L25
                int r14 = r14.oo()     // Catch: java.lang.Throwable -> L25
                int r14 = r14 / 2
                long r9 = (long) r14     // Catch: java.lang.Throwable -> L25
                int r14 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r14 < 0) goto L86
                com.thinkup.core.common.no.m.o.oo.mo r14 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.common.no.m.o.oo.om r4 = r14.o0     // Catch: java.lang.Throwable -> L25
                int r7 = r14.n     // Catch: java.lang.Throwable -> L25
                long r8 = r14.o     // Catch: java.lang.Throwable -> L25
                r4.o(r7, r8)     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.common.no.m.o.oo.mo r14 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L25
                r14.o = r0     // Catch: java.lang.Throwable -> L25
                goto L86
            L6f:
                boolean r4 = r11.m     // Catch: java.lang.Throwable -> L25
                if (r4 != 0) goto L85
                if (r3 != 0) goto L85
                com.thinkup.core.common.no.m.o.oo.mo r3 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L25
                r3.mo()     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.common.no.m.o.oo.mo r3 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L83
                com.thinkup.core.common.no.m.o.oo.mo$n r3 = r3.om     // Catch: java.lang.Throwable -> L83
                r3.m()     // Catch: java.lang.Throwable -> L83
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L83
                goto L6
            L83:
                r12 = move-exception
                goto Laa
            L85:
                r12 = r5
            L86:
                com.thinkup.core.common.no.m.o.oo.mo r14 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L83
                com.thinkup.core.common.no.m.o.oo.mo$n r14 = r14.om     // Catch: java.lang.Throwable -> L83
                r14.m()     // Catch: java.lang.Throwable -> L83
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L83
                int r14 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
                if (r14 == 0) goto L96
                r11.o(r12)
                return r12
            L96:
                if (r3 != 0) goto L99
                return r5
            L99:
                throw r3
            L9a:
                java.io.IOException r12 = new java.io.IOException     // Catch: java.lang.Throwable -> L25
                java.lang.String r13 = "stream closed"
                r12.<init>(r13)     // Catch: java.lang.Throwable -> L25
                throw r12     // Catch: java.lang.Throwable -> L25
            La2:
                com.thinkup.core.common.no.m.o.oo.mo r13 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L83
                com.thinkup.core.common.no.m.o.oo.mo$n r13 = r13.om     // Catch: java.lang.Throwable -> L83
                r13.m()     // Catch: java.lang.Throwable -> L83
                throw r12     // Catch: java.lang.Throwable -> L83
            Laa:
                monitor-exit(r2)
                throw r12
            Lac:
                java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "byteCount < 0: "
                java.lang.String r13 = java.lang.String.valueOf(r13)
                java.lang.String r13 = r0.concat(r13)
                r12.<init>(r13)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.oo.mo.m.a_(com.thinkup.core.common.no.n.n, long):long");
        }

        @Override // com.thinkup.core.common.no.n.oon, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            long jM;
            synchronized (mo.this) {
                this.o = true;
                jM = this.om.m();
                this.om.omm();
                mo.this.notifyAll();
            }
            if (jM > 0) {
                o(jM);
            }
            mo.this.on();
        }

        private void o(long j) {
            if (!n && Thread.holdsLock(mo.this)) {
                throw new AssertionError();
            }
            mo.this.o0.o(j);
        }

        public final void o(com.thinkup.core.common.no.n.oo ooVar, long j) throws EOFException {
            boolean z;
            boolean z2;
            long jM;
            if (!n && Thread.holdsLock(mo.this)) {
                throw new AssertionError();
            }
            while (j > 0) {
                synchronized (mo.this) {
                    z = this.m;
                    z2 = this.om.m() + j > this.on;
                }
                if (z2) {
                    ooVar.mo(j);
                    mo.this.o(com.thinkup.core.common.no.m.o.oo.m.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    ooVar.mo(j);
                    return;
                }
                long jA_ = ooVar.a_(this.oo, j);
                if (jA_ != -1) {
                    j -= jA_;
                    synchronized (mo.this) {
                        try {
                            if (this.o) {
                                jM = this.oo.m();
                                this.oo.omm();
                            } else {
                                boolean z3 = this.om.m() == 0;
                                this.om.o((oon) this.oo);
                                if (z3) {
                                    mo.this.notifyAll();
                                }
                                jM = 0;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (jM > 0) {
                        o(jM);
                    }
                } else {
                    throw new EOFException();
                }
            }
        }

        @Override // com.thinkup.core.common.no.n.oon
        public final om0 o() {
            return mo.this.om;
        }
    }

    public final class o implements oom {
        static final /* synthetic */ boolean n = true;
        private static final long oo = 16384;
        boolean m;
        boolean o;
        private final com.thinkup.core.common.no.n.n om = new com.thinkup.core.common.no.n.n();
        private ooo on;

        public o() {
        }

        @Override // com.thinkup.core.common.no.n.oom, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (!n && Thread.holdsLock(mo.this)) {
                throw new AssertionError();
            }
            synchronized (mo.this) {
                if (this.o) {
                    return;
                }
                if (!mo.this.oo.m) {
                    boolean z = this.om.m() > 0;
                    if (this.on != null) {
                        while (this.om.m() > 0) {
                            o(false);
                        }
                        mo moVar = mo.this;
                        moVar.o0.o(moVar.n, true, com.thinkup.core.common.no.m.o.n.o(this.on));
                    } else if (z) {
                        while (this.om.m() > 0) {
                            o(true);
                        }
                    } else {
                        mo moVar2 = mo.this;
                        moVar2.o0.o(moVar2.n, true, (com.thinkup.core.common.no.n.n) null, 0L);
                    }
                }
                synchronized (mo.this) {
                    this.o = true;
                }
                mo.this.o0.o0m.m();
                mo.this.on();
            }
        }

        @Override // com.thinkup.core.common.no.n.oom, java.io.Flushable
        public final void flush() throws IOException {
            if (!n && Thread.holdsLock(mo.this)) {
                throw new AssertionError();
            }
            synchronized (mo.this) {
                mo.this.m0();
            }
            while (this.om.m() > 0) {
                o(false);
                mo.this.o0.o0m.m();
            }
        }

        @Override // com.thinkup.core.common.no.n.oom
        public final void o(com.thinkup.core.common.no.n.n nVar, long j) throws IOException {
            if (!n && Thread.holdsLock(mo.this)) {
                throw new AssertionError();
            }
            this.om.o(nVar, j);
            while (this.om.m() >= 16384) {
                o(false);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:75:0x005e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void o(boolean r13) throws java.io.IOException {
            /*
                r12 = this;
                com.thinkup.core.common.no.m.o.oo.mo r1 = com.thinkup.core.common.no.m.o.oo.mo.this
                monitor-enter(r1)
                com.thinkup.core.common.no.m.o.oo.mo r0 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L7b
                com.thinkup.core.common.no.m.o.oo.mo$n r0 = r0.on     // Catch: java.lang.Throwable -> L7b
                r0.n()     // Catch: java.lang.Throwable -> L7b
            La:
                com.thinkup.core.common.no.m.o.oo.mo r0 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L24
                long r2 = r0.m     // Catch: java.lang.Throwable -> L24
                r4 = 0
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 > 0) goto L27
                boolean r2 = r12.m     // Catch: java.lang.Throwable -> L24
                if (r2 != 0) goto L27
                boolean r2 = r12.o     // Catch: java.lang.Throwable -> L24
                if (r2 != 0) goto L27
                com.thinkup.core.common.no.m.o.oo.m r2 = r0.m0     // Catch: java.lang.Throwable -> L24
                if (r2 != 0) goto L27
                r0.mo()     // Catch: java.lang.Throwable -> L24
                goto La
            L24:
                r0 = move-exception
                r13 = r0
                goto L7e
            L27:
                com.thinkup.core.common.no.m.o.oo.mo$n r0 = r0.on     // Catch: java.lang.Throwable -> L7b
                r0.m()     // Catch: java.lang.Throwable -> L7b
                com.thinkup.core.common.no.m.o.oo.mo r0 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L7b
                r0.m0()     // Catch: java.lang.Throwable -> L7b
                com.thinkup.core.common.no.m.o.oo.mo r0 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L7b
                long r2 = r0.m     // Catch: java.lang.Throwable -> L7b
                com.thinkup.core.common.no.n.n r0 = r12.om     // Catch: java.lang.Throwable -> L7b
                long r4 = r0.m()     // Catch: java.lang.Throwable -> L7b
                long r10 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L7b
                com.thinkup.core.common.no.m.o.oo.mo r0 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L7b
                long r2 = r0.m     // Catch: java.lang.Throwable -> L7b
                long r2 = r2 - r10
                r0.m = r2     // Catch: java.lang.Throwable -> L7b
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L7b
                com.thinkup.core.common.no.m.o.oo.mo$n r0 = r0.on
                r0.n()
                if (r13 == 0) goto L5e
                com.thinkup.core.common.no.n.n r13 = r12.om     // Catch: java.lang.Throwable -> L5b
                long r0 = r13.m()     // Catch: java.lang.Throwable -> L5b
                int r13 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r13 != 0) goto L5e
                r13 = 1
            L59:
                r8 = r13
                goto L60
            L5b:
                r0 = move-exception
                r13 = r0
                goto L73
            L5e:
                r13 = 0
                goto L59
            L60:
                com.thinkup.core.common.no.m.o.oo.mo r13 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L5b
                com.thinkup.core.common.no.m.o.oo.om r6 = r13.o0     // Catch: java.lang.Throwable -> L5b
                int r7 = r13.n     // Catch: java.lang.Throwable -> L5b
                com.thinkup.core.common.no.n.n r9 = r12.om     // Catch: java.lang.Throwable -> L5b
                r6.o(r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5b
                com.thinkup.core.common.no.m.o.oo.mo r13 = com.thinkup.core.common.no.m.o.oo.mo.this
                com.thinkup.core.common.no.m.o.oo.mo$n r13 = r13.on
                r13.m()
                return
            L73:
                com.thinkup.core.common.no.m.o.oo.mo r0 = com.thinkup.core.common.no.m.o.oo.mo.this
                com.thinkup.core.common.no.m.o.oo.mo$n r0 = r0.on
                r0.m()
                throw r13
            L7b:
                r0 = move-exception
                r13 = r0
                goto L86
            L7e:
                com.thinkup.core.common.no.m.o.oo.mo r0 = com.thinkup.core.common.no.m.o.oo.mo.this     // Catch: java.lang.Throwable -> L7b
                com.thinkup.core.common.no.m.o.oo.mo$n r0 = r0.on     // Catch: java.lang.Throwable -> L7b
                r0.m()     // Catch: java.lang.Throwable -> L7b
                throw r13     // Catch: java.lang.Throwable -> L7b
            L86:
                monitor-exit(r1)
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.oo.mo.o.o(boolean):void");
        }

        @Override // com.thinkup.core.common.no.n.oom
        public final om0 o() {
            return mo.this.on;
        }
    }

    public mo(int i, om omVar, boolean z, boolean z2, ooo oooVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.mn = arrayDeque;
        this.om = new n();
        this.on = new n();
        if (omVar == null) {
            throw new NullPointerException("connection == null");
        }
        this.n = i;
        this.o0 = omVar;
        this.m = omVar.o00.oo();
        m mVar = new m(omVar.nn.oo());
        this.no = mVar;
        o oVar = new o();
        this.oo = oVar;
        mVar.m = z2;
        oVar.m = z;
        if (oooVar != null) {
            arrayDeque.add(oooVar);
        }
        if (m() && oooVar != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!m() && oooVar == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    private int mm() {
        return this.n;
    }

    private om mn() {
        return this.o0;
    }

    private synchronized com.thinkup.core.common.no.m.o.oo.m n0() {
        return this.m0;
    }

    private om0 nm() {
        return this.on;
    }

    private om0 no() {
        return this.om;
    }

    public final boolean m() {
        return this.o0.om == ((this.n & 1) == 1);
    }

    public final void m0() throws IOException {
        o oVar = this.oo;
        if (oVar.o) {
            throw new IOException("stream closed");
        }
        if (oVar.m) {
            throw new IOException("stream finished");
        }
        if (this.m0 != null) {
            IOException iOException = this.mo;
            if (iOException == null) {
                throw new nm(this.m0);
            }
        }
    }

    public final void mo() throws InterruptedException, InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final synchronized ooo n() throws IOException {
        this.om.n();
        while (this.mn.isEmpty() && this.m0 == null) {
            try {
                mo();
            } catch (Throwable th) {
                this.om.m();
                throw th;
            }
        }
        this.om.m();
        if (this.mn.isEmpty()) {
            IOException iOException = this.mo;
            if (iOException != null) {
                throw iOException;
            }
            throw new nm(this.m0);
        }
        return this.mn.removeFirst();
    }

    public final synchronized boolean o() {
        try {
            if (this.m0 != null) {
                return false;
            }
            m mVar = this.no;
            if (mVar.m || mVar.o) {
                o oVar = this.oo;
                if (oVar.m || oVar.o) {
                    if (this.n0) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ooo o0() throws IOException {
        try {
            if (this.m0 != null) {
                IOException iOException = this.mo;
                if (iOException != null) {
                    throw iOException;
                }
                throw new nm(this.m0);
            }
            m mVar = this.no;
            if (!mVar.m || !mVar.oo.on() || !this.no.om.on()) {
                throw new IllegalStateException("too early; can't read the trailers yet");
            }
            if (this.no.m0 != null) {
                return this.no.m0;
            }
            return com.thinkup.core.common.no.m.o.n.n;
        } finally {
        }
    }

    public final oom om() {
        synchronized (this) {
            try {
                if (!this.n0 && !m()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.oo;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void on() {
        /*
            r2 = this;
            boolean r0 = com.thinkup.core.common.no.m.o.oo.mo.mm
            if (r0 != 0) goto L11
            boolean r0 = java.lang.Thread.holdsLock(r2)
            if (r0 != 0) goto Lb
            goto L11
        Lb:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        L11:
            monitor-enter(r2)
            com.thinkup.core.common.no.m.o.oo.mo$m r0 = r2.no     // Catch: java.lang.Throwable -> L27
            boolean r1 = r0.m     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L2b
            boolean r0 = r0.o     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L2b
            com.thinkup.core.common.no.m.o.oo.mo$o r0 = r2.oo     // Catch: java.lang.Throwable -> L27
            boolean r1 = r0.m     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L29
            boolean r0 = r0.o     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L2b
            goto L29
        L27:
            r0 = move-exception
            goto L44
        L29:
            r0 = 1
            goto L2c
        L2b:
            r0 = 0
        L2c:
            boolean r1 = r2.o()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L3a
            com.thinkup.core.common.no.m.o.oo.m r0 = com.thinkup.core.common.no.m.o.oo.m.CANCEL
            r1 = 0
            r2.o(r0, r1)
            return
        L3a:
            if (r1 != 0) goto L43
            com.thinkup.core.common.no.m.o.oo.om r0 = r2.o0
            int r1 = r2.n
            r0.m(r1)
        L43:
            return
        L44:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.oo.mo.on():void");
    }

    public final oon oo() {
        return this.no;
    }

    public class n extends com.thinkup.core.common.no.n.o {
        public n() {
        }

        public final void m() throws IOException {
            if (o0()) {
                throw o((IOException) null);
            }
        }

        @Override // com.thinkup.core.common.no.n.o
        public final void o() {
            mo.this.o(com.thinkup.core.common.no.m.o.oo.m.CANCEL);
            mo.this.o0.n();
        }

        @Override // com.thinkup.core.common.no.n.o
        public final IOException o(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }
    }

    private boolean m(com.thinkup.core.common.no.m.o.oo.m mVar, IOException iOException) {
        if (!mm && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            try {
                if (this.m0 != null) {
                    return false;
                }
                if (this.no.m && this.oo.m) {
                    return false;
                }
                this.m0 = mVar;
                this.mo = iOException;
                notifyAll();
                this.o0.m(this.n);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(List<com.thinkup.core.common.no.m.o.oo.n> list, boolean z, boolean z2) {
        boolean z3;
        if (!mm && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (list != null) {
            synchronized (this) {
                z3 = true;
                try {
                    this.n0 = true;
                    if (z) {
                        this.oo.m = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z2) {
                synchronized (this.o0) {
                    if (this.o0.nm != 0) {
                        z3 = false;
                    }
                }
                z2 = z3;
            }
            this.o0.o(this.n, z, list);
            if (z2) {
                this.o0.o0m.m();
                return;
            }
            return;
        }
        throw new NullPointerException("headers == null");
    }

    public final synchronized void m(com.thinkup.core.common.no.m.o.oo.m mVar) {
        if (this.m0 == null) {
            this.m0 = mVar;
            notifyAll();
        }
    }

    private void o(ooo oooVar) {
        synchronized (this) {
            try {
                if (!this.oo.m) {
                    if (oooVar.o() != 0) {
                        this.oo.on = oooVar;
                    } else {
                        throw new IllegalArgumentException("trailers.size() == 0");
                    }
                } else {
                    throw new IllegalStateException("already finished");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(com.thinkup.core.common.no.m.o.oo.m mVar, IOException iOException) {
        if (m(mVar, iOException)) {
            this.o0.m(this.n, mVar);
        }
    }

    public final void o(com.thinkup.core.common.no.m.o.oo.m mVar) {
        if (m(mVar, null)) {
            this.o0.o(this.n, mVar);
        }
    }

    public final void o(com.thinkup.core.common.no.n.oo ooVar, int i) throws EOFException {
        if (!mm && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.no.o(ooVar, i);
    }

    public final void o(ooo oooVar, boolean z) {
        boolean zO;
        if (!mm && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            try {
                if (this.n0 && z) {
                    this.no.m0 = oooVar;
                } else {
                    this.n0 = true;
                    this.mn.add(oooVar);
                }
                if (z) {
                    this.no.m = true;
                }
                zO = o();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zO) {
            return;
        }
        this.o0.m(this.n);
    }

    public final void o(long j) {
        this.m += j;
        if (j > 0) {
            notifyAll();
        }
    }
}
