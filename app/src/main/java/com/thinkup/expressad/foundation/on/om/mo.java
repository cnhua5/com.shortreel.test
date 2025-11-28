package com.thinkup.expressad.foundation.on.om;

import android.os.Process;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes7.dex */
public class mo {
    private static final String o = "mo";
    private com.thinkup.expressad.foundation.on.om.oo.o m;
    private m0 n;
    private n o0;

    public mo(SSLSocketFactory sSLSocketFactory, n nVar) {
        this.m = new com.thinkup.expressad.foundation.on.om.oo.m(sSLSocketFactory, null);
        this.n = new com.thinkup.expressad.foundation.on.om.om.o(this.m, nVar);
        this.o0 = nVar;
    }

    private void m(mm mmVar) {
        try {
            this.o0.n(mmVar);
            if (mmVar.om()) {
                mmVar.n();
                this.o0.m(mmVar);
                this.o0.o(mmVar);
            } else {
                this.o0.o0(mmVar);
                this.o0.o((mm<?>) mmVar, mmVar.o(this.n.o(mmVar)));
            }
        } catch (com.thinkup.expressad.foundation.on.om.o.o e) {
            this.o0.o((mm<?>) mmVar, mm.o(e));
        } catch (Exception e2) {
            e2.getMessage();
            this.o0.o((mm<?>) mmVar, new com.thinkup.expressad.foundation.on.om.o.o(4, null));
        }
    }

    public final void o(mm mmVar) {
        Process.setThreadPriority(10);
        try {
            this.o0.n(mmVar);
            if (mmVar.om()) {
                mmVar.n();
                this.o0.m(mmVar);
                this.o0.o(mmVar);
            } else {
                this.o0.o0(mmVar);
                this.o0.o((mm<?>) mmVar, mmVar.o(this.n.o(mmVar)));
            }
        } catch (com.thinkup.expressad.foundation.on.om.o.o e) {
            this.o0.o((mm<?>) mmVar, mm.o(e));
        } catch (Exception e2) {
            e2.getMessage();
            this.o0.o((mm<?>) mmVar, new com.thinkup.expressad.foundation.on.om.o.o(4, null));
        }
    }

    public mo(SSLSocketFactory sSLSocketFactory, n nVar, com.thinkup.expressad.foundation.on.om.oo.o oVar) {
        if (oVar == null) {
            this.m = new com.thinkup.expressad.foundation.on.om.oo.m(sSLSocketFactory, null);
        } else {
            this.m = oVar;
        }
        this.n = new com.thinkup.expressad.foundation.on.om.om.o(this.m, nVar);
        this.o0 = nVar;
    }
}
