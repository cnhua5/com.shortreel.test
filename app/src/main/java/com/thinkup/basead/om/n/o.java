package com.thinkup.basead.om.n;

/* loaded from: classes7.dex */
public final class o {
    private static volatile m o;

    public static m m() {
        return o;
    }

    public static boolean o() {
        try {
            return o != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void o(m mVar) {
        o = mVar;
    }
}
