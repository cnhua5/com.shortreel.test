package com.bytedance.sdk.openadsdk.hm;

import android.app.ActivityManager;
import android.os.Build;
import com.bytedance.sdk.component.utils.dx;
import java.lang.reflect.Method;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class tw {
    private static Method fxn = null;
    private static Method gff = null;
    private static Method hm = null;
    private static Class<?> kg = null;
    private static boolean rb = false;

    static {
        kg();
    }

    public static JSONObject fxn() {
        Method method;
        List list;
        Method method2;
        Method method3;
        int i = Build.VERSION.SDK_INT;
        JSONObject jSONObject = null;
        if (i >= 35 && gff()) {
            kg();
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    ActivityManager activityManager = (ActivityManager) com.bytedance.sdk.openadsdk.core.rmu.fxn().getSystemService(ActivityManager.class);
                    if (activityManager != null && (method = fxn) != null && (list = (List) method.invoke(activityManager, 1)) != null && !list.isEmpty()) {
                        Object obj = list.get(0);
                        if (i >= 36 && obj != null && (method3 = gff) != null) {
                            jSONObject2.put("start_component", ((Integer) method3.invoke(obj, null)).intValue());
                        }
                        if (obj != null && (method2 = hm) != null) {
                            jSONObject2.put("start_reason", ((Integer) method2.invoke(obj, null)).intValue());
                        }
                    }
                    return jSONObject2;
                } catch (Throwable th) {
                    th = th;
                    jSONObject = jSONObject2;
                    dx.gff(th.getMessage(), new Object[0]);
                    return jSONObject;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return jSONObject;
    }

    private static boolean gff() {
        return com.bytedance.sdk.openadsdk.ums.fxn.fxn("s_i_e", 0) == 1;
    }

    private static void kg() {
        int i;
        if (rb || (i = Build.VERSION.SDK_INT) < 35) {
            return;
        }
        try {
            if (gff()) {
                fxn = ActivityManager.class.getMethod("getHistoricalProcessStartReasons", Integer.TYPE);
                Class<?> cls = Class.forName("android.app.ApplicationStartInfo");
                kg = cls;
                hm = cls.getMethod("getReason", null);
                if (i >= 36) {
                    gff = kg.getMethod("getStartComponent", null);
                }
                rb = true;
            }
        } catch (Throwable th) {
            dx.gff(th.getMessage(), new Object[0]);
        }
    }
}
