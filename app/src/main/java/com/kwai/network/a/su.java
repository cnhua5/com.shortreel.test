package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.retrieve.azeroth.ObiwanConfig;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class su implements b9<ObiwanConfig.Task> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        ObiwanConfig.Task task = (ObiwanConfig.Task) a9Var;
        if (jSONObject == null) {
            return;
        }
        task.a = jSONObject.optString("taskId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(task.a)) {
            task.a = "";
        }
        task.b = jSONObject.optString("extraInfo");
        if (obj.toString().equals(task.b)) {
            task.b = "";
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        ObiwanConfig.Task task = (ObiwanConfig.Task) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = task.a;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "taskId", task.a);
        }
        String str2 = task.b;
        if (str2 != null && !str2.equals("")) {
            f.b(jSONObject, "extraInfo", task.b);
        }
        return jSONObject;
    }
}
