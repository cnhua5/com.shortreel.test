package com.thinkup.basead.m.m;

import com.thinkup.basead.m.m.o;

/* loaded from: classes7.dex */
public final class nn extends o {
    public nn(o.C0484o c0484o) {
        super(c0484o);
    }

    @Override // com.thinkup.basead.m.m.o, com.thinkup.basead.m.m.no
    public final nm o() {
        m mVar = this.om;
        if (mVar != null) {
            mVar.m();
            this.om.o();
        }
        if (!com.thinkup.core.basead.o.n.o(this.n, this.o0)) {
            return nm.o(false, "WXMiniClickAction execute fail");
        }
        mn mnVar = this.oo;
        if (mnVar != null) {
            mnVar.m();
        }
        m mVar2 = this.om;
        if (mVar2 != null) {
            mVar2.n();
        }
        return nm.o(true, "WXMiniClickAction execute success");
    }
}
