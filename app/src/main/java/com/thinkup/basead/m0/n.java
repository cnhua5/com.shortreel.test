package com.thinkup.basead.m0;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.basead.m.n.n;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.on.oom;

/* loaded from: classes7.dex */
public abstract class n implements o {
    public static final String m0 = "extra_request_id";
    public static final String mm = "extra_orientation";
    public static final String mo = "extra_scenario";
    public String m = getClass().getSimpleName();
    protected Context n;
    protected oom o0;
    protected boolean om;
    protected n0o on;
    protected String oo;

    public n(Context context, oom oomVar, String str, boolean z) {
        this.n = context.getApplicationContext();
        this.o0 = oomVar;
        this.oo = str;
        this.om = z;
    }

    private com.thinkup.basead.o0.om m() {
        if (TextUtils.isEmpty(this.oo) || TextUtils.isEmpty(this.o0.m)) {
            return com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mo, com.thinkup.basead.o0.on.omn);
        }
        n0o n0oVarO = com.thinkup.basead.m0.o.o.o(this.n).o(this.o0.m, this.oo);
        this.on = n0oVarO;
        if (n0oVarO == null) {
            return com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mo, com.thinkup.basead.o0.on.onm);
        }
        if (this.o0.nn == null) {
            return com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mm, com.thinkup.basead.o0.on.onn);
        }
        return null;
    }

    public void n() {
    }

    @Override // com.thinkup.basead.m0.o
    public boolean o() {
        try {
            if (o0()) {
                return com.thinkup.basead.m0.o.o.o(this.n).o(this.on, this.o0, this.om);
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean o0() {
        if (this.n == null || TextUtils.isEmpty(this.o0.m) || TextUtils.isEmpty(this.oo)) {
            return false;
        }
        if (this.on != null) {
            return true;
        }
        n0o n0oVarO = com.thinkup.basead.m0.o.o.o(this.n).o(this.o0.m, this.oo);
        this.on = n0oVarO;
        return n0oVarO != null;
    }

    public final int om() {
        return com.thinkup.basead.m.oo.o0(this.on, this.o0);
    }

    public final n0o oo() {
        return this.on;
    }

    @Override // com.thinkup.basead.m0.o
    public final void o(final com.thinkup.basead.on.n nVar) {
        com.thinkup.basead.o0.om omVarO;
        try {
            if (!TextUtils.isEmpty(this.oo) && !TextUtils.isEmpty(this.o0.m)) {
                n0o n0oVarO = com.thinkup.basead.m0.o.o.o(this.n).o(this.o0.m, this.oo);
                this.on = n0oVarO;
                if (n0oVarO == null) {
                    omVarO = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mo, com.thinkup.basead.o0.on.onm);
                } else {
                    omVarO = this.o0.nn == null ? com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mm, com.thinkup.basead.o0.on.onn) : null;
                }
            } else {
                omVarO = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mo, com.thinkup.basead.o0.on.omn);
            }
            if (omVarO != null) {
                nVar.onAdLoadFailed(omVarO);
                return;
            }
            com.thinkup.basead.m0.o.o oVarO = com.thinkup.basead.m0.o.o.o(this.n);
            oom oomVar = this.o0;
            oVarO.o(oomVar.m, this.on, oomVar, new n.m() { // from class: com.thinkup.basead.m0.n.1
                @Override // com.thinkup.basead.m.n.n.m
                public final void o() {
                    o0m o0mVarN = o0n.m().n();
                    if (o0mVarN != null && o0mVarN.o()) {
                        n nVar2 = n.this;
                        o0mVarN.fillDataFetchStatus(nVar2.n, nVar2.on, nVar2.o0);
                    }
                    com.thinkup.basead.on.n nVar3 = nVar;
                    if (nVar3 != null) {
                        nVar3.onAdCacheLoaded();
                    }
                }

                @Override // com.thinkup.basead.m.n.n.m
                public final void o(com.thinkup.basead.o0.om omVar) {
                    com.thinkup.basead.on.n nVar2 = nVar;
                    if (nVar2 != null) {
                        nVar2.onAdLoadFailed(omVar);
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            nVar.onAdLoadFailed(com.thinkup.basead.o0.on.o("-9999", e.getMessage()));
        }
    }
}
