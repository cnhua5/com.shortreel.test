package com.thinkup.basead.om.m.o;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.thinkup.basead.o0.mm;
import com.thinkup.basead.ui.o;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o.om;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public abstract class o implements com.thinkup.basead.om.o {
    nn0 m;
    String m0;
    protected int mm;
    protected int mn;
    protected int mo;
    oom n;
    JSONArray n0;
    private final String nm = o.class.getSimpleName();
    protected long no;
    protected Context o;
    protected boolean o0;
    protected o.InterfaceC0518o om;
    boolean on;
    protected com.thinkup.basead.on.o oo;

    public o(Context context, nn0 nn0Var, oom oomVar, boolean z) {
        this.mo = 1;
        this.o = context.getApplicationContext();
        this.m = nn0Var;
        this.n = oomVar;
        this.o0 = z;
        this.mo = com.thinkup.basead.m.oo.o(nn0Var, oomVar) ? 1 : 2;
    }

    @Override // com.thinkup.basead.om.o
    public void m(boolean z) {
    }

    @Override // com.thinkup.basead.om.o
    public final String m0() {
        nn0 nn0Var = this.m;
        return nn0Var != null ? nn0Var.ono() : "";
    }

    @Override // com.thinkup.basead.om.o
    public final long m00() {
        nn0 nn0Var = this.m;
        if (nn0Var != null) {
            return nn0Var.n0m();
        }
        return 0L;
    }

    public abstract View m0m();

    public final mm m0o() {
        mm mmVar = new mm(this.n, "");
        View viewM0m = m0m();
        if (viewM0m != null) {
            mmVar.on = viewM0m.getWidth();
            mmVar.m0 = viewM0m.getHeight();
            try {
                int[] iArr = new int[2];
                viewM0m.getLocationOnScreen(iArr);
                mmVar.nm = iArr[0];
                mmVar.nn = iArr[1];
            } catch (Throwable unused) {
            }
            mmVar.o00 = om.m.o(viewM0m);
            long j = this.no;
            if (j > 0) {
                mmVar.o0o = j;
            }
        }
        return mmVar;
    }

    @Override // com.thinkup.basead.om.o
    public final String mm() {
        nn0 nn0Var = this.m;
        return nn0Var != null ? nn0Var.mon() : "";
    }

    @Override // com.thinkup.basead.om.o
    public final String mn() {
        nn0 nn0Var = this.m;
        return nn0Var != null ? nn0Var.mmm() : "";
    }

    @Override // com.thinkup.basead.om.o
    public final String mo() {
        nn0 nn0Var = this.m;
        return nn0Var != null ? nn0Var.oomm() : "";
    }

    @Override // com.thinkup.basead.om.o
    public final String n() {
        nn0 nn0Var = this.m;
        return nn0Var != null ? nn0Var.om0() : "";
    }

    @Override // com.thinkup.basead.om.o
    public final String n0() {
        nn0 nn0Var = this.m;
        return nn0Var != null ? nn0Var.mmo() : "";
    }

    @Override // com.thinkup.basead.om.o
    public final String nm() {
        nn0 nn0Var = this.m;
        return nn0Var != null ? nn0Var.m0() : "";
    }

    @Override // com.thinkup.basead.om.o
    public final boolean nn() {
        nn0 nn0Var = this.m;
        if (nn0Var != null) {
            return (TextUtils.isEmpty(nn0Var.mon()) && TextUtils.isEmpty(this.m.oomm()) && TextUtils.isEmpty(this.m.mmm()) && TextUtils.isEmpty(this.m.mmo()) && TextUtils.isEmpty(this.m.m0()) && TextUtils.isEmpty(this.m.mm0())) ? false : true;
        }
        return false;
    }

    @Override // com.thinkup.basead.om.o
    public final String no() {
        nn0 nn0Var = this.m;
        return nn0Var != null ? nn0Var.mm0() : "";
    }

    @Override // com.thinkup.basead.om.o
    public void o(int i, int i2) {
        this.mm = i;
        this.mn = i2;
    }

    @Override // com.thinkup.basead.om.o
    public final String o0() {
        nn0 nn0Var = this.m;
        return nn0Var != null ? nn0Var.omo() : "";
    }

    @Override // com.thinkup.basead.om.o
    public boolean o00() {
        return this.o0;
    }

    @Override // com.thinkup.basead.om.o
    public void o0m() {
        o0o();
        this.oo = null;
    }

    @Override // com.thinkup.basead.om.o
    public void o0n() {
        ooo();
    }

    @Override // com.thinkup.basead.om.o
    public void o0o() {
    }

    @Override // com.thinkup.basead.om.o
    public final String om() {
        nn0 nn0Var = this.m;
        return nn0Var != null ? nn0Var.omm() : "";
    }

    @Override // com.thinkup.basead.om.o
    public final int om0() {
        nn0 nn0Var = this.m;
        if (nn0Var != null) {
            return nn0Var.nom();
        }
        return 0;
    }

    @Override // com.thinkup.basead.om.o
    public final int omm() {
        nn0 nn0Var = this.m;
        if (nn0Var != null) {
            return nn0Var.moo();
        }
        return 0;
    }

    @Override // com.thinkup.basead.om.o
    public final int omn() {
        nn0 nn0Var;
        if (this.o0 || (nn0Var = this.m) == null) {
            return 0;
        }
        return nn0Var.noo();
    }

    @Override // com.thinkup.basead.om.o
    public final int omo() {
        nn0 nn0Var = this.m;
        if (nn0Var != null) {
            return nn0Var.non();
        }
        return 0;
    }

    @Override // com.thinkup.basead.om.o
    public final String on() {
        nn0 nn0Var = this.m;
        return nn0Var != null ? nn0Var.on0() : "";
    }

    @Override // com.thinkup.basead.om.o
    public View on0() {
        return null;
    }

    @Override // com.thinkup.basead.om.o
    public final int onm() {
        nn0 nn0Var = this.m;
        if (nn0Var != null) {
            return nn0Var.n00();
        }
        return 0;
    }

    @Override // com.thinkup.basead.om.o
    public final int onn() {
        nn0 nn0Var = this.m;
        if (nn0Var != null) {
            return nn0Var.n0o();
        }
        return 0;
    }

    @Override // com.thinkup.basead.om.o
    public long ono() {
        return 0L;
    }

    @Override // com.thinkup.basead.om.o
    public final String oo() {
        nn0 nn0Var = this.m;
        return nn0Var != null ? nn0Var.onm() : "";
    }

    @Override // com.thinkup.basead.om.o
    public void oo0() {
        oom();
    }

    @Override // com.thinkup.basead.om.o
    public void oom() {
    }

    @Override // com.thinkup.basead.om.o
    public final int oon() {
        return this.mo;
    }

    @Override // com.thinkup.basead.om.o
    public void ooo() {
    }

    @Override // com.thinkup.basead.om.o
    public final void o(JSONArray jSONArray) {
        this.n0 = jSONArray;
    }

    @Override // com.thinkup.basead.om.o
    public final ooo o() {
        return this.m;
    }

    @Override // com.thinkup.basead.om.o
    public void o(com.thinkup.basead.on.o oVar) {
        this.oo = oVar;
    }

    @Override // com.thinkup.basead.om.o
    public void o(boolean z) {
        this.on = z;
    }

    @Override // com.thinkup.basead.om.o
    public void o(String str) {
        this.m0 = str;
    }

    @Override // com.thinkup.basead.om.o
    public final boolean o(boolean z, boolean z2) {
        if (this.m.oo0() != 67) {
            return false;
        }
        return this.m.o(z, z2);
    }

    @Override // com.thinkup.basead.om.o
    public final void o(o.InterfaceC0518o interfaceC0518o) {
        this.om = interfaceC0518o;
    }
}
