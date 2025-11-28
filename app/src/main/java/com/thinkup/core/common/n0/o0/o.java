package com.thinkup.core.common.n0.o0;

import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.mmo;
import com.thinkup.core.common.oo0;
import com.thinkup.core.common.ooo.mn;
import com.thinkup.core.common.ooo.nn;
import com.thinkup.core.common.ooo.no;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o extends o0 {
    int m;
    boolean n;
    private final String n0 = o.class.getSimpleName();
    List<String> o;

    public o(List<String> list) {
        this.o = list;
        this.m = list.size();
    }

    private String mm() throws JSONException {
        JSONObject jSONObjectM0 = super.m0();
        JSONObject jSONObjectMo = super.mo();
        if (jSONObjectM0 != null) {
            try {
                jSONObjectM0.put("app_id", o0n.m().o00());
                jSONObjectM0.put("nw_ver", no.on());
                JSONArray jSONArray = new JSONArray();
                List<String> list = this.o;
                if (list != null && list.size() > 0) {
                    for (String str : this.o) {
                        if (!TextUtils.isEmpty(str)) {
                            jSONArray.put(new JSONObject(str));
                        }
                    }
                }
                jSONObjectM0.put("data", jSONArray);
            } catch (Exception unused) {
            }
        }
        if (jSONObjectMo != null) {
            try {
                jSONObjectMo.put(com.thinkup.core.common.n0.oo.mno, this.mm);
                jSONObjectMo.put(com.thinkup.core.common.n0.oo.mnn, this.mn);
            } catch (Exception unused2) {
            }
        }
        HashMap map = new HashMap();
        String strO = mn.o(jSONObjectM0.toString());
        String strO2 = mn.o(jSONObjectMo.toString());
        map.put(com.thinkup.core.common.n0.oo.mmm, "1.0");
        map.put("p", strO);
        map.put(com.thinkup.core.common.n0.oo.n0o, strO2);
        ArrayList<String> arrayList = new ArrayList(map.size());
        arrayList.addAll(map.keySet());
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (String str2 : arrayList) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(str2);
            sb.append("=");
            sb.append(map.get(str2));
        }
        map.put("sign", nn.n(o0n.m().o0o() + sb.toString()));
        return new JSONObject(map).toString();
    }

    public final int m() {
        return this.m;
    }

    @Override // com.thinkup.core.common.n0.o0.o0
    public final int n() {
        return 2;
    }

    public final void o() {
        this.n = true;
    }

    @Override // com.thinkup.core.common.n0.o0.o0
    public final int o0() {
        return 3;
    }

    @Override // com.thinkup.core.common.n0.o0.o0
    public final boolean om() {
        return false;
    }

    @Override // com.thinkup.core.common.n0.o0.o0
    public final int on() {
        return 4;
    }

    @Override // com.thinkup.core.common.n0.o0.o0
    public final byte[] oo() {
        return o0.o(mm());
    }

    @Override // com.thinkup.core.common.n0.o0.o0
    public final void o(String str, String str2, String str3, int i) throws JSONException {
        if (this.n) {
            oo0.o().o(3, "", "", mm(), mmo.o(1001));
        }
    }
}
