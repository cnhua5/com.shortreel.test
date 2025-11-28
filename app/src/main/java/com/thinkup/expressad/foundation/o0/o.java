package com.thinkup.expressad.foundation.o0;

import android.text.TextUtils;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o implements com.thinkup.expressad.on.o, Serializable {
    private static String n = "o";
    public int m;
    public int o;

    private int m() {
        return this.o;
    }

    private int n() {
        return this.m;
    }

    private void o(int i) {
        this.o = i;
    }

    private void m(int i) {
        this.m = i;
    }

    public static o o(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            o oVar = new o();
            if (jSONObject.has("hlp")) {
                oVar.m = jSONObject.optInt("hlp");
            }
            if (jSONObject.has(com.thinkup.expressad.foundation.on.on.o.m.o0mn)) {
                oVar.o = jSONObject.optInt(com.thinkup.expressad.foundation.on.on.o.m.o0mn);
            }
            return oVar;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public final JSONObject o() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("hlp", this.m);
            jSONObject.put(com.thinkup.expressad.foundation.on.on.o.m.o0mn, this.o);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }
}
