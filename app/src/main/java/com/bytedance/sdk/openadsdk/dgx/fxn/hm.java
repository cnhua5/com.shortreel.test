package com.bytedance.sdk.openadsdk.dgx.fxn;

import com.bytedance.sdk.openadsdk.core.ils;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm extends com.bytedance.sdk.component.fxn.hm<JSONObject, JSONObject> {
    private final ils fxn;

    public hm(ils ilsVar) {
        this.fxn = ilsVar;
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, ils ilsVar) {
        cklVar.fxn("expressAdViewStartZoom", new hm(ilsVar));
    }

    @Override // com.bytedance.sdk.component.fxn.hm
    public JSONObject fxn(String str, JSONObject jSONObject, com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        this.fxn.hm(jSONObject);
        return null;
    }
}
