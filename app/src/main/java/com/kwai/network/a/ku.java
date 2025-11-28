package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogUploadTokenResponse;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ku implements b9<LogUploadTokenResponse> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        LogUploadTokenResponse logUploadTokenResponse = (LogUploadTokenResponse) a9Var;
        if (jSONObject == null) {
            return;
        }
        logUploadTokenResponse.a = jSONObject.optString("uploadToken");
        if (JSONObject.NULL.toString().equals(logUploadTokenResponse.a)) {
            logUploadTokenResponse.a = "";
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        LogUploadTokenResponse logUploadTokenResponse = (LogUploadTokenResponse) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = logUploadTokenResponse.a;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "uploadToken", logUploadTokenResponse.a);
        }
        return jSONObject;
    }
}
