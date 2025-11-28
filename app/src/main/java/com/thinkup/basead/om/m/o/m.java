package com.thinkup.basead.om.m.o;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.thinkup.basead.ui.BaseMediaTUView;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import java.util.List;

/* loaded from: classes7.dex */
public final class m extends o {
    com.thinkup.basead.om.n.o0 nm;

    public m(Context context, nn0 nn0Var, oom oomVar, com.thinkup.basead.om.n.o0 o0Var, boolean z) {
        super(context, nn0Var, oomVar, z);
        this.nm = o0Var;
        if (o0Var != null) {
            o0Var.m();
        }
        this.mo = this.nm.n();
    }

    @Override // com.thinkup.basead.om.o
    public final ViewGroup m() {
        return null;
    }

    @Override // com.thinkup.basead.om.m.o.o
    public final View m0m() {
        return this.nm.o0();
    }

    @Override // com.thinkup.basead.om.o
    public final void o(View view, List<View> list, List<View> list2, FrameLayout.LayoutParams layoutParams, View view2) {
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final boolean o00() {
        return true;
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final void o0m() {
        super.o0m();
        try {
            com.thinkup.basead.om.n.o0 o0Var = this.nm;
            if (o0Var != null) {
                o0Var.mo();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final void o0n() {
        super.o0n();
        com.thinkup.basead.om.n.o0 o0Var = this.nm;
        if (o0Var != null) {
            o0Var.oo();
        }
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final void oo0() {
        super.oo0();
        com.thinkup.basead.om.n.o0 o0Var = this.nm;
        if (o0Var != null) {
            o0Var.om();
        }
    }

    @Override // com.thinkup.basead.om.o
    public final View o(Context context, boolean z, BaseMediaTUView.o oVar) {
        com.thinkup.basead.om.n.o0 o0Var = this.nm;
        if (o0Var == null) {
            return null;
        }
        o0Var.o(z ? 1 : 0);
        return this.nm.o0();
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final void o(int i, int i2) {
        super.o(i, i2);
        if (this.mn <= 0) {
            this.mn = (int) ((this.mm * 3.0f) / 4.0f);
        }
        com.thinkup.basead.om.n.o0 o0Var = this.nm;
        if (o0Var != null) {
            o0Var.o(i2, i);
        }
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final void o(com.thinkup.basead.on.o oVar) {
        super.o(oVar);
        com.thinkup.basead.om.n.o0 o0Var = this.nm;
        if (o0Var != null) {
            o0Var.o(oVar);
        }
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final void o(boolean z) {
        super.o(z);
        com.thinkup.basead.om.n.o0 o0Var = this.nm;
        if (o0Var != null) {
            o0Var.m(z ? 1 : 2);
        }
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final void o(String str) {
        super.o(str);
        if (this.nm != null) {
            if (!TextUtils.isEmpty(this.m0)) {
                String str2 = this.m0;
                str2.getClass();
                switch (str2) {
                    case "1":
                        this.nm.n(3);
                        break;
                    case "2":
                        this.nm.n(1);
                        break;
                    case "3":
                        this.nm.n(2);
                        break;
                }
                return;
            }
            this.nm.n(3);
        }
    }
}
