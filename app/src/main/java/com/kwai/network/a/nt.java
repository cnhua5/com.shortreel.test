package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.AdTrackInfo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class nt implements b9<AdTrackInfo> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        AdTrackInfo adTrackInfo = (AdTrackInfo) a9Var;
        if (jSONObject == null) {
            return;
        }
        adTrackInfo.actionType = jSONObject.optInt("actionType");
        adTrackInfo.adTrackUrl = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adTrackUrl");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                AdTrackInfo.AdTrackUrl adTrackUrl = new AdTrackInfo.AdTrackUrl();
                adTrackUrl.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                adTrackInfo.adTrackUrl.add(adTrackUrl);
            }
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        AdTrackInfo adTrackInfo = (AdTrackInfo) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = adTrackInfo.actionType;
        if (i != 0) {
            f.a(jSONObject, "actionType", i);
        }
        f.a(jSONObject, "adTrackUrl", (List<?>) adTrackInfo.adTrackUrl);
        return jSONObject;
    }
}
