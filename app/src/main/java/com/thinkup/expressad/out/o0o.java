package com.thinkup.expressad.out;

/* loaded from: classes7.dex */
public class o0o {
    private static com.thinkup.expressad.on.m o;

    private o0o() {
    }

    public static com.thinkup.expressad.on.m o() {
        if (o == null) {
            synchronized (o0o.class) {
                try {
                    if (o == null) {
                        o = new com.thinkup.expressad.on.m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }
}
