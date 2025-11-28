package com.thinkup.core.o;

import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.o0.n0;

/* loaded from: classes7.dex */
public final class o0 {
    private static o0 o;
    private final String m = "pacing_";

    private static void m() {
    }

    private static void n() {
    }

    public static o0 o() {
        if (o == null) {
            o = new o0();
        }
        return o;
    }

    public static int o(String str, n0 n0Var) {
        if (n0Var == null) {
            return 3;
        }
        int iO = m.o(o0n.m().on()).o(str, String.valueOf(n0Var.o0oo()), n0Var.o0n0());
        if (iO != m.nm) {
            return iO;
        }
        if (!o0n.m().oom()) {
            if (n0Var.o0n0() == -1) {
                return m.nm;
            }
            long jM = m00.m(o0n.m().on(), oo0.m.o, "pacing_".concat(String.valueOf(str)), 0L);
            if (System.currentTimeMillis() - jM < 0) {
                return m.nm;
            }
            if (System.currentTimeMillis() - jM < n0Var.o0n0()) {
                return 3;
            }
        }
        return m.nm;
    }

    public static int o(String str, o0mm o0mmVar) {
        if (o0mmVar == null) {
            return 3;
        }
        int iO = m.o(o0n.m().on()).o(String.valueOf(o0mmVar.n0()), o0mmVar.onn(), String.valueOf(o0mmVar.on0n()), o0mmVar.onm());
        if (iO != m.nm) {
            return iO;
        }
        if (!o0n.m().oom()) {
            if (o0mmVar.onm() == -1) {
                return m.nm;
            }
            long jM = m00.m(o0n.m().on(), oo0.m.o, "pacing_" + str + "_" + o0mmVar.onn(), 0L);
            if (System.currentTimeMillis() - jM < 0) {
                o0mmVar.onn();
                return m.nm;
            }
            if (System.currentTimeMillis() - jM < o0mmVar.onm()) {
                return 3;
            }
        }
        return m.nm;
    }
}
