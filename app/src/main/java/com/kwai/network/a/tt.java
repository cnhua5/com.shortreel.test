package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNPackInfo;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class tt implements b9<KNPackInfo.VideoInfo.CDN> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        KNPackInfo.VideoInfo.CDN cdn = (KNPackInfo.VideoInfo.CDN) a9Var;
        if (jSONObject == null) {
            return;
        }
        cdn.url = jSONObject.optString("url");
        if (JSONObject.NULL.toString().equals(cdn.url)) {
            cdn.url = "";
        }
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) {
        KNPackInfo.VideoInfo.CDN cdn = (KNPackInfo.VideoInfo.CDN) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = cdn.url;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "url", cdn.url);
        }
        return jSONObject;
    }
}
