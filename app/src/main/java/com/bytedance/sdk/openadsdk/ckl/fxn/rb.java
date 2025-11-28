package com.bytedance.sdk.openadsdk.ckl.fxn;

import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rb {
    public static void fxn(final String str, final String str2, final int i, final String str3) {
        com.bytedance.sdk.openadsdk.ckl.gff.fxn(str, false, 10, new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.ckl.fxn.rb.1
            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", str2);
                jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                jSONObject.put("error_msg", str3);
                return hm.kg().fxn(str).kg(jSONObject.toString());
            }
        });
    }
}
