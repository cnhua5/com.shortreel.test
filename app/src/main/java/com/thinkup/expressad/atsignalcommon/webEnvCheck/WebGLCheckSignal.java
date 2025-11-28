package com.thinkup.expressad.atsignalcommon.webEnvCheck;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class WebGLCheckSignal extends BaseWebGLCheckSignal {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final /* synthetic */ int f15104oOooOoOooO = 0;

    public void webglState(Object obj, String str) {
        try {
            new JSONObject(str).optInt("webgl");
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
