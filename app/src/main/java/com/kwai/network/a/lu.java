package com.kwai.network.a;

import com.kwai.network.library.crash.config.BlockConfig;
import com.kwai.network.library.crash.config.MonitorConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class lu implements b9<MonitorConfig> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        MonitorConfig monitorConfig = (MonitorConfig) a9Var;
        if (jSONObject == null) {
            return;
        }
        BlockConfig blockConfig = new BlockConfig();
        monitorConfig.f13318oOOoooOOoo = blockConfig;
        blockConfig.parseJson(jSONObject.optJSONObject("blockConfig"));
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        MonitorConfig monitorConfig = (MonitorConfig) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f.a(jSONObject, "blockConfig", (a9) monitorConfig.f13318oOOoooOOoo);
        return jSONObject;
    }
}
