package com.thinkup.core.common.n0;

import android.content.Context;
import android.os.SystemClock;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.nnn;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o0m extends o {
    private final nnn m;
    private String n;
    private final Context o;
    private long o0;
    private long oo;

    public o0m(Context context, nnn nnnVar) {
        this.o = context;
        this.m = nnnVar;
        this.n = com.thinkup.core.common.n.o0n.m().on(nnnVar.o0());
    }

    @Override // com.thinkup.core.common.n0.o
    public final boolean d_() {
        return true;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        com.thinkup.core.common.mo.o();
        return com.thinkup.core.common.om.n.o().o(com.thinkup.core.common.mo.n0() ? mo.oo.mo0 : mo.oo.oom);
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m0() {
        nnn nnnVar = this.m;
        return nnnVar != null ? nnnVar.m() : "";
    }

    @Override // com.thinkup.core.common.n0.o
    public final String mm() {
        nnn nnnVar = this.m;
        return nnnVar != null ? nnnVar.n() : "";
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> mn() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context mo() {
        return this.o;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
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
    public final JSONObject oo() {
        if (this.m == null) {
            return super.oo();
        }
        JSONObject jSONObjectOo = super.oo();
        try {
            jSONObjectOo.put("app_id", this.m.m());
            jSONObjectOo.put(oo.onoo, this.m.o0());
            jSONObjectOo.put("session_id", this.n);
            jSONObjectOo.put(oo.onon, this.m.n0());
        } catch (Throwable unused) {
        }
        return jSONObjectOo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i, o0o o0oVar) {
        this.o0 = System.currentTimeMillis();
        this.oo = SystemClock.elapsedRealtime();
        super.o(i, o0oVar);
    }

    @Override // com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
        nnn nnnVar = this.m;
        String strO0 = nnnVar != null ? nnnVar.o0() : "";
        nnn nnnVar2 = this.m;
        com.thinkup.core.common.oo0.oo.o("pl_wf", adError.getPlatformCode(), adError.getPlatformMSG(), m(), strO0, "", "", nnnVar2 != null ? nnnVar2.mm() : null);
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        nnn nnnVar = this.m;
        String strO0 = nnnVar != null ? nnnVar.o0() : "";
        nnn nnnVar2 = this.m;
        com.thinkup.core.common.oo0.oo.o("pl_wf", strO0, this.o0, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.oo, nnnVar2 != null ? nnnVar2.mm() : null);
        return obj;
    }
}
