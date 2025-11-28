package com.bytedance.sdk.openadsdk.dgx.fxn;

import com.bytedance.sdk.openadsdk.core.ils;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rmu extends com.bytedance.sdk.component.fxn.hm<JSONObject, JSONObject> {
    ils fxn;

    public rmu(ils ilsVar) {
        this.fxn = ilsVar;
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, ils ilsVar) {
        cklVar.fxn("stayDynamic", new rmu(ilsVar));
    }

    @Override // com.bytedance.sdk.component.fxn.hm
    public JSONObject fxn(String str, JSONObject jSONObject, com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        this.fxn.ud();
        return null;
    }
}
