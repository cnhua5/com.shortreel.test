package com.iab.omid.library.bytedance2.utils;

import android.os.Build;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class b {
    public static String a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    public static String b() {
        return "Android";
    }

    public static String c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    public static JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        c.a(jSONObject, "deviceType", a());
        c.a(jSONObject, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_OSAPIVERSION, c());
        c.a(jSONObject, "os", b());
        return jSONObject;
    }
}
