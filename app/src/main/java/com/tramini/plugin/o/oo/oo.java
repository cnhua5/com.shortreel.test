package com.tramini.plugin.o.oo;

import android.content.Context;
import com.tramini.plugin.o.m0.om;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class oo extends o {
    public static final int o00 = 10001;
    private String o0m;
    private JSONObject o0n;
    private Context o0o;
    private JSONObject oo0;

    public oo(Context context, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        this.o0o = context;
        this.o0m = str;
        this.o0n = jSONObject;
        this.oo0 = jSONObject2;
    }

    @Override // com.tramini.plugin.o.oo.o
    public final String m() {
        com.tramini.plugin.o.o0.n nVar = com.tramini.plugin.m.n.o(this.o0o).m().om().get(this.o0m);
        com.tramini.plugin.o.o.o();
        return nVar != null ? nVar.o : com.tramini.plugin.o.o.n();
    }

    @Override // com.tramini.plugin.o.oo.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        map.put("Content-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.tramini.plugin.o.oo.o
    public final int o() {
        return 1;
    }

    @Override // com.tramini.plugin.o.oo.o
    public final byte[] o0() {
        return o.m(om());
    }

    @Override // com.tramini.plugin.o.oo.o
    public final String om() throws JSONException, NoSuchAlgorithmException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectOo = oo();
        try {
            jSONObjectOo.put(o.mm, "5");
        } catch (Throwable unused) {
        }
        String strM = com.tramini.plugin.o.m0.n.m(jSONObjectOo.toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(this.oo0);
        String strM2 = com.tramini.plugin.o.m0.n.m(jSONArray.toString());
        String strO = om.o("d_version=1.0&dt=" + strM2 + "&cm=" + strM);
        try {
            jSONObject.put("cm", strM);
            jSONObject.put("dt", strM2);
            jSONObject.put("d_version", "1.0");
            jSONObject.put("d_sign", strO);
            jSONObject.put("pl_c", "5");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    @Override // com.tramini.plugin.o.oo.o
    public final boolean on() {
        return false;
    }

    @Override // com.tramini.plugin.o.oo.o
    public final JSONObject oo() {
        JSONObject jSONObject = this.o0n;
        return jSONObject == null ? super.oo() : jSONObject;
    }

    @Override // com.tramini.plugin.o.oo.o
    public final Object o(String str) {
        return str.trim();
    }
}
