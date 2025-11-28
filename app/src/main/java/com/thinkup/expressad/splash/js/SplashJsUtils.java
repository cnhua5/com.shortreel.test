package com.thinkup.expressad.splash.js;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.thinkup.core.common.o.nm;
import com.thinkup.core.express.o0.o;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.ooo;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.o.om;
import com.thinkup.expressad.m;
import com.thinkup.expressad.videocommon.m.no;
import com.thinkup.expressad.videocommon.m.on;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class SplashJsUtils {
    public static final String m = "onSystemResume";
    public static final String n = "onSystemDestory";
    public static final String o = "onSystemPause";
    private static String o0 = "SplashJsUtils";
    private static int om = 1;
    private static int oo;

    /* renamed from: com.thinkup.expressad.splash.js.SplashJsUtils$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                SplashJsUtils.o(o0Var.mom(), o0Var);
            } catch (Throwable th) {
                String unused = SplashJsUtils.o0;
                th.getMessage();
            }
        }
    }

    public static void callbackExcep(Object obj, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", om);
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
            jSONObject.put("code", oo);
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

    public static void fireOnJSBridgeConnected(WebView webView) {
        m0.o();
        o.o(webView);
    }

    public static void getFileInfo(Object obj, JSONObject jSONObject) throws JSONException {
        int i;
        int i2;
        boolean z;
        File file;
        JSONObject jSONObject2 = new JSONObject();
        int i3 = 1;
        if (jSONObject == null) {
            try {
                jSONObject2.put("code", 1);
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "params is null");
                m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            } catch (JSONException e) {
                e.getMessage();
                return;
            }
        }
        try {
            jSONObject2.put("code", 0);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "");
            JSONArray jSONArray = jSONObject.getJSONArray("resource");
            if (jSONArray == null || jSONArray.length() <= 0) {
                try {
                    jSONObject2.put("code", 1);
                    jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "resource is null");
                    m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    return;
                } catch (JSONException e2) {
                    e2.getMessage();
                    return;
                }
            }
            JSONArray jSONArray2 = new JSONArray();
            int length = jSONArray.length();
            int i4 = 0;
            while (i4 < length) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i4);
                String strOptString = jSONObject3.optString("ref", "");
                int i5 = jSONObject3.getInt("type");
                JSONObject jSONObject4 = new JSONObject();
                if (i5 != i3 || TextUtils.isEmpty(strOptString)) {
                    i = length;
                    i2 = i4;
                    z = false;
                    if (i5 == 2 && !TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("type", 2);
                        jSONObject5.put("path", on.o().m(strOptString) == null ? "" : on.o().m(strOptString));
                        jSONObject4.put(strOptString, jSONObject5);
                        jSONArray2.put(jSONObject4);
                    } else if (i5 == 3 && !TextUtils.isEmpty(strOptString)) {
                        try {
                            file = new File(strOptString);
                        } catch (Throwable th) {
                            if (m.o) {
                                th.printStackTrace();
                            }
                        }
                        String strConcat = (file.exists() && file.isFile() && file.canRead()) ? "file:////".concat(String.valueOf(strOptString)) : "";
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("type", 3);
                        jSONObject6.put("path", strConcat);
                        jSONObject4.put(strOptString, jSONObject6);
                        jSONArray2.put(jSONObject4);
                    } else if (i5 == 4 && !TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject7.put("type", 4);
                        jSONObject7.put("path", ooo.o(strOptString) == null ? "" : ooo.o(strOptString));
                        jSONObject4.put(strOptString, jSONObject7);
                        jSONArray2.put(jSONObject4);
                    }
                } else {
                    JSONObject jSONObject8 = new JSONObject();
                    no.o();
                    nm nmVarM = no.m(strOptString);
                    if (nmVarM != null) {
                        jSONObject8.put("type", i3);
                        i = length;
                        i2 = i4;
                        jSONObject8.put("videoDataLength", nmVarM.o0());
                        String strM = nmVarM.m();
                        if (TextUtils.isEmpty(strM)) {
                            jSONObject8.put("path", "");
                            jSONObject8.put("path4Web", "");
                        } else {
                            jSONObject8.put("path", strM);
                            jSONObject8.put("path4Web", strM);
                        }
                        if (nmVarM.n() == 100) {
                            jSONObject8.put("downloaded", 1);
                            z = false;
                        } else {
                            z = false;
                            jSONObject8.put("downloaded", 0);
                        }
                        jSONObject4.put(strOptString, jSONObject8);
                        jSONArray2.put(jSONObject4);
                    } else {
                        i = length;
                        i2 = i4;
                        z = false;
                    }
                }
                i4 = i2 + 1;
                length = i;
                i3 = 1;
            }
            jSONObject2.put("resource", jSONArray2);
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            return;
        } catch (Throwable th2) {
            jSONObject2.put("code", 1);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, th2.getLocalizedMessage());
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        }
        try {
            jSONObject2.put("code", 1);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, th2.getLocalizedMessage());
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (JSONException e3) {
            e3.getMessage();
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
        if (om.nn == null || TextUtils.isEmpty(o0Var.on00())) {
            return;
        }
        om.o(str, o0Var, om.om);
    }

    public static void sendEventToH5(WebView webView, String str, String str2) {
        m0.o();
        o.o(webView, str, str2);
    }

    public static void updateFrequence(o0 o0Var) {
        new Thread(new Runnable() { // from class: com.thinkup.expressad.splash.js.SplashJsUtils.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    SplashJsUtils.o(o0Var.mom(), o0Var);
                } catch (Throwable th) {
                    String unused = SplashJsUtils.o0;
                    th.getMessage();
                }
            }
        }).start();
    }

    public static /* synthetic */ void o(String str, o0 o0Var) {
        if (om.nn == null || TextUtils.isEmpty(o0Var.on00())) {
            return;
        }
        om.o(str, o0Var, om.om);
    }
}
