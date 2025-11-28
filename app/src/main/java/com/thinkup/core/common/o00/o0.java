package com.thinkup.core.common.o00;

import android.content.Context;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.common.mo;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n0.m.on;
import com.thinkup.core.common.ooo.mn;
import com.thinkup.core.common.ooo.nn;
import com.thinkup.core.o0.n0;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o0 extends com.thinkup.core.common.n0.o {
    private Context m;
    private n0 m0;
    private String mm;
    private String mo;
    private int n;
    private String om;
    private com.thinkup.core.common.on.n0 on;
    boolean o = false;
    private String o0 = o0n.m().o00();
    private String oo = o0n.m().o0o();

    public o0(Context context, int i, String str, com.thinkup.core.common.on.n0 n0Var, n0 n0Var2, String str2, String str3) {
        this.m = context;
        this.n = i;
        this.on = n0Var;
        this.m0 = n0Var2;
        this.mo = str2;
        this.mm = str3;
        this.om = str;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        mo.o();
        return mo.on();
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m0() {
        return this.o0;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String mm() {
        return this.oo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> mn() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context mo() {
        return this.m;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        map.put("Content-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String nn() {
        return "2.0";
    }

    @Override // com.thinkup.core.common.n0.o
    public final com.thinkup.core.common.n0.m.o0 no() {
        return com.thinkup.core.common.n0.m.o0.o(on.n0);
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 1;
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() {
        return com.thinkup.core.common.n0.o.m(on());
    }

    @Override // com.thinkup.core.common.n0.o
    public final List<String> o0o() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(mo.omn.o);
        return arrayList;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String on() throws JSONException, NoSuchAlgorithmException {
        JSONObject jSONObject = new JSONObject();
        String strO = mn.o(oo().toString());
        String strN = nn.n(this.oo + "api_ver=2.0&common=" + strO + "&data=" + this.om + "&ss_a=" + this.n);
        try {
            jSONObject.put("common", strO);
            jSONObject.put("ss_a", this.n);
            jSONObject.put("data", this.om);
            jSONObject.put(com.thinkup.core.common.n0.oo.mmm, "2.0");
            jSONObject.put("sign", strN);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject oo() throws JSONException {
        JSONObject jSONObjectOo = super.oo();
        JSONObject jSONObjectOm = super.om();
        try {
            jSONObjectOo.put("app_id", this.o0);
            Iterator<String> itKeys = jSONObjectOm.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectOo.put(next, jSONObjectOm.opt(next));
            }
            Map<String, Object> mapNo = o0n.m().no();
            if (mapNo != null && mapNo.size() > 0) {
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
        return jSONObjectOo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
        try {
            if (ErrorCode.httpStatuException.equals(adError.getCode())) {
                com.thinkup.core.common.oo0.oo.o("1004658", this.mo, this.mm, this.on, this.m0, adError.getPlatformCode(), adError.getPlatformMSG());
            } else if (this.o) {
                com.thinkup.core.common.oo0.oo.o("1004658", this.mo, this.mm, this.on, this.m0, adError.getPlatformCode(), adError.getPlatformMSG());
            } else {
                this.o = true;
                com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.common.o00.o0.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        o0 o0Var = o0.this;
                        o0Var.o(0, ((com.thinkup.core.common.n0.o) o0Var).o0m);
                    }
                }, 5000L);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return obj;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }
}
