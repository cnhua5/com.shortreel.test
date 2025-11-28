package com.thinkup.expressad.atsignalcommon.windvane;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class MvBridge extends AbsFeedBackForH5 {
    public void getDeviceInfo(Object obj, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("a", "hello fail");
            om.o().m(obj, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    public void getTitle(Object obj, String str) throws JSONException {
        m mVar = (m) obj;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("a", "hello succ");
            om.o().o(obj, jSONObject.toString());
            om.o().o(mVar, "receiveMessage", jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    public void openWindow(Object obj, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("a", "hello succ");
            om.o().o(obj, jSONObject.toString());
        } catch (Exception unused) {
        }
    }
}
