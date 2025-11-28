package com.thinkup.basead.om.o0;

/* loaded from: classes7.dex */
public final class m {
    private static volatile o m = null;
    public static final String o = "262";

    private static o m() {
        return m;
    }

    private static boolean o() {
        try {
            return m != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void o(o oVar) {
        m = oVar;
    }
}
