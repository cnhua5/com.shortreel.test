package com.thinkup.basead.m.m;

import android.content.Context;
import com.thinkup.core.api.IOfferClickHandler;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public abstract class o implements no {
    Context m;
    ooo n;
    final String o = o0.class.getSimpleName();
    oom o0;
    m om;
    public IOfferClickHandler on;
    mn oo;

    /* renamed from: com.thinkup.basead.m.m.o$o, reason: collision with other inner class name */
    public static class C0484o {
        public ooo m;
        public oom n;
        public Context o;
        public mn o0;
        public IOfferClickHandler om;
        public m oo;
    }

    public o(C0484o c0484o) {
        if (c0484o != null) {
            this.m = c0484o.o;
            this.n = c0484o.m;
            this.o0 = c0484o.n;
            this.oo = c0484o.o0;
            this.om = c0484o.oo;
            this.on = c0484o.om;
        }
    }

    public final com.thinkup.basead.o0.oo m() {
        if (this.n == null) {
            return null;
        }
        return com.thinkup.basead.m.o0.o().o(this.n.m(), this.n.oom());
    }

    @Override // com.thinkup.basead.m.m.no
    public void n() {
    }

    @Override // com.thinkup.basead.m.m.no
    public nm o() {
        return nm.o(false, "not support");
    }

    @Override // com.thinkup.basead.m.m.no
    public nm o(String str, oo ooVar) {
        return nm.o(false, "not support");
    }
}
