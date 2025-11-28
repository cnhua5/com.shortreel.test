package com.bytedance.sdk.openadsdk.core.tw;

import com.bytedance.sdk.component.sg.kg.hm;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.ums;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gff {
    public static void fxn(String str, long j) {
        JSONObject jSONObjectKg = kg(str, j);
        hm hmVarKg = com.bytedance.sdk.openadsdk.je.kg.kg().gff().kg();
        hmVarKg.kg(qhf.hm("/api/ad/union/sdk/stats/"));
        hmVarKg.hm(jSONObjectKg.toString());
        hmVarKg.fxn(6);
        hmVarKg.fxn("uploadFrequentEvent");
        hmVarKg.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.core.tw.gff.1
            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
            }

            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
                iOException.getMessage();
                if (gffVar != null) {
                    ums.fxn(gffVar.hm());
                }
            }
        });
    }

    private static JSONObject kg(String str, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "over_freq");
            jSONObject.put("rit", str);
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("timestamp", j);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
