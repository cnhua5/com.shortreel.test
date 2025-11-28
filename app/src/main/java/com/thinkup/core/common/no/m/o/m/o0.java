package com.thinkup.core.common.no.m.o.m;

import com.thinkup.core.common.no.m.m0m;
import com.thinkup.core.common.no.m.o.m.mo;
import com.thinkup.core.common.no.m.o0m;
import com.thinkup.core.common.no.m.omm;
import com.thinkup.core.common.no.m.oon;
import java.io.IOException;
import java.net.Socket;
import java.util.List;

/* loaded from: classes7.dex */
final class o0 {
    static final /* synthetic */ boolean o = true;
    private final mm m;
    private final mo m0;
    private boolean mm;
    private m0m mn;
    private oo mo;
    private final com.thinkup.core.common.no.m.o n;
    private final om o0;
    private final o0m om;
    private mo.o on;
    private final com.thinkup.core.common.no.m.oo oo;

    public o0(mm mmVar, om omVar, com.thinkup.core.common.no.m.o oVar, com.thinkup.core.common.no.m.oo ooVar, o0m o0mVar) {
        this.m = mmVar;
        this.o0 = omVar;
        this.n = oVar;
        this.oo = ooVar;
        this.om = o0mVar;
        this.m0 = new mo(oVar, omVar.o, ooVar, o0mVar);
    }

    private boolean oo() {
        oo ooVar = this.m.o;
        return ooVar != null && ooVar.n == 0 && com.thinkup.core.common.no.m.o.n.o(ooVar.o().o().o(), this.n.o());
    }

    public final void m() {
        if (!o && Thread.holdsLock(this.o0)) {
            throw new AssertionError();
        }
        synchronized (this.o0) {
            this.mm = true;
        }
    }

    public final boolean n() {
        boolean z;
        synchronized (this.o0) {
            z = this.mm;
        }
        return z;
    }

    public final com.thinkup.core.common.no.m.o.n.n o(omm ommVar, oon.o oVar, boolean z) {
        try {
            return o(oVar.o0(), oVar.oo(), oVar.om(), ommVar.m(), ommVar.o00(), z).o(ommVar, oVar);
        } catch (m0 e) {
            m();
            throw e;
        } catch (IOException e2) {
            m();
            throw new m0(e2);
        }
    }

    public final boolean o0() {
        synchronized (this.o0) {
            try {
                boolean z = true;
                if (this.mn != null) {
                    return true;
                }
                if (oo()) {
                    this.mn = this.m.o.o();
                    return true;
                }
                mo.o oVar = this.on;
                if ((oVar == null || !oVar.o()) && !this.m0.o()) {
                    z = false;
                }
                return z;
            } finally {
            }
        }
    }

    private oo o(int i, int i2, int i3, int i4, boolean z, boolean z2) throws Throwable {
        while (true) {
            oo ooVarO = o(i, i2, i3, i4, z);
            boolean z3 = z;
            int i5 = i4;
            int i6 = i3;
            int i7 = i2;
            int i8 = i;
            synchronized (this.o0) {
                if (ooVarO.o0 == 0 && !ooVarO.on()) {
                    return ooVarO;
                }
                if (ooVarO.o(z2)) {
                    return ooVarO;
                }
                ooVarO.oo();
                i = i8;
                i2 = i7;
                i3 = i6;
                i4 = i5;
                z = z3;
            }
        }
    }

    private oo o(int i, int i2, int i3, int i4, boolean z) throws Throwable {
        Socket socketM;
        Socket socketOo;
        oo ooVar;
        boolean z2;
        m0m m0mVarM;
        boolean z3;
        List<m0m> listN;
        oo ooVar2;
        mo.o oVar;
        synchronized (this.o0) {
            try {
                if (!this.m.mm()) {
                    this.mm = false;
                    mm mmVar = this.m;
                    oo ooVar3 = mmVar.o;
                    socketM = null;
                    socketOo = (ooVar3 == null || !ooVar3.m) ? null : mmVar.oo();
                    mm mmVar2 = this.m;
                    ooVar = mmVar2.o;
                    if (ooVar == null) {
                        ooVar = null;
                    }
                    if (ooVar != null) {
                        z2 = false;
                        m0mVarM = null;
                    } else if (this.o0.o(this.n, mmVar2, null, false)) {
                        ooVar = this.m.o;
                        m0mVarM = null;
                        z2 = true;
                    } else {
                        m0mVarM = this.mn;
                        if (m0mVarM != null) {
                            this.mn = null;
                        } else {
                            if (oo()) {
                                m0mVarM = this.m.o.o();
                            }
                            z2 = false;
                            m0mVarM = null;
                        }
                        z2 = false;
                    }
                } else {
                    throw new IOException("Canceled");
                }
            } finally {
            }
        }
        com.thinkup.core.common.no.m.o.n.o(socketOo);
        if (ooVar != null) {
            return ooVar;
        }
        if (m0mVarM != null || ((oVar = this.on) != null && oVar.o())) {
            z3 = false;
        } else {
            this.on = this.m0.m();
            z3 = true;
        }
        synchronized (this.o0) {
            try {
                if (this.m.mm()) {
                    throw new IOException("Canceled");
                }
                if (z3) {
                    listN = this.on.n();
                    if (this.o0.o(this.n, this.m, listN, false)) {
                        ooVar = this.m.o;
                        z2 = true;
                    }
                } else {
                    listN = null;
                }
                if (!z2) {
                    if (m0mVarM == null) {
                        m0mVarM = this.on.m();
                    }
                    ooVar = new oo(this.o0, m0mVarM);
                    this.mo = ooVar;
                }
                ooVar2 = ooVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            return ooVar2;
        }
        ooVar2.o(i, i2, i3, i4, z);
        this.o0.o.m(ooVar2.o());
        synchronized (this.o0) {
            try {
                this.mo = null;
                if (this.o0.o(this.n, this.m, listN, true)) {
                    ooVar2.m = true;
                    socketM = ooVar2.m();
                    ooVar2 = this.m.o;
                    this.mn = m0mVarM;
                } else {
                    this.o0.o(ooVar2);
                    this.m.o(ooVar2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        com.thinkup.core.common.no.m.o.n.o(socketM);
        return ooVar2;
    }

    public final oo o() {
        if (o || Thread.holdsLock(this.o0)) {
            return this.mo;
        }
        throw new AssertionError();
    }
}
