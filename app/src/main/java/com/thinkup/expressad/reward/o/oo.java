package com.thinkup.expressad.reward.o;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class oo implements com.thinkup.expressad.on.o {
    private static final String o = "RewardUnitCacheManager";
    private ConcurrentHashMap<String, com.thinkup.expressad.videocommon.oo.o0> m;

    public static final class o {
        private static final oo o = new oo(0);

        private o() {
        }
    }

    public /* synthetic */ oo(byte b) {
        this();
    }

    public static oo o() {
        return o.o;
    }

    private oo() {
        this.m = new ConcurrentHashMap<>();
    }

    public final void o(String str, String str2, com.thinkup.expressad.videocommon.oo.o0 o0Var) {
        try {
            String str3 = str + "_" + str2;
            if (o0Var != null && this.m.containsKey(str3)) {
                this.m.remove(str3);
            }
            this.m.put(str3, o0Var);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final com.thinkup.expressad.videocommon.oo.o0 o(String str, String str2) {
        try {
            try {
                return this.m.remove(str + "_" + str2);
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
