package com.thinkup.basead.m.n;

import android.text.TextUtils;
import com.thinkup.basead.mraid.MraidWebView;
import com.thinkup.basead.webtemplet.WTWebView;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.nn;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class o0 {
    public static final int m = -1;
    public static final int n = 100;
    public static final int o = 0;
    private static Map<String, Integer> o0 = new HashMap();
    private static ConcurrentHashMap<String, MraidWebView> oo = new ConcurrentHashMap<>(3);
    private static ConcurrentHashMap<String, WTWebView> om = new ConcurrentHashMap<>(3);

    /* renamed from: com.thinkup.basead.m.n.o0$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            WTWebView wTWebView = wTWebView;
            if (wTWebView != null) {
                wTWebView.release();
            }
        }
    }

    public static MraidWebView m(String str) {
        return oo.remove(str);
    }

    public static WTWebView n(String str) {
        return om.remove(str);
    }

    public static boolean o(String str) {
        Integer num = o0.get(str);
        return num != null && num.intValue() == 0;
    }

    public static WTWebView o0(String str) {
        return om.get(str);
    }

    public static boolean om(String str) {
        return m(str, 1);
    }

    public static void oo(String str) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.basead.m.n.o0.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                WTWebView wTWebView = wTWebView;
                if (wTWebView != null) {
                    wTWebView.release();
                }
            }
        });
    }

    public static String m(oom oomVar, ooo oooVar) {
        return o(oomVar, oooVar, 2);
    }

    private static boolean n(ooo oooVar) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(oooVar.on0())) {
            return false;
        }
        return com.thinkup.core.common.res.o0.o(o0n.m().on()).m(1, nn.o(oooVar.on0()));
    }

    public static boolean m(ooo oooVar) {
        if (oooVar != null && oooVar.o00n() == 3) {
            if (o(oooVar)) {
                return true;
            }
            if (oooVar.o0m() != null && oooVar.o0m().m0oo() != 1 && !TextUtils.isEmpty(com.thinkup.core.common.res.o0.o(o0n.m().on()).o(oooVar.o00m()))) {
                return true;
            }
        }
        return false;
    }

    public static void o(String str, int i) {
        Integer num = o0.get(str);
        if (num == null || num.intValue() < i) {
            o0.put(str, Integer.valueOf(i));
        }
    }

    public static void o(String str, MraidWebView mraidWebView) {
        oo.put(str, mraidWebView);
    }

    public static void o(String str, WTWebView wTWebView) {
        om.put(str, wTWebView);
    }

    public static boolean o(ooo oooVar) {
        if (oooVar != null) {
            return om.containsKey(o((oom) null, oooVar, 3));
        }
        return false;
    }

    public static boolean m(String str, int i) {
        return com.thinkup.core.common.res.o0.o(o0n.m().on()).m(i, nn.o(str));
    }

    public static boolean o(oom oomVar, ooo oooVar) {
        if (oomVar == null || oooVar == null) {
            return false;
        }
        return oo.containsKey(o(oomVar, oooVar, 2));
    }

    public static String o(oom oomVar, ooo oooVar, int i) {
        if (oomVar != null) {
            return oomVar.o0 + "_" + oooVar.oom() + "_" + i;
        }
        return oooVar.o0o() + "_" + oooVar.oom() + "_" + i;
    }

    public static boolean o(ooo oooVar, oon oonVar) {
        int iNoo = oonVar.noo();
        String strOnn = oooVar.onn();
        if (TextUtils.isEmpty(strOnn)) {
            return false;
        }
        if (iNoo == 0) {
            return true;
        }
        boolean zO = com.thinkup.core.common.o.nn.o().o(strOnn, iNoo);
        if (zO) {
            m0.o(oooVar, oonVar);
        }
        return zO;
    }

    public static boolean o(ooo oooVar, oom oomVar) {
        if (oooVar == null) {
            return false;
        }
        if (oooVar.noo() == -1) {
            o0m o0mVarN = o0n.m().n();
            if (o0mVarN != null && o0mVarN.o()) {
                o0mVarN.fillDataFetchStatus(o0n.m().on(), oooVar, oomVar);
            } else {
                oooVar.no(0);
            }
        }
        oon oonVarO0m = oomVar.nn;
        if (oooVar.o0m() != null) {
            oonVarO0m = oooVar.o0m();
        }
        return o(oooVar, oomVar.mm, oonVarO0m);
    }

    public static boolean o(ooo oooVar, int i, oon oonVar) throws NoSuchAlgorithmException {
        boolean zN;
        if (TextUtils.equals(String.valueOf(i), "1")) {
            if (!TextUtils.isEmpty(oooVar.onn())) {
                boolean zO = o(oooVar, oonVar);
                return oooVar.o00n() == 3 ? zO && (oonVar.m0om() == 1 || m(oooVar)) : zO;
            }
            if (oonVar.o00m() != 1 && oonVar.o00n() <= 0) {
                return n(oooVar);
            }
            if (TextUtils.isEmpty(oooVar.on0())) {
                return oooVar.o00n() == 2 && oonVar.o00n() == 1;
            }
            return n(oooVar);
        }
        if (TextUtils.equals(String.valueOf(i), "3")) {
            if (oooVar.mo0() == 1 && !TextUtils.isEmpty(oooVar.onn())) {
                zN = o(oooVar, oonVar);
            } else {
                if (oooVar.o00n() == 2) {
                    return true;
                }
                zN = n(oooVar);
            }
            return oooVar.o00n() == 3 ? zN && (oonVar.m0om() == 1 || m(oooVar)) : zN;
        }
        if (!TextUtils.equals(String.valueOf(i), "4") || oooVar.o00n() == 2) {
            return true;
        }
        boolean z = o(oooVar, oonVar) || n(oooVar);
        return oooVar.o00n() == 3 ? z && (oonVar.m0om() == 1 || m(oooVar)) : z;
    }
}
