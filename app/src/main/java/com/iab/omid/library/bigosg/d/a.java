package com.iab.omid.library.bigosg.d;

import android.os.Build;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a {
    public static String a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    public static String b() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    public static String c() {
        return "Android";
    }

    public static JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        b.a(jSONObject, "deviceType", a());
        b.a(jSONObject, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_OSAPIVERSION, b());
        b.a(jSONObject, "os", c());
        return jSONObject;
    }
}
