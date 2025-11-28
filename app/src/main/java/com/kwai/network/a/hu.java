package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogEndResponse;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class hu implements b9<LogEndResponse> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        LogEndResponse logEndResponse = (LogEndResponse) a9Var;
        if (jSONObject == null) {
            return;
        }
        logEndResponse.a = jSONObject.optString("mFileDownloadUrl");
        if (JSONObject.NULL.toString().equals(logEndResponse.a)) {
            logEndResponse.a = "";
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        LogEndResponse logEndResponse = (LogEndResponse) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = logEndResponse.a;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "mFileDownloadUrl", logEndResponse.a);
        }
        return jSONObject;
    }
}
