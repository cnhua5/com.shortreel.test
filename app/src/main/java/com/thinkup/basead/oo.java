package com.thinkup.basead;

import android.app.Activity;
import android.content.Context;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public final class oo {
    private com.thinkup.basead.oo.o o;

    public interface o {
        void m();

        void o();
    }

    public final void o(Context context, ooo oooVar, oom oomVar, o oVar) {
        try {
            com.thinkup.basead.oo.o oVar2 = new com.thinkup.basead.oo.o(!(context instanceof Activity) ? n.o().n() : context, o0o.o(context, "myoffer_feedback_dialog", "style"));
            this.o = oVar2;
            oVar2.o(oVar, oooVar, oomVar);
            this.o.show();
        } catch (Throwable th) {
            com.thinkup.core.common.oo0.oo.m("show feedback dialog error", th.getMessage() + ", " + o0o.o(th.getStackTrace()), o0n.m().o0m());
        }
    }

    public final boolean o() {
        com.thinkup.basead.oo.o oVar = this.o;
        return oVar != null && oVar.isShowing();
    }
}
