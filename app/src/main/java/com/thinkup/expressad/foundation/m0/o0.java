package com.thinkup.expressad.foundation.m0;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.thinkup.expressad.atsignalcommon.webEnvCheck.WebEnvCheckEntry;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o0 {
    private static String m = "";
    private static String n = "";
    private static String o = null;
    private static boolean o0 = false;
    private static boolean om = false;
    private static boolean oo = false;

    private static void m() {
    }

    private static String n() {
        if (o0) {
            return m;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            int i = com.thinkup.core.common.ooo.no.o00() == 2 ? 0 : 1;
            String strNn = com.thinkup.core.common.ooo.no.nn();
            jSONObject.put("status", i);
            jSONObject.put("amazonId", strNn);
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                n = string;
                m = com.thinkup.core.express.o.o.o(string);
            }
        } catch (Throwable unused) {
        }
        o0 = true;
        return m;
    }

    public static void o(Context context) {
        if (context == null) {
            return;
        }
        try {
            WebEnvCheckEntry.class.getMethod("check", Context.class).invoke(WebEnvCheckEntry.class.newInstance(), context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static boolean m(Context context) {
        try {
        } catch (Exception unused) {
            oo = false;
        }
        if (om) {
            return oo;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            oo = context.getPackageManager().checkPermission(com.thinkup.core.express.o.o.m("DkP3hrKuHoPMH+zwL+fALkK/WQc5x5zH+TcincKNNVfWNVJcVM=="), context.getPackageName()) == 0;
        } else {
            oo = true;
        }
        om = true;
        return oo;
    }

    public static String o() {
        if (TextUtils.isEmpty(n) && !o0) {
            n();
        }
        return n;
    }
}
