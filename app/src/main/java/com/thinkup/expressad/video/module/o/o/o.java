package com.thinkup.expressad.video.module.o.o;

import android.app.Activity;

/* loaded from: classes7.dex */
public final class o extends om {
    private com.thinkup.expressad.foundation.o0.o0 n0m;
    private Activity o;

    private o(Activity activity, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.o = activity;
        this.n0m = o0Var;
    }

    @Override // com.thinkup.expressad.video.module.o.o.om, com.thinkup.expressad.video.module.o.o
    public final void o(int i, Object obj) {
        Activity activity;
        super.o(i, obj);
        if (i != 106 || (activity = this.o) == null || this.n0m == null) {
            return;
        }
        activity.finish();
    }
}
