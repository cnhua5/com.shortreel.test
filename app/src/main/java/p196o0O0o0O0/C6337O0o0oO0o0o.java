package p196o0O0o0O0;

import com.thinkup.expressad.om.o.m;
import org.json.JSONObject;
import p153OooOOOooOO.OoO0OOoO0O;
import p196o0O0o0O0.oOOoooOOoo;

/* renamed from: o0O0ʆo0O0ೃʆ.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C6337O0o0oO0o0o implements O0Oo0O0Oo0 {
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static long m16849oOOoooOOoo(OoO0OOoO0O ooO0OOoO0O, long j, JSONObject jSONObject) {
        return jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : ooO0OOoO0O.mo3883oOooOoOooO() + (j * 1000);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static oOOoooOOoo.C6338oOooooOooo m16850oOoOoOoO(JSONObject jSONObject) {
        return new oOOoooOOoo.C6338oOooooOooo(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static oOOoooOOoo.oOooOoOooO m16851oOooooOooo(JSONObject jSONObject) {
        return new oOOoooOOoo.oOooOoOooO(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false), jSONObject.optBoolean("collect_build_ids", false));
    }

    @Override // p196o0O0o0O0.O0Oo0O0Oo0
    /* renamed from: oOooOęoOooOၑę */
    public oOOoooOOoo mo16847oOooOoOooO(OoO0OOoO0O ooO0OOoO0O, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("settings_version", 0);
        int iOptInt2 = jSONObject.optInt("cache_duration", m.mmm0);
        return new oOOoooOOoo(m16849oOOoooOOoo(ooO0OOoO0O, iOptInt2, jSONObject), jSONObject.has("session") ? m16850oOoOoOoO(jSONObject.getJSONObject("session")) : m16850oOoOoOoO(new JSONObject()), m16851oOooooOooo(jSONObject.getJSONObject("features")), iOptInt, iOptInt2, jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d), jSONObject.optDouble("on_demand_backoff_base", 1.2d), jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60));
    }
}
