package com.thinkup.core.common.n0;

import android.content.Context;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.on.mmo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ooo extends o {
    boolean m = true;
    mmo o;

    public ooo(mmo mmoVar) {
        this.o = mmoVar;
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
        String str = this.o.n;
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
        } catch (Exception unused) {
        }
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    @Override // com.thinkup.core.common.n0.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] o0() throws org.json.JSONException {
        /*
            r6 = this;
            com.thinkup.core.common.on.mmo r0 = r6.o
            java.lang.String r0 = r0.n
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L12
            java.lang.String r3 = "gzip"
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L12
            r0 = r1
            goto L13
        L12:
            r0 = r2
        L13:
            r3 = 0
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L2a
            com.thinkup.core.common.on.mmo r5 = r6.o     // Catch: java.lang.Exception -> L2a
            java.lang.String r5 = r5.oo     // Catch: java.lang.Exception -> L2a
            r4.<init>(r5)     // Catch: java.lang.Exception -> L2a
            boolean r3 = r6.m     // Catch: java.lang.Exception -> L27
            if (r3 == 0) goto L2f
            java.lang.String r3 = "ofl"
            r4.put(r3, r1)     // Catch: java.lang.Exception -> L27
            goto L2f
        L27:
            r1 = move-exception
            r3 = r4
            goto L2b
        L2a:
            r1 = move-exception
        L2b:
            r1.printStackTrace()
            r4 = r3
        L2f:
            if (r0 == 0) goto L3f
            if (r4 == 0) goto L3c
            java.lang.String r0 = r4.toString()
            byte[] r0 = com.thinkup.core.common.n0.o.m(r0)
            return r0
        L3c:
            byte[] r0 = new byte[r2]
            return r0
        L3f:
            if (r4 == 0) goto L4a
            java.lang.String r0 = r4.toString()
            byte[] r0 = r0.getBytes()
            return r0
        L4a:
            byte[] r0 = new byte[r2]
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n0.ooo.o0():byte[]");
    }

    @Override // com.thinkup.core.common.n0.o
    public final boolean o00() {
        return true;
    }

    public final void o0n() {
        this.m = false;
    }

    public final mmo oo0() {
        return this.o;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        return this.o.o0;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return this.o.m;
    }
}
