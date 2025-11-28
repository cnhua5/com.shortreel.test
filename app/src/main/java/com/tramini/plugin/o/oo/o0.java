package com.tramini.plugin.o.oo;

import android.content.Context;
import com.tramini.plugin.o.m0.m0;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o0 extends o {
    @Override // com.tramini.plugin.o.oo.o
    public final String m() {
        com.tramini.plugin.o.o.o();
        return com.tramini.plugin.o.o.m();
    }

    @Override // com.tramini.plugin.o.oo.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.tramini.plugin.o.oo.o
    public final int o() {
        return 1;
    }

    @Override // com.tramini.plugin.o.oo.o
    public final byte[] o0() {
        try {
            return om().getBytes(com.thinkup.expressad.foundation.on.o.moo0);
        } catch (Exception unused) {
            return om().getBytes();
        }
    }

    @Override // com.tramini.plugin.o.oo.o
    public final boolean on() {
        return true;
    }

    @Override // com.tramini.plugin.o.oo.o
    public final JSONObject oo() throws JSONException {
        String str = "1";
        JSONObject jSONObject = new JSONObject();
        Context contextM = com.tramini.plugin.o.m.n.o().m();
        try {
            jSONObject.put("platform", "1");
            jSONObject.put("os_vn", com.tramini.plugin.o.m0.oo.m());
            jSONObject.put("os_vc", com.tramini.plugin.o.m0.oo.o());
            jSONObject.put("package_name", com.tramini.plugin.o.m0.oo.n(contextM));
            jSONObject.put("app_vn", com.tramini.plugin.o.m0.oo.m(contextM));
            jSONObject.put("app_vc", com.tramini.plugin.o.m0.oo.o(contextM));
            jSONObject.put("sdk_ver", "1.0.5");
            jSONObject.put("android_id", "");
            if (!m0.o(contextM)) {
                str = "0";
            }
            jSONObject.put(o.mo, str);
            jSONObject.put(o.mm, "5");
            com.tramini.plugin.m.m mVarM = com.tramini.plugin.m.n.o(contextM).m();
            if (mVarM != null && mVarM.o() != null) {
                if (mVarM.o().size() != 0) {
                    jSONObject.put("cached", new JSONObject(mVarM.o()));
                }
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    @Override // com.tramini.plugin.o.oo.o
    public final Object o(String str) {
        return str.trim();
    }
}
