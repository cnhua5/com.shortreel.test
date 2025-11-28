package com.thinkup.core.common.no.m.o.m;

import com.thinkup.core.common.no.m.o0m;
import com.thinkup.core.common.no.m.omm;
import com.thinkup.core.common.no.m.onm;
import com.thinkup.core.common.no.m.oom;
import com.thinkup.core.common.no.m.oon;
import com.thinkup.core.common.no.n.om0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes7.dex */
public final class mm {
    static final /* synthetic */ boolean m = true;
    private Object m0;
    private o0 mm;
    private n mn;
    private onm mo;
    private final omm n;
    private boolean n0;
    private boolean nm;
    private boolean nn;
    private boolean no;
    public oo o;
    private final om o0;
    private boolean o00;
    private final o0m om;
    private final com.thinkup.core.common.no.n.o on;
    private final com.thinkup.core.common.no.m.oo oo;

    /* renamed from: com.thinkup.core.common.no.m.o.m.mm$1 */
    public class AnonymousClass1 extends com.thinkup.core.common.no.n.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.no.n.o
        public final void o() {
            mm.this.mo();
        }
    }

    public static final class o extends WeakReference<mm> {
        final Object o;

        public o(mm mmVar, Object obj) {
            super(mmVar);
            this.o = obj;
        }
    }

    public mm(omm ommVar, com.thinkup.core.common.no.m.oo ooVar) {
        AnonymousClass1 anonymousClass1 = new com.thinkup.core.common.no.n.o() { // from class: com.thinkup.core.common.no.m.o.m.mm.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.core.common.no.n.o
            public final void o() {
                mm.this.mo();
            }
        };
        this.on = anonymousClass1;
        this.n = ommVar;
        this.o0 = com.thinkup.core.common.no.m.o.o.o.o(ommVar.no());
        this.oo = ooVar;
        this.om = ommVar.o0n().create(ooVar);
        anonymousClass1.o(ommVar.o(), TimeUnit.MILLISECONDS);
    }

    public final void m() {
        this.on.n();
    }

    public final boolean m0() {
        boolean z;
        synchronized (this.o0) {
            z = this.mn != null;
        }
        return z;
    }

    public final boolean mm() {
        boolean z;
        synchronized (this.o0) {
            z = this.nm;
        }
        return z;
    }

    public final void mo() {
        n nVar;
        oo ooVarO;
        synchronized (this.o0) {
            try {
                this.nm = true;
                nVar = this.mn;
                o0 o0Var = this.mm;
                ooVarO = (o0Var == null || o0Var.o() == null) ? this.o : this.mm.o();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (nVar != null) {
            nVar.oo.oo();
        } else if (ooVarO != null) {
            ooVarO.om();
        }
    }

    public final void n() {
        if (this.nn) {
            throw new IllegalStateException();
        }
        this.nn = true;
        this.on.o0();
    }

    public final om0 o() {
        return this.on;
    }

    public final void o0() {
        this.m0 = com.thinkup.core.common.no.m.o.on.n.oo().o("response.body().close()");
    }

    public final void om() {
        synchronized (this.o0) {
            try {
                if (this.o00) {
                    throw new IllegalStateException();
                }
                this.mn = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean on() {
        return this.mm.n() && this.mm.o0();
    }

    public final Socket oo() {
        if (!m && !Thread.holdsLock(this.o0)) {
            throw new AssertionError();
        }
        int size = this.o.oo.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            if (this.o.oo.get(i).get() == this) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException();
        }
        oo ooVar = this.o;
        ooVar.oo.remove(i);
        this.o = null;
        if (ooVar.oo.isEmpty()) {
            ooVar.om = System.nanoTime();
            if (this.o0.m(ooVar)) {
                return ooVar.m();
            }
        }
        return null;
    }

    private IOException m(IOException iOException) {
        if (this.nn || !this.on.o0()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final void o(onm onmVar) throws IOException {
        SSLSocketFactory sSLSocketFactoryM0;
        HostnameVerifier hostnameVerifierMo;
        com.thinkup.core.common.no.m.on onVarMm;
        onm onmVar2 = this.mo;
        if (onmVar2 != null) {
            if (com.thinkup.core.common.no.m.o.n.o(onmVar2.o(), onmVar.o()) && this.mm.o0()) {
                return;
            }
            if (this.mn != null) {
                throw new IllegalStateException();
            }
            if (this.mm != null) {
                o((IOException) null, true);
                this.mm = null;
            }
        }
        this.mo = onmVar;
        om omVar = this.o0;
        oom oomVarO = onmVar.o();
        if (oomVarO.n()) {
            sSLSocketFactoryM0 = this.n.m0();
            hostnameVerifierMo = this.n.mo();
            onVarMm = this.n.mm();
        } else {
            sSLSocketFactoryM0 = null;
            hostnameVerifierMo = null;
            onVarMm = null;
        }
        this.mm = new o0(this, omVar, new com.thinkup.core.common.no.m.o(oomVarO.om(), oomVarO.on(), this.n.om(), this.n.on(), sSLSocketFactoryM0, hostnameVerifierMo, onVarMm, this.n.n0(), this.n.n(), this.n.o0o(), this.n.o0m(), this.n.o0()), this.oo, this.om);
    }

    private com.thinkup.core.common.no.m.o o(oom oomVar) {
        SSLSocketFactory sSLSocketFactoryM0;
        HostnameVerifier hostnameVerifierMo;
        com.thinkup.core.common.no.m.on onVarMm;
        if (oomVar.n()) {
            sSLSocketFactoryM0 = this.n.m0();
            hostnameVerifierMo = this.n.mo();
            onVarMm = this.n.mm();
        } else {
            sSLSocketFactoryM0 = null;
            hostnameVerifierMo = null;
            onVarMm = null;
        }
        return new com.thinkup.core.common.no.m.o(oomVar.om(), oomVar.on(), this.n.om(), this.n.on(), sSLSocketFactoryM0, hostnameVerifierMo, onVarMm, this.n.n0(), this.n.n(), this.n.o0o(), this.n.o0m(), this.n.o0());
    }

    public final n o(oon.o oVar, boolean z) throws Throwable {
        synchronized (this.o0) {
            try {
                try {
                    if (!this.o00) {
                        if (this.mn == null) {
                            n nVar = new n(this, this.oo, this.om, this.mm, this.mm.o(this.n, oVar, z));
                            synchronized (this.o0) {
                                this.mn = nVar;
                                this.n0 = false;
                                this.no = false;
                            }
                            return nVar;
                        }
                        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                    }
                    throw new IllegalStateException("released");
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final void o(oo ooVar) {
        if (!m && !Thread.holdsLock(this.o0)) {
            throw new AssertionError();
        }
        if (this.o == null) {
            this.o = ooVar;
            ooVar.oo.add(new o(this, this.m0));
            return;
        }
        throw new IllegalStateException();
    }

    public final IOException o(n nVar, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        synchronized (this.o0) {
            try {
                n nVar2 = this.mn;
                if (nVar != nVar2) {
                    return iOException;
                }
                boolean z4 = true;
                if (z) {
                    z3 = !this.n0;
                    this.n0 = true;
                } else {
                    z3 = false;
                }
                if (z2) {
                    if (!this.no) {
                        z3 = true;
                    }
                    this.no = true;
                }
                if (this.n0 && this.no && z3) {
                    nVar2.o().o0++;
                    this.mn = null;
                } else {
                    z4 = false;
                }
                return z4 ? o(iOException, false) : iOException;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final IOException o(IOException iOException) {
        synchronized (this.o0) {
            this.o00 = true;
        }
        return o(iOException, false);
    }

    private IOException o(IOException iOException, boolean z) throws IOException {
        Socket socketOo;
        boolean z2;
        synchronized (this.o0) {
            if (z) {
                try {
                    if (this.mn != null) {
                        throw new IllegalStateException("cannot release connection while it is in use");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            socketOo = (this.o != null && this.mn == null && (z || this.o00)) ? oo() : null;
            z2 = this.o00 && this.mn == null;
        }
        com.thinkup.core.common.no.m.o.n.o(socketOo);
        if (!z2 || this.nn || !this.on.o0()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }
}
