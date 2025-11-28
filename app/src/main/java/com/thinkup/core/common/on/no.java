package com.thinkup.core.common.on;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class no extends mnm {
    public o0mo m;
    public long n;
    public int o;

    @Override // com.thinkup.core.common.on.mnm
    public final JSONObject o() throws JSONException {
        JSONObject jSONObjectMmo = this.m.mmo(this.o);
        if (jSONObjectMmo != null) {
            try {
                jSONObjectMmo.put("sdk_time", this.n);
                return jSONObjectMmo;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONObjectMmo;
    }
}
