package com.tramini.plugin.m;

import android.text.TextUtils;
import com.tramini.plugin.m.m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o {
    private Map<String, String> m;
    private Map<String, String> n;
    private JSONObject o;
    private Map<String, String> o0;

    private JSONObject m() {
        return this.o;
    }

    private Map<String, String> n() {
        return this.m;
    }

    private Map<String, String> o0() {
        return this.n;
    }

    public final void o(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(m.o.o);
        Map<String, String> mapO = o();
        if (TextUtils.isEmpty(strOptString) || this.o == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString2 = jSONObject2.optString(next);
                String str = mapO.get(next);
                jSONObject.put(next, this.o.opt(next));
                if (!TextUtils.equals(strOptString2, str)) {
                    com.tramini.plugin.o.o.o.o(next, strOptString2, str);
                    jSONObject2.put(next, str);
                }
            }
            jSONObject.put(m.o.o, jSONObject2.toString());
        } catch (Throwable unused) {
        }
    }

    public final void m(JSONObject jSONObject) {
        this.o = jSONObject;
    }

    public final void n(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(m.o.o);
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.optString(next));
                }
            } catch (Throwable unused) {
            }
        }
        this.m = map;
    }

    public final void o0(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(m.o.m);
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.optString(next));
                }
            } catch (Throwable unused) {
            }
        }
        this.n = map;
    }

    public final synchronized Map<String, String> o() {
        try {
            if (this.o0 == null) {
                HashMap map = new HashMap();
                this.o0 = map;
                Map<String, String> map2 = this.m;
                if (map2 != null) {
                    map.putAll(map2);
                }
                Map<String, String> map3 = this.n;
                if (map3 != null) {
                    this.o0.putAll(map3);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.o0;
    }
}
