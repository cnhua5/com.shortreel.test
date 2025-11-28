package com.thinkup.expressad.foundation.on.om.on;

import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.thinkup.expressad.foundation.m0.omm;
import com.thinkup.expressad.foundation.m0.omo;
import java.util.List;

/* loaded from: classes7.dex */
public class o0 {
    private static final String o = "o0";

    private static com.thinkup.expressad.foundation.on.om.n.n m(List<com.thinkup.expressad.foundation.on.om.n.n> list, String str) {
        if (list == null) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            com.thinkup.expressad.foundation.on.om.n.n nVar = list.get(i);
            if (nVar != null && str.equals(nVar.o())) {
                return nVar;
            }
        }
        return null;
    }

    private static boolean n(List<com.thinkup.expressad.foundation.on.om.n.n> list) {
        if (TextUtils.equals(o(list, "Accept-Ranges"), "bytes")) {
            return true;
        }
        String strO = o(list, "Content-Range");
        return strO != null && strO.startsWith("bytes");
    }

    public static String o(List<com.thinkup.expressad.foundation.on.om.n.n> list) {
        com.thinkup.expressad.foundation.on.om.n.n nVarM = m(list, "Content-Type");
        if (nVarM == null) {
            return "UTF-8";
        }
        String strM = nVarM.m();
        if (TextUtils.isEmpty(strM)) {
            return "UTF-8";
        }
        String[] strArrSplit = strM.split(";");
        for (int i = 1; i < strArrSplit.length; i++) {
            String[] strArrSplit2 = strArrSplit[i].trim().split("=");
            if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                return strArrSplit2[1];
            }
        }
        return "UTF-8";
    }

    public static boolean m(List<com.thinkup.expressad.foundation.on.om.n.n> list) {
        return TextUtils.equals(o(list, "Content-Encoding"), "gzip");
    }

    public static String o(List<com.thinkup.expressad.foundation.on.om.n.n> list, String str) {
        com.thinkup.expressad.foundation.on.om.n.n nVarM = m(list, str);
        if (nVarM != null) {
            return nVarM.m();
        }
        return "";
    }

    private static void o(com.thinkup.expressad.foundation.on.om.m0.m mVar, String str, String str2) {
        if (mVar != null) {
            try {
                if (!omo.o(str) && !omo.o(str2)) {
                    mVar.o(str, str2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static void o(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.startsWith(ProxyConfig.MATCH_HTTP)) {
                str = omm.o(str);
            }
            TextUtils.isEmpty(str);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
