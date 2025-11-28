package com.thinkup.core.o0;

import android.text.TextUtils;
import com.thinkup.core.o0.m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class oo {
    private Map<String, String> m;
    private Map<String, String> n;
    private JSONObject o;
    final String o0 = oo.class.getSimpleName();
    private Map<String, String> oo;

    public final void m(JSONObject jSONObject) {
        this.o = jSONObject;
    }

    public final void n(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("cached");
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

    public final void o(JSONObject jSONObject, String str) {
        String strOptString = jSONObject.optString("cached");
        Map<String, String> mapOmmn = ommn();
        if (!TextUtils.isEmpty(strOptString) && this.o != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString2 = jSONObject2.optString(next);
                    String str2 = mapOmmn.get(next);
                    jSONObject.put(next, this.o.opt(next));
                    if (!TextUtils.equals(strOptString2, str2)) {
                        com.thinkup.core.common.oo0.oo.o(str, TextUtils.isEmpty(str) ? "1" : "2", next, strOptString2, str2);
                        jSONObject2.put(next, str2);
                    }
                }
                jSONObject.put("cached", jSONObject2.toString());
            } catch (Throwable unused) {
            }
        }
        if (this instanceof m) {
            try {
                if (!TextUtils.isEmpty(((m) this).n0()) && ((m) this).nn() != null && ((m) this).nn().size() > 0 && !TextUtils.equals(((m) this).n0(), jSONObject.optString(m.o.m0, ""))) {
                    Iterator<String> it = ((m) this).nn().iterator();
                    while (it.hasNext()) {
                        com.thinkup.core.common.res.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.ooo.nn.o(it.next()));
                    }
                }
                if (!TextUtils.isEmpty(((m) this).no()) && ((m) this).o0o() != null && ((m) this).o0o().size() > 0 && !TextUtils.equals(((m) this).no(), jSONObject.optString(m.o.mo, ""))) {
                    Iterator<String> it2 = ((m) this).o0o().iterator();
                    while (it2.hasNext()) {
                        com.thinkup.core.common.res.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.ooo.nn.o(it2.next()));
                    }
                }
                if (TextUtils.isEmpty(((m) this).nm()) || ((m) this).o00() == null || ((m) this).o00().size() <= 0 || TextUtils.equals(((m) this).nm(), jSONObject.optString(m.o.mm, ""))) {
                    return;
                }
                Iterator<String> it3 = ((m) this).o00().iterator();
                while (it3.hasNext()) {
                    com.thinkup.core.common.res.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.ooo.nn.o(it3.next()));
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void o0(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(com.thinkup.core.common.n0.oo.o0o0);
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

    public final boolean ommm() {
        Map<String, String> map = this.n;
        return map == null || map.size() == 0;
    }

    public final synchronized Map<String, String> ommn() {
        try {
            if (this.oo == null) {
                HashMap map = new HashMap();
                this.oo = map;
                Map<String, String> map2 = this.m;
                if (map2 != null) {
                    map.putAll(map2);
                }
                Map<String, String> map3 = this.n;
                if (map3 != null) {
                    this.oo.putAll(map3);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.oo;
    }

    private Map<String, String> m() {
        return this.m;
    }

    private Map<String, String> n() {
        return this.n;
    }

    private JSONObject o() {
        return this.o;
    }
}
