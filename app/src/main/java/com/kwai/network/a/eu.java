package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class eu implements b9<KNData> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        KNData kNData = (KNData) a9Var;
        if (jSONObject == null) {
            return;
        }
        kNData.a = jSONObject.optString("cliendReqId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(kNData.a)) {
            kNData.a = "";
        }
        kNData.b = jSONObject.optString("llsid");
        if (obj.toString().equals(kNData.b)) {
            kNData.b = "";
        }
        kNData.c = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("knAdInfo");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                KNAdInfo kNAdInfo = new KNAdInfo();
                kNAdInfo.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                kNData.c.add(kNAdInfo);
            }
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        KNData kNData = (KNData) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = kNData.a;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "cliendReqId", kNData.a);
        }
        String str2 = kNData.b;
        if (str2 != null && !str2.equals("")) {
            f.b(jSONObject, "llsid", kNData.b);
        }
        f.a(jSONObject, "knAdInfo", (List<?>) kNData.c);
        return jSONObject;
    }
}
