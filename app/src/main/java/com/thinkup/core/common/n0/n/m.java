package com.thinkup.core.common.n0.n;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public final class m extends o0 {
    private static final long om = 24;
    private static final long on = 86400000;
    private static final String oo = "AppReqCapInterceptor";
    private volatile boolean m0;
    private volatile long mo;

    public m(Context context) {
        super(context);
        this.m0 = false;
        this.mo = 0L;
    }

    private void m(com.thinkup.core.common.n0.m.om omVar, com.thinkup.core.common.n0.m.o0 o0Var) {
        omVar.m();
        omVar.o0();
        omVar.n();
        try {
            com.thinkup.core.common.o0m.o oVarN = m00.n(this.m, "thinkup_app_pl_cl_retry");
            String strO = o0Var.o();
            String strN = n(o0Var);
            String strN2 = n(strO);
            String strM = m(strO);
            this.n.put(strN, 0L);
            oVarN.o(strN, 0L);
            oVarN.o(strN2, Long.valueOf(om));
            oVarN.o(strM, 0L);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private boolean o(String str) {
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(this.m).m(o0n.m().o00());
        if (this.m == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return (mVarM == null || !mVarM.mn()) && o0o.o(this.m);
    }

    private static String o0(String str) {
        return str + "_req_first_timestamp";
    }

    private static String oo(String str) {
        return str + "_agent_event";
    }

    @Override // com.thinkup.core.common.n0.n.o0
    public final String n(com.thinkup.core.common.n0.m.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        return o0Var.o() + "_req_next_time";
    }

    private static String n(String str) {
        return str + "_req_count_limit";
    }

    private long o(com.thinkup.core.common.o0m.o oVar, String str) {
        long j = this.mo;
        return j <= 0 ? ((Long) oVar.m(str, 0L)).longValue() : j;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a7 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:11:0x003b, B:13:0x005d, B:15:0x0065, B:18:0x0073, B:20:0x007b, B:22:0x0086, B:25:0x009f, B:27:0x00a7, B:29:0x00af, B:30:0x00b6, B:34:0x00c0, B:41:0x0108, B:35:0x00cf, B:24:0x0094, B:36:0x00d8, B:38:0x00dc, B:40:0x00fe), top: B:50:0x003b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cf A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:11:0x003b, B:13:0x005d, B:15:0x0065, B:18:0x0073, B:20:0x007b, B:22:0x0086, B:25:0x009f, B:27:0x00a7, B:29:0x00af, B:30:0x00b6, B:34:0x00c0, B:41:0x0108, B:35:0x00cf, B:24:0x0094, B:36:0x00d8, B:38:0x00dc, B:40:0x00fe), top: B:50:0x003b, outer: #1 }] */
    @Override // com.thinkup.core.common.n0.n.o0, com.thinkup.core.common.n0.n.mo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.core.common.n0.m.om o(com.thinkup.core.common.n0.m.o0 r21) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n0.n.m.o(com.thinkup.core.common.n0.m.o0):com.thinkup.core.common.n0.m.om");
    }

    @Override // com.thinkup.core.common.n0.n.o0
    public final boolean m(com.thinkup.core.common.n0.m.o0 o0Var) {
        return this.m != null && o0Var != null && com.thinkup.core.common.n0.m.on.m.equals(o0Var.m()) && o(o0Var.o());
    }

    private static String m(String str) {
        return str + "_req_count";
    }

    @Override // com.thinkup.core.common.n0.n.mo
    public final void o(com.thinkup.core.common.n0.m.om omVar, com.thinkup.core.common.n0.m.o0 o0Var) {
        if (!m(o0Var) || omVar == null) {
            return;
        }
        synchronized (this.o0) {
            omVar.m();
            omVar.o0();
            omVar.n();
            try {
                com.thinkup.core.common.o0m.o oVarN = m00.n(this.m, "thinkup_app_pl_cl_retry");
                String strO = o0Var.o();
                String strN = n(o0Var);
                String strN2 = n(strO);
                String strM = m(strO);
                this.n.put(strN, 0L);
                oVarN.o(strN, 0L);
                oVarN.o(strN2, Long.valueOf(om));
                oVarN.o(strM, 0L);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
