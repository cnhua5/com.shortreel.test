package com.thinkup.basead.mo;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.Command;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.ooo.no;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class n extends com.thinkup.core.common.n0.o {
    boolean m;
    String o;

    public n(String str, String str2, boolean z) {
        this.m = z;
        this.o = str.replaceAll("\\{req_id\\}", str2 == null ? "" : str2);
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
        if (!this.m) {
            return null;
        }
        HashMap map = new HashMap();
        String strM0 = no.m0();
        if (!TextUtils.isEmpty(strM0)) {
            map.put(Command.HTTP_HEADER_USER_AGENT, strM0);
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
        return this.o;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }
}
