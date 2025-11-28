package com.thinkup.expressad.om;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class m {
    public static final int m = 500;
    public static final String n = "thinkup";
    public static final String o = "m";
    private static volatile m o0;
    private static HashMap<String, n> oo = new HashMap<>();
    private static o om = null;

    private m() {
    }

    public static o m() {
        if (om == null) {
            om = n();
        }
        return om;
    }

    public static n n(String str, String str2) {
        n nVarOn = on(str, str2);
        if (nVarOn != null && nVarOn.mn() == 0) {
            nVarOn.n0();
        }
        return nVarOn;
    }

    public static m o() {
        if (o0 == null) {
            synchronized (m.class) {
                try {
                    if (o0 == null) {
                        o0 = new m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o0;
    }

    public static n o0(String str, String str2) {
        return on(str, str2);
    }

    private static void om(String str, String str2) {
        com.thinkup.expressad.foundation.o.o.o.o().o(str, str2);
        o oVarM = o.m(str2);
        om = oVarM;
        if (oVarM != null) {
            oVarM.m0o();
        }
    }

    private static n on(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = com.thinkup.expressad.foundation.m.m.n().om();
        }
        String str3 = str + "_" + str2;
        if (oo.containsKey(str3)) {
            return oo.get(str3);
        }
        return null;
    }

    public static void oo(String str, String str2) {
        com.thinkup.expressad.foundation.o.o.o.o().o("ivreward_".concat(String.valueOf(str)), str2);
    }

    private static n o0(String str) {
        n nVar = new n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        arrayList2.add(8);
        nVar.oom();
        nVar.ooo();
        nVar.o(str);
        nVar.o(arrayList);
        nVar.m(arrayList2);
        nVar.o00();
        nVar.o0m();
        nVar.o0o();
        nVar.nn();
        nVar.nm();
        nVar.mm();
        nVar.n0();
        nVar.n(100);
        nVar.o0(0);
        nVar.m0();
        nVar.oo();
        nVar.n();
        nVar.oon();
        nVar.om0();
        return nVar;
    }

    public static String m(String str) {
        return com.thinkup.expressad.foundation.o.o.o.o().o("ivreward_".concat(String.valueOf(str)));
    }

    public static void n(String str) {
        com.thinkup.expressad.foundation.o.o.o.o().m("ivreward_".concat(String.valueOf(str)));
    }

    public static n m(String str, String str2) {
        n nVarOn = on(str, str2);
        return nVarOn == null ? new n() : nVarOn;
    }

    public static o n() {
        o oVar = new o();
        oVar.omn();
        oVar.on0();
        oVar.om0();
        oVar.omo();
        oVar.oom();
        oVar.oo0();
        oVar.no();
        oVar.o("thinkup");
        oVar.mm();
        oVar.o00();
        oVar.nn();
        oVar.o0m();
        oVar.oo();
        oVar.o0();
        oVar.om();
        oVar.on();
        oVar.m0();
        oVar.mo();
        oVar.n();
        oVar.o0("");
        oVar.o(120);
        oVar.mm0();
        oVar.mon();
        oVar.o(100);
        oVar.mmm();
        oVar.oo(com.thinkup.expressad.foundation.on.o.n00m);
        oVar.o0(com.thinkup.expressad.foundation.on.o.n0oo);
        oVar.n(com.thinkup.expressad.foundation.on.o.n0o0);
        oVar.o();
        oVar.om(com.thinkup.expressad.foundation.on.o.n0mm);
        oVar.m(10);
        return oVar;
    }

    public static String o(String str) {
        if (str == null) {
            return "";
        }
        return m().mmn();
    }

    private static void o(Context context, String str) {
        try {
            Map<String, ?> all = context.getSharedPreferences(com.thinkup.expressad.foundation.on.o.o0n, 0).getAll();
            for (String str2 : all.keySet()) {
                if (str2.startsWith(str + "_")) {
                    oo.put(str2, n.m((String) all.get(str2)));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static n o(String str, String str2) {
        n nVarN = n(str, str2);
        return nVarN == null ? new n() : nVarN;
    }

    private static void o(String str, String str2, String str3) {
        String str4 = str + "_" + str2;
        com.thinkup.expressad.foundation.o.o.o.o().o(str4, str3);
        oo.put(str4, n.m(str3));
    }
}
