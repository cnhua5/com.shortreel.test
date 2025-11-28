package com.thinkup.expressad.advanced.o0;

import android.text.TextUtils;
import com.thinkup.expressad.foundation.o0.m0;
import com.thinkup.expressad.out.mm;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class m implements com.thinkup.expressad.advanced.m.o {
    private n m;
    private mm o;

    public m(n nVar) {
        this.m = nVar;
    }

    private void m() {
        if (this.o != null) {
            this.o = null;
        }
        if (this.m != null) {
            this.m = null;
        }
    }

    private static void o() {
    }

    public final void o(mm mmVar) {
        this.o = mmVar;
    }

    @Override // com.thinkup.expressad.advanced.m.o
    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        n nVar;
        n nVar2 = this.m;
        if (nVar2 == null || !nVar2.o() || o0Var == null) {
            return;
        }
        mm mmVar = this.o;
        if (mmVar != null && this.m != null) {
            mmVar.o();
        }
        this.m.m();
        new ArrayList().add(o0Var);
        if (i != 2 || (nVar = this.m) == null) {
            return;
        }
        nVar.o(o0Var, true);
    }

    private void o(m0 m0Var) {
        n nVar = this.m;
        if (nVar == null || !nVar.o()) {
            return;
        }
        mm mmVar = this.o;
        if (mmVar != null) {
            mmVar.o(m0Var != null ? m0Var.o() : "");
        }
        this.m.m();
    }

    @Override // com.thinkup.expressad.advanced.m.o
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
        mm mmVar = this.o;
        if (mmVar != null) {
            mmVar.o(str);
        }
        this.m.m();
    }
}
