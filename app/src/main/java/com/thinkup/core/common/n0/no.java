package com.thinkup.core.common.n0;

import android.content.Context;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.on.n00;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class no extends o0n {
    private static final String om = "no";
    JSONObject o;

    public no(Context context, n00 n00Var) {
        super(context, n00Var);
        this.o = n00Var.o();
    }

    @Override // com.thinkup.core.common.n0.o0n, com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o0n, com.thinkup.core.common.n0.o
    public final Object o(Object obj) throws JSONException {
        try {
            if (!(obj instanceof JSONObject)) {
                return null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (((o0n) this).n != null) {
                jSONObject.put(o0n.m, new JSONObject(((o0n) this).n));
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.thinkup.core.common.n0.o0n, com.thinkup.core.common.n0.o
    public final JSONObject oo() throws JSONException {
        JSONObject jSONObjectOo = super.oo();
        try {
            jSONObjectOo.put("m_data", this.o);
        } catch (JSONException unused) {
        }
        return jSONObjectOo;
    }

    @Override // com.thinkup.core.common.n0.o0n, com.thinkup.core.common.n0.o
    public final String m() {
        com.thinkup.core.common.mo.o();
        return com.thinkup.core.common.mo.mn();
    }
}
