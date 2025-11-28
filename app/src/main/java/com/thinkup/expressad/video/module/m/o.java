package com.thinkup.expressad.video.module.m;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o0.on;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.om.m0.m;
import com.thinkup.expressad.videocommon.n.n;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o {
    private static final String m = "VideoViewReport";
    public static HashMap<String, ArrayList<String>> o = new HashMap<>();

    public static void m(Context context, o0 o0Var) {
        if (o0Var == null || o0Var.mon() == null || o0Var.mon().mm() == null) {
            return;
        }
        com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), o0Var.mon().mm(), false);
    }

    private static void m0(Context context, o0 o0Var) {
        if (o0Var == null || o0Var.mon() == null || o0Var.mon().om() == null) {
            return;
        }
        com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), o0Var.mon().om(), false);
    }

    private static void mm(Context context, o0 o0Var) {
        if (o0Var == null || o0Var.mon() == null || o0Var.mon().m0() == null) {
            return;
        }
        com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), o0Var.mon().m0(), false);
    }

    private static void mn(Context context, o0 o0Var) {
        if (o0Var == null || o0Var.mon() == null || o0Var.mon().n0() == null) {
            return;
        }
        String strMom = o0Var.mom();
        ArrayList<String> arrayList = o.get(strMom);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            o.put(strMom, arrayList);
        }
        if (arrayList.contains(o0Var.on00())) {
            return;
        }
        com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), o0Var.mon().n0(), false);
        arrayList.add(o0Var.on00());
    }

    private static void mo(Context context, o0 o0Var) {
        if (o0Var == null || o0Var.mon() == null || o0Var.mon().on() == null) {
            return;
        }
        com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), o0Var.mon().on(), false);
    }

    public static void n(Context context, o0 o0Var) {
        if (o0Var == null || o0Var.mon() == null || o0Var.mon().mn() == null) {
            return;
        }
        com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), o0Var.mon().mn(), false);
    }

    public static void o() {
    }

    public static void o0(Context context, o0 o0Var) {
        if (o0Var == null || o0Var.mon() == null || o0Var.mon().o0o() == null) {
            return;
        }
        com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), o0Var.mon().o0o(), false);
    }

    private static void om(Context context, o0 o0Var) {
        if (o0Var == null || o0Var.mon() == null || o0Var.mon().o0() == null) {
            return;
        }
        com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), o0Var.mon().o0(), true);
    }

    private static void on(Context context, o0 o0Var) {
        if (o0Var == null || o0Var.mon() == null || o0Var.mon().oo() == null) {
            return;
        }
        com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), o0Var.mon().oo(), false);
    }

    public static void oo(Context context, o0 o0Var) {
        if (o0Var == null || o0Var.mon() == null || o0Var.mon().no() == null) {
            return;
        }
        com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), o0Var.mon().no(), false);
    }

    public static void o(String str) {
        o.remove(str);
    }

    public static void o(Context context, o0 o0Var) {
        if (o0Var == null || o0Var.mon() == null || o0Var.mon().nn() == null) {
            return;
        }
        com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), o0Var.mon().nn(), false);
    }

    public static void o(Context context, o0 o0Var, int i, int i2) {
        try {
            String[] strArrO00 = o0Var.mon().o00();
            if (o0Var.mon() == null || strArrO00 == null) {
                return;
            }
            String[] strArr = new String[strArrO00.length];
            for (int i3 = 0; i3 < strArrO00.length; i3++) {
                String str = strArrO00[i3];
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("endscreen_type", i);
                String string = jSONObject.toString();
                if (!TextUtils.isEmpty(string)) {
                    string = com.thinkup.core.express.o.o.o(string);
                }
                if (!TextUtils.isEmpty(string)) {
                    str = str + "&value=" + URLEncoder.encode(string);
                }
                strArr[i3] = o0Var.nm() == 1 ? str + "&to=1&cbt=" + o0Var.oo00() + "&tmorl=" + i2 : str + "&to=0&cbt=" + o0Var.oo00() + "&tmorl=" + i2;
            }
            com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), strArr, true);
        } catch (Throwable unused) {
        }
    }

    public static void o(Context context, o0 o0Var, int i, int i2, int i3) {
        String str;
        if (i2 == 0 || context == null || o0Var == null) {
            return;
        }
        try {
            List<Map<Integer, String>> listMo = o0Var.mon().mo();
            int i4 = ((i + 1) * 100) / i2;
            if (listMo != null) {
                int i5 = 0;
                while (i5 < listMo.size()) {
                    Map<Integer, String> map = listMo.get(i5);
                    if (map != null && map.size() > 0) {
                        Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry<Integer, String> next = it.next();
                            int iIntValue = next.getKey().intValue();
                            String value = next.getValue();
                            if (o0Var.nm() == 1) {
                                str = value + "&to=1&cbt=" + o0Var.oo00() + "&tmorl=" + i3;
                            } else {
                                str = value + "&to=0&cbt=" + o0Var.oo00() + "&tmorl=" + i3;
                            }
                            if (iIntValue <= i4 && !TextUtils.isEmpty(str)) {
                                com.thinkup.expressad.m.o.o(context, o0Var, o0Var.mom(), new String[]{str}, true);
                                it.remove();
                                listMo.remove(i5);
                                i5--;
                            }
                        }
                    }
                    i5++;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void o(o0 o0Var, Map<Integer, String> map, String str, int i) {
        if (o0Var == null || map == null) {
            return;
        }
        try {
            if (map.size() > 0) {
                Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Integer, String> next = it.next();
                    Integer key = next.getKey();
                    String value = next.getValue();
                    if (i == key.intValue() && !TextUtils.isEmpty(value)) {
                        com.thinkup.expressad.m.o.o(o0n.m().on(), o0Var, str, value, false);
                        it.remove();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void o(o0 o0Var, String str) {
        if (o0Var != null) {
            try {
                if (o0Var.o00m() == null || o0Var.o00m().size() <= 0) {
                    return;
                }
                for (String str2 : o0Var.o00m()) {
                    if (!TextUtils.isEmpty(str2)) {
                        com.thinkup.expressad.m.o.o(o0n.m().on(), o0Var, str, str2, false);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void o(o0 o0Var, n nVar, String str, String str2, String str3) {
        String str4 = "&";
        String str5 = "";
        if (o0Var == null || nVar == null) {
            return;
        }
        try {
            com.thinkup.expressad.video.module.n.o oVar = new com.thinkup.expressad.video.module.n.o(o0n.m().on());
            m mVar = new m();
            mVar.o("user_id", com.thinkup.core.express.o.o.o(str2));
            mVar.o(com.thinkup.expressad.om.o.m.oomn, "1");
            mVar.o("reward_name", nVar.o());
            StringBuilder sb = new StringBuilder();
            sb.append(nVar.m());
            mVar.o("reward_amount", sb.toString());
            mVar.o("unit_id", str);
            mVar.o(on.o.n, o0Var.non());
            if (!TextUtils.isEmpty(str3)) {
                mVar.o("extra", str3);
            }
            oVar.o("", mVar);
            String string = o0Var.o00o() + "/addReward?";
            String strTrim = mVar.o().trim();
            if (!TextUtils.isEmpty(strTrim)) {
                if (!string.endsWith("?") && !string.endsWith("&")) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string);
                    if (!string.contains("?")) {
                        str4 = "?";
                    }
                    sb2.append(str4);
                    string = sb2.toString();
                }
                str5 = string + strTrim;
            }
            com.thinkup.expressad.m.o.o(o0n.m().on(), o0Var, o0Var.mom(), str5, false);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private static String o(String str, m mVar) {
        String strTrim = mVar.o().trim();
        if (!TextUtils.isEmpty(strTrim)) {
            if (!str.endsWith("?") && !str.endsWith("&")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(str.contains("?") ? "&" : "?");
                str = sb.toString();
            }
            return str + strTrim;
        }
        return "";
    }
}
