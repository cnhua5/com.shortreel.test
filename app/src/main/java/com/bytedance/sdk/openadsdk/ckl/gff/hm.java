package com.bytedance.sdk.openadsdk.ckl.gff;

import com.thinkup.basead.webtemplet.o.m;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm {

    public static class fxn {
        public final String fxn;
        public final JSONObject kg;

        public fxn(String str, JSONObject jSONObject) throws JSONException {
            this.fxn = str;
            this.kg = jSONObject;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(m.n.o0);
            if (jSONObjectOptJSONObject != null) {
                try {
                    jSONObjectOptJSONObject.put("gaid", com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().kg());
                    jSONObject.put(m.n.o0, jSONObjectOptJSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static gff fxn() {
        return rb.fxn();
    }
}
