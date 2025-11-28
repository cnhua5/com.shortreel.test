package com.thinkup.core.m.o0;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBiddingNotice;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.mnn;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.omn;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.on.oo0m;
import com.thinkup.core.common.ooo.m0m;
import com.thinkup.core.common.ooo.mn;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.o0.o0;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class o {
    static final String o = "o";

    private static int m(boolean z, int i, int i2) {
        return i == i2 ? !z ? 1 : 2 : (i == 67 || i == 35) ? 3 : 4;
    }

    private static int o(boolean z, int i, int i2) {
        return i == i2 ? !z ? 1 : 4 : (i == 67 || i == 35) ? 3 : 2;
    }

    private static String m(on0 on0Var, double d) {
        String strO = o(on0Var, d);
        try {
            return String.valueOf((int) Math.round(Double.parseDouble(strO)));
        } catch (Throwable unused) {
            return strO;
        }
    }

    public static String o(on0 on0Var, oo0m oo0mVar, double d, double d2) {
        String str = on0Var.winNoticeUrl;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int i = on0Var.o0;
        String strReplace = str.replace(n.om, o(on0Var, d2));
        return (i == 28 || i == 8 || i == 81 || i == 11) ? strReplace.replace("${AUCTION_PRICE}", o(on0Var, d)) : i == 66 ? o(strReplace, o(on0Var, oo0mVar, d2)) : i == 39 ? strReplace.replace(n.m0, String.valueOf(d2)).replace(n.on, o(on0Var.m)) : strReplace;
    }

    private static String m(int i) {
        if (i == 8) {
            return mn.m("LS0tLS1CRUdJTiBQVUJMSUMgS0VZLS0tLS0KTUZ3d0RRWUpLb1pJaHZjTkFRRUJCUUFEU3dBd1NBSkJBTGpNVCt3QTZEdVViaGZvYTZ5MDQ4czVNWFcrOEY2bgpxNkxzb2FaMWNDdVJ0MDhLU0ZoZ3kwYmp3dWpLVkxLeW1nUVJRUWFGUkhFamF2aTNXd28vUG9jQ0F3RUFBUT09Ci0tLS0tRU5EIFBVQkxJQyBLRVktLS0tLQ==");
        }
        return "";
    }

    public static String o(on0 on0Var, mnn mnnVar, int i, boolean z, double d, double d2, String str, Map<String, Object> map) {
        String strReplace;
        double dMax;
        o0mm o0mmVarOmn;
        int i2 = on0Var.o0;
        String str2 = on0Var.loseNoticeUrl;
        if (TextUtils.isEmpty(str2)) {
            if (mnnVar != null) {
                String strOno = mnnVar.ono();
                String strMo = mnnVar.mo();
                if (i2 == 8) {
                    str2 = m0m.o("kwwsv=22zlq1jgw1tt1frp2zlqbqrwlfh1ifj") + "?viewid=&position_id=" + strOno + "&loss=${AUCTION_LOSS}&win_price=${AUCTION_PRICE}&server_bidding_type=1&win_seat=${AUCTION_SEAT_ID}&mrqid=" + strMo + "&meSrc=299";
                } else {
                    str2 = "";
                }
            }
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
        }
        String strReplace2 = str2.replace("${AUCTION_PRICE}", o(on0Var, d)).replace(n.n, m(on0Var, d)).replace(n.o0, str);
        if (i2 == 8) {
            strReplace = strReplace2.replace(n.oo, String.valueOf(i == i2 ? !z ? 1 : 4 : (i == 67 || i == 35) ? 3 : 2));
        } else if (i2 == 29) {
            strReplace = strReplace2.replace(n.oo, i2 == i ? "1" : "10001");
        } else {
            strReplace = strReplace2.replace(n.oo, "");
        }
        if (i2 == 6) {
            strReplace = strReplace.replace(n.on, TUAdConst.CURRENCY.USD.toString());
        } else if (i2 == 39) {
            strReplace = strReplace.replace(n.o0, str).replace(n.on, o(on0Var.m));
        }
        if (i2 == 66) {
            strReplace = o(strReplace, o(on0Var, mnnVar, d, str));
        }
        if (i2 == 28 && map != null) {
            strReplace = o(strReplace, map, on0Var, d);
        }
        if (i2 != 65) {
            return strReplace;
        }
        o0mm o0mmVarO = n.o(on0Var);
        if (o0mmVarO != null) {
            dMax = Math.max(d2, o00.o(o0mmVarO));
        } else {
            dMax = (mnnVar == null || (o0mmVarOmn = mnnVar.omn()) == null || o0mmVarOmn.o0mn() <= AudioStats.AUDIO_AMPLITUDE_NONE) ? d2 : Math.max(d2, o0mmVarOmn.o0mn());
        }
        if (dMax == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return strReplace;
        }
        double d3 = 0.01d + dMax;
        if (d3 < d) {
            dMax = d3;
        }
        return strReplace.replace(n.om, String.valueOf(dMax));
    }

    private static String o(String str, Map<String, Object> map, on0 on0Var, double d) {
        try {
            String strO = o(on0Var, d);
            String strReplace = str.replace(n.o0n, strO).replace(n.oo0, strO);
            int iO = o0o.o(map, TUBiddingNotice.ADN_ID, -1);
            int i = 1;
            if (iO != 1 && iO != 2) {
                i = 3;
                if (iO == 3 || iO == 4) {
                    i = 2;
                }
            }
            String strReplace2 = strReplace.replace(n.n0, String.valueOf(i));
            String str2 = "other";
            int iO2 = o0o.o(map, TUBiddingNotice.ADN_EXTRA_NW_FIRM_ID, 0);
            if (iO2 > 0) {
                if (iO2 == 15) {
                    str2 = "chuanshanjia";
                } else if (iO2 == 22) {
                    str2 = "baidu";
                }
            }
            String strReplace3 = strReplace2.replace(n.no, str2);
            Object obj = map.get(TUBiddingNotice.ADN_EXTRA_NATIVE_MATERIAL_INFO);
            if (obj != null) {
                try {
                    String strO2 = o0o.o((Map<String, Object>) obj, mo.oon.omn, "");
                    if (!TextUtils.isEmpty(strO2)) {
                        strReplace3 = strReplace3.replace(n.nn, strO2);
                    }
                    String strO3 = o0o.o((Map<String, Object>) obj, mo.oon.on0, "");
                    if (!TextUtils.isEmpty(strO3)) {
                        strReplace3 = strReplace3.replace(n.nm, strO3);
                    }
                } catch (Throwable unused) {
                }
            }
            String strO4 = o0o.o(map, TUBiddingNotice.ADN_REQUEST_ID, "");
            if (!TextUtils.isEmpty(strO4)) {
                strReplace3 = strReplace3.replace(n.o00, strO4);
            }
            return strReplace3.replace(n.o0o, String.valueOf(o0o.o(map, TUBiddingNotice.ADN_REQUEST_IS_SHOW, 2))).replace(n.o0m, String.valueOf(o0o.o(map, TUBiddingNotice.ADN_REQUEST_IS_CLICK, 2)));
        } catch (Exception unused2) {
            return str;
        }
    }

    public static String o(on0 on0Var, double d) {
        int i = on0Var.o0;
        if (i == 8 || i == 28) {
            return o(i, String.valueOf((int) Math.round(d)));
        }
        if (i == 66 && on0Var.mm() > AudioStats.AUDIO_AMPLITUDE_NONE) {
            return String.valueOf(d / on0Var.mm());
        }
        return String.valueOf(d);
    }

    public static String o(boolean z, int i, int i2, boolean z2) {
        if (i == 3) {
            return PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        if (i2 == 8) {
            if (i != 1) {
                return "1";
            }
            return "5";
        }
        if (i2 == 29) {
            if (i != 1) {
                return "2";
            }
            return ErrorCode.adapterNotExistError;
        }
        if (i2 == 34) {
            if (i == 2) {
                return "102";
            }
            return ErrorCode.networkError;
        }
        if (i2 == 59) {
            return "102";
        }
        if (i2 == 39) {
            if (i != 6) {
                return "102";
            }
            return "103";
        }
        if (z2) {
            return "103";
        }
        if (i == 1) {
            return "2";
        }
        if (i == 5) {
            return "1";
        }
        if (z) {
            return "102";
        }
        return "103";
    }

    private static String o(int i) {
        if (i == 2) {
            return "102";
        }
        return ErrorCode.networkError;
    }

    public static String o(boolean z, int i) {
        if (i == 3) {
            return PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        if (i == 1) {
            return "5";
        }
        if (i == 4) {
            return "2";
        }
        if (i == 6) {
            return TUAdConst.BIDDING_TYPE.BIDDING_LOSS_WITH_LOW_FLOOR;
        }
        return z ? "102" : "103";
    }

    public static Map<String, Object> o(boolean z, int i, int i2, o0mm o0mmVar, on0 on0Var) {
        int i3 = 2;
        HashMap map = new HashMap(2);
        if (i != i2) {
            i3 = (i == 67 || i == 35) ? 3 : 4;
        } else if (!z) {
            i3 = 1;
        }
        map.put(TUBiddingNotice.ADN_ID, Integer.valueOf(i3));
        o(map, on0Var);
        o(map, i2, i, o0mmVar);
        return map;
    }

    private static void o(Map<String, Object> map, on0 on0Var) {
        if (on0Var != null) {
            try {
                String originRequestId = on0Var.getOriginRequestId();
                if (TextUtils.isEmpty(originRequestId)) {
                    return;
                }
                map.put(TUBiddingNotice.ADN_REQUEST_ID, originRequestId);
                List<omn> list = on0Var.ooo;
                if (list == null || list.isEmpty()) {
                    return;
                }
                for (int i = 0; i < list.size(); i++) {
                    omn omnVar = list.get(i);
                    if (omnVar != null && omnVar.n().equals(originRequestId)) {
                        map.put(TUBiddingNotice.ADN_REQUEST_IS_SHOW, Integer.valueOf(omnVar.om() ? 1 : 0));
                        map.put(TUBiddingNotice.ADN_REQUEST_IS_CLICK, Integer.valueOf(omnVar.on() ? 1 : 0));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static void o(Map<String, Object> map, int i, int i2, o0mm o0mmVar) {
        com.thinkup.core.o0.m mVarM = o0.o(o0n.m().on()).m(o0n.m().o00());
        if (mVarM == null || mVarM.n() == null || !mVarM.n().contains(Integer.valueOf(i)) || i2 == 8) {
            return;
        }
        map.put(TUBiddingNotice.ADN_EXTRA_NW_FIRM_ID, Integer.valueOf(i2));
        if (o0mmVar != null) {
            map.put(TUBiddingNotice.ADN_EXTRA_NATIVE_MATERIAL_INFO, o0mmVar.ommn());
        }
    }

    public static Map<String, Object> o(int i, o0mm o0mmVar) {
        HashMap map = new HashMap(2);
        if (o0mmVar != null) {
            int iN0 = o0mmVar.n0();
            int i2 = iN0 == i ? 5 : 6;
            int i3 = o0mmVar.oo0() ? 101 : 100;
            map.put(TUBiddingNotice.ADN_ID, Integer.valueOf(i2));
            map.put(TUBiddingNotice.ADN_TYPE, Integer.valueOf(i3));
            o(map, i, iN0, o0mmVar);
        }
        return map;
    }

    public static Map<String, Object> o(on0 on0Var, oo0m oo0mVar, double d) {
        HashMap map = new HashMap();
        map.put(n.om, o(on0Var, d));
        String strM = oo0mVar.m();
        if (!TextUtils.isEmpty(strM)) {
            map.put(n.mo, strM);
            return map;
        }
        map.put(n.mo, "");
        return map;
    }

    public static Map<String, Object> o(on0 on0Var, mnn mnnVar, double d, String str) {
        HashMap map = new HashMap();
        map.put("${AUCTION_PRICE}", o(on0Var, d));
        map.put(n.n, m(on0Var, d));
        map.put(n.o0, str);
        String strO0 = mnnVar.o0();
        if (!TextUtils.isEmpty(strO0)) {
            map.put(n.mo, strO0);
        } else {
            map.put(n.mo, "");
        }
        map.put(n.mm, TextUtils.equals(str, "1") ? "900" : TextUtils.equals(str, "2") ? "203" : (TextUtils.equals(str, "102") || TextUtils.equals(str, "103")) ? "203" : "900");
        map.put(n.mn, Long.valueOf(System.currentTimeMillis() / 1000));
        return map;
    }

    private static String o(String str, Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            try {
                str = str.replace(entry.getKey(), entry.getValue().toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return str;
    }

    private static String o(String str) {
        if (TUAdConst.CURRENCY.RMB.toString().equalsIgnoreCase(str)) {
            return mo.mm.m;
        }
        return "USD";
    }

    public static String o(int i, String str) {
        String strM;
        String strEncode;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (i == 8) {
            strM = mn.m("LS0tLS1CRUdJTiBQVUJMSUMgS0VZLS0tLS0KTUZ3d0RRWUpLb1pJaHZjTkFRRUJCUUFEU3dBd1NBSkJBTGpNVCt3QTZEdVViaGZvYTZ5MDQ4czVNWFcrOEY2bgpxNkxzb2FaMWNDdVJ0MDhLU0ZoZ3kwYmp3dWpLVkxLeW1nUVJRUWFGUkhFamF2aTNXd28vUG9jQ0F3RUFBUT09Ci0tLS0tRU5EIFBVQkxJQyBLRVktLS0tLQ==");
        } else {
            strM = "";
        }
        if (TextUtils.isEmpty(strM)) {
            return str;
        }
        try {
            strEncode = URLEncoder.encode(com.thinkup.core.common.o00.o.o(strM, str, false).o());
        } catch (Throwable unused) {
            strEncode = null;
        }
        return !TextUtils.isEmpty(strEncode) ? strEncode : str;
    }

    private static String o(int i, String str, String str2) {
        if (i == 8) {
            return m0m.o("kwwsv=22zlq1jgw1tt1frp2zlqbqrwlfh1ifj") + "?viewid=&position_id=" + str + "&loss=${AUCTION_LOSS}&win_price=${AUCTION_PRICE}&server_bidding_type=1&win_seat=${AUCTION_SEAT_ID}&mrqid=" + str2 + "&meSrc=299";
        }
        return "";
    }
}
