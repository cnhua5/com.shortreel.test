package com.bytedance.sdk.openadsdk.core;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm {
    public static void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, str, "convert_track", jSONObject);
    }
}
