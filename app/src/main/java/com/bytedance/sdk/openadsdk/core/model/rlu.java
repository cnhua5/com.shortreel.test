package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import com.kuaishou.weapon.p0.t;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rlu {
    private String fxn;
    private int gff;
    private String kg;

    public String fxn() {
        return this.fxn;
    }

    public int gff() {
        return this.gff;
    }

    @Nullable
    public JSONObject hm() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(t.i, this.fxn);
            jSONObject.put("ft", this.gff);
            jSONObject.put("fu", this.kg);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public String kg() {
        return this.kg;
    }

    public void fxn(String str) {
        this.fxn = str;
    }

    public void kg(String str) {
        this.kg = str;
    }

    public void fxn(int i) {
        this.gff = i;
    }
}
