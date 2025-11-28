package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ct {
    public static String a = "appkey";
    public static String b = "secretkey";
    public static String c = "pver";
    public static String d = "sdkver";
    public static String e = "ksid";
    public static String f = "timestamp";
    public static String g = "sign";

    public static String a(Context context) {
        Map mapD = d(context);
        if (mapD == null || mapD.size() < 1) {
            return null;
        }
        String str = "";
        for (Map.Entry entry : mapD.entrySet()) {
            str = str + "&" + ((String) entry.getKey()) + "=" + ((String) entry.getValue());
        }
        return str.substring(1);
    }

    public static String b(Map map) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(map.get(a));
            sb.append(map.get(b));
            sb.append(map.get(f));
            return f.a(sb.toString());
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject c(Context context) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("k", br.a(context));
            jSONObject.put("hp", context.getPackageName());
            jSONObject.put(com.thinkup.expressad.om.o.m.mm0, bf.q(context));
            try {
                String strB = h.a(context, "re_po_rt").b(dd.i, bo.e);
                if (TextUtils.isEmpty(strB)) {
                    strB = bo.e;
                }
                jSONObject.put("pver", strB);
            } catch (Exception unused) {
                jSONObject.put("pver", bo.e);
            }
            jSONObject.put("platform", 1);
            jSONObject.put("pk", bo.g);
            jSONObject.put("sdkver", WeaponHI.sKSSdkver);
            jSONObject.put("pluginver", "5.5.1");
            jSONObject.put("device_id", ck.b(context));
            jSONObject.put("iv", "v1");
            return jSONObject;
        } catch (Exception unused2) {
            return null;
        }
    }

    public static Map d(Context context) {
        try {
            String str = WeaponHI.sKSAppkey;
            String str2 = WeaponHI.sKSSecKey;
            HashMap map = new HashMap();
            map.put(a, str);
            map.put(b, str2);
            map.put(f, String.valueOf(System.currentTimeMillis() / 1000));
            map.put(g, b(map));
            return map;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(Map<String, String> map) {
        String str = "";
        for (Map.Entry<String, String> entry : map.entrySet()) {
            str = str + "&" + entry.getKey() + "=" + entry.getValue();
        }
        return str.substring(1);
    }

    public static JSONObject b(Context context) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            a(context, jSONObject);
            jSONObject.put("sdkver", WeaponHI.sKSSdkver);
            jSONObject.put("pluginver", "5.5.1");
            jSONObject.put("device_id", ck.b(context));
            jSONObject.put("iv", "v1");
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(Context context, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("k", br.a(context));
            jSONObject.put("hp", context.getPackageName());
            jSONObject.put(com.thinkup.expressad.om.o.m.mm0, bf.q(context));
            jSONObject.put("dpver", h.a(context, "re_po_rt").b(dd.g, bo.e));
            jSONObject.put("platform", 1);
            jSONObject.put("pk", bo.g);
        } catch (Exception unused) {
        }
    }
}
