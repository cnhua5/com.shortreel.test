package com.thinkup.basead.om;

import android.content.Context;
import android.view.View;
import com.thinkup.basead.om.n;
import com.thinkup.core.common.on.oom;

/* loaded from: classes7.dex */
public final class m extends n {
    private final String mo;

    public m(Context context, n.m mVar, oom oomVar) {
        super(context, mVar, oomVar);
        this.mo = m.class.getSimpleName();
    }

    @Override // com.thinkup.basead.om.n
    public final void m() {
        super.m();
        this.oo = null;
    }

    public final View o() {
        com.thinkup.basead.om.m.m mVar = this.m0;
        if (mVar != null) {
            return mVar.o(this.o);
        }
        return null;
    }
}
