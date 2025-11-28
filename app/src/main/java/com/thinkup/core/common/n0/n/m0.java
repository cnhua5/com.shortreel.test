package com.thinkup.core.common.n0.n;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.ooo.m00;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m0 {
    private static final String o = "HttpReqLimitInterceptor";
    private final Object m = new Object();
    private final Context n;
    private final Map<String, Long> o0;
    private long om;
    private final o oo;

    public static class o {
        public long m;
        public boolean n = true;
        public int o = 5;

        public o(long j) {
            this.m = j;
        }
    }

    public m0(Context context, Map<String, Long> map, o oVar) {
        this.n = context;
        this.o0 = map;
        this.oo = oVar;
    }

    private void m(com.thinkup.core.common.n0.m.o0 o0Var) {
        String strO = o(o0Var);
        String strO0 = o0(o0Var);
        this.o0.put(strO, 0L);
        com.thinkup.core.common.o0m.o oVarN = m00.n(this.n, "thinkup_app_pl_cl_retry");
        oVarN.o(strO, 0L);
        oVarN.o(strO0, 0L);
    }

    private static String n(com.thinkup.core.common.n0.m.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        return o0Var.m() + "_req_frist_timestamp";
    }

    public static String o(com.thinkup.core.common.n0.m.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        return o0Var.m() + "_req_next_timestamp";
    }

    private static String o0(com.thinkup.core.common.n0.m.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        return o0Var.m() + "_req_count";
    }

    private static String om(com.thinkup.core.common.n0.m.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        return o0Var.m() + "_data_timestamp";
    }

    private static String oo(com.thinkup.core.common.n0.m.o0 o0Var) {
        if (o0Var == null) {
            return "";
        }
        return o0Var.m() + "_data";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.thinkup.core.common.n0.m.om] */
    /* JADX WARN: Type inference failed for: r8v4, types: [org.json.JSONObject] */
    private void o(com.thinkup.core.common.n0.m.om omVar, com.thinkup.core.common.n0.m.o0 o0Var, com.thinkup.core.common.o0m.o oVar) {
        o oVar2 = this.oo;
        if (oVar2 == null || oVar2.n) {
            long jLongValue = ((Long) oVar.m(om(o0Var), 0L)).longValue();
            String jSONObject = (String) oVar.m(oo(o0Var), "");
            boolean z = jLongValue > 0 && System.currentTimeMillis() - jLongValue <= o();
            if (TextUtils.isEmpty(jSONObject) || !z) {
                return;
            }
            try {
                jSONObject = new JSONObject(jSONObject);
            } catch (Throwable unused) {
            }
            try {
                omVar.o(jSONObject);
                omVar.m(200);
                omVar.o(true);
            } catch (Throwable unused2) {
            }
        }
    }

    private int m() {
        o oVar = this.oo;
        if (oVar != null) {
            return oVar.o;
        }
        return 5;
    }

    private long o(com.thinkup.core.common.o0m.o oVar, String str) {
        long j = this.om;
        return j <= 0 ? ((Long) oVar.m(str, 0L)).longValue() : j;
    }

    private long o() {
        o oVar = this.oo;
        if (oVar != null) {
            return oVar.m;
        }
        return 3600000L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e7 A[Catch: all -> 0x004f, TryCatch #3 {all -> 0x004f, blocks: (B:14:0x003a, B:16:0x0047, B:34:0x009c, B:36:0x00a2, B:38:0x00a8, B:39:0x00b2, B:41:0x00b8, B:43:0x00c2, B:47:0x00e3, B:49:0x00e7, B:51:0x00eb, B:53:0x00f1, B:55:0x00f7, B:56:0x00f9, B:58:0x0104, B:59:0x010b, B:60:0x0113, B:45:0x00ce, B:46:0x00d9, B:61:0x011d, B:22:0x0052, B:24:0x0072, B:28:0x0083), top: B:74:0x003a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f1 A[Catch: all -> 0x004f, TryCatch #3 {all -> 0x004f, blocks: (B:14:0x003a, B:16:0x0047, B:34:0x009c, B:36:0x00a2, B:38:0x00a8, B:39:0x00b2, B:41:0x00b8, B:43:0x00c2, B:47:0x00e3, B:49:0x00e7, B:51:0x00eb, B:53:0x00f1, B:55:0x00f7, B:56:0x00f9, B:58:0x0104, B:59:0x010b, B:60:0x0113, B:45:0x00ce, B:46:0x00d9, B:61:0x011d, B:22:0x0052, B:24:0x0072, B:28:0x0083), top: B:74:0x003a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0113 A[Catch: all -> 0x004f, TryCatch #3 {all -> 0x004f, blocks: (B:14:0x003a, B:16:0x0047, B:34:0x009c, B:36:0x00a2, B:38:0x00a8, B:39:0x00b2, B:41:0x00b8, B:43:0x00c2, B:47:0x00e3, B:49:0x00e7, B:51:0x00eb, B:53:0x00f1, B:55:0x00f7, B:56:0x00f9, B:58:0x0104, B:59:0x010b, B:60:0x0113, B:45:0x00ce, B:46:0x00d9, B:61:0x011d, B:22:0x0052, B:24:0x0072, B:28:0x0083), top: B:74:0x003a, outer: #1 }] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.thinkup.core.common.n0.m.om] */
    /* JADX WARN: Type inference failed for: r4v3, types: [org.json.JSONObject] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.core.common.n0.m.om o(com.thinkup.core.common.n0.m.o0 r21, com.thinkup.core.common.n0.m.om r22) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n0.n.m0.o(com.thinkup.core.common.n0.m.o0, com.thinkup.core.common.n0.m.om):com.thinkup.core.common.n0.m.om");
    }

    public final void o(com.thinkup.core.common.n0.m.om omVar, com.thinkup.core.common.n0.m.o0 o0Var) {
        Object objOn = omVar.on();
        try {
            synchronized (this.m) {
                try {
                    o oVar = this.oo;
                    if (oVar != null && oVar.n && objOn != null) {
                        m00.m(this.n, "thinkup_app_pl_cl_retry", oo(o0Var), objOn.toString());
                        m00.o(this.n, "thinkup_app_pl_cl_retry", om(o0Var), System.currentTimeMillis());
                    }
                    String strO = o(o0Var);
                    String strO0 = o0(o0Var);
                    this.o0.put(strO, 0L);
                    com.thinkup.core.common.o0m.o oVarN = m00.n(this.n, "thinkup_app_pl_cl_retry");
                    oVarN.o(strO, 0L);
                    oVarN.o(strO0, 0L);
                } finally {
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
