package com.thinkup.basead.m.m;

import android.text.TextUtils;
import com.thinkup.basead.m.m.o;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public final class mo extends o {
    public mo(o.C0484o c0484o) {
        super(c0484o);
    }

    @Override // com.thinkup.basead.m.m.o, com.thinkup.basead.m.m.no
    public final nm o() {
        ooo oooVar = this.n;
        String strO0om = oooVar != null ? oooVar.o0om() : "";
        if (TextUtils.isEmpty(strO0om)) {
            return nm.o(false, "MarketUrlClickAction execute fail with empty url");
        }
        m mVar = this.om;
        if (mVar != null) {
            mVar.m();
            this.om.o();
        }
        com.thinkup.core.basead.o.m mVarM = com.thinkup.core.basead.o.n.m(this.m, strO0om, this.n, this.o0);
        if (mVarM.o() != 0) {
            com.thinkup.core.common.oo0.oo.o(this.o0, this.n, strO0om, "0", 2, 0, mVarM.m());
            return nm.o(false, "MarketUrlClickAction execute fail");
        }
        mn mnVar = this.oo;
        if (mnVar != null) {
            mnVar.m();
        }
        m mVar2 = this.om;
        if (mVar2 != null) {
            mVar2.n();
        }
        com.thinkup.core.common.oo0.oo.o(this.o0, this.n, strO0om, "1", 2, 0, mVarM.m());
        return nm.o(true, "MarketUrlClickAction execute success");
    }
}
