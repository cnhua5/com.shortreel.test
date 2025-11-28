package com.thinkup.expressad.foundation.on.om.m0;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.expressad.foundation.m0.o0n;
import com.thinkup.expressad.foundation.on.om.mm;
import com.thinkup.expressad.foundation.on.om.nm;
import com.thinkup.expressad.foundation.on.om.no;
import com.thinkup.expressad.foundation.on.om.o0.n;
import com.thinkup.expressad.foundation.on.om.o0.o0;
import com.thinkup.expressad.foundation.on.om.o0.on;
import com.thinkup.expressad.foundation.on.om.oo;
import com.thinkup.expressad.out.om;
import java.io.File;

/* loaded from: classes7.dex */
public class o {
    private static final String m = "o";
    protected Context o;

    public o(Context context) {
        if (context == null) {
            this.o = com.thinkup.expressad.foundation.m.m.n().oo();
        } else {
            this.o = context.getApplicationContext();
        }
    }

    private void m(int i, String str, m mVar, oo ooVar) {
        String str2 = mVar.m().get("sign");
        if (str2 == null) {
            str2 = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        mVar.o("ts", String.valueOf(jCurrentTimeMillis));
        mVar.o("st", o0n.o(str2 + jCurrentTimeMillis));
        m(i, str, mVar, new com.thinkup.expressad.foundation.on.om.m(), ooVar);
    }

    private void n(int i, String str, m mVar, oo ooVar) {
        m(i, str, mVar, new com.thinkup.expressad.foundation.on.om.m(), ooVar);
    }

    public void o(String str, m mVar) {
        if (mVar != null) {
            mVar.o("open", com.thinkup.expressad.foundation.on.o.mnmo);
            StringBuilder sb = new StringBuilder();
            com.thinkup.expressad.foundation.on.om.o.o();
            sb.append(com.thinkup.expressad.foundation.on.om.o.m());
            mVar.o("band_width", sb.toString());
            String str2 = mVar.m().get("unit_id");
            if (str2 != null) {
                String strO = om.o().o(str2, str);
                if (TextUtils.isEmpty(strO)) {
                    return;
                }
                mVar.o("ch_info", strO);
            }
        }
    }

    private void m(int i, String str, m mVar, no noVar, oo ooVar) {
        mm onVar;
        if (mVar == null) {
            try {
                mVar = new m();
            } catch (Exception e) {
                e.getMessage();
            }
        }
        o(str, mVar);
        if (i == 0) {
            onVar = new on(1, str, mVar.toString(), ooVar);
            onVar.o("Content-Type", "application/x-www-form-urlencoded");
        } else if (i == 1) {
            onVar = new o0(1, str, mVar.toString(), ooVar);
            onVar.o("Content-Type", "application/x-www-form-urlencoded");
        } else if (i != 2) {
            onVar = null;
        } else {
            onVar = new n(1, str, mVar.toString(), ooVar);
            onVar.o("Content-Type", "application/x-www-form-urlencoded");
        }
        if (onVar != null) {
            onVar.o(noVar);
            nm.o(onVar);
        }
    }

    public void o(int i, String str, m mVar, oo ooVar) {
        o(i, str, mVar, new com.thinkup.expressad.foundation.on.om.m(), ooVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r6, java.lang.String r7, com.thinkup.expressad.foundation.on.om.m0.m r8, com.thinkup.expressad.foundation.on.om.no r9, com.thinkup.expressad.foundation.on.om.oo r10) {
        /*
            r5 = this;
            if (r8 != 0) goto Lb
            com.thinkup.expressad.foundation.on.om.m0.m r0 = new com.thinkup.expressad.foundation.on.om.m0.m     // Catch: java.lang.Exception -> L9
            r0.<init>()     // Catch: java.lang.Exception -> L9
            r8 = r0
            goto Lb
        L9:
            r0 = move-exception
            goto L44
        Lb:
            r5.o(r7, r8)     // Catch: java.lang.Exception -> L9
            java.util.Map r0 = r8.m()     // Catch: java.lang.Exception -> L9
            java.lang.String r1 = "sign"
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L9
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L9
            if (r0 != 0) goto L1e
            java.lang.String r0 = ""
        L1e:
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L9
            java.lang.String r3 = "ts"
            java.lang.String r4 = java.lang.String.valueOf(r1)     // Catch: java.lang.Exception -> L9
            r8.o(r3, r4)     // Catch: java.lang.Exception -> L9
            java.lang.String r3 = "st"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L9
            r4.<init>()     // Catch: java.lang.Exception -> L9
            r4.append(r0)     // Catch: java.lang.Exception -> L9
            r4.append(r1)     // Catch: java.lang.Exception -> L9
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L9
            java.lang.String r0 = com.thinkup.expressad.foundation.m0.o0n.o(r0)     // Catch: java.lang.Exception -> L9
            r8.o(r3, r0)     // Catch: java.lang.Exception -> L9
            goto L47
        L44:
            r0.getMessage()
        L47:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            java.lang.String r7 = "?"
            r0.append(r7)
            java.lang.String r7 = r8.toString()
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r8 = 0
            r0 = 0
            if (r6 == 0) goto L77
            r1 = 1
            if (r6 == r1) goto L71
            r1 = 2
            if (r6 == r1) goto L6a
            goto L7d
        L6a:
            com.thinkup.expressad.foundation.on.om.o0.n r6 = new com.thinkup.expressad.foundation.on.om.o0.n
            r6.<init>(r8, r7, r0, r10)
        L6f:
            r0 = r6
            goto L7d
        L71:
            com.thinkup.expressad.foundation.on.om.o0.o0 r6 = new com.thinkup.expressad.foundation.on.om.o0.o0
            r6.<init>(r8, r7, r0, r10)
            goto L6f
        L77:
            com.thinkup.expressad.foundation.on.om.o0.on r6 = new com.thinkup.expressad.foundation.on.om.o0.on
            r6.<init>(r8, r7, r0, r10)
            goto L6f
        L7d:
            if (r0 == 0) goto L85
            r0.o(r9)
            com.thinkup.expressad.foundation.on.om.nm.o(r0)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.on.om.m0.o.o(int, java.lang.String, com.thinkup.expressad.foundation.on.om.m0.m, com.thinkup.expressad.foundation.on.om.no, com.thinkup.expressad.foundation.on.om.oo):void");
    }

    public static void o(File file, String str, oo ooVar) {
        nm.o().o(file, str, (oo<Void>) ooVar);
    }
}
