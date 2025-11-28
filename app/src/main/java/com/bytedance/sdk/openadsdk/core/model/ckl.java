package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ckl {
    private final int fxn;
    private final int kg;

    public ckl(JSONObject jSONObject) {
        this.fxn = jSONObject.optInt("auto_click", 0);
        this.kg = jSONObject.optInt("hidden_bar", 0);
    }

    public int fxn() {
        return this.fxn;
    }

    public JSONObject gff() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            int i = this.fxn;
            if (i == 1) {
                jSONObject.put("auto_click", i);
            }
            if (this.kg == 1) {
                jSONObject.put("hidden_bar", 1);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean kg() {
        return this.kg == 1;
    }

    public static boolean fxn(jz jzVar) {
        if (jzVar == null || !jzVar.ew() || jzVar.en() == null) {
            return false;
        }
        return jzVar.en().kg();
    }
}
