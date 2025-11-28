package com.thinkup.basead.mo;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.Command;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.o0n;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.ooo.no;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class oo extends com.thinkup.core.common.n0.o {
    private static String om = "oo";
    String m;
    nn0 n;
    int o;
    Map<String, Object> o0;
    boolean oo = false;

    public oo(int i, String str, nn0 nn0Var, Map<String, Object> map) {
        this.o = i;
        this.m = str;
        this.n = nn0Var;
        this.o0 = map;
    }

    private void o0n() {
        String string;
        try {
            string = new JSONObject(n()).toString();
        } catch (Throwable unused) {
            string = new JSONObject().toString();
        }
        o0n.o().o(this.oo0, string, this.n.o0nm());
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
        if (this.n == null) {
            return null;
        }
        HashMap map = new HashMap();
        oon oonVarO0m = this.n.o0m();
        if (oonVarO0m != null && com.thinkup.basead.m.m.o(this.o, oonVarO0m)) {
            String strM0 = no.m0();
            if (!TextUtils.isEmpty(strM0)) {
                map.put(Command.HTTP_HEADER_USER_AGENT, strM0);
            }
        }
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 2;
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() {
        return new byte[0];
    }

    @Override // com.thinkup.core.common.n0.o
    public final String on() {
        return "";
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        if (this.o0 != null && !TextUtils.isEmpty(this.m)) {
            try {
                for (Map.Entry<String, Object> entry : this.o0.entrySet()) {
                    String key = entry.getKey();
                    this.m = this.m.replaceAll("\\{" + key + "\\}", (String) entry.getValue());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return this.m;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }

    public final void o(boolean z) {
        this.oo = z;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i) {
        String string;
        if (this.oo) {
            o0n.o();
            if (o0n.o(i)) {
                try {
                    string = new JSONObject(n()).toString();
                } catch (Throwable unused) {
                    string = new JSONObject().toString();
                }
                o0n.o().o(this.oo0, string, this.n.o0nm());
            }
        }
    }
}
