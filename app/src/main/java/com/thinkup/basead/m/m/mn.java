package com.thinkup.basead.m.m;

import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public class mn {
    private ooo m;
    private oom n;
    private com.thinkup.basead.o0.mm o0;
    private boolean oo;
    private final String o = mn.class.getSimpleName();
    private boolean om = false;

    public mn(ooo oooVar, oom oomVar) {
        oon oonVar;
        this.m = oooVar;
        this.n = oomVar;
        this.oo = false;
        if (oomVar == null || (oonVar = oomVar.nn) == null) {
            return;
        }
        this.oo = oonVar.n0n() != 2;
    }

    public final void m() {
        if (this.o0 == null) {
            return;
        }
        if (this.oo || !this.om) {
            this.om = true;
            ooo oooVar = this.m;
            if (oooVar == null || !(oooVar instanceof nn0) || !((nn0) oooVar).o0no() || this.m.o0m() == null || this.m.o0m().m0nm() == 2) {
                com.thinkup.basead.m.m.o(9, this.m, this.o0);
            }
        }
    }

    public final void o(com.thinkup.basead.o0.mm mmVar) {
        this.o0 = mmVar;
    }

    public final com.thinkup.basead.o0.mm o() {
        return this.o0;
    }
}
