package com.thinkup.expressad.foundation.on.om;

import android.content.Context;
import com.thinkup.core.common.n.o0n;

/* loaded from: classes7.dex */
public final class nm {
    private static nm n;
    private com.thinkup.expressad.foundation.on.om.o0.m m;
    private mn o;

    private nm() {
    }

    private static mn m() {
        nm nmVar = n;
        if (nmVar != null) {
            mn mnVar = nmVar.o;
            if (mnVar != null) {
                return mnVar;
            }
            nmVar.o = new mn(o0n.m().on());
            return n.o;
        }
        nm nmVar2 = new nm();
        n = nmVar2;
        if (nmVar2.o == null) {
            nmVar2.o = new mn(o0n.m().on());
        }
        return n.o;
    }

    private static void n() {
        com.thinkup.expressad.foundation.on.om.o0.m mVar;
        nm nmVar = n;
        if (nmVar == null || (mVar = nmVar.m) == null) {
            return;
        }
        mVar.o();
        n.m = null;
    }

    public static void o(Context context) {
        if (n == null) {
            nm nmVar = new nm();
            n = nmVar;
            nmVar.o = new mn(context.getApplicationContext());
            n.m = new com.thinkup.expressad.foundation.on.om.o0.m(m());
        }
    }

    public static void o(mm mmVar) {
        m().o(mmVar);
    }

    public static com.thinkup.expressad.foundation.on.om.o0.m o() {
        nm nmVar = n;
        if (nmVar != null) {
            com.thinkup.expressad.foundation.on.om.o0.m mVar = nmVar.m;
            if (mVar != null) {
                return mVar;
            }
            nmVar.m = new com.thinkup.expressad.foundation.on.om.o0.m(m());
            return n.m;
        }
        nm nmVar2 = new nm();
        n = nmVar2;
        if (nmVar2.m == null) {
            nmVar2.m = new com.thinkup.expressad.foundation.on.om.o0.m(m());
        }
        return n.m;
    }
}
