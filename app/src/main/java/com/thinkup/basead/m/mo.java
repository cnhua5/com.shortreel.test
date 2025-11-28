package com.thinkup.basead.m;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public final class mo implements com.thinkup.core.common.mm.m {
    Context m = o0n.m().on();
    com.thinkup.core.common.o0n.n o;

    @Override // com.thinkup.core.common.mm.m
    public final void o(final ooo oooVar, final String str, final String str2, boolean z, final com.thinkup.core.common.mm.n nVar) {
        if (z) {
            boolean zO = m.o(this.m, oooVar);
            if (nVar != null) {
                nVar.o(zO);
                return;
            }
            return;
        }
        oon oonVarO0m = oooVar.o0m();
        if (oonVarO0m == null) {
            if (nVar != null) {
                nVar.o(false);
                return;
            }
            return;
        }
        int iMmm = oonVarO0m.mmm();
        int iMmn = oonVarO0m.mmn();
        if (iMmm == 1) {
            final com.thinkup.basead.o oVar = new com.thinkup.basead.o() { // from class: com.thinkup.basead.m.mo.1
                @Override // com.thinkup.basead.o, android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    super.onActivityPaused(activity);
                    com.thinkup.core.common.o0n.n nVar2 = mo.this.o;
                    if (nVar2 != null) {
                        nVar2.m();
                    }
                }

                @Override // com.thinkup.basead.o, android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    super.onActivityResumed(activity);
                    com.thinkup.core.common.o0n.n nVar2 = mo.this.o;
                    if (nVar2 != null) {
                        nVar2.o();
                    }
                }
            };
            this.o = new com.thinkup.core.common.o0n.n(iMmn, new Runnable() { // from class: com.thinkup.basead.m.mo.2
                @Override // java.lang.Runnable
                public final void run() {
                    ((Application) mo.this.m).unregisterActivityLifecycleCallbacks(oVar);
                    boolean zO2 = m.o(mo.this.m, oooVar);
                    if (zO2) {
                        com.thinkup.core.common.oo0.oo.o(str, oooVar.oom(), str2, 6, (String) null, 0L, 0L, oooVar.o0o0(), oooVar.o0oo());
                    }
                    com.thinkup.core.common.mm.n nVar2 = nVar;
                    if (nVar2 != null) {
                        nVar2.o(zO2);
                    }
                }
            });
            try {
                ((Application) this.m).registerActivityLifecycleCallbacks(oVar);
                return;
            } catch (Exception unused) {
                com.thinkup.core.common.oo0.oo.m("Error", "Error, cannot registerActivityLifecycleCallbacks here!", o0n.m().o0m());
                return;
            }
        }
        if (iMmm == 3) {
            com.thinkup.core.common.m.o().o("1", new com.thinkup.basead.o0.m0(oooVar, str2, str, nVar));
        } else if (nVar != null) {
            nVar.o(false);
        }
    }
}
