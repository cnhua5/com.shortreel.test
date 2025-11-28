package com.bytedance.sdk.openadsdk.dgx.fxn;

import com.bytedance.sdk.openadsdk.core.ils;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hie extends com.bytedance.sdk.component.fxn.je<JSONObject, JSONObject> {
    public static final HashSet<String> fxn = new HashSet<>(Arrays.asList("endcardDynamicCreatives", "multiOpenCovert", "speedVideoOrTimer", "openPlayable", "skipToNextAd"));
    private final ils kg;

    public hie(ils ilsVar) {
        this.kg = ilsVar;
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, ils ilsVar) {
        cklVar.fxn(fxn, new hie(ilsVar));
    }

    @Override // com.bytedance.sdk.component.fxn.hm
    public JSONObject fxn(String str, JSONObject jSONObject, com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        if ("endcardDynamicCreatives".equals(str)) {
            return this.kg.jq(jSONObject);
        }
        if ("multiOpenCovert".equals(str)) {
            this.kg.hie(jSONObject);
            return null;
        }
        if ("skipToNextAd".equals(str)) {
            this.kg.fxn(jSONObject, str);
            return null;
        }
        if ("speedVideoOrTimer".equals(str)) {
            return this.kg.tw(jSONObject);
        }
        if ("openPlayable".equals(str)) {
            return this.kg.sg(jSONObject);
        }
        return null;
    }
}
