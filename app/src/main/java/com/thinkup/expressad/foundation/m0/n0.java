package com.thinkup.expressad.foundation.m0;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n0 {
    public static final int m = 1;
    private static final String m0 = "SameCommon";
    public static final String n = "mbridge.msdk.db";
    public static final int o = 0;
    public static final int o0 = 30000;
    public static final int om = 60000;
    public static final int on = 60000;
    public static final int oo = 60000;

    public static abstract class o {
        public abstract void o();
    }

    private static void m(com.thinkup.expressad.foundation.o0.o0 o0Var, Context context, com.thinkup.expressad.foundation.on.on.o.oo ooVar, o oVar) {
        int i;
        if (o0Var == null || oVar == null) {
            return;
        }
        if (ooVar == null) {
            try {
                ooVar = new com.thinkup.expressad.foundation.on.on.o.oo();
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    e.printStackTrace();
                    return;
                }
                return;
            }
        }
        boolean zO = oom.o(o0Var);
        int iM = oom.m(context, o0Var.on0o());
        if (context != null) {
            try {
                i = o0.m(context) ? 1 : 2;
            } catch (Exception e2) {
                e2.getMessage();
            }
        } else {
            i = 0;
        }
        com.thinkup.expressad.foundation.on.on.o.om omVar = new com.thinkup.expressad.foundation.on.on.o.om();
        omVar.o("cid", o0Var.on00());
        omVar.o("wtick", Integer.valueOf(o0Var.nmn()));
        omVar.o("retarget_offer", Integer.valueOf(o0Var.mmo()));
        omVar.o(com.thinkup.expressad.foundation.on.on.o.m.omoo, Integer.valueOf(iM));
        omVar.o(com.thinkup.expressad.foundation.on.on.o.m.omom, 1);
        omVar.o("ac", 0);
        omVar.o(com.thinkup.expressad.foundation.on.on.o.m.omm0, Integer.valueOf(i));
        if (zO) {
            if (iM != 1) {
                ooVar.o(com.thinkup.expressad.foundation.on.on.o.n.mmn, omVar);
            }
            ooVar.o(com.thinkup.expressad.foundation.on.on.o.n.mn0, omVar);
        } else {
            if (iM == 1) {
                ooVar.o(com.thinkup.expressad.foundation.on.on.o.n.mmn, omVar);
            }
            ooVar.o(com.thinkup.expressad.foundation.on.on.o.n.mno, omVar);
        }
    }

    private static long o(long j, long j2) {
        return j >= 0 ? j : j2;
    }

    public static String o(List<com.thinkup.expressad.foundation.o0.o0> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (com.thinkup.expressad.foundation.o0.o0 o0Var : list) {
            if (o0Var != null && o0Var.o0m() != 0) {
                arrayList.add(o0Var);
            }
        }
        if (arrayList.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                com.thinkup.expressad.foundation.o0.o0 o0Var2 = (com.thinkup.expressad.foundation.o0.o0) arrayList.get(i);
                if (o0Var2 != null) {
                    long jO0m = o0Var2.o0m();
                    if (i == arrayList.size() - 1) {
                        sb.append(jO0m);
                    } else {
                        sb.append(jO0m);
                        sb.append(",");
                    }
                }
            } catch (Exception unused) {
            }
        }
        return sb.toString();
    }

    public static boolean o(Context context, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (context == null || o0Var == null) {
            return false;
        }
        return oom.o(o0Var) || o0Var.nmn() == 1 || !oom.o(context, o0Var.on0o());
    }

    private static JSONObject o(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length == 2) {
                    String str3 = strArrSplit[0];
                    if (!TextUtils.isEmpty(str3)) {
                        String str4 = strArrSplit[1];
                        jSONObject.put(str3, str4 != null ? str4 : "");
                    }
                } else if (strArrSplit.length == 1) {
                    String str5 = strArrSplit[0];
                    if (!TextUtils.isEmpty(str5)) {
                        jSONObject.put(str5, "");
                    }
                }
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String o(String str, Map<String, String> map) {
        Uri uri = Uri.parse(str);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (String str2 : uri.getQueryParameterNames()) {
            if (map.containsKey(str2)) {
                builderBuildUpon.appendQueryParameter(str2, map.get(str2));
            } else {
                Iterator<String> it = uri.getQueryParameters(str2).iterator();
                while (it.hasNext()) {
                    builderBuildUpon.appendQueryParameter(str2, it.next());
                }
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!uri.getQueryParameterNames().contains(key)) {
                builderBuildUpon.appendQueryParameter(key, entry.getValue());
            }
        }
        return builderBuildUpon.build().toString();
    }

    private static void o(com.thinkup.expressad.foundation.o0.o0 o0Var, Context context, com.thinkup.expressad.foundation.on.on.o.oo ooVar, o oVar) {
        int i;
        if (o0Var == null || oVar == null) {
            return;
        }
        if (ooVar == null) {
            try {
                ooVar = new com.thinkup.expressad.foundation.on.on.o.oo();
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    e.printStackTrace();
                    return;
                }
                return;
            }
        }
        boolean zO = oom.o(o0Var);
        int iM = oom.m(context, o0Var.on0o());
        if (context != null) {
            try {
                i = o0.m(context) ? 1 : 2;
            } catch (Exception e2) {
                e2.getMessage();
            }
        } else {
            i = 0;
        }
        com.thinkup.expressad.foundation.on.on.o.om omVar = new com.thinkup.expressad.foundation.on.on.o.om();
        omVar.o("cid", o0Var.on00());
        omVar.o("wtick", Integer.valueOf(o0Var.nmn()));
        omVar.o("retarget_offer", Integer.valueOf(o0Var.mmo()));
        omVar.o(com.thinkup.expressad.foundation.on.on.o.m.omoo, Integer.valueOf(iM));
        omVar.o(com.thinkup.expressad.foundation.on.on.o.m.omom, 1);
        omVar.o("ac", 0);
        omVar.o(com.thinkup.expressad.foundation.on.on.o.m.omm0, Integer.valueOf(i));
        if (zO) {
            if (iM != 1) {
                ooVar.o(com.thinkup.expressad.foundation.on.on.o.n.mmn, omVar);
            }
            ooVar.o(com.thinkup.expressad.foundation.on.on.o.n.mn0, omVar);
        } else {
            if (iM == 1) {
                ooVar.o(com.thinkup.expressad.foundation.on.on.o.n.mmn, omVar);
            }
            ooVar.o(com.thinkup.expressad.foundation.on.on.o.n.mno, omVar);
        }
    }
}
