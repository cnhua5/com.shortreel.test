package com.thinkup.core.common.ooo;

import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0nm;

/* loaded from: classes7.dex */
public final class n0 {
    public static int m(o0mm o0mmVar, o0mm o0mmVar2) {
        if (o0mmVar2 == null) {
            return -1;
        }
        if (o0mmVar == null) {
            return 1;
        }
        return o(o0mmVar.n0o(), o00.n(o0mmVar), o0mmVar2.n0o(), o00.n(o0mmVar2));
    }

    public static int o(o0mm o0mmVar, o0mm o0mmVar2) {
        if (o0mmVar2 == null) {
            return -1;
        }
        if (o0mmVar == null) {
            return 1;
        }
        return o(o0mmVar.n0o(), o00.o(o0mmVar), o0mmVar2.n0o(), o00.o(o0mmVar2));
    }

    public static int o(com.thinkup.core.common.on.on0 on0Var, com.thinkup.core.common.on.on0 on0Var2) {
        if (on0Var2 == null) {
            return -1;
        }
        return o(on0Var, on0Var.getSortPrice(), on0Var2, on0Var2.getSortPrice());
    }

    public static int o(o0nm.o oVar, o0nm.o oVar2) {
        if (oVar2 == null) {
            return -1;
        }
        if (oVar == null) {
            return 1;
        }
        return o(oVar.mm, oVar.o0, oVar2.mm, oVar2.o0);
    }

    private static int o(com.thinkup.core.common.on.on0 on0Var, double d, com.thinkup.core.common.on.on0 on0Var2, double d2) {
        int iOon;
        int iOo0;
        int iOon2;
        int iOo02;
        if (on0Var == null || !on0Var.o0n()) {
            iOon = 0;
            iOo0 = 0;
        } else {
            iOo0 = on0Var.oo0();
            iOon = on0Var.oon();
        }
        if (on0Var2 == null || !on0Var2.o0n()) {
            iOon2 = 0;
            iOo02 = 0;
        } else {
            iOo02 = on0Var2.oo0();
            iOon2 = on0Var2.oon();
        }
        if (iOo0 == 0 || iOo02 == 0) {
            if (iOo0 > 0) {
                return -1;
            }
            if (iOo02 > 0) {
                return 1;
            }
            if (d > d2) {
                return -1;
            }
            return d == d2 ? 0 : 1;
        }
        if (iOo0 != iOo02) {
            return -(iOo0 - iOo02);
        }
        if (iOo0 == 3) {
            return iOon - iOon2;
        }
        if (d > d2) {
            return -1;
        }
        return d == d2 ? 0 : 1;
    }
}
