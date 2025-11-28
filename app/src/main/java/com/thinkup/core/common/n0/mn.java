package com.thinkup.core.common.n0;

import android.content.Context;
import com.thinkup.core.api.AdError;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class mn extends o {
    private static String o0n() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("app_id", com.thinkup.core.common.n.o0n.m().o00());
            jSONObject.put("domain", com.thinkup.core.common.om.n.o().m());
            jSONObject.put("t_type", com.thinkup.core.common.n.o0n.m().no0());
            jSONObject.put("sdk_ver", com.thinkup.core.common.n.mo.m);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m0() {
        return com.thinkup.core.common.n.o0n.m().o00();
    }

    @Override // com.thinkup.core.common.n0.o
    public final String mm() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> mn() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context mo() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final com.thinkup.core.common.n0.m.o0 no() {
        return com.thinkup.core.common.n0.m.o0.o(com.thinkup.core.common.n0.m.on.om);
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 1;
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() {
        return o0n().getBytes();
    }

    @Override // com.thinkup.core.common.n0.o
    public final boolean m(int i) {
        return false;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return obj;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        com.thinkup.core.common.mo.o();
        return com.thinkup.core.common.mo.nm();
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }
}
