package com.thinkup.expressad.videocommon.n;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class n {
    private int m;
    private String o;

    public n(String str, int i) {
        this.o = str;
        this.m = i;
    }

    private static n n() {
        return new n("Virtual Item", 1);
    }

    public final int m() {
        return this.m;
    }

    public final String o() {
        return this.o;
    }

    public String toString() {
        return "Reward{name='" + this.o + "', amount=" + this.m + AbstractJsonLexerKt.END_OBJ;
    }

    public static n m(String str) {
        n nVarN = null;
        try {
            com.thinkup.expressad.videocommon.oo.o oVarM = com.thinkup.expressad.videocommon.oo.n.o().m();
            if (TextUtils.isEmpty(str)) {
                nVarN = n();
            } else if (oVarM != null && oVarM.mo() != null) {
                nVarN = oVarM.mo().get(str);
            }
            return nVarN == null ? n() : nVarN;
        } catch (Exception e) {
            e.printStackTrace();
            return nVarN;
        }
    }

    public final void o(String str) {
        this.o = str;
    }

    public final void o(int i) {
        this.m = i;
    }

    public static Map<String, n> o(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                map.put(jSONObjectOptJSONObject.optString("id"), new n(jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optInt("amount")));
            }
            return map;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static n o(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            String strOptString = jSONObject.optString("name");
            int iOptInt = jSONObject.optInt("amount");
            jSONObject.optString("id");
            return new n(strOptString, iOptInt);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
