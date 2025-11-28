package com.thinkup.basead.om.m;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o implements m {
    protected com.thinkup.basead.om.n.o0 o;

    public o(com.thinkup.basead.om.n.o0 o0Var) {
        this.o = o0Var;
    }

    @Override // com.thinkup.basead.om.m.m
    public final void m() {
        com.thinkup.basead.om.n.o0 o0Var = this.o;
        if (o0Var != null) {
            o0Var.mo();
        }
    }

    @Override // com.thinkup.basead.om.m.m
    public final boolean o() {
        com.thinkup.basead.om.n.o0 o0Var = this.o;
        if (o0Var != null) {
            return o0Var.o();
        }
        return false;
    }

    @Override // com.thinkup.basead.om.m.m
    public final void m(Activity activity, Map<String, Object> map, int i, String str, String str2, String str3) {
        com.thinkup.basead.om.n.o0 o0Var = this.o;
        if (o0Var != null) {
            o0Var.o(activity, map, str3, str2);
        }
    }

    @Override // com.thinkup.basead.om.m.m
    public final void o(com.thinkup.basead.on.o oVar) {
        com.thinkup.basead.om.n.o0 o0Var = this.o;
        if (o0Var != null) {
            o0Var.o(oVar);
        }
    }

    @Override // com.thinkup.basead.om.m.m
    public final void o(Activity activity, Map<String, Object> map, int i, String str, String str2, String str3) {
        com.thinkup.basead.om.n.o0 o0Var = this.o;
        if (o0Var != null) {
            o0Var.m(activity, map, str3, str2);
        }
    }

    @Override // com.thinkup.basead.om.m.m
    public final void o(ViewGroup viewGroup, Map<String, Object> map, boolean z) {
        com.thinkup.basead.om.n.o0 o0Var = this.o;
        if (o0Var != null) {
            o0Var.o(viewGroup, map);
        }
    }

    @Override // com.thinkup.basead.om.m.m
    public final View o(Context context) {
        com.thinkup.basead.om.n.o0 o0Var = this.o;
        if (o0Var == null) {
            return null;
        }
        o0Var.m0();
        return this.o.on();
    }

    @Override // com.thinkup.basead.om.m.m
    public final com.thinkup.basead.om.m.o.o o(Context context, nn0 nn0Var, oom oomVar, boolean z) {
        com.thinkup.basead.om.n.o0 o0Var = this.o;
        if (o0Var != null) {
            return new com.thinkup.basead.om.m.o.m(context, nn0Var, oomVar, o0Var, z);
        }
        return null;
    }
}
