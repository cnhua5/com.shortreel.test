package com.thinkup.core.common.n0;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.on.mmo;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o0 extends o {
    int m;
    Context o;
    int om;
    List<String> oo;
    boolean on = false;
    String n = com.thinkup.core.common.n.o0n.m().o00();
    String o0 = com.thinkup.core.common.n.o0n.m().o0o();

    public o0(Context context, int i, List<String> list) {
        this.o = context;
        this.oo = list;
        this.m = list.size();
        this.om = i;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m0() {
        return this.n;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String mm() {
        return this.o0;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> mn() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context mo() {
        return this.o;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        map.put("Content-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int n0() {
        return 4;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 1;
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() {
        return o.m(on());
    }

    @Override // com.thinkup.core.common.n0.o
    public final boolean o00() {
        return true;
    }

    public final void o0n() {
        this.on = true;
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject om() throws JSONException {
        JSONObject jSONObjectOm = super.om();
        if (jSONObjectOm != null) {
            try {
                jSONObjectOm.put(oo.mno, this.om);
            } catch (Exception unused) {
            }
        }
        return jSONObjectOm;
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject oo() throws JSONException {
        JSONObject jSONObjectOo = super.oo();
        if (jSONObjectOo != null) {
            try {
                jSONObjectOo.put("app_id", this.n);
                jSONObjectOo.put("nw_ver", com.thinkup.core.common.ooo.no.on());
                Map<String, Object> mapNo = com.thinkup.core.common.n.o0n.m().no();
                if (mapNo != null) {
                    try {
                        if (mapNo.size() > 0) {
                            JSONObject jSONObject = new JSONObject();
                            for (String str : mapNo.keySet()) {
                                Object obj = mapNo.get(str);
                                if (obj != null) {
                                    jSONObject.put(str, obj.toString());
                                }
                            }
                            jSONObjectOo.put("custom", jSONObject);
                        }
                    } catch (Throwable unused) {
                    }
                }
                JSONArray jSONArray = new JSONArray();
                List<String> list = this.oo;
                if (list != null && list.size() > 0) {
                    for (String str2 : this.oo) {
                        if (!TextUtils.isEmpty(str2)) {
                            jSONArray.put(new JSONObject(str2));
                        }
                    }
                }
                jSONObjectOo.put("data", jSONArray);
            } catch (Exception unused2) {
            }
        }
        return jSONObjectOo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        com.thinkup.core.common.mo.o();
        return com.thinkup.core.common.mo.mo();
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i, o0o o0oVar) {
        if (!TextUtils.isEmpty(m())) {
            super.o(i, o0oVar);
        } else if (o0oVar != null) {
            o0oVar.onLoadFinish(i, Integer.valueOf(this.m));
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return Integer.valueOf(this.m);
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) throws JSONException {
        if (this.on) {
            JSONObject jSONObject = new JSONObject();
            Map<String, String> mapN = n();
            if (mapN != null) {
                try {
                    for (String str : mapN.keySet()) {
                        jSONObject.put(str, mapN.get(str));
                    }
                } catch (Exception unused) {
                }
            }
            String string = jSONObject.toString();
            String strOn = on();
            com.thinkup.core.common.oo0.o().o(1, m(), string, strOn, mmo.o(1001));
        }
    }

    private static String o(String str) {
        try {
            return URLEncoder.encode(str, com.thinkup.expressad.foundation.on.o.moo0);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }
}
