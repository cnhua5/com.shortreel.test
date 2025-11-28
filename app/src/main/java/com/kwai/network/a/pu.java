package com.kwai.network.a;

import com.kwai.network.library.log.obiwan.obiwan.upload.model.StartExtra;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class pu implements b9<StartExtra> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        StartExtra startExtra = (StartExtra) a9Var;
        if (jSONObject == null) {
            return;
        }
        startExtra.a = jSONObject.optString("cmd");
        if (JSONObject.NULL.toString().equals(startExtra.a)) {
            startExtra.a = "";
        }
        startExtra.b = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pathList");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                startExtra.b.add((String) jSONArrayOptJSONArray.opt(i));
            }
        }
        startExtra.c = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("dateRangeList");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                startExtra.c.add((Long) jSONArrayOptJSONArray2.opt(i2));
            }
        }
        startExtra.d = jSONObject.optInt("networkType");
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        StartExtra startExtra = (StartExtra) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = startExtra.a;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "cmd", startExtra.a);
        }
        f.a(jSONObject, "pathList", (List<?>) startExtra.b);
        f.a(jSONObject, "dateRangeList", (List<?>) startExtra.c);
        int i = startExtra.d;
        if (i != 0) {
            f.a(jSONObject, "networkType", i);
        }
        return jSONObject;
    }
}
