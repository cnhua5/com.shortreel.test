package com.thinkup.expressad.advanced.o0;

import com.thinkup.expressad.out.mm;
import java.util.Random;

/* loaded from: classes7.dex */
public final class o0 implements com.thinkup.expressad.advanced.m.m {
    protected static final String o = "NativeAdvancedShowListenerImpl";
    protected mm m;
    protected com.thinkup.expressad.foundation.o0.o0 n;
    protected n o0;
    private boolean oo;

    public o0(n nVar, mm mmVar, double d, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.o0 = nVar;
        this.m = mmVar;
        this.n = o0Var;
        this.oo = o(d, o0Var);
    }

    private void on() {
        if (this.m != null) {
            this.m = null;
        }
    }

    @Override // com.thinkup.expressad.advanced.m.m
    public final void m() {
    }

    @Override // com.thinkup.expressad.advanced.m.m
    public final void n() {
        mm mmVar = this.m;
        if (mmVar != null) {
            mmVar.om();
            n nVar = this.o0;
            if (nVar != null) {
                nVar.o0 = false;
            }
        }
    }

    @Override // com.thinkup.expressad.advanced.m.m
    public final void o() {
        n nVar = this.o0;
        if (nVar != null) {
            nVar.o0 = true;
        }
        StringBuffer stringBuffer = new StringBuffer("load_to=0&allow_skip=");
        stringBuffer.append(this.o0.o0());
        stringBuffer.append("&");
        mm mmVar = this.m;
        if (mmVar == null || this.oo) {
            return;
        }
        mmVar.m();
    }

    @Override // com.thinkup.expressad.advanced.m.m
    public final void o0() {
    }

    @Override // com.thinkup.expressad.advanced.m.m
    public final void om() {
    }

    @Override // com.thinkup.expressad.advanced.m.m
    public final void oo() {
    }

    @Override // com.thinkup.expressad.advanced.m.m
    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        mm mmVar = this.m;
        if (mmVar == null || this.oo) {
            return;
        }
        mmVar.o(o0Var);
    }

    private static boolean o(double d, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        try {
            com.thinkup.expressad.om.m.o();
            com.thinkup.expressad.om.o oVarN = com.thinkup.expressad.om.m.n();
            long jN0 = oVarN.n0() * 1000;
            long jOon = oVarN.oon() * 1000;
            if (o0Var != null) {
                if (o0Var.o(jOon, jN0)) {
                    o0Var.on(1);
                    return true;
                }
                o0Var.on(0);
            }
        } catch (Exception unused) {
        }
        return (o0Var == null || o0Var.on0() || d == 1.0d || new Random().nextDouble() <= d) ? false : true;
    }
}
