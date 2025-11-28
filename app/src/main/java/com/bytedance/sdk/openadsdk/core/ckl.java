package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;

/* loaded from: classes4.dex */
public class ckl {
    private final com.bytedance.sdk.openadsdk.utils.fxn fxn = new com.bytedance.sdk.openadsdk.utils.fxn();
    private boolean kg;

    public static class fxn {
        private static final ckl fxn = new ckl();
    }

    public static ckl fxn() {
        return fxn.fxn;
    }

    public boolean gff() {
        return this.kg;
    }

    public boolean hm() {
        return this.fxn.fxn();
    }

    public void kg() {
        try {
            Context contextFxn = rmu.fxn();
            if (contextFxn instanceof Application) {
                ((Application) contextFxn).registerActivityLifecycleCallbacks(this.fxn);
                this.kg = true;
            } else {
                if (contextFxn == null || contextFxn.getApplicationContext() == null) {
                    return;
                }
                ((Application) contextFxn.getApplicationContext()).registerActivityLifecycleCallbacks(this.fxn);
                this.kg = true;
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", th);
        }
    }

    public com.bytedance.sdk.openadsdk.utils.fxn rb() {
        return this.fxn;
    }

    public boolean fxn(boolean z) {
        return this.fxn.fxn(z);
    }
}
