package com.thinkup.core.common.oo0;

import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.ooo.o0o;
import java.util.Map;

/* loaded from: classes7.dex */
public final class on {
    public static final int m = 10002;
    public static final int n = 10003;
    public static final int o = 10001;

    private static void o(int i, int i2, Map<String, Object> map) {
        try {
            if (i != 2) {
                if (i == 15 || i == 46 || i == 92) {
                    if (i2 == 10002 || i2 == 10003) {
                        com.thinkup.core.common.ooo.oo.o().o(i, map);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i2 != 10001 || map == null) {
                return;
            }
            long jM = o0o.m(map, "init_st");
            long jM2 = o0o.m(map, "init_et");
            long jM3 = o0o.m(map, "token_st");
            long jM4 = o0o.m(map, "token_et");
            oo.o(o0o.o(map, TUAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, PerfUtils.NATIVE_SECURITY_SESSION_ID), o0o.o(map, "admob_init_adsource_id", ""), o0o.o(map, "admob_token_adsource_id", ""), o0o.o(map, mo.oon.m0o, 0), jM, jM2, jM3, jM4, (jM <= 0 || jM2 <= 0 || jM3 <= 0 || jM4 <= 0 || jM <= jM3) ? -1L : jM2 - jM3);
        } catch (Throwable unused) {
        }
    }
}
