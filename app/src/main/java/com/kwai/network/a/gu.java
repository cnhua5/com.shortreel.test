package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.retrieve.azeroth.ObiwanConfig;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class gu implements b9<ObiwanConfig.LogConfig> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        ObiwanConfig.LogConfig logConfig = (ObiwanConfig.LogConfig) a9Var;
        if (jSONObject == null) {
            return;
        }
        logConfig.a = jSONObject.optInt("retryCount");
        logConfig.b = jSONObject.optInt("retryDelay");
        logConfig.c = jSONObject.optInt("timeout");
        logConfig.d = jSONObject.optInt("checkInterval");
        logConfig.e = jSONObject.optInt("maxUploadFileSize");
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        ObiwanConfig.LogConfig logConfig = (ObiwanConfig.LogConfig) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = logConfig.a;
        if (i != 0) {
            f.a(jSONObject, "retryCount", i);
        }
        int i2 = logConfig.b;
        if (i2 != 0) {
            f.a(jSONObject, "retryDelay", i2);
        }
        int i3 = logConfig.c;
        if (i3 != 0) {
            f.a(jSONObject, "timeout", i3);
        }
        int i4 = logConfig.d;
        if (i4 != 0) {
            f.a(jSONObject, "checkInterval", i4);
        }
        int i5 = logConfig.e;
        if (i5 != 0) {
            f.a(jSONObject, "maxUploadFileSize", i5);
        }
        return jSONObject;
    }
}
