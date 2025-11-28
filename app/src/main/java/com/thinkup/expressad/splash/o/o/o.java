package com.thinkup.expressad.splash.o.o;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.o.om;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o {
    private static final String o = "o";

    private static String m() {
        return "";
    }

    private static String o() {
        return "";
    }

    private static String o(String str) throws JSONException {
        List<com.thinkup.expressad.foundation.on.oo.o> list;
        try {
            Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> map = om.mo;
            if (map == null || !omo.m(str) || !map.containsKey(str) || (list = map.get(str)) == null || list.size() <= 0) {
                return "";
            }
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < list.size(); i++) {
                JSONObject jSONObject = new JSONObject();
                com.thinkup.expressad.foundation.on.oo.o oVar = list.get(i);
                jSONObject.put("cid", oVar.o());
                jSONObject.put(m.no, oVar.n());
                jSONArray.put(jSONObject);
            }
            return jSONArray.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private static void o(String str, List<o0> list) {
        Map<String, List<com.thinkup.expressad.foundation.on.oo.o>> map = om.mo;
        if (map == null || list == null || list.size() <= 0) {
            return;
        }
        if (omo.m(str)) {
            if (map.containsKey(str)) {
                map.put(str, o(map.get(str), list));
            } else {
                map.put(str, o(new ArrayList(), list));
            }
        }
        om.mo = map;
    }

    private static synchronized List<com.thinkup.expressad.foundation.on.oo.o> o(List<com.thinkup.expressad.foundation.on.oo.o> list, List<o0> list2) {
        if (list2 != null) {
            try {
                if (!list2.isEmpty()) {
                    if (list == null) {
                        list = new ArrayList<>();
                    }
                    for (o0 o0Var : list2) {
                        if (o0Var != null) {
                            com.thinkup.expressad.foundation.on.oo.o oVar = new com.thinkup.expressad.foundation.on.oo.o(o0Var.on00(), o0Var.o0m());
                            if (list.size() >= 20) {
                                list.remove(0);
                            }
                            list.add(oVar);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return list;
    }

    private static void o(Context context, List<o0> list) {
        if (context == null || list == null || list.size() == 0) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            o0 o0Var = list.get(i);
            if (o0Var != null) {
                oom.o(context, o0Var.on0o());
            }
        }
    }

    public static o0 o(String str, o0 o0Var) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return o0Var;
        }
        if (TextUtils.isEmpty(str) && o0Var == null) {
            return null;
        }
        if (!str.contains("notice")) {
            try {
                JSONObject jSONObjectO = o0.o(o0Var);
                o0 o0VarM = o0.m(jSONObjectO);
                if (o0VarM == null) {
                    o0VarM = o0Var;
                }
                if (!TextUtils.isEmpty(str)) {
                    String strOptString = jSONObjectO.optString("unitId");
                    if (!TextUtils.isEmpty(strOptString)) {
                        o0VarM.n0(strOptString);
                    }
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(com.thinkup.expressad.foundation.on.o.mmoo);
                    if (jSONObjectOptJSONObject != null) {
                        String.valueOf(oom.m(o0n.m().on(), Integer.valueOf(jSONObjectOptJSONObject.getString(com.thinkup.expressad.foundation.on.o.mm0n)).intValue()));
                        String.valueOf(oom.m(o0n.m().on(), Integer.valueOf(jSONObjectOptJSONObject.getString(com.thinkup.expressad.foundation.on.o.mmo0)).intValue()));
                    }
                    o0VarM.o00(o0VarM.nmm());
                    String strNnm = o0VarM.nnm();
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        StringBuilder sb = new StringBuilder();
                        while (itKeys.hasNext()) {
                            sb.append("&");
                            String next = itKeys.next();
                            String strOptString2 = jSONObjectOptJSONObject.optString(next);
                            if (com.thinkup.expressad.foundation.on.o.mm0n.equals(next) || com.thinkup.expressad.foundation.on.o.mmo0.equals(next)) {
                                strOptString2 = String.valueOf(oom.m(o0n.m().on(), Integer.valueOf(strOptString2).intValue()));
                            }
                            sb.append(next);
                            sb.append("=");
                            sb.append(strOptString2);
                        }
                        o0VarM.o0m(strNnm + ((Object) sb));
                    }
                }
                return o0VarM;
            } catch (Throwable unused) {
                return o0Var;
            }
        }
        try {
            JSONObject jSONObjectO2 = o0.o(o0Var);
            JSONObject jSONObject = new JSONObject(str);
            try {
                if (!jSONObject.has("deep_link")) {
                    jSONObjectO2.put("deep_link", "");
                }
            } catch (Exception unused2) {
            }
            Iterator<String> itKeys2 = jSONObject.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                jSONObjectO2.put(next2, jSONObject.getString(next2));
            }
            o0 o0VarM2 = o0.m(jSONObjectO2);
            String strOptString3 = jSONObjectO2.optString("unitId");
            if (!TextUtils.isEmpty(strOptString3)) {
                o0VarM2.n0(strOptString3);
            }
            return o0VarM2;
        } catch (JSONException e) {
            e.printStackTrace();
            return o0Var;
        }
    }

    public static String o(int i, float f, float f2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (i == 4) {
                jSONObject2.put(com.thinkup.expressad.foundation.on.o.mm0n, -999);
                jSONObject2.put(com.thinkup.expressad.foundation.on.o.mmo0, -999);
            } else {
                jSONObject2.put(com.thinkup.expressad.foundation.on.o.mm0n, oom.o(o0n.m().on(), f));
                jSONObject2.put(com.thinkup.expressad.foundation.on.o.mmo0, oom.o(o0n.m().on(), f2));
            }
            jSONObject2.put(com.thinkup.expressad.foundation.on.o.mmom, i);
            jSONObject2.put(com.thinkup.expressad.foundation.on.o.mmon, o0n.m().on().getResources().getConfiguration().orientation);
            jSONObject2.put(com.thinkup.expressad.foundation.on.o.mmm0, oom.n(o0n.m().on()));
            jSONObject.put(com.thinkup.expressad.foundation.on.o.mmoo, jSONObject2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    private static String o(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                return Base64.encodeToString(string.getBytes(), 2);
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }
}
