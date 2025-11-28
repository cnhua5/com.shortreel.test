package com.kwai.network.a;

import com.kwai.network.library.crash.CrashUploadRateConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class yt implements b9<CrashUploadRateConfig> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        CrashUploadRateConfig crashUploadRateConfig = (CrashUploadRateConfig) a9Var;
        if (jSONObject == null) {
            return;
        }
        crashUploadRateConfig.f13300oOOoooOOoo = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("appIdList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                crashUploadRateConfig.f13300oOOoooOOoo.add((String) jSONArrayOptJSONArray.opt(i));
            }
        }
        crashUploadRateConfig.f13297O000oO000o = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sdkVersionList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                crashUploadRateConfig.f13297O000oO000o.add((String) jSONArrayOptJSONArray2.opt(i2));
            }
        }
        crashUploadRateConfig.f13298O00ooO00oo = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("stacktraceList");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                crashUploadRateConfig.f13298O00ooO00oo.add((String) jSONArrayOptJSONArray3.opt(i3));
            }
        }
        crashUploadRateConfig.f13299O0O0oO0O0o = jSONObject.optDouble("crashUploadRate", new Double("1.0").doubleValue());
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        CrashUploadRateConfig crashUploadRateConfig = (CrashUploadRateConfig) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f.a(jSONObject, "appIdList", (List<?>) crashUploadRateConfig.f13300oOOoooOOoo);
        f.a(jSONObject, "sdkVersionList", (List<?>) crashUploadRateConfig.f13297O000oO000o);
        f.a(jSONObject, "stacktraceList", (List<?>) crashUploadRateConfig.f13298O00ooO00oo);
        f.a(jSONObject, "crashUploadRate", crashUploadRateConfig.f13299O0O0oO0O0o);
        return jSONObject;
    }
}
