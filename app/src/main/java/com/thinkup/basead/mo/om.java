package com.thinkup.basead.mo;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.Command;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.common.mo;
import com.thinkup.core.common.on.mmo;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.oo0;
import com.thinkup.core.common.ooo.no;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class om extends com.thinkup.core.common.n0.o {
    JSONObject m;
    int n;
    String o;
    String o0;
    Map<String, Object> om;
    nn0 oo;

    public om(int i, nn0 nn0Var, String str, Map<String, Object> map) {
        this.n = i;
        this.oo = nn0Var;
        this.om = map;
        this.o0 = str;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m0() {
        return null;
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
        oon oonVarO0m;
        HashMap map = new HashMap();
        map.put("Content-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        nn0 nn0Var = this.oo;
        if (nn0Var != null && (oonVarO0m = nn0Var.o0m()) != null && com.thinkup.basead.m.m.o(this.n, oonVarO0m)) {
            String strM0 = no.m0();
            if (!TextUtils.isEmpty(strM0)) {
                map.put(Command.HTTP_HEADER_USER_AGENT, strM0);
            }
        }
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 1;
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() {
        return com.thinkup.core.common.n0.o.m(this.m.toString());
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() throws JSONException {
        try {
            if (!TextUtils.isEmpty(this.o0)) {
                this.m = new JSONObject(this.o0);
                for (Map.Entry<String, Object> entry : this.om.entrySet()) {
                    this.m.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        mo.o();
        String strOo = mo.oo();
        this.o = strOo;
        return strOo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return null;
    }

    public final void o(String str) throws JSONException {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.m.put("scenario", str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) throws JSONException {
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
        JSONObject jSONObject2 = this.m;
        oo0.o().o(1, m(), string, jSONObject2 != null ? jSONObject2.toString() : "", mmo.o(1000));
        com.thinkup.core.common.oo0.oo.o("tk", adError.getPlatformCode(), adError.getPlatformMSG(), this.o, "", "1", "", (TUAdRequest) null);
    }
}
