package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.AdTrackInfo;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ot implements b9<AdTrackInfo.AdTrackUrl> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        AdTrackInfo.AdTrackUrl adTrackUrl = (AdTrackInfo.AdTrackUrl) a9Var;
        if (jSONObject == null) {
            return;
        }
        adTrackUrl.url = jSONObject.optString("url");
        if (JSONObject.NULL.toString().equals(adTrackUrl.url)) {
            adTrackUrl.url = "";
        }
        adTrackUrl.urlOpenType = jSONObject.optInt("urlOpenType");
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        AdTrackInfo.AdTrackUrl adTrackUrl = (AdTrackInfo.AdTrackUrl) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = adTrackUrl.url;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "url", adTrackUrl.url);
        }
        int i = adTrackUrl.urlOpenType;
        if (i != 0) {
            f.a(jSONObject, "urlOpenType", i);
        }
        return jSONObject;
    }
}
