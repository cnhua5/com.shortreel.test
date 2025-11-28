package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNPackInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class uu implements b9<KNPackInfo.VideoInfo> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        KNPackInfo.VideoInfo videoInfo = (KNPackInfo.VideoInfo) a9Var;
        if (jSONObject == null) {
            return;
        }
        videoInfo.width = jSONObject.optInt("width");
        videoInfo.height = jSONObject.optInt("height");
        KNPackInfo.VideoInfo.CDN cdn = new KNPackInfo.VideoInfo.CDN();
        videoInfo.cdn = cdn;
        cdn.parseJson(jSONObject.optJSONObject("cdn"));
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        KNPackInfo.VideoInfo videoInfo = (KNPackInfo.VideoInfo) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = videoInfo.width;
        if (i != 0) {
            f.a(jSONObject, "width", i);
        }
        int i2 = videoInfo.height;
        if (i2 != 0) {
            f.a(jSONObject, "height", i2);
        }
        f.a(jSONObject, "cdn", (a9) videoInfo.cdn);
        return jSONObject;
    }
}
