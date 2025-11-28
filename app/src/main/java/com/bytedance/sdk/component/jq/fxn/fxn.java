package com.bytedance.sdk.component.jq.fxn;

/* loaded from: classes3.dex */
public class fxn {
    private static volatile fxn kg;
    private volatile kg fxn;

    private fxn() {
    }

    public static fxn fxn() {
        if (kg == null) {
            synchronized (fxn.class) {
                try {
                    if (kg == null) {
                        kg = new fxn();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kg;
    }

    public kg kg() {
        return this.fxn;
    }

    public void fxn(kg kgVar) {
        this.fxn = kgVar;
    }
}
