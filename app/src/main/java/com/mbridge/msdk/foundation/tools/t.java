package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class t extends d {
    public int w;
    public int x;

    public t(Context context) {
        super(context);
        this.x = l0.v();
        this.w = l0.h();
    }

    @Override // com.mbridge.msdk.foundation.tools.d
    public JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dmt", this.x + "");
                jSONObject.put("dmf", this.w);
                return jSONObjectA;
            }
        } catch (JSONException e) {
            if (MBridgeConstans.DEBUG) {
                p0.b("DomainDeviceInfo", e.getMessage());
            }
        }
        return jSONObjectA;
    }
}
