package com.thinkup.basead.mraid;

/* loaded from: classes7.dex */
public class om extends com.thinkup.core.express.o0.o {
    private static om o;

    private om() {
    }

    @Override // com.thinkup.core.express.o0.m
    public final void m(Object obj, String str) {
    }

    @Override // com.thinkup.core.express.o0.m
    public final void o(Object obj, String str) {
    }

    @Override // com.thinkup.core.express.o0.m
    public final void o(Object obj, String str, String str2) {
    }

    public static om o() {
        if (o == null) {
            synchronized (om.class) {
                try {
                    if (o == null) {
                        o = new om();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }
}
