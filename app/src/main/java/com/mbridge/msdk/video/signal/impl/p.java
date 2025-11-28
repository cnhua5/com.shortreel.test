package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.tools.s;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p extends g {
    public void a(JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("device", new s(com.mbridge.msdk.foundation.controller.c.m().d()).a());
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
