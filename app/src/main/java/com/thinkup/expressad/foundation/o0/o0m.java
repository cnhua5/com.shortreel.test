package com.thinkup.expressad.foundation.o0;

import android.text.TextUtils;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o0m implements com.thinkup.expressad.on.o, Serializable {
    public static final String m = "callback_rule";
    public static final String n = "virtual_currency";
    public static final String o = "amount_max";
    public static final String o0 = "amount";
    public static final String om = "currency_id";
    public static final String on = "name";
    public static final String oo = "icon";
    private int m0 = 0;
    private int mo = 1;
    private String mm = "";
    private int mn = 1;
    private String n0 = "";
    private int no = 1;
    private String nm = "Virtual Item";

    private int m0() {
        return this.no;
    }

    private void n(int i) {
        this.mn = i;
    }

    private int o0() {
        return this.m0;
    }

    private String om() {
        return this.mm;
    }

    private String on() {
        return this.n0;
    }

    private int oo() {
        return this.mo;
    }

    public final String m() {
        return this.nm;
    }

    public final int o() {
        return this.mn;
    }

    private void m(int i) {
        this.mo = i;
    }

    private void n(String str) {
        this.n0 = str;
    }

    private void o(int i) {
        this.m0 = i;
    }

    private void o0(int i) {
        this.no = i;
    }

    private void m(String str) {
        this.mm = str;
    }

    public static o0m o(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            o0m o0mVar = new o0m();
            o0mVar.m0 = jSONObject.optInt("amount_max", 0);
            o0mVar.mo = jSONObject.optInt("callback_rule", 1);
            o0mVar.mm = jSONObject.optString("virtual_currency", "");
            o0mVar.n0 = jSONObject.optString("icon", "");
            o0mVar.no = jSONObject.optInt("currency_id", 1);
            if (jSONObject.has("amount")) {
                o0mVar.mn = jSONObject.optInt("amount", 1);
            }
            if (jSONObject.has("name")) {
                o0mVar.nm = jSONObject.optString("name", "Virtual Item");
            }
            return o0mVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void o0(String str) {
        this.nm = str;
    }

    public final JSONObject n() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("amount_max", this.m0);
            jSONObject.put("callback_rule", this.mo);
            jSONObject.put("virtual_currency", this.mm);
            jSONObject.put("amount", this.mn);
            jSONObject.put("icon", this.n0);
            jSONObject.put("currency_id", this.no);
            jSONObject.put("name", this.nm);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    private static o0m o(JSONObject jSONObject) {
        o0m o0mVar = new o0m();
        o0mVar.m0 = jSONObject.optInt("amount_max", 0);
        o0mVar.mo = jSONObject.optInt("callback_rule", 1);
        o0mVar.mm = jSONObject.optString("virtual_currency", "");
        o0mVar.n0 = jSONObject.optString("icon", "");
        o0mVar.no = jSONObject.optInt("currency_id", 1);
        if (jSONObject.has("amount")) {
            o0mVar.mn = jSONObject.optInt("amount", 1);
        }
        if (jSONObject.has("name")) {
            o0mVar.nm = jSONObject.optString("name", "Virtual Item");
        }
        return o0mVar;
    }
}
