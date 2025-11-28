package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import java.lang.reflect.Method;

/* loaded from: classes4.dex */
public class rmu {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context fxn = null;
    private static int gff = -1;
    private static volatile iwp<com.bytedance.sdk.openadsdk.hm.fxn> kg;

    public static class fxn {

        @SuppressLint({"StaticFieldLeak"})
        private static volatile Application fxn;

        static {
            try {
                Object objKg = kg();
                fxn = (Application) objKg.getClass().getMethod("getApplication", null).invoke(objKg, null);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.fxn("MyApplication", "application get failed", th);
            }
        }

        @Nullable
        public static Application fxn() {
            return fxn;
        }

        private static Object kg() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
                method.setAccessible(true);
                return method.invoke(null, null);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.fxn("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }

    public static Context fxn() {
        if (fxn == null) {
            kg(null);
        }
        return fxn;
    }

    public static iwp<com.bytedance.sdk.openadsdk.hm.fxn> gff() {
        if (kg == null) {
            synchronized (rmu.class) {
                try {
                    if (kg == null) {
                        kg = new jz(fxn);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kg;
    }

    public static com.bytedance.sdk.openadsdk.core.settings.bh hm() {
        return com.bytedance.sdk.openadsdk.core.settings.rlu.jt();
    }

    public static void kg(Context context) {
        if (fxn == null) {
            synchronized (rmu.class) {
                try {
                    if (fxn == null) {
                        if (context != null) {
                            fxn = context;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                fxn = applicationContext;
                            }
                            return;
                        }
                        try {
                            Application applicationFxn = fxn.fxn();
                            if (applicationFxn != null) {
                                fxn = applicationFxn;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static com.bytedance.sdk.openadsdk.ckl.gff.gff rb() {
        return !com.bytedance.sdk.openadsdk.core.settings.jq.fxn() ? com.bytedance.sdk.openadsdk.ckl.gff.hm.fxn() : com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn();
    }

    public static Context fxn(Context context) {
        if (context == null) {
            context = fxn();
        }
        if (context instanceof Application) {
            return context;
        }
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public static int kg() {
        Context contextFxn;
        if (gff < 0 && (contextFxn = fxn()) != null) {
            gff = ViewConfiguration.get(contextFxn).getScaledTouchSlop();
        }
        return gff;
    }
}
