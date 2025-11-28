package com.thinkup.core.common.ooo;

import android.text.TextUtils;
import android.util.Log;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.o0mm;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class on0 {
    private static final String m = "tpn_thinkup";
    private static final int n = 0;
    public static final String o = "tpn_thinkup_bidding";
    private static final int o0 = 1;
    private static final int oo = 2;

    public static void m(String str, String str2, String str3, String str4, String str5) {
        o(str, str2, str3, str4, str5, false);
    }

    public static void o(String str, com.thinkup.core.common.on.n0 n0Var, String str2, o0mm o0mmVar, int i, int i2) {
        o(str, n0Var, str2, o0mmVar, i, i2, null);
    }

    public static void m(String str, String str2) {
        if (TUSDK.isNetworkLogDebug()) {
            Log.d(str, str2);
        }
    }

    public static void o(String str, com.thinkup.core.common.on.n0 n0Var, String str2, o0mm o0mmVar, int i, int i2, List<String> list) {
        if (TUSDK.isNetworkLogDebug()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("reason", str2);
                jSONObject.put("placementId", str);
                jSONObject.put("adtype", n0Var.oono());
                jSONObject.put("adsourceId", o0mmVar.onn());
                jSONObject.put("networkFirmId", o0mmVar.n0());
                jSONObject.put("content", n0Var.n0m());
                jSONObject.put("hourly_frequency", i);
                jSONObject.put("hourly_limit", o0mmVar.nn());
                jSONObject.put("daily_frequency", i2);
                jSONObject.put("daily_limit", o0mmVar.nm());
                jSONObject.put("pacing_limit", o0mmVar.onm());
                jSONObject.put("request_fail_interval", o0mmVar.mn0());
                jSONObject.put("filter_source_ids", list != null ? list : "");
                o("tpn_thinkup_network", jSONObject.toString(), 2);
            } catch (Throwable unused) {
            }
        }
    }

    public static void o(String str, String str2, String str3, o0mm o0mmVar) {
        if (TUSDK.isNetworkLogDebug()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", mo.o0m.onm);
                jSONObject.put("result", str);
                jSONObject.put("placementId", str2);
                jSONObject.put("adtype", str3);
                jSONObject.put("adsourceId", o0mmVar.onn());
                jSONObject.put("networkFirmId", o0mmVar.n0());
                jSONObject.put("content", o0mmVar.o00());
                jSONObject.put("msg", o0mmVar.moo());
                o(o, jSONObject.toString(), TextUtils.equals(mo.o0m.nm, str));
            } catch (Throwable unused) {
            }
        }
    }

    private static void o(String str, String str2, String str3, String str4) {
        if (TUSDK.isNetworkLogDebug()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", mo.o0m.onn);
                jSONObject.put("result", str);
                jSONObject.put("placementId", str2);
                jSONObject.put("adtype", str3);
                jSONObject.put("errorMsg", str4);
                o("tpn_thinkup_network", jSONObject.toString(), TextUtils.equals(mo.o0m.nm, str));
            } catch (Throwable unused) {
            }
        }
    }

    public static void o(String str, String str2) {
        if (TUSDK.isNetworkLogDebug()) {
            o("tpn_thinkup_".concat(String.valueOf(str)), str2, false);
        }
    }

    public static void o(String str, String str2, boolean z) throws JSONException {
        if (z) {
            o(str, str2, 1);
        } else {
            o(str, str2, 0);
        }
    }

    private static void o(String str, String str2, int i) throws JSONException {
        String property = System.getProperty("line.separator");
        try {
            if (str2.startsWith("{")) {
                str2 = new JSONObject(str2).toString(4);
            } else if (str2.startsWith("[")) {
                str2 = new JSONArray(str2).toString(4);
            }
        } catch (JSONException unused) {
        }
        String str3 = "╔═══════════════════════════════════════════════════════════════════════════════════════";
        for (String str4 : str2.split(property)) {
            str3 = (str3 + "\n") + "║ " + str4;
        }
        String str5 = str3 + "\n╚═══════════════════════════════════════════════════════════════════════════════════════";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(com.thinkup.core.common.n.o0n.m().omm() ? "(DebuggerMode)" : "");
        String string = sb.toString();
        String strConcat = " \n".concat(String.valueOf(str5));
        if (i == 1) {
            Log.e(string, strConcat);
        } else if (i != 2) {
            Log.i(string, strConcat);
        } else {
            Log.w(string, strConcat);
        }
    }

    public static void o(String str, String str2, String str3, String str4, String str5) {
        String str6;
        if (TUSDK.isNetworkLogDebug()) {
            str2.getClass();
            switch (str2) {
                case "0":
                    str6 = mo.o0m.o0n;
                    break;
                case "1":
                    str6 = mo.o0m.o0m;
                    break;
                case "2":
                    str6 = mo.o0m.o00;
                    break;
                case "3":
                    str6 = mo.o0m.o0o;
                    break;
                case "4":
                    str6 = mo.o0m.oo0;
                    break;
                default:
                    str6 = "";
                    break;
            }
            o(str, str6, str3, str4, str5, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void o(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, boolean r7) {
        /*
            boolean r0 = com.thinkup.core.api.TUSDK.isNetworkLogDebug()
            if (r0 == 0) goto Lbc
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lbc
            r0.<init>()     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r1 = "placementId"
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r1 = "adtype"
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = "api"
            r0.put(r3, r4)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = "result"
            r0.put(r3, r5)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = "reason"
            r0.put(r3, r6)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = ""
            if (r7 == 0) goto L9b
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> Lbc
            if (r4 != 0) goto L95
            com.thinkup.core.common.ooo r4 = com.thinkup.core.common.ooo.o()     // Catch: java.lang.Throwable -> Lbc
            java.util.Map r2 = r4.m(r2)     // Catch: java.lang.Throwable -> Lbc
            int r4 = r2.size()     // Catch: java.lang.Throwable -> Lbc
            if (r4 <= 0) goto L95
            java.util.Set r2 = r2.entrySet()     // Catch: java.lang.Throwable -> Lbc
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> Lbc
            r4 = r3
        L45:
            boolean r5 = r2.hasNext()     // Catch: java.lang.Throwable -> Lbc
            if (r5 == 0) goto L81
            java.lang.Object r5 = r2.next()     // Catch: java.lang.Throwable -> Lbc
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch: java.lang.Throwable -> Lbc
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbc
            r6.<init>()     // Catch: java.lang.Throwable -> Lbc
            r6.append(r4)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r4 = "key="
            r6.append(r4)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Object r4 = r5.getKey()     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> Lbc
            r6.append(r4)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r4 = ",value="
            r6.append(r4)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Object r4 = r5.getValue()     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Lbc
            r6.append(r4)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r4 = ";"
            r6.append(r4)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Throwable -> Lbc
            goto L45
        L81:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r5 = "["
            r2.<init>(r5)     // Catch: java.lang.Throwable -> Lbc
            r2.append(r4)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r4 = "]"
            r2.append(r4)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> Lbc
            goto L96
        L95:
            r2 = r3
        L96:
            java.lang.String r4 = "extra"
            r0.put(r4, r2)     // Catch: java.lang.Throwable -> Lbc
        L9b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r4 = "tpn_thinkup_network"
            r2.<init>(r4)     // Catch: java.lang.Throwable -> Lbc
            com.thinkup.core.common.n.o0n r4 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Throwable -> Lbc
            boolean r4 = r4.omm()     // Catch: java.lang.Throwable -> Lbc
            if (r4 == 0) goto Lae
            java.lang.String r3 = "(DebuggerMode)"
        Lae:
            r2.append(r3)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = r0.toString()     // Catch: java.lang.Throwable -> Lbc
            android.util.Log.i(r2, r3)     // Catch: java.lang.Throwable -> Lbc
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.ooo.on0.o(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    public static void o(com.thinkup.core.common.on.n0 n0Var, String str, String str2, String str3) {
        if (!TUSDK.isNetworkLogDebug() || n0Var == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            int iN0n = n0Var.n0n();
            if (iN0n == 66) {
                jSONObject.put("isAdxNetworkMode", n0Var.nn0());
            }
            if (n0Var.mo() == 2) {
                jSONObject.put(com.thinkup.core.express.m.o.o, "shared placement");
            }
            if (n0Var.mm0() != 0) {
                jSONObject.put("defaultAdSourceType", n0Var.mm0());
            }
            jSONObject.put("placementId", n0Var.oomm());
            jSONObject.put("adType", n0Var.oono());
            jSONObject.put("mixedFormatAdType", n0Var.non());
            jSONObject.put("action", str);
            jSONObject.put("loadType", n0Var.mnn());
            jSONObject.put("result", str2);
            jSONObject.put("segmentId", n0Var.no0());
            jSONObject.put("adSourceId", n0Var.mon());
            jSONObject.put(com.thinkup.expressad.foundation.on.on.o.m.nom, n0Var.mmo());
            jSONObject.put("networkFirmId", iN0n);
            jSONObject.put("networkName", n0Var.ooon());
            jSONObject.put("networkVersion", n0Var.om0);
            jSONObject.put("networkUnit", n0Var.n0m());
            if (n0Var.mo0() == 1) {
                String strO = o00.o(n0Var.mn());
                if (!TextUtils.isEmpty(strO)) {
                    jSONObject.put("isHB", "1 (" + strO + ")");
                } else {
                    jSONObject.put("isHB", 1);
                }
            } else {
                jSONObject.put("isHB", 0);
            }
            jSONObject.put("msg", str3);
            jSONObject.put("hourly_frequency", n0Var.mmn());
            jSONObject.put("daily_frequency", n0Var.mn0());
            jSONObject.put("network_list", n0Var.mno());
            jSONObject.put("request_network_num", n0Var.mnm());
            jSONObject.put("handle_class", n0Var.oon());
        } catch (Throwable unused) {
        }
        o("network", jSONObject.toString());
    }
}
