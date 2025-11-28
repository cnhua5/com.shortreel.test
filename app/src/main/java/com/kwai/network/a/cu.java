package com.kwai.network.a;

import com.kwai.network.library.crash.config.FeatureConfig;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class cu implements b9<FeatureConfig> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        FeatureConfig featureConfig = (FeatureConfig) a9Var;
        if (jSONObject == null) {
            return;
        }
        featureConfig.f13317oOOoooOOoo = jSONObject.optString(com.thinkup.expressad.videocommon.oo.m.ooo);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(featureConfig.f13317oOOoooOOoo)) {
            featureConfig.f13317oOOoooOOoo = "";
        }
        featureConfig.f13311O000oO000o = jSONObject.optString("pluginListenerName");
        if (obj.toString().equals(featureConfig.f13311O000oO000o)) {
            featureConfig.f13311O000oO000o = "";
        }
        featureConfig.f13312O00ooO00oo = jSONObject.optString("reportMethodName");
        if (obj.toString().equals(featureConfig.f13312O00ooO00oo)) {
            featureConfig.f13312O00ooO00oo = "";
        }
        featureConfig.f13313O0O0oO0O0o = jSONObject.optString("otherProxyClassName");
        if (obj.toString().equals(featureConfig.f13313O0O0oO0O0o)) {
            featureConfig.f13313O0O0oO0O0o = "";
        }
        featureConfig.f13314O0OOoO0OOo = jSONObject.optString("otherFieldName");
        if (obj.toString().equals(featureConfig.f13314O0OOoO0OOo)) {
            featureConfig.f13314O0OOoO0OOo = "";
        }
        featureConfig.f13315O0Oo0O0Oo0 = jSONObject.optString("otherLevelFieldName");
        if (obj.toString().equals(featureConfig.f13315O0Oo0O0Oo0)) {
            featureConfig.f13315O0Oo0O0Oo0 = "";
        }
        featureConfig.f13316O0OooO0Ooo = jSONObject.optString("blockTag");
        if (obj.toString().equals(featureConfig.f13316O0OooO0Ooo)) {
            featureConfig.f13316O0OooO0Ooo = "";
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        FeatureConfig featureConfig = (FeatureConfig) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = featureConfig.f13317oOOoooOOoo;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, com.thinkup.expressad.videocommon.oo.m.ooo, featureConfig.f13317oOOoooOOoo);
        }
        String str2 = featureConfig.f13311O000oO000o;
        if (str2 != null && !str2.equals("")) {
            f.b(jSONObject, "pluginListenerName", featureConfig.f13311O000oO000o);
        }
        String str3 = featureConfig.f13312O00ooO00oo;
        if (str3 != null && !str3.equals("")) {
            f.b(jSONObject, "reportMethodName", featureConfig.f13312O00ooO00oo);
        }
        String str4 = featureConfig.f13313O0O0oO0O0o;
        if (str4 != null && !str4.equals("")) {
            f.b(jSONObject, "otherProxyClassName", featureConfig.f13313O0O0oO0O0o);
        }
        String str5 = featureConfig.f13314O0OOoO0OOo;
        if (str5 != null && !str5.equals("")) {
            f.b(jSONObject, "otherFieldName", featureConfig.f13314O0OOoO0OOo);
        }
        String str6 = featureConfig.f13315O0Oo0O0Oo0;
        if (str6 != null && !str6.equals("")) {
            f.b(jSONObject, "otherLevelFieldName", featureConfig.f13315O0Oo0O0Oo0);
        }
        String str7 = featureConfig.f13316O0OooO0Ooo;
        if (str7 != null && !str7.equals("")) {
            f.b(jSONObject, "blockTag", featureConfig.f13316O0OooO0Ooo);
        }
        return jSONObject;
    }
}
