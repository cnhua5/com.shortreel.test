package com.thinkup.core.common.n0;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.o0.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n extends o {
    private long m;
    private long n;
    private final com.thinkup.core.common.on.o0m o;

    public n(com.thinkup.core.common.on.o0m o0mVar) {
        this.o = o0mVar;
    }

    @Override // com.thinkup.core.common.n0.o
    public final boolean d_() {
        return true;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        com.thinkup.core.common.mo.o();
        return com.thinkup.core.common.mo.o0o();
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m0() {
        com.thinkup.core.common.on.o0m o0mVar = this.o;
        return o0mVar != null ? o0mVar.m() : "";
    }

    @Override // com.thinkup.core.common.n0.o
    public final String mm() {
        com.thinkup.core.common.on.o0m o0mVar = this.o;
        return o0mVar != null ? o0mVar.n() : "";
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> mn() {
        return Collections.EMPTY_MAP;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context mo() {
        return com.thinkup.core.common.n.o0n.m().on();
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int n0() {
        return 187;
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
        return arrayList;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String on() {
        try {
            HashMap map = new HashMap();
            String strO = com.thinkup.core.common.ooo.mn.o(oo().toString());
            String strO2 = com.thinkup.core.common.ooo.mn.o(om().toString());
            map.put(oo.mmm, nn());
            map.put("p", strO);
            map.put(oo.n0o, strO2);
            com.thinkup.core.common.on.o0m o0mVar = this.o;
            byte[] bArrO = o0mVar != null ? o0mVar.o() : null;
            if (bArrO != null && bArrO.length > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enc_d", new String(bArrO));
                map.put("p3", com.thinkup.core.common.ooo.mn.o(jSONObject.toString()));
            }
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
            map.put("sign", com.thinkup.core.common.ooo.nn.n(mm() + sb.toString()));
            return new JSONObject(map).toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject oo() {
        Object obj;
        JSONObject jSONObjectOo = super.oo();
        try {
            com.thinkup.core.common.on.o0m o0mVar = this.o;
            jSONObjectOo.put("app_id", o0mVar != null ? o0mVar.m() : "");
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
            try {
                JSONObject jSONObject = new JSONObject();
                com.thinkup.core.common.mo.n.o().o(jSONObject);
                if (jSONObject.length() > 0) {
                    jSONObjectOo.put(oo.on0o, jSONObject.toString());
                }
            } catch (Throwable unused) {
            }
            jSONObjectOo.putOpt(oo.on0m, 1);
            jSONObjectOo.put(oo.onmm, com.thinkup.core.common.n.o0n.m().onn());
            Pair<Integer, List<String>> pairM0n = com.thinkup.core.common.n.o0n.m().m0n();
            if (pairM0n != null && (obj = pairM0n.first) != null) {
                jSONObjectOo.put(oo.onmn, ((Integer) obj).intValue());
            }
        } catch (Throwable unused2) {
        }
        return jSONObjectOo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
        com.thinkup.core.common.oo0.oo.o(m.o.omn, adError.getPlatformCode(), adError.getPlatformMSG(), m(), "", "", "", (TUAdRequest) null);
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        com.thinkup.core.common.oo0.oo.o(m.o.omn, (String) null, this.m, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.n, (TUAdRequest) null);
        return obj;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i, o0o o0oVar) {
        this.m = System.currentTimeMillis();
        this.n = SystemClock.elapsedRealtime();
        super.o(i, o0oVar);
    }
}
