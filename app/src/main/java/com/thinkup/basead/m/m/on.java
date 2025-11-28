package com.thinkup.basead.m.m;

import android.text.TextUtils;
import com.thinkup.basead.m.m.o;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public final class on extends o {
    public on(o.C0484o c0484o) {
        super(c0484o);
    }

    @Override // com.thinkup.basead.m.m.o, com.thinkup.basead.m.m.no
    public final nm o() {
        ooo oooVar = this.n;
        String strO0on = oooVar != null ? oooVar.o0on() : "";
        if (TextUtils.isEmpty(strO0on)) {
            return nm.o(false, "FastUrlClickAction execute fail with empty url");
        }
        m mVar = this.om;
        if (mVar != null) {
            mVar.m();
            this.om.o();
        }
        if (!com.thinkup.core.basead.o.n.o(this.m, strO0on, this.n, this.o0)) {
            com.thinkup.core.common.oo0.oo.o(this.o0, this.n, strO0on, "0", 3);
            return nm.o(false, "FastUrlClickAction execute fail");
        }
        mn mnVar = this.oo;
        if (mnVar != null) {
            mnVar.m();
        }
        m mVar2 = this.om;
        if (mVar2 != null) {
            mVar2.n();
        }
        com.thinkup.core.common.oo0.oo.o(this.o0, this.n, strO0on, "1", 3);
        return nm.o(true, "FastUrlClickAction execute success");
    }
}
