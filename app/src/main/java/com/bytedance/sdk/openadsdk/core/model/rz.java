package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rz {
    private fxn bh;
    private String fxn;
    private String gff;
    private String hm;
    private String kg;
    private JSONObject rb;

    public static class fxn {
        private JSONArray fxn;
        private JSONArray gff;
        private JSONArray kg;

        public JSONArray fxn() {
            return this.fxn;
        }

        public JSONArray gff() {
            return this.gff;
        }

        public JSONObject hm() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("image", this.fxn);
                jSONObject.put("fetch", this.kg);
                jSONObject.put("script", this.gff);
                return jSONObject;
            } catch (JSONException e) {
                e.getMessage();
                return jSONObject;
            }
        }

        public JSONArray kg() {
            return this.kg;
        }

        public void fxn(JSONArray jSONArray) {
            this.fxn = jSONArray;
        }

        public void gff(JSONArray jSONArray) {
            this.gff = jSONArray;
        }

        public void kg(JSONArray jSONArray) {
            this.kg = jSONArray;
        }

        public static fxn fxn(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
            fxn fxnVar = new fxn();
            fxnVar.fxn(jSONArrayOptJSONArray);
            fxnVar.kg(jSONObject.optJSONArray("fetch"));
            fxnVar.gff(jSONObject.optJSONArray("script"));
            return fxnVar;
        }
    }

    public fxn bh() {
        return this.bh;
    }

    public String fxn() {
        return this.fxn;
    }

    public String gff() {
        return this.gff;
    }

    public String hm() {
        return this.hm;
    }

    public String kg() {
        return this.kg;
    }

    public JSONObject rb() {
        return this.rb;
    }

    public JSONObject sg() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.fxn);
            jSONObject.put("md5", this.kg);
            jSONObject.put("url", this.gff);
            jSONObject.put("data", this.hm);
            jSONObject.put("custom_components", this.rb);
            fxn fxnVar = this.bh;
            if (fxnVar != null) {
                jSONObject.put("preload", fxnVar.hm());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static rz fxn(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        rz rzVar = new rz();
        rzVar.fxn = jSONObject.optString("id");
        rzVar.hm = jSONObject.optString("data");
        rzVar.gff = jSONObject.optString("url");
        rzVar.kg = jSONObject.optString("md5");
        rzVar.rb = jSONObject.optJSONObject("custom_components");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("preload");
        if (jSONObjectOptJSONObject != null) {
            rzVar.bh = fxn.fxn(jSONObjectOptJSONObject);
        }
        return rzVar;
    }
}
