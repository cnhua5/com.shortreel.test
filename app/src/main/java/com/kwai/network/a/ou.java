package com.kwai.network.a;

import com.kwai.network.library.datamonitor.bean.ReportCheckDataRule;
import com.kwai.network.library.datamonitor.bean.VersionRule;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ou implements b9<ReportCheckDataRule> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        ReportCheckDataRule reportCheckDataRule = (ReportCheckDataRule) a9Var;
        if (jSONObject == null) {
            return;
        }
        reportCheckDataRule.f13343oOOoooOOoo = jSONObject.optString("conditionScript");
        if (JSONObject.NULL.toString().equals(reportCheckDataRule.f13343oOOoooOOoo)) {
            reportCheckDataRule.f13343oOOoooOOoo = "";
        }
        reportCheckDataRule.f13340O000oO000o = jSONObject.optDouble("checkRate", new Double("1.0").doubleValue());
        reportCheckDataRule.f13341O00ooO00oo = jSONObject.optBoolean("ignore", new Boolean("false").booleanValue());
        VersionRule versionRule = new VersionRule();
        reportCheckDataRule.f13342O0O0oO0O0o = versionRule;
        versionRule.parseJson(jSONObject.optJSONObject("versionRule"));
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        ReportCheckDataRule reportCheckDataRule = (ReportCheckDataRule) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = reportCheckDataRule.f13343oOOoooOOoo;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "conditionScript", reportCheckDataRule.f13343oOOoooOOoo);
        }
        f.a(jSONObject, "checkRate", reportCheckDataRule.f13340O000oO000o);
        f.a(jSONObject, "ignore", reportCheckDataRule.f13341O00ooO00oo);
        f.a(jSONObject, "versionRule", (a9) reportCheckDataRule.f13342O0O0oO0O0o);
        return jSONObject;
    }
}
