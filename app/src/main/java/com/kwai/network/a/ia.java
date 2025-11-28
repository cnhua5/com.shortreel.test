package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.library.customLogger.intenal.CustomEventRation;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ia {
    public static final ha a = new pa();
    public static final ha b = new qa();
    public static final ha c = new ma();
    public static final ha d = new ka();
    public static final ha e = new la();
    public static final ha f = new na();
    public static final ha g = new oa();

    public static void a() {
        ra.b.put("alliance_adLog_success", Double.valueOf(1.0d));
        try {
            g0 g0Var = (g0) ServiceManager.get(g0.class);
            ra.a = g0Var != null ? (CustomEventRation) g0Var.a(sa.CUSTOM_EVENT_RATION_SWITCH_KEY, CustomEventRation.class, new CustomEventRation()) : null;
        } catch (Exception e2) {
            nd.c("CustomLoggerConfig", "initCustomEventRation Error " + e2.getMessage());
        }
        n3 n3VarA = n3.a();
        ua uaVar = new ua();
        JSONObject jSONObject = new JSONObject();
        f.b(jSONObject, "riaidVersion", "1.0.1689593247");
        f.a(jSONObject, "sdkVersionCode", 10221);
        f.b(jSONObject, "sdkVersionName", "1.2.21");
        n3VarA.a(uaVar, jSONObject, false, true);
    }
}
