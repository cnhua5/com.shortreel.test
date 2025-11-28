package com.thinkup.core.common.no.m.o.m;

import androidx.browser.trusted.sharing.ShareTarget;
import com.thinkup.core.common.no.m.m00;
import com.thinkup.core.common.no.m.omm;
import com.thinkup.core.common.no.m.onm;
import com.thinkup.core.common.no.m.oon;

/* loaded from: classes7.dex */
public final class o implements oon {
    public final omm o;

    public o(omm ommVar) {
        this.o = ommVar;
    }

    @Override // com.thinkup.core.common.no.m.oon
    public final m00 o(oon.o oVar) {
        com.thinkup.core.common.no.m.o.n.on onVar = (com.thinkup.core.common.no.m.o.n.on) oVar;
        onm onmVarO = onVar.o();
        mm mmVarOn = onVar.on();
        return onVar.o(onmVarO, mmVarOn, mmVarOn.o(oVar, !onmVarO.m().equals(ShareTarget.METHOD_GET)));
    }
}
