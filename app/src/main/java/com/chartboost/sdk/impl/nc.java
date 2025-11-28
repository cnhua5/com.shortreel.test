package com.chartboost.sdk.impl;

import android.os.Build;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class nc {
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
        vc.a(jSONObject, "deviceType", a());
        vc.a(jSONObject, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_OSAPIVERSION, c());
        vc.a(jSONObject, "os", b());
        return jSONObject;
    }
}
