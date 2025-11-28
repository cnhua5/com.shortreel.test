package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.retrieve.azeroth.ObiwanConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class nu implements b9<ObiwanConfig> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        ObiwanConfig obiwanConfig = (ObiwanConfig) a9Var;
        if (jSONObject == null) {
            return;
        }
        ObiwanConfig.LogConfig logConfig = new ObiwanConfig.LogConfig();
        obiwanConfig.a = logConfig;
        logConfig.parseJson(jSONObject.optJSONObject(com.thinkup.expressad.foundation.on.on.o.m.nno));
        obiwanConfig.b = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("taskList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                ObiwanConfig.Task task = new ObiwanConfig.Task();
                task.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                obiwanConfig.b.add(task);
            }
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        ObiwanConfig obiwanConfig = (ObiwanConfig) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f.a(jSONObject, com.thinkup.expressad.foundation.on.on.o.m.nno, (a9) obiwanConfig.a);
        f.a(jSONObject, "taskList", (List<?>) obiwanConfig.b);
        return jSONObject;
    }
}
