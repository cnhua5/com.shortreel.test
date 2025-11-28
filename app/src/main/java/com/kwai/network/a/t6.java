package com.kwai.network.a;

import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class t6 {
    public static long a = 0;
    public static long b = 0;
    public static boolean c = true;

    @NotNull
    public static final t6 d = new t6();

    public final void a(@Nullable String str, @Nullable String str2, boolean z, @Nullable String str3) throws JSONException {
        if (z) {
            c = true;
        }
        if (a > 0) {
            b = System.currentTimeMillis() - a;
        }
        a = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", z ? 1 : 0);
        jSONObject.put("original_host", str);
        jSONObject.put("new_host", str2);
        jSONObject.put("error_message", str3);
        jSONObject.put("time_ms", b);
        a("domain_failover_hosts_switch", jSONObject);
    }

    public final void a(@Nullable String str, boolean z, long j, int i, @Nullable String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", str);
        jSONObject.put("success", z ? 1 : 0);
        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
        jSONObject.put("error_message", str2);
        jSONObject.put("time_ms", j);
        a("domain_failover_cdn_reqeust_finish", jSONObject);
    }

    public final void a(String str, JSONObject jSONObject) {
        if (c) {
            ((ja) ia.d).a(str, jSONObject);
        }
    }
}
