package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogPrepareResponse;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class iu implements b9<LogPrepareResponse> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        LogPrepareResponse logPrepareResponse = (LogPrepareResponse) a9Var;
        if (jSONObject == null) {
            return;
        }
        logPrepareResponse.a = jSONObject.optString("taskId");
        if (JSONObject.NULL.toString().equals(logPrepareResponse.a)) {
            logPrepareResponse.a = "";
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        LogPrepareResponse logPrepareResponse = (LogPrepareResponse) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = logPrepareResponse.a;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "taskId", logPrepareResponse.a);
        }
        return jSONObject;
    }
}
