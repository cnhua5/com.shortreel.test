package com.thinkup.core.common.n0;

import android.content.Context;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.o0.o;
import com.thinkup.core.common.on.mom;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class n0 extends o {
    private static final String o = "n0";
    private final mom m;

    public n0(mom momVar) {
        this.m = momVar;
    }

    @Override // com.thinkup.core.common.n0.o
    public final boolean d_() {
        return true;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m0() {
        mom momVar = this.m;
        return momVar != null ? momVar.m() : "";
    }

    @Override // com.thinkup.core.common.n0.o
    public final String mm() {
        mom momVar = this.m;
        return momVar != null ? momVar.n() : "";
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> mn() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context mo() {
        mom momVar = this.m;
        if (momVar != null) {
            return momVar.o();
        }
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 1;
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() {
        try {
            return on().getBytes(com.thinkup.expressad.foundation.on.o.moo0);
        } catch (Exception unused) {
            return on().getBytes();
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final String on() throws JSONException {
        String string = oo().toString();
        String string2 = om().toString();
        HashMap map = new HashMap();
        String strO = com.thinkup.core.common.ooo.mn.o(string);
        String strO2 = com.thinkup.core.common.ooo.mn.o(string2);
        map.put("p", strO);
        map.put(oo.n0o, strO2);
        mom momVar = this.m;
        if (momVar != null) {
            JSONArray jSONArrayO0 = momVar.o0();
            if (jSONArrayO0 != null) {
                map.put(oo.onm0, com.thinkup.core.common.ooo.mn.o(jSONArrayO0.toString()));
            }
            map.put(o.C0542o.nn, this.m.oo());
        }
        Set<String> setKeySet = map.keySet();
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : setKeySet) {
                jSONObject.put(str, map.get(str));
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject oo() {
        JSONObject jSONObjectOo = super.oo();
        try {
            mom momVar = this.m;
            if (momVar != null) {
                jSONObjectOo.put("app_id", momVar.m());
                jSONObjectOo.put(oo.onoo, this.m.n());
                jSONObjectOo.put("t_g_id", this.m.om());
                jSONObjectOo.put("gro_id", this.m.on());
            }
        } catch (Throwable unused) {
        }
        return jSONObjectOo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        com.thinkup.core.common.mo.o();
        return com.thinkup.core.common.mo.no();
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return obj;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }
}
