package com.thinkup.expressad.videocommon.oo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o {
    public static final int m = 1000;
    public static final int o = 1000;
    private long m0;
    private long mm;
    private long mo;
    private Map<String, Integer> n;
    private Map<String, com.thinkup.expressad.videocommon.n.n> o0;
    private long om;
    private long on;
    private long oo;

    private long mn() {
        return this.oo * 1000;
    }

    private long n0() {
        return this.om * 1000;
    }

    private Map<String, Integer> nm() {
        if (this.n == null) {
            HashMap map = new HashMap();
            this.n = map;
            map.put("1", 1000);
            this.n.put("9", 1000);
            this.n.put("8", 1000);
        }
        return this.n;
    }

    private static o nn() {
        o oVar = new o();
        HashMap map = new HashMap(5);
        map.put("1", 1000);
        map.put("9", 1000);
        map.put("8", 1000);
        HashMap map2 = new HashMap(3);
        map2.put("1", new com.thinkup.expressad.videocommon.n.n("Virtual Item", 1));
        oVar.n = map;
        oVar.o0 = map2;
        oVar.oo = 43200L;
        oVar.om = 5400L;
        oVar.on = com.thinkup.expressad.om.o.m.mmm;
        oVar.m0 = com.thinkup.expressad.om.o.m.mmm;
        oVar.mo = 5L;
        return oVar;
    }

    private long no() {
        return this.mm;
    }

    public final void m() {
        this.om = 5400L;
    }

    public final void m0() {
        this.mo = 5L;
    }

    public final JSONObject mm() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, Integer> map = this.n;
            if (map != null && map.size() > 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry<String, Integer> entry : this.n.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue().intValue());
                    }
                    jSONObject.put(m.o, jSONObject2);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            Map<String, com.thinkup.expressad.videocommon.n.n> map2 = this.o0;
            if (map2 != null && map2.size() > 0) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, com.thinkup.expressad.videocommon.n.n> entry2 : this.o0.entrySet()) {
                        JSONObject jSONObject3 = new JSONObject();
                        String key = entry2.getKey();
                        com.thinkup.expressad.videocommon.n.n value = entry2.getValue();
                        if (value != null) {
                            jSONObject3.put("name", value.o());
                            jSONObject3.put("amount", value.m());
                            jSONObject3.put("id", key);
                        }
                        jSONArray.put(jSONObject3);
                    }
                    jSONObject.put("reward", jSONArray);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            jSONObject.put("getpf", this.oo);
            jSONObject.put(m.om0, this.om);
            jSONObject.put("plct", this.on);
            jSONObject.put("dlct", this.m0);
            jSONObject.put(m.omn, this.mo);
            jSONObject.put("current_time", this.mm);
            return jSONObject;
        } catch (Exception e3) {
            e3.printStackTrace();
            return jSONObject;
        }
    }

    public final Map<String, com.thinkup.expressad.videocommon.n.n> mo() {
        return this.o0;
    }

    public final long n() {
        return this.on * 1000;
    }

    public final void o() {
        this.oo = 43200L;
    }

    public final void o0() {
        this.on = com.thinkup.expressad.om.o.m.mmm;
    }

    public final void om() {
        this.m0 = com.thinkup.expressad.om.o.m.mmm;
    }

    public final long on() {
        return this.mo;
    }

    public final long oo() {
        return this.m0;
    }

    private void o(long j) {
        this.mm = j;
    }

    public final void m(Map<String, com.thinkup.expressad.videocommon.n.n> map) {
        this.o0 = map;
    }

    public final void o(Map<String, Integer> map) {
        this.n = map;
    }

    private static o o(String str) {
        o oVar = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                o oVar2 = new o();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(m.o);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                        HashMap map = new HashMap();
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys != null && itKeys.hasNext()) {
                            String next = itKeys.next();
                            int iOptInt = jSONObjectOptJSONObject.optInt(next, 1000);
                            if (!TextUtils.isEmpty(next)) {
                                if (!TextUtils.isEmpty(next) && iOptInt == 0) {
                                    map.put(next, 1000);
                                } else {
                                    map.put(next, Integer.valueOf(iOptInt));
                                }
                            }
                        }
                        oVar2.n = map;
                    }
                    oVar2.o0 = com.thinkup.expressad.videocommon.n.n.o(jSONObject.optJSONArray("reward"));
                    oVar2.oo = jSONObject.optLong("getpf", 43200L);
                    oVar2.om = jSONObject.optLong(m.om0, 5400L);
                    oVar2.on = jSONObject.optLong("plct", com.thinkup.expressad.om.o.m.mmm);
                    oVar2.m0 = jSONObject.optLong("dlct", com.thinkup.expressad.om.o.m.mmm);
                    oVar2.mo = jSONObject.optLong(m.omn, 5L);
                    oVar2.mm = jSONObject.optLong("current_time");
                    return oVar2;
                } catch (Exception e) {
                    e = e;
                    oVar = oVar2;
                    e.printStackTrace();
                    return oVar;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return oVar;
    }
}
