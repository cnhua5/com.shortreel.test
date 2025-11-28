package com.thinkup.expressad.atsignalcommon.communication;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.o.om;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class m {
    public static int m = 0;
    public static int n = 1;
    public static final String o = "m";

    /* renamed from: com.thinkup.expressad.atsignalcommon.communication.m$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ o0 o;

        public AnonymousClass1(o0 o0Var) {
            this.o = o0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                m.o(this.o.mom(), this.o);
            } catch (Throwable th) {
                String str = m.o;
                th.getMessage();
            }
        }
    }

    private static void m(String str, o0 o0Var) {
        if (om.nm == null || TextUtils.isEmpty(o0Var.on00())) {
            return;
        }
        om.o(str, o0Var, "banner");
    }

    private static void o(Object obj, JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                o(obj, "data is empty");
                return;
            }
            o0 o0VarM = o0.m(jSONObjectOptJSONObject);
            if (o0VarM == null) {
                o(obj, "data camapign is empty");
                return;
            }
            new Thread(new AnonymousClass1(o0VarM)).start();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", m);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("id", "");
                jSONObject2.put("data", jSONObject3);
                m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception e) {
                o(obj, e.getMessage());
                e.getMessage();
            }
        } catch (Throwable th) {
            o(obj, th.getMessage());
        }
    }

    private static void m(Object obj, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", m);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str);
            jSONObject.put("data", jSONObject2);
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            o(obj, e.getMessage());
            e.getMessage();
        }
    }

    private static void o(o0 o0Var) {
        new Thread(new AnonymousClass1(o0Var)).start();
    }

    private static String o(float f, float f2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(com.thinkup.expressad.foundation.on.o.mm0n, oom.o(com.thinkup.expressad.foundation.m.m.n().oo(), f));
            jSONObject2.put(com.thinkup.expressad.foundation.on.o.mmo0, oom.o(com.thinkup.expressad.foundation.m.m.n().oo(), f2));
            jSONObject2.put(com.thinkup.expressad.foundation.on.o.mmom, 0);
            jSONObject2.put(com.thinkup.expressad.foundation.on.o.mmon, com.thinkup.expressad.foundation.m.m.n().oo().getResources().getConfiguration().orientation);
            jSONObject2.put(com.thinkup.expressad.foundation.on.o.mmm0, oom.n(com.thinkup.expressad.foundation.m.m.n().oo()));
            jSONObject.put(com.thinkup.expressad.foundation.on.o.mmoo, jSONObject2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    private static String o(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                return Base64.encodeToString(string.getBytes(), 2);
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void o(Object obj, String str) throws JSONException {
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

    public static /* synthetic */ void o(String str, o0 o0Var) {
        if (om.nm == null || TextUtils.isEmpty(o0Var.on00())) {
            return;
        }
        om.o(str, o0Var, "banner");
    }
}
