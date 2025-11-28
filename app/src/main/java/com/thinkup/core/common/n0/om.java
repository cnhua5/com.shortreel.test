package com.thinkup.core.common.n0;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.common.n.mo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class om extends o {
    private static final String m = "om";
    public static final String o = "custom";
    private long m0;
    private Map<String, String> mm;
    private String mn;
    private Map<String, Object> mo;
    private String n;
    private String o0;
    private Context om;
    private long on;
    private String oo;

    public om(Context context, com.thinkup.core.common.on.oo0 oo0Var) {
        if (oo0Var == null) {
            return;
        }
        this.mo = com.thinkup.core.common.n.o0n.m().no();
        this.n = oo0Var.o();
        this.o0 = oo0Var.m();
        this.om = context;
        this.mm = oo0Var.o0();
        this.oo = oo0Var.n();
    }

    @Override // com.thinkup.core.common.n0.o
    public final boolean d_() {
        return true;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        if (!TextUtils.isEmpty(this.mn)) {
            return this.mn;
        }
        com.thinkup.core.common.mo.o();
        return com.thinkup.core.common.mo.m();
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
        return this.om;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public int n0() {
        return 187;
    }

    @Override // com.thinkup.core.common.n0.o
    public final com.thinkup.core.common.n0.m.o0 no() {
        return com.thinkup.core.common.n0.m.o0.o(com.thinkup.core.common.n0.m.on.m, this.n);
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
    public final List<String> o0o() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(mo.omn.o);
        arrayList.add("http_type");
        return arrayList;
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject om() {
        return super.om();
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject oo() throws JSONException {
        Object obj;
        JSONObject jSONObjectOo = super.oo();
        try {
            jSONObjectOo.put("app_id", this.n);
            jSONObjectOo.put("nw_ver", com.thinkup.core.common.ooo.no.on());
            String strOno = com.thinkup.core.common.n.o0n.m().ono();
            if (!TextUtils.isEmpty(strOno)) {
                jSONObjectOo.put("sy_id", strOno);
            }
            String strOnm = com.thinkup.core.common.n.o0n.m().onm();
            if (TextUtils.isEmpty(strOnm)) {
                com.thinkup.core.common.n.o0n.m().mn(com.thinkup.core.common.n.o0n.m().on0());
                jSONObjectOo.put("bk_id", com.thinkup.core.common.n.o0n.m().on0());
            } else {
                jSONObjectOo.put("bk_id", strOnm);
            }
            JSONObject jSONObjectO = oo.o();
            if (jSONObjectO != null) {
                jSONObjectOo.put("custom", jSONObjectO);
            }
            jSONObjectOo.put("deny", com.thinkup.core.common.ooo.no.o0o(com.thinkup.core.common.n.o0n.m().on()));
            if (com.thinkup.core.common.n.o0n.m().omm()) {
                jSONObjectOo.put("is_test", 1);
            }
            com.thinkup.core.common.m.m.o();
            jSONObjectOo.put("pil_offset", com.thinkup.core.common.m.m.m());
            Map<String, String> map = this.mm;
            if (map != null && map.size() != 0) {
                try {
                    jSONObjectOo.put("cached", new JSONObject(this.mm));
                } catch (Throwable unused) {
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                com.thinkup.core.common.mo.n.o().o(jSONObject);
                if (jSONObject.length() > 0) {
                    jSONObjectOo.put(oo.on0o, jSONObject.toString());
                }
            } catch (Throwable unused2) {
            }
            jSONObjectOo.putOpt(oo.on0m, 1);
            if (!TextUtils.isEmpty(this.oo)) {
                jSONObjectOo.put(oo.onon, this.oo);
            }
            jSONObjectOo.put(oo.onmm, com.thinkup.core.common.n.o0n.m().onn());
            Pair<Integer, List<String>> pairM0n = com.thinkup.core.common.n.o0n.m().m0n();
            if (pairM0n != null && (obj = pairM0n.first) != null) {
                jSONObjectOo.put(oo.onmn, ((Integer) obj).intValue());
            }
        } catch (JSONException unused3) {
        }
        return jSONObjectOo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i, o0o o0oVar) {
        this.on = System.currentTimeMillis();
        this.m0 = SystemClock.elapsedRealtime();
        super.o(i, o0oVar);
    }

    @Override // com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
        com.thinkup.core.common.oo0.oo.o("app", adError.getPlatformCode(), adError.getPlatformMSG(), m(), "", "", "", (TUAdRequest) null);
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) throws JSONException {
        try {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (this.mo != null) {
                    jSONObject.put("custom", new JSONObject(this.mo));
                }
            }
        } catch (Exception unused) {
        }
        com.thinkup.core.common.oo0.oo.o("app", (String) null, this.on, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.m0, (TUAdRequest) null);
        return obj;
    }

    public final om o(String str) {
        this.mn = str;
        return this;
    }
}
