package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.AdTrackInfo;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNPackInfo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class du implements b9<KNAdInfo> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        KNAdInfo kNAdInfo = (KNAdInfo) a9Var;
        if (jSONObject == null) {
            return;
        }
        kNAdInfo.campaignId = jSONObject.optLong("campaignId");
        kNAdInfo.unitId = jSONObject.optLong("unitId");
        kNAdInfo.creativeId = jSONObject.optLong("creativeId");
        kNAdInfo.knAdType = jSONObject.optInt("knAdType");
        kNAdInfo.sourceType = jSONObject.optInt("sourceType");
        kNAdInfo.price = jSONObject.optString("price");
        if (JSONObject.NULL.toString().equals(kNAdInfo.price)) {
            kNAdInfo.price = "";
        }
        KNPackInfo kNPackInfo = new KNPackInfo();
        kNAdInfo.knPackInfo = kNPackInfo;
        kNPackInfo.parseJson(jSONObject.optJSONObject("knPackInfo"));
        kNAdInfo.adTrackInfo = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adTrackInfo");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                AdTrackInfo adTrackInfo = new AdTrackInfo();
                adTrackInfo.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                kNAdInfo.adTrackInfo.add(adTrackInfo);
            }
        }
        kNAdInfo.llsid = jSONObject.optString("llsid");
        if (JSONObject.NULL.toString().equals(kNAdInfo.llsid)) {
            kNAdInfo.llsid = "";
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        KNAdInfo kNAdInfo = (KNAdInfo) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = kNAdInfo.campaignId;
        if (j != 0) {
            f.a(jSONObject, "campaignId", j);
        }
        long j2 = kNAdInfo.unitId;
        if (j2 != 0) {
            f.a(jSONObject, "unitId", j2);
        }
        long j3 = kNAdInfo.creativeId;
        if (j3 != 0) {
            f.a(jSONObject, "creativeId", j3);
        }
        int i = kNAdInfo.knAdType;
        if (i != 0) {
            f.a(jSONObject, "knAdType", i);
        }
        int i2 = kNAdInfo.sourceType;
        if (i2 != 0) {
            f.a(jSONObject, "sourceType", i2);
        }
        String str = kNAdInfo.price;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "price", kNAdInfo.price);
        }
        f.a(jSONObject, "knPackInfo", (a9) kNAdInfo.knPackInfo);
        f.a(jSONObject, "adTrackInfo", (List<?>) kNAdInfo.adTrackInfo);
        String str2 = kNAdInfo.llsid;
        if (str2 != null && !str2.equals("")) {
            f.b(jSONObject, "llsid", kNAdInfo.llsid);
        }
        return jSONObject;
    }
}
