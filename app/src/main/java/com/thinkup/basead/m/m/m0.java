package com.thinkup.basead.m.m;

import android.text.TextUtils;
import com.thinkup.basead.m.m.o;

/* loaded from: classes7.dex */
public final class m0 extends o {
    public m0(o.C0484o c0484o) {
        super(c0484o);
    }

    @Override // com.thinkup.basead.m.m.o, com.thinkup.basead.m.m.no
    public final nm o() {
        mn mnVar = this.oo;
        if (mnVar == null) {
            return nm.o(false, "JumpUrlClickAction empty mOfferClickReportNotify");
        }
        com.thinkup.basead.o0.mm mmVarO = mnVar.o();
        if (mmVarO == null) {
            return nm.o(false, "JumpUrlClickAction empty mOfferClickReportNotify");
        }
        mmVarO.mn = new com.thinkup.basead.o0.m();
        com.thinkup.basead.o0.oo ooVarM = m();
        mmVarO.mn.o = ooVarM != null ? ooVarM.n : "";
        if (!TextUtils.isEmpty(this.n.ooo())) {
            String strOoo = this.n.ooo();
            String str = this.o0.o0;
            String strReplaceAll = strOoo.replaceAll("\\{req_id\\}", str != null ? str : "");
            if (com.thinkup.core.basead.o.n.o(this.m, strReplaceAll, this.n, this.o0)) {
                com.thinkup.basead.o0.o oVar = mmVarO.mo;
                if (oVar != null) {
                    oVar.mo = true;
                }
                mn mnVar2 = this.oo;
                if (mnVar2 != null) {
                    mnVar2.m();
                }
                com.thinkup.core.common.oo0.oo.o(this.o0, this.n, strReplaceAll, "1", 1);
                m mVar = this.om;
                if (mVar != null) {
                    mVar.m();
                    this.om.o();
                    this.om.o(true);
                    this.om.n();
                }
                return nm.o(true, "JumpUrlClickAction execute success");
            }
            com.thinkup.core.common.oo0.oo.o(this.o0, this.n, strReplaceAll, "0", 1);
        }
        return nm.o(false, "JumpUrlClickAction execute fail");
    }
}
