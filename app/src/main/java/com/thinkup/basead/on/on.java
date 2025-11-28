package com.thinkup.basead.on;

import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public abstract class on extends oo implements mn {
    public on(ooo oooVar, n0 n0Var) {
        super(oooVar, n0Var);
    }

    @Override // com.thinkup.basead.on.oo, com.thinkup.basead.on.o
    public void onAdShow(mm mmVar) {
        super.onAdShow(mmVar);
        n0 n0Var = this.m;
        if (n0Var == null || mmVar == null) {
            return;
        }
        String strOon0 = n0Var.oon0();
        strOon0.getClass();
        if (strOon0.equals("1")) {
            this.m.oo0(mmVar.n);
            this.m.noo(mmVar.on);
            return;
        }
        if (strOon0.equals("3")) {
            this.m.oo(mmVar.o0);
            this.m.noo(mmVar.on);
            if (mmVar.om) {
                if (mmVar.o0 == 1) {
                    this.m.no0(3);
                    return;
                } else {
                    this.m.no0(1);
                    return;
                }
            }
            if (mmVar.o0 == 1) {
                this.m.no0(4);
            } else {
                this.m.no0(2);
            }
        }
    }
}
