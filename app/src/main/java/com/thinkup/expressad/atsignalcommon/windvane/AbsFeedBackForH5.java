package com.thinkup.expressad.atsignalcommon.windvane;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class AbsFeedBackForH5 extends BaseAbsFeedBackForH5 {
    @Override // com.thinkup.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5
    public void getCacheKey(Object obj, String str) {
        try {
            com.thinkup.expressad.atsignalcommon.o0.o.o().o(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
            th.printStackTrace();
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5
    public void startShake(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.optInt("deviceMotionUpdateInterval", 1);
                com.thinkup.expressad.atsignalcommon.o0.o.o().o(obj, ((m) obj).o, jSONObject.optString("oldCache", ""), jSONObject.optString("cache", ""));
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
        }
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5
    public void stopShake(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                com.thinkup.expressad.atsignalcommon.o0.o.o().o(obj, ((m) obj).o, new JSONObject(str).optString("cache", ""));
            }
            callbackSuccess(obj);
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
        }
    }
}
