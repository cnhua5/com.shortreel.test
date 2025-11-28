package com.bytedance.sdk.openadsdk.hm.rb.kg;

import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.hm.rb.kg.gff;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn<T extends gff> {
    private jz fxn;
    private JSONObject gff;
    private T hm;
    private String kg;
    private boolean rb = false;

    public fxn(jz jzVar, String str, JSONObject jSONObject, T t) {
        this.fxn = jzVar;
        this.kg = str;
        this.gff = jSONObject;
        this.hm = t;
    }

    public jz fxn() {
        return this.fxn;
    }

    public JSONObject gff() {
        if (this.gff == null) {
            this.gff = new JSONObject();
        }
        return this.gff;
    }

    public T hm() {
        return this.hm;
    }

    public String kg() {
        return this.kg;
    }

    public boolean rb() {
        return this.rb;
    }

    public void fxn(boolean z) {
        this.rb = z;
    }
}
