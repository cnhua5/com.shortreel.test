package com.thinkup.core.common;

import android.content.Context;
import android.content.Intent;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.common.ooo.omn;

/* loaded from: classes7.dex */
public class o0o {
    private static volatile o0o m = null;
    public static final String o = "MsgManager";
    private Context n;
    private boolean o0;

    private o0o(Context context) {
        if (context != null) {
            this.n = context.getApplicationContext();
        }
        this.o0 = false;
    }

    public static o0o o(Context context) {
        if (m == null) {
            synchronized (o0o.class) {
                try {
                    if (m == null) {
                        m = new o0o(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039 A[FALL_THROUGH, PHI: r3
  0x0039: PHI (r3v7 boolean) = (r3v1 boolean), (r3v8 boolean), (r3v0 boolean), (r3v10 boolean) binds: [B:30:0x007e, B:24:0x0064, B:12:0x0036, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r6, com.thinkup.core.common.on.no r7, com.thinkup.core.o0.m r8) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0o.o(int, com.thinkup.core.common.on.no, com.thinkup.core.o0.m):void");
    }

    public final void o(final com.thinkup.core.o0.m mVar) {
        com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.common.o0o.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (o0o.this.n == null) {
                        return;
                    }
                    String packageName = o0o.this.n.getPackageName();
                    String str = "";
                    for (int i = 0; i < 2; i++) {
                        str = str + packageName;
                    }
                    String strN = com.thinkup.core.common.ooo.nn.n(str);
                    Intent intent = new Intent(strN);
                    intent.putExtra(strN, mVar.mnm());
                    intent.putExtra("data", omn.o().toString());
                    intent.putExtra("denied", com.thinkup.core.common.n.o0n.m().om());
                    intent.putExtra("tksw", mVar.o0m());
                    intent.setPackage(packageName);
                    com.thinkup.core.common.n.no.o(o0o.this.n).o(intent);
                    com.thinkup.core.common.oo0.oo.o(mVar.o0m());
                } catch (Throwable unused) {
                }
            }
        }, 1000L);
    }

    private void o(int i, String str, String str2, String str3, String str4, com.thinkup.core.common.on.n0 n0Var) {
        if (this.n == null) {
            return;
        }
        try {
            Intent intent = new Intent(str);
            intent.putExtra("common", str2);
            intent.putExtra("data", str3);
            intent.putExtra("adsourceId", str4);
            intent.putExtra("networkType", String.valueOf(n0Var.n0n()));
            intent.putExtra("format", n0Var.oon0());
            intent.putExtra("showid", n0Var.omm());
            intent.putExtra("tktype", i);
            intent.putExtra("extra_info", com.thinkup.core.common.n.mn.o(n0Var, (TUBaseAdAdapter) null).toString());
            intent.setPackage(this.n.getPackageName());
            com.thinkup.core.common.n.no.o(this.n).o(intent);
        } catch (Throwable unused) {
        }
    }

    public final void o(boolean z) {
        this.o0 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(com.thinkup.core.common.on.ooo r5, com.thinkup.core.common.on.n0 r6, int r7) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0o.o(com.thinkup.core.common.on.ooo, com.thinkup.core.common.on.n0, int):void");
    }
}
