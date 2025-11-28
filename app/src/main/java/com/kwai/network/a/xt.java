package com.kwai.network.a;

import com.kwai.network.library.crash.model.CrashRation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class xt implements b9<CrashRation> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        CrashRation crashRation = (CrashRation) a9Var;
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rationMap");
        crashRation.a = new HashMap<>();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                crashRation.a.put(next, Double.valueOf(jSONObjectOptJSONObject.optDouble(next)));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        CrashRation crashRation = (CrashRation) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f.a(jSONObject, "rationMap", (Map) crashRation.a);
        return jSONObject;
    }
}
