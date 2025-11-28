package com.thinkup.core.common.n0;

import android.content.Context;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.n.mo;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class on extends o {
    @Override // com.thinkup.core.common.n0.o
    public final boolean d_() {
        return true;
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
        return com.thinkup.core.common.n.o0n.m().o0o();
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
        HashMap map = new HashMap();
        map.put("Content-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final com.thinkup.core.common.n0.m.o0 no() {
        return com.thinkup.core.common.n0.m.o0.o(com.thinkup.core.common.n0.m.on.o0);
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
    public final String on() {
        HashMap map = new HashMap();
        String strO = com.thinkup.core.common.ooo.mn.o(oo().toString());
        map.put(oo.mmm, "1.0");
        map.put("p", strO);
        ArrayList<String> arrayList = new ArrayList(map.size());
        arrayList.addAll(map.keySet());
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(str);
            sb.append("=");
            sb.append(map.get(str));
        }
        try {
            map.put("sign", URLEncoder.encode(com.thinkup.core.common.ooo.nn.n(com.thinkup.core.common.n.o0n.m().o0o() + sb.toString()), com.thinkup.expressad.foundation.on.o.moo0));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return new JSONObject(map).toString();
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject oo() throws JSONException {
        JSONObject jSONObjectOo = super.oo();
        try {
            jSONObjectOo.put("app_id", com.thinkup.core.common.n.o0n.m().o00());
            jSONObjectOo.put("curr_ts", System.currentTimeMillis());
        } catch (Exception unused) {
        }
        return jSONObjectOo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        com.thinkup.core.common.mo.o();
        return com.thinkup.core.common.om.n.o().o(com.thinkup.core.common.mo.n0() ? mo.oo.m0n : mo.oo.o0m);
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return obj;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }
}
