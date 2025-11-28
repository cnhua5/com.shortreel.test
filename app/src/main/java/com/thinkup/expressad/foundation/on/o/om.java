package com.thinkup.expressad.foundation.on.o;

import android.text.TextUtils;
import com.thinkup.expressad.foundation.m0.omo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class om {
    public static final String m = "reward";
    public static final String n = "interactive";
    public static final String o = "native";
    public static final String o0 = "interstitial";
    private static final String o0o = "om";
    public static final String om = "splash";
    public static final String on = "h5_native";
    public static final String oo = "banner";
    public static Map<String, Long> m0 = new HashMap();
    public static Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> mo = new HashMap();
    public static Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> mm = new HashMap();
    public static Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> mn = new HashMap();
    public static Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> n0 = new HashMap();
    public static Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> no = new HashMap();
    public static Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> nm = new HashMap();
    public static Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> nn = new HashMap();
    public static Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> o00 = new HashMap();

    private static void m(String str, com.thinkup.expressad.foundation.o0.o0 o0Var, String str2) {
        Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> mapM = m(str2);
        if (o0Var == null || mapM == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(o0Var.on00())) {
                return;
            }
            com.thinkup.expressad.foundation.on.oo.o oVar = new com.thinkup.expressad.foundation.on.oo.o(o0Var.on00(), o0Var.noo());
            if (!mapM.containsKey(str)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(oVar);
                mapM.put(str, arrayList);
            } else {
                List<com.thinkup.expressad.foundation.on.oo.o> list = mapM.get(str);
                if (list != null) {
                    list.add(oVar);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void o(String str, com.thinkup.expressad.foundation.o0.o0 o0Var, String str2) {
        Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> mapM = m(str2);
        if (o0Var == null || mapM == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(o0Var.on00())) {
                return;
            }
            com.thinkup.expressad.foundation.on.oo.o oVar = new com.thinkup.expressad.foundation.on.oo.o(o0Var.on00(), o0Var.noo());
            if (!mapM.containsKey(str)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(oVar);
                mapM.put(str, arrayList);
                return;
            }
            List<com.thinkup.expressad.foundation.on.oo.o> list = mapM.get(str);
            if (list != null && list.size() == 20) {
                list.remove(0);
            }
            if (list != null) {
                list.add(oVar);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private static Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> m(String str) {
        str.getClass();
        switch (str) {
            case "banner":
                return nm;
            case "native":
                return mm;
            case "reward":
                return mn;
            case "splash":
                return nn;
            case "h5_native":
                return o00;
            case "interstitial":
                return no;
            case "interactive":
                return n0;
            default:
                return null;
        }
    }

    private static String o(String str, String str2) throws JSONException {
        Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> mapM;
        List<com.thinkup.expressad.foundation.on.oo.o> list;
        JSONArray jSONArray = new JSONArray();
        if (TextUtils.isEmpty(str2)) {
            if (mm.containsKey(str)) {
                mapM = mm;
            } else if (mn.containsKey(str)) {
                mapM = mn;
            } else if (n0.containsKey(str)) {
                mapM = n0;
            } else if (no.containsKey(str)) {
                mapM = no;
            } else if (nm.containsKey(str)) {
                mapM = nm;
            } else if (nn.containsKey(str)) {
                mapM = nn;
            } else {
                mapM = o00.containsKey(str) ? o00 : null;
            }
        } else {
            mapM = m(str2);
        }
        if (mapM != null) {
            try {
                if (omo.m(str) && mapM.containsKey(str) && (list = mapM.get(str)) != null && list.size() > 0) {
                    for (int i = 0; i < list.size(); i++) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("cid", list.get(i).o());
                        jSONObject.put("rid", list.get(i).m());
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    private static void o(Map... mapArr) {
        try {
            for (Map map : mapArr) {
                if (map != null) {
                    map.clear();
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private static Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> o(String str) {
        if (mm.containsKey(str)) {
            return mm;
        }
        if (mn.containsKey(str)) {
            return mn;
        }
        if (n0.containsKey(str)) {
            return n0;
        }
        if (no.containsKey(str)) {
            return no;
        }
        if (nm.containsKey(str)) {
            return nm;
        }
        if (nn.containsKey(str)) {
            return nn;
        }
        if (o00.containsKey(str)) {
            return o00;
        }
        return null;
    }
}
