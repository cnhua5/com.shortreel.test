package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNPackInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class fu implements b9<KNPackInfo> {
    @Override // com.kwai.network.a.b9
    public void a(a9 a9Var, JSONObject jSONObject) {
        KNPackInfo kNPackInfo = (KNPackInfo) a9Var;
        if (jSONObject == null) {
            return;
        }
        kNPackInfo.riaidBase64Str = jSONObject.optString("riaidBase64Str");
        if (JSONObject.NULL.toString().equals(kNPackInfo.riaidBase64Str)) {
            kNPackInfo.riaidBase64Str = "";
        }
        KNPackInfo.VideoInfo videoInfo = new KNPackInfo.VideoInfo();
        kNPackInfo.videoInfo = videoInfo;
        videoInfo.parseJson(jSONObject.optJSONObject("videoInfo"));
    }

    @Override // com.kwai.network.a.b9
    public JSONObject b(a9 a9Var, JSONObject jSONObject) throws JSONException {
        KNPackInfo kNPackInfo = (KNPackInfo) a9Var;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = kNPackInfo.riaidBase64Str;
        if (str != null && !str.equals("")) {
            f.b(jSONObject, "riaidBase64Str", kNPackInfo.riaidBase64Str);
        }
        f.a(jSONObject, "videoInfo", (a9) kNPackInfo.videoInfo);
        return jSONObject;
    }
}
