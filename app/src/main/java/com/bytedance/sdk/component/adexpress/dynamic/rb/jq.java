package com.bytedance.sdk.component.adexpress.dynamic.rb;

import com.luck.picture.lib.config.PictureMimeType;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class jq {
    public static void fxn(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectBfa = com.bytedance.sdk.component.adexpress.kg.bfa(str);
        if (jSONObjectBfa == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectBfa.optJSONObject("values");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        fxn(jSONObjectOptJSONObject, jSONObject);
    }

    public static String kg(String str, String str2) {
        if (!com.bytedance.sdk.component.adexpress.hm.kg()) {
            return fxn.fxn(str);
        }
        if (str.indexOf(46) < 0) {
            str = str + PictureMimeType.PNG;
        }
        return str2 + "static/images/" + str;
    }

    public static JSONObject fxn(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectBfa = com.bytedance.sdk.component.adexpress.kg.bfa(str);
        if (jSONObjectBfa == null) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return fxn(jSONObject2, jSONObjectBfa.optJSONObject("themeValues"), jSONObject);
    }

    private static void fxn(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject2.has(next)) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static JSONObject fxn(JSONObject... jSONObjectArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return jSONObject;
    }

    public static String fxn(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectBfa = com.bytedance.sdk.component.adexpress.kg.bfa(str);
        if (jSONObjectBfa == null || (jSONObjectOptJSONObject = jSONObjectBfa.optJSONObject("values")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString("data");
    }

    public static String fxn(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectBfa = com.bytedance.sdk.component.adexpress.kg.bfa(str);
        if (jSONObjectBfa == null || (jSONObjectOptJSONObject = jSONObjectBfa.optJSONObject("values")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString(str2);
    }

    public static JSONObject fxn(JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONArray == null || jSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject("values");
    }
}
