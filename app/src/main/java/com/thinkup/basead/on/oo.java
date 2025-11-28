package com.thinkup.basead.on;

import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o0o;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public abstract class oo implements o {
    n0 m;
    ooo o;
    private int oo = 0;
    boolean n = false;
    boolean o0 = false;

    public oo(ooo oooVar, n0 n0Var) {
        this.o = oooVar;
        this.m = n0Var;
    }

    private void m() {
        ooo oooVar = this.o;
        if (oooVar instanceof o00) {
            o00 o00Var = (o00) oooVar;
            if (o00Var.om() != 1 || this.m == null || this.o0) {
                return;
            }
            this.o0 = true;
            com.thinkup.core.common.o.om.o().m(this.m.oomm(), o00Var);
        }
    }

    private void o() {
        ooo oooVar = this.o;
        if (oooVar instanceof o00) {
            o00 o00Var = (o00) oooVar;
            if (o00Var.om() == 1) {
                com.thinkup.core.common.o.o0.o().m(o00Var);
                if (this.m == null || this.n) {
                    return;
                }
                this.n = true;
                com.thinkup.core.common.o.om.o().o(this.m.oomm(), o00Var);
            }
        }
    }

    @Override // com.thinkup.basead.on.o
    public void onAdClick(mm mmVar) {
        this.oo++;
        ooo oooVar = this.o;
        if (oooVar instanceof o00) {
            o00 o00Var = (o00) oooVar;
            if (o00Var.om() == 1 && this.m != null && !this.o0) {
                this.o0 = true;
                com.thinkup.core.common.o.om.o().m(this.m.oomm(), o00Var);
            }
        }
        n0 n0Var = this.m;
        if (n0Var != null) {
            n0Var.m0n(mmVar.o);
            this.m.mo0(mmVar.m);
            this.m.n0o(mmVar.oo);
            if (this.o.o0m() == null || this.oo > this.o.o0m().m0mo()) {
                this.m.o0(false);
            } else {
                this.m.o0(true);
            }
        }
        o0o.o(o0n.m().on()).o(this.o, this.m, 6);
    }

    @Override // com.thinkup.basead.on.o
    public void onAdShow(mm mmVar) {
        ooo oooVar = this.o;
        if (oooVar instanceof o00) {
            o00 o00Var = (o00) oooVar;
            if (o00Var.om() == 1) {
                com.thinkup.core.common.o.o0.o().m(o00Var);
                if (this.m != null && !this.n) {
                    this.n = true;
                    com.thinkup.core.common.o.om.o().o(this.m.oomm(), o00Var);
                }
            }
        }
        n0 n0Var = this.m;
        if (n0Var != null) {
            n0Var.mnn(this.o.mmn());
            this.m.n0o(mmVar.oo);
        }
        o0o.o(o0n.m().on()).o(this.o, this.m, 4);
    }

    public void updateTrackingInfo(n0 n0Var) {
        this.m = n0Var;
    }
}
