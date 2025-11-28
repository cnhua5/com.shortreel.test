package com.thinkup.expressad.mbbanner.o.n;

import com.thinkup.expressad.videocommon.m.on;

/* loaded from: classes7.dex */
public class om implements on.m {
    private static final String o = "om";
    private com.thinkup.expressad.mbbanner.o.o0.m m;
    private String n;
    private com.thinkup.expressad.foundation.o0.o0 o0;

    public om(com.thinkup.expressad.mbbanner.o.o0.m mVar, String str, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.m = mVar;
        this.n = str;
        this.o0 = o0Var;
    }

    @Override // com.thinkup.expressad.videocommon.m.on.o
    public final void o(String str) {
        com.thinkup.expressad.mbbanner.o.o0.m mVar = this.m;
        if (mVar != null) {
            mVar.o(this.n, 3, str, true, this.o0);
        }
    }

    @Override // com.thinkup.expressad.videocommon.m.on.o
    public final void o(String str, String str2) {
        com.thinkup.expressad.mbbanner.o.o0.m mVar = this.m;
        if (mVar != null) {
            mVar.o(this.n, 3, str, false, this.o0);
        }
    }
}
