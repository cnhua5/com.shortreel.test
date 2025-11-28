package com.thinkup.basead.mo;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.common.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n0.nn;
import com.thinkup.core.common.o0.o00;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.mn;
import com.thinkup.core.common.ooo.no;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o extends com.thinkup.core.common.n0.o {
    String m;
    String n;
    String o;
    int o0;
    String om;
    String on;
    int oo;

    public o(oom oomVar) {
        this.o = oomVar.o;
        this.m = oomVar.o0;
        this.n = oomVar.m;
        this.o0 = oomVar.m0;
        this.oo = oomVar.mo;
        this.om = oomVar.n0;
        this.on = oomVar.no;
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
        HashMap map = new HashMap();
        map.put("Content-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int n0() {
        return 34;
    }

    @Override // com.thinkup.core.common.n0.o
    public final com.thinkup.core.common.n0.m.o0 no() {
        return com.thinkup.core.common.n0.m.o0.o("request");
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
    public final JSONObject om() {
        return super.om();
    }

    @Override // com.thinkup.core.common.n0.o
    public final String on() {
        HashMap map = new HashMap();
        String strO = mn.o(oo().toString());
        String strO2 = mn.o(om().toString());
        map.put("p", strO);
        map.put(com.thinkup.core.common.n0.oo.n0o, strO2);
        map.put("request_id", this.m);
        map.put(o00.o.n, this.o);
        return new JSONObject(map).toString();
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject oo() throws JSONException {
        JSONObject jSONObjectOo = super.oo();
        try {
            jSONObjectOo.put("app_id", o0n.m().o00());
            jSONObjectOo.put(com.thinkup.core.common.n0.oo.onoo, this.n);
            jSONObjectOo.put("session_id", o0n.m().on(this.n));
            jSONObjectOo.put("t_g_id", this.o0);
            jSONObjectOo.put("gro_id", this.oo);
            String strOno = o0n.m().ono();
            if (!TextUtils.isEmpty(strOno)) {
                jSONObjectOo.put("sy_id", strOno);
            }
            String strOnm = o0n.m().onm();
            if (TextUtils.isEmpty(strOnm)) {
                o0n.m().mn(o0n.m().on0());
                jSONObjectOo.put("bk_id", o0n.m().on0());
            } else {
                jSONObjectOo.put("bk_id", strOnm);
            }
            jSONObjectOo.put("deny", no.o0o(o0n.m().on()));
            JSONObject jSONObjectO = com.thinkup.core.common.n0.oo.o(this.n);
            if (jSONObjectO != null) {
                jSONObjectOo.put("customs", jSONObjectO);
            }
        } catch (Exception unused) {
        }
        return jSONObjectOo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        if (!TextUtils.isEmpty(this.on)) {
            return this.on;
        }
        mo.o();
        return mo.o0();
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return obj;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i, Object obj) {
        if (obj == null) {
            o(i, -10001, "Return Empty Ad.", ErrorCode.getErrorCode(ErrorCode.noADError, "", ""));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(obj.toString());
            if (TextUtils.isEmpty(jSONObject.optString("data"))) {
                o(i, -10002, "Return Empty Ad.", ErrorCode.getErrorCode(ErrorCode.noADError, "", obj.toString()));
            } else {
                super.o(i, jSONObject);
            }
        } catch (Throwable unused) {
            o(i, nn.nn, "Return Empty Ad.", ErrorCode.getErrorCode(ErrorCode.noADError, "", obj.toString()));
        }
    }
}
