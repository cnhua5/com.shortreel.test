package com.thinkup.expressad.atsignalcommon.bridge;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.o;
import com.thinkup.expressad.foundation.on.o.om;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class CommonJSBridgeImpUtils {
    public static int m = 0;
    public static int n = 1;
    public static final String o = "CommonJSBridgeImpUtils";

    /* renamed from: com.thinkup.expressad.atsignalcommon.bridge.CommonJSBridgeImpUtils$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                CommonJSBridgeImpUtils.o(o0Var.mom(), o0Var);
            } catch (Throwable th) {
                String str = CommonJSBridgeImpUtils.o;
                th.getMessage();
            }
        }
    }

    public static String buildClickJsonObject(float f, float f2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(o.mm0n, oom.o(o0n.m().on(), f));
            jSONObject2.put(o.mmo0, oom.o(o0n.m().on(), f2));
            jSONObject2.put(o.mmom, 0);
            jSONObject2.put(o.mmon, o0n.m().on().getResources().getConfiguration().orientation);
            jSONObject2.put(o.mmm0, oom.n(o0n.m().on()));
            jSONObject.put(o.mmoo, jSONObject2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public static void callbackExcep(Object obj, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", n);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            jSONObject.put("data", new JSONObject());
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static void callbackSuccess(Object obj, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", m);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str);
            jSONObject.put("data", jSONObject2);
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            callbackExcep(obj, e.getMessage());
            e.getMessage();
        }
    }

    public static String codeToJsonString(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            String string = jSONObject.toString();
            return !TextUtils.isEmpty(string) ? Base64.encodeToString(string.getBytes(), 2) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void increaseOfferFrequence(Object obj, JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                callbackExcep(obj, "data is empty");
                return;
            }
            o0 o0VarM = o0.m(jSONObjectOptJSONObject);
            if (o0VarM == null) {
                callbackExcep(obj, "data camapign is empty");
            } else {
                updateFrequence(o0VarM);
                callbackSuccess(obj, "");
            }
        } catch (Throwable th) {
            callbackExcep(obj, th.getMessage());
        }
    }

    private static void m(String str, o0 o0Var) {
        if (om.nm == null || TextUtils.isEmpty(o0Var.on00())) {
            return;
        }
        om.o(str, o0Var, "banner");
    }

    public static /* synthetic */ void o(String str, o0 o0Var) {
        if (om.nm == null || TextUtils.isEmpty(o0Var.on00())) {
            return;
        }
        om.o(str, o0Var, "banner");
    }

    public static void updateFrequence(o0 o0Var) {
        new Thread(new Runnable() { // from class: com.thinkup.expressad.atsignalcommon.bridge.CommonJSBridgeImpUtils.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    CommonJSBridgeImpUtils.o(o0Var.mom(), o0Var);
                } catch (Throwable th) {
                    String str = CommonJSBridgeImpUtils.o;
                    th.getMessage();
                }
            }
        }).start();
    }
}
