package com.kwai.network.a;

import com.kwai.network.library.customLogger.intenal.CustomEventRation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class zt implements b9<CustomEventRation> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        CustomEventRation customEventRation = (CustomEventRation) a9Var;
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rationMap");
        customEventRation.f13334oOOoooOOoo = new HashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                customEventRation.f13334oOOoooOOoo.put(next, Double.valueOf(jSONObjectOptJSONObject.optDouble(next)));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        CustomEventRation customEventRation = (CustomEventRation) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f.a(jSONObject, "rationMap", (Map) customEventRation.f13334oOOoooOOoo);
        return jSONObject;
    }
}
