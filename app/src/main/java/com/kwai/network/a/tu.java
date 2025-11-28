package com.kwai.network.a;

import com.kwai.network.library.datamonitor.bean.VersionRule;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class tu implements b9<VersionRule> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        VersionRule versionRule = (VersionRule) a9Var;
        if (jSONObject == null) {
            return;
        }
        versionRule.f13345oOOoooOOoo = jSONObject.optString("lowerLimit");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(versionRule.f13345oOOoooOOoo)) {
            versionRule.f13345oOOoooOOoo = "";
        }
        versionRule.f13344O000oO000o = jSONObject.optString("upperLimit");
        if (obj.toString().equals(versionRule.f13344O000oO000o)) {
            versionRule.f13344O000oO000o = "";
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        VersionRule versionRule = (VersionRule) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = versionRule.f13345oOOoooOOoo;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "lowerLimit", versionRule.f13345oOOoooOOoo);
        }
        String str2 = versionRule.f13344O000oO000o;
        if (str2 != null && !str2.equals("")) {
            f.b(jSONObject, "upperLimit", versionRule.f13344O000oO000o);
        }
        return jSONObject;
    }
}
