package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogStartResponse;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ju implements b9<LogStartResponse> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        LogStartResponse logStartResponse = (LogStartResponse) a9Var;
        if (jSONObject == null) {
            return;
        }
        logStartResponse.a = jSONObject.optBoolean("allow");
        logStartResponse.b = jSONObject.optString("extra");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(logStartResponse.b)) {
            logStartResponse.b = "";
        }
        logStartResponse.c = jSONObject.optString("tokenId");
        if (obj.toString().equals(logStartResponse.c)) {
            logStartResponse.c = "";
        }
        logStartResponse.d = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("appEndpointList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                logStartResponse.d.add((String) jSONArrayOptJSONArray.opt(i));
            }
        }
        logStartResponse.e = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("httpEndpointList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                logStartResponse.e.add((String) jSONArrayOptJSONArray2.opt(i2));
            }
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        LogStartResponse logStartResponse = (LogStartResponse) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        boolean z = logStartResponse.a;
        if (z) {
            f.a(jSONObject, "allow", z);
        }
        String str = logStartResponse.b;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "extra", logStartResponse.b);
        }
        String str2 = logStartResponse.c;
        if (str2 != null && !str2.equals("")) {
            f.b(jSONObject, "tokenId", logStartResponse.c);
        }
        f.a(jSONObject, "appEndpointList", (List<?>) logStartResponse.d);
        f.a(jSONObject, "httpEndpointList", (List<?>) logStartResponse.e);
        return jSONObject;
    }
}
