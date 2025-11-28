package com.thinkup.expressad.splash.o0;

import android.text.TextUtils;
import com.thinkup.expressad.out.o0m;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class m implements com.thinkup.expressad.splash.m.n {
    private n m;
    private String n;
    private o0m o;
    private String o0;

    public m(n nVar) {
        this.m = nVar;
    }

    public final void o(o0m o0mVar) {
        this.o = o0mVar;
    }

    public final void o(String str) {
        this.o0 = str;
    }

    @Override // com.thinkup.expressad.splash.m.n
    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        n nVar;
        n nVar2 = this.m;
        if (nVar2 == null || !nVar2.o() || o0Var == null) {
            return;
        }
        o0m o0mVar = this.o;
        if (o0mVar != null) {
            o0mVar.o();
            o0Var.ooo();
        }
        this.m.m();
        new ArrayList().add(o0Var);
        if (i != 2 || (nVar = this.m) == null) {
            return;
        }
        nVar.o(o0Var, true);
    }

    @Override // com.thinkup.expressad.splash.m.n
    public final void o(com.thinkup.expressad.foundation.oo.n nVar) {
        n nVar2 = this.m;
        if (nVar2 == null || !nVar2.o()) {
            return;
        }
        String str = "";
        if (nVar != null) {
            String strO = nVar.o();
            if (!TextUtils.isEmpty(strO)) {
                str = strO;
            }
        }
        o0m o0mVar = this.o;
        if (o0mVar != null) {
            o0mVar.o(str);
        }
        this.m.m();
    }

    private void o() {
        if (this.o != null) {
            this.o = null;
        }
    }
}
