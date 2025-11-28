package com.thinkup.core.common;

import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.mon;

/* loaded from: classes7.dex */
public class mo {
    private static volatile mo o;

    private mo() {
    }

    public static String m() {
        return com.thinkup.core.common.om.n.o().o(n0() ? mo.oo.om0 : mo.oo.om);
    }

    public static String m0() {
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        String strO = com.thinkup.core.common.om.n.o().o(n0() ? mo.oo.on0 : mo.oo.mm, com.thinkup.core.common.n0.m.on.on);
        return mVarM != null ? o(mVarM.o00o(), strO) : strO;
    }

    public static String mm() {
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mVarM != null) {
            return o(mVarM.nnm(), "https://img.robin-flow.com/gdpr/PrivacyPolicySetting.html");
        }
        com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
        String gdprUrl = o0mVarN != null ? o0mVarN.getGdprUrl() : "";
        return !TextUtils.isEmpty(gdprUrl) ? gdprUrl : "https://img.robin-flow.com/gdpr/PrivacyPolicySetting.html";
    }

    public static String mn() {
        return mo.oo.oo0;
    }

    public static String mo() {
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        String strO = com.thinkup.core.common.om.n.o().o(n0() ? mo.oo.omn : mo.oo.mo, com.thinkup.core.common.n0.m.on.m0);
        return mVarM != null ? o(mVarM.o0om(), strO) : strO;
    }

    public static String n() {
        String str = n0() ? mo.oo.omo : mo.oo.on;
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        return (mVarM == null || TextUtils.isEmpty(mVarM.ooom())) ? com.thinkup.core.common.om.n.o().o(str) : mVarM.ooom();
    }

    public static boolean n0() {
        return com.thinkup.core.common.n.o0n.m().mom() && com.thinkup.core.common.n.o0n.m().moo();
    }

    public static String nm() {
        com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
        String cdnUrl = o0mVarN != null ? o0mVarN.getCdnUrl() : "";
        if (TextUtils.isEmpty(cdnUrl)) {
            cdnUrl = "https://se.rfvtgbyhn.com/v2/open/ns";
        }
        com.thinkup.core.o0.m mVarO = com.thinkup.core.o0.o0.o();
        if (mVarO == null) {
            return cdnUrl;
        }
        String strNom = mVarO.nom();
        if (TextUtils.isEmpty(strNom)) {
            return cdnUrl;
        }
        if (!strNom.startsWith(ProxyConfig.MATCH_HTTP)) {
            return com.thinkup.core.common.ooo.o0o.o(cdnUrl, strNom);
        }
        return strNom + "/v2/open/ns";
    }

    public static String nn() {
        com.thinkup.core.o0.m mVarO = com.thinkup.core.o0.o0.o();
        com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
        String cdnTcpDm = (o0mVarN == null || o0mVarN.getOsDmEntity() == null) ? "" : o0mVarN.getOsDmEntity().getCdnTcpDm();
        if (TextUtils.isEmpty(cdnTcpDm)) {
            cdnTcpDm = mo.on.m.n;
        }
        if (mVarO != null) {
            String strOon0 = mVarO.oon0();
            if (!TextUtils.isEmpty(strOon0)) {
                return strOon0;
            }
        }
        return cdnTcpDm;
    }

    public static String no() {
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        String strO = com.thinkup.core.common.om.n.o().o(n0() ? mo.oo.omm : mo.oo.m0, com.thinkup.core.common.n0.m.on.mn);
        return mVarM != null ? o(mVarM.oooo(), strO) : strO;
    }

    private static String o(String str) {
        return str;
    }

    public static String o0() {
        mon monVarOnm = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00()).onm();
        String strO = com.thinkup.core.common.om.n.o().o(n0() ? mo.oo.onn : mo.oo.no, "bid");
        return monVarOnm != null ? o(monVarOnm.m(), strO) : strO;
    }

    public static int o00() {
        int iOono;
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        return (mVarM == null || (iOono = mVarM.oono()) <= 0) ? mo.on.m.o : iOono;
    }

    private static String o0m() {
        return n0() ? mo.oo.ono : mo.oo.mn;
    }

    private static String o0n() {
        return com.thinkup.core.common.om.n.o().o(n0() ? mo.oo.m0n : mo.oo.o0m);
    }

    public static String o0o() {
        String str = n0() ? mo.oo.moo : mo.oo.oon;
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        return (mVarM == null || TextUtils.isEmpty(mVarM.oonm())) ? com.thinkup.core.common.om.n.o().o(str) : mVarM.oonm();
    }

    public static String om() {
        mon monVarOnm = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00()).onm();
        String strO = com.thinkup.core.common.om.n.o().o(n0() ? mo.oo.m0o : mo.oo.nn, "bid");
        return monVarOnm != null ? o(monVarOnm.o(), strO) : strO;
    }

    public static String on() {
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
        String strO = com.thinkup.core.common.om.n.o().o(n0() ? mo.oo.m0m : mo.oo.o0o, com.thinkup.core.common.n0.m.on.on);
        return mVarM != null ? o(mVarM.omn(), strO) : strO;
    }

    public static String oo() {
        mon monVarOnm = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00()).onm();
        String strO = com.thinkup.core.common.om.n.o().o(n0() ? mo.oo.m00 : mo.oo.nm, com.thinkup.core.common.n0.m.on.on);
        return monVarOnm != null ? o(monVarOnm.o0(), strO) : strO;
    }

    private static String oo0() {
        return com.thinkup.core.common.om.n.o().o(n0() ? mo.oo.mo0 : mo.oo.oom);
    }

    public static mo o() {
        if (o == null) {
            synchronized (mo.class) {
                try {
                    if (o == null) {
                        o = new mo();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    public static String m(com.thinkup.core.o0.n0 n0Var) {
        return n0Var.mon();
    }

    public static String o(com.thinkup.core.o0.n0 n0Var, boolean z) {
        if (z) {
            String strMn0 = n0Var.mn0();
            n0Var.ooom();
            if (!TextUtils.isEmpty(strMn0)) {
                return strMn0;
            }
        }
        mon monVarOnm = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00()).onm();
        String strO = com.thinkup.core.common.om.n.o().o(n0() ? mo.oo.onm : mo.oo.n0, "bid");
        return monVarOnm != null ? o(monVarOnm.n(), strO) : strO;
    }

    public static String o(com.thinkup.core.o0.n0 n0Var) {
        String strMm0 = n0Var.mm0();
        return TextUtils.isEmpty(strMm0) ? "" : strMm0;
    }

    private static String o(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }
}
