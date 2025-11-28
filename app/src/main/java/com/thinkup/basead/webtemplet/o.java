package com.thinkup.basead.webtemplet;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o {
    public static final String o = "o";

    public static void m(Object obj, String str) throws JSONException {
        try {
            com.thinkup.basead.webtemplet.o.n.o().o(obj, str);
        } catch (Exception e) {
            o(obj, e.getMessage());
        }
    }

    public static void o(Object obj, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            jSONObject.put("data", new JSONObject());
            com.thinkup.basead.webtemplet.o.n.o().m(obj, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    public static void o(Object obj, JSONObject jSONObject) throws JSONException {
        try {
            new JSONObject().put("data", jSONObject);
            com.thinkup.basead.webtemplet.o.n.o().o(obj, jSONObject.toString());
        } catch (Exception e) {
            o(obj, e.getMessage());
        }
    }
}
