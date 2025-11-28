package com.thinkup.basead.om.om;

import android.text.TextUtils;
import com.thinkup.basead.om.o0;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.nno;
import com.thinkup.core.common.on.o0no;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.no;

/* loaded from: classes7.dex */
public final class o {
    private static void o(nno nnoVar, o0 o0Var, boolean z) {
        if (nnoVar == null || o0Var == null) {
            return;
        }
        nnoVar.om0(o0Var.o());
        if (!z) {
            nnoVar.omo(o0Var.m());
        }
        nnoVar.oo(o0Var.o0());
        nnoVar.o0m(o0Var.n());
        nnoVar.o0o(o0Var.oo());
        nnoVar.m(o0Var.om());
        nnoVar.o00(o0Var.on());
        nnoVar.n(o0Var.m0());
        nnoVar.o0(o0Var.mo());
        nnoVar.om(o0Var.mm());
        nnoVar.om(o0Var.mn());
        nnoVar.oo0m(o0Var.n0());
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void o(com.thinkup.core.common.on.oom r9, com.thinkup.core.common.on.nn0 r10) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.om.om.o.o(com.thinkup.core.common.on.oom, com.thinkup.core.common.on.nn0):void");
    }

    private static boolean o(ooo oooVar, oon oonVar) {
        if (oooVar == null || oonVar == null || !TextUtils.isEmpty(oooVar.m0m()) || !TextUtils.isEmpty(oooVar.m0o())) {
            return false;
        }
        int iMoo = oooVar.moo();
        if (iMoo == 1 || iMoo == 4) {
            return TextUtils.isEmpty(oooVar.o0om());
        }
        if (iMoo != 6) {
            if (iMoo != 7) {
                return true;
            }
            return TextUtils.isEmpty(oooVar.o0on());
        }
        if (!TextUtils.isEmpty(oooVar.mn()) && !TextUtils.isEmpty(no.no())) {
            o0no o0noVarMn0 = o0n.m().mn0();
            boolean z = o0noVarMn0.m() == 1;
            boolean z2 = o0noVarMn0.o() == 1;
            if (z && z2) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(no.no())) {
            return false;
        }
        o0no o0noVarMn0 = o0n.m().mn0();
        return (o0noVarMn0.m() == 1) && (o0noVarMn0.o() == 1);
    }
}
