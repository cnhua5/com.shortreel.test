package com.thinkup.core.o;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.on.mo;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.o0.n0;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class n {
    private static volatile n o0;
    final String o = n.class.getSimpleName();
    ConcurrentHashMap<String, com.thinkup.core.common.on.oo> m = new ConcurrentHashMap<>();
    ConcurrentHashMap<String, com.thinkup.core.common.on.oo> n = new ConcurrentHashMap<>();

    public static void m(Context context, String str, n0 n0Var) {
        if (context == null || n0Var == null || TextUtils.isEmpty(str)) {
            return;
        }
        m.o(context).o(n0Var.oo0n(), n0Var.ooo0(), str, n0Var.o0oo());
    }

    private static void n(Context context, o0mm o0mmVar, String str) {
        if (context == null || o0mmVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        m.o(context).o0(o0mmVar);
    }

    public static n o() {
        if (o0 == null) {
            synchronized (n.class) {
                try {
                    if (o0 == null) {
                        o0 = new n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o0;
    }

    public static void m(Context context, o0mm o0mmVar, String str) {
        if (context == null || o0mmVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        m.o(context).o(o0mmVar);
    }

    public static void m(Context context, o0mm o0mmVar) {
        if (context == null || o0mmVar == null) {
            return;
        }
        m.o(context).n(o0mmVar);
    }

    public static int o(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            int iO = m.o(context).o(str);
            int i = m.nm;
            return iO != i ? iO : i;
        }
        return m.nm;
    }

    public final int o(Context context, String str, n0 n0Var) {
        if (context != null && n0Var != null && !TextUtils.isEmpty(str)) {
            int iOo0n = n0Var.oo0n();
            long jOoo0 = n0Var.ooo0();
            int iO = m.o(context).o(iOo0n, jOoo0, str);
            if (iO != m.nm) {
                return iO;
            }
            if (o0n.m().oom() || !o(context, iOo0n, jOoo0, oo0.m.o0, o(str, ""), this.m, str, 0)) {
                return m.nm;
            }
            return 8;
        }
        return m.nm;
    }

    public final int o(Context context, o0mm o0mmVar, String str, int i) {
        if (context != null && o0mmVar != null && !TextUtils.isEmpty(str)) {
            int iOnmn = o0mmVar.onmn();
            long jOnn0 = o0mmVar.onn0();
            String strOnn = o0mmVar.onn();
            String strO = o(str, strOnn);
            int iO = m.o(context).o(iOnmn, jOnn0, o0mmVar.n0(), strOnn, String.valueOf(i));
            if (iO != m.nm) {
                return iO;
            }
            if (o0n.m().oom() || !o(context, iOnmn, jOnn0, oo0.m.o0, strO, this.n, strOnn, 1)) {
                return m.nm;
            }
            return 18;
        }
        return m.nm;
    }

    public static void o(Context context, o0mm o0mmVar, String str) {
        if (context == null || o0mmVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            m.o(context).o0(o0mmVar);
        }
        int iOnmn = o0mmVar.onmn();
        long jOnn0 = o0mmVar.onn0();
        String strOnn = o0mmVar.onn();
        m.o(context).m(iOnmn, jOnn0, o0mmVar.n0(), strOnn, String.valueOf(o0mmVar.on0n()));
    }

    private static String o(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str + "_" + str2;
    }

    private static boolean o(Context context, int i, long j, String str, String str2, ConcurrentHashMap<String, com.thinkup.core.common.on.oo> concurrentHashMap, String str3, int i2) throws JSONException {
        ConcurrentHashMap<String, com.thinkup.core.common.on.o0> concurrentHashMap2;
        com.thinkup.core.common.on.o0 o0Var;
        int i3;
        com.thinkup.core.common.on.o0 o0Var2;
        boolean z = false;
        if (i > 0 && j > 0 && concurrentHashMap != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            com.thinkup.core.common.on.oo ooVar = concurrentHashMap.get(str2);
            if (ooVar == null) {
                ooVar = new com.thinkup.core.common.on.oo();
                String strN = m00.n(context, str, str2, "");
                if (!TextUtils.isEmpty(strN)) {
                    ooVar.o(strN);
                }
                concurrentHashMap.put(str2, ooVar);
            }
            int i4 = ooVar.o;
            long j2 = ooVar.m;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (i2 == 0) {
                ConcurrentHashMap<String, com.thinkup.core.common.on.o0> concurrentHashMap3 = m.o(o0n.m().on()).n;
                if (concurrentHashMap3 != null && !TextUtils.isEmpty(str3) && (o0Var2 = concurrentHashMap3.get(str3)) != null && jCurrentTimeMillis - j2 <= j && jCurrentTimeMillis - o0Var2.mo() <= j) {
                    i3 = o0Var2.o;
                    i4 += i3;
                }
                if (i4 >= i && System.currentTimeMillis() - j2 <= j) {
                    z = true;
                }
                ooVar.toString();
            } else {
                if (i2 == 1 && (concurrentHashMap2 = m.o(o0n.m().on()).om) != null && !TextUtils.isEmpty(str3) && (o0Var = concurrentHashMap2.get(str3)) != null && jCurrentTimeMillis - j2 <= j && jCurrentTimeMillis - o0Var.mo() <= j) {
                    i3 = o0Var.o;
                    i4 += i3;
                }
                if (i4 >= i) {
                    z = true;
                }
                ooVar.toString();
            }
        }
        return z;
    }

    private static void o(Context context, int i, long j, String str, String str2, ConcurrentHashMap<String, com.thinkup.core.common.on.oo> concurrentHashMap) throws JSONException {
        if (i <= 0 || j <= 0 || concurrentHashMap == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        com.thinkup.core.common.on.oo ooVar = concurrentHashMap.get(str2);
        if (ooVar == null) {
            String strN = m00.n(context, str, str2, "");
            com.thinkup.core.common.on.oo ooVar2 = new com.thinkup.core.common.on.oo();
            if (!TextUtils.isEmpty(strN)) {
                ooVar2.o(strN);
            }
            concurrentHashMap.put(str2, ooVar2);
            ooVar = ooVar2;
        }
        if (System.currentTimeMillis() - ooVar.m > j) {
            ooVar.m = System.currentTimeMillis();
            ooVar.o = 0;
        }
        ooVar.o++;
        ooVar.toString();
        m00.m(context, str, str2, ooVar.toString());
    }

    public static mo o(Context context, o0mm o0mmVar) {
        if (context == null || o0mmVar == null) {
            return null;
        }
        return m.o(context).m(o0mmVar);
    }
}
