package com.bytedance.sdk.openadsdk.dgx.fxn;

import com.bytedance.sdk.openadsdk.core.ils;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class jq extends com.bytedance.sdk.component.fxn.hm<JSONObject, JSONObject> {
    private final ils fxn;
    private String kg;

    public jq(ils ilsVar, String str) {
        this.fxn = ilsVar;
        this.kg = str;
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, ils ilsVar) {
        cklVar.fxn("endcardDynamicCreatives", new jq(ilsVar, "endcardDynamicCreatives"));
        cklVar.fxn("multiOpenCovert", new jq(ilsVar, "multiOpenCovert"));
        cklVar.fxn("skipToNextAd", new jq(ilsVar, "skipToNextAd"));
        cklVar.fxn("speedVideoOrTimer", new jq(ilsVar, "speedVideoOrTimer"));
        cklVar.fxn("openPlayable", new jq(ilsVar, "openPlayable"));
    }

    @Override // com.bytedance.sdk.component.fxn.hm
    public JSONObject fxn(String str, JSONObject jSONObject, com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        if ("endcardDynamicCreatives".equals(this.kg)) {
            return this.fxn.jq(jSONObject);
        }
        if ("multiOpenCovert".equals(this.kg)) {
            this.fxn.hie(jSONObject);
            return null;
        }
        if ("skipToNextAd".equals(this.kg)) {
            this.fxn.fxn(jSONObject, this.kg);
            return null;
        }
        if ("speedVideoOrTimer".equals(this.kg)) {
            return this.fxn.tw(jSONObject);
        }
        if ("openPlayable".equals(this.kg)) {
            return this.fxn.sg(jSONObject);
        }
        return null;
    }
}
