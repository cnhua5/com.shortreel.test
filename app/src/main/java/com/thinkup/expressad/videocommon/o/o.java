package com.thinkup.expressad.videocommon.o;

import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.videocommon.oo.n;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class o {
    public static final int m = 2;
    private static final String n = "com.thinkup.expressad.videocommon.o.o";
    public static final int o = 1;
    private static o o0;

    private o() {
        try {
            o0n.m().on();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void m() {
    }

    private static void n() {
    }

    public static o o() {
        if (o0 == null) {
            synchronized (o.class) {
                try {
                    if (o0 == null) {
                        o0 = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o0;
    }

    private static void o0() {
    }

    private static void om() {
    }

    private static void oo() {
    }

    private static void o(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TextUtils.isEmpty(str2);
    }

    public static boolean o(o0 o0Var) {
        try {
            com.thinkup.expressad.videocommon.oo.o oVarM = n.o().m();
            long jN = oVarM != null ? oVarM.n() : 0L;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (o0Var != null) {
                long jNn = o0Var.nn() * 1000;
                long jOnon = jCurrentTimeMillis - o0Var.onon();
                if (jNn > 0 && jNn >= jOnon) {
                    return false;
                }
                if (jNn <= 0 && jN >= jOnon) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public static List<o0> o(List<o0> list) {
        ArrayList arrayList = null;
        if (list != null) {
            try {
                com.thinkup.expressad.videocommon.oo.o oVarM = n.o().m();
                long jN = oVarM != null ? oVarM.n() : 0L;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (list.size() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        for (o0 o0Var : list) {
                            if (o0Var != null) {
                                long jNn = o0Var.nn() * 1000;
                                long jOnon = jCurrentTimeMillis - o0Var.onon();
                                if ((jNn > 0 && jNn >= jOnon) || (jNn <= 0 && jN >= jOnon)) {
                                    arrayList2.add(o0Var);
                                }
                            }
                        }
                        return arrayList2;
                    } catch (Exception e) {
                        e = e;
                        arrayList = arrayList2;
                        e.printStackTrace();
                        return arrayList;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return arrayList;
    }
}
