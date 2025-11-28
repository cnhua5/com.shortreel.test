package com.thinkup.basead.m.oo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m {
    private Map<String, o> o = new HashMap();

    public static class o {
        private static final int o0 = 1;
        private static final int om = 3;
        private static final int oo = 2;
        public int m;
        public String n;
        public String o;

        private String o() {
            int i = this.m;
            return i != 2 ? i != 3 ? this.o : Matcher.quoteReplacement(this.n) : "";
        }
    }

    public final void o(JSONArray jSONArray) {
        this.o.clear();
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String strOptString = jSONObject.optString("macro");
                if (!TextUtils.isEmpty(strOptString)) {
                    o oVar = new o();
                    oVar.o = strOptString;
                    oVar.m = jSONObject.optInt("action", 1);
                    oVar.n = jSONObject.optString("value", "");
                    this.o.put(strOptString, oVar);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final String o(String str, String str2) {
        o oVar;
        Map<String, o> map = this.o;
        if (map == null || (oVar = map.get(str)) == null) {
            return str2;
        }
        int i = oVar.m;
        if (i == 2) {
            return "";
        }
        if (i != 3) {
            return oVar.o;
        }
        return Matcher.quoteReplacement(oVar.n);
    }
}
