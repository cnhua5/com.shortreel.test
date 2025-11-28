package com.tramini.plugin.o.om;

import android.text.TextUtils;
import com.tramini.plugin.o.om.om;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o extends om {
    static final String m = "html";
    static final String m0 = "html_doctype_write";
    static final String mm = "0";
    static final String mn = "1";
    static final String mo = "html_unknow";
    static final String n = "html_background";
    static final String n0 = "2";
    static final String nm = "4";
    static final String nn = "5";
    static final String no = "3";
    static final String o = "naitve";
    static final String o0 = "html_play";
    static final String o00 = "6";
    static final String o0m = "8";
    static final String o0n = "9";
    static final String o0o = "7";
    static final String om = "html_x3d";
    static final String on = "html_doctype";
    static final String oo = "html_css";
    private static final String oo0 = JSONObject.class.getName();

    public static com.tramini.plugin.o.o0.o o(JSONObject jSONObject, com.tramini.plugin.o.o0.n nVar, String str, String str2) {
        return o(om.o(jSONObject.optString("in_na"), str), jSONObject.optString("pre"), o(jSONObject.optJSONArray("p_key")), jSONObject, nVar.oo, str2);
    }

    private static String o0(String str, String str2) {
        str2.getClass();
        switch (str2) {
            case "html_play":
            case "html_x3d":
                return om(om.n(str.replace("\\\\\\\\x", "%").replaceAll("\\\\x", "%").replaceAll("\\\\n", "")));
            case "naitve":
                return str.replace("\\/", "/");
            case "html_doctype_write":
                return om(om.n(str.replace("x22", "\"").replace("x26", "&").replace("x27", "'").replace("x3c", "<").replace("x3d", "=").replace("x3e", ">")));
            default:
                return om(om.n(str));
        }
    }

    private static String om(String str) {
        return str.replaceAll("&amp;", "&").replaceAll("&quot;", "\"");
    }

    private static String oo(String str) {
        return str.contains("div id=\"mys-wrapper\" class=\"mys-wrapper\">") ? (str.contains("https://rr") || str.contains(".mp4")) ? m : n : (str.contains("html5AdData") && str.contains("google_template_data")) ? o0 : (str.contains("<link") && str.contains("type=\"text/css")) ? oo : (str.contains("new videoInterstitial") && str.contains("x3c")) ? om : str.contains("<!doctype html>") ? str.contains("doc.write") ? m0 : on : mo;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009c A[PHI: r0
  0x009c: PHI (r0v3 org.json.JSONObject) = (r0v2 org.json.JSONObject), (r0v2 org.json.JSONObject), (r0v10 org.json.JSONObject) binds: [B:37:0x00a7, B:39:0x00b3, B:11:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.tramini.plugin.o.o0.o o(java.lang.Object r17, java.lang.String r18, java.lang.String[] r19, org.json.JSONObject r20, org.json.JSONArray r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tramini.plugin.o.om.o.o(java.lang.Object, java.lang.String, java.lang.String[], org.json.JSONObject, org.json.JSONArray, java.lang.String):com.tramini.plugin.o.o0.o");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String oo(java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = ""
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L7b
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L7b
            r6 = 0
            r2 = r0
        L9:
            int r3 = r1.length()     // Catch: java.lang.Throwable -> L7b
            if (r6 >= r3) goto L7b
            org.json.JSONObject r3 = r1.optJSONObject(r6)     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L78
            java.lang.String r4 = "action"
            r5 = -1
            int r4 = r3.optInt(r4, r5)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r5 = "param"
            java.lang.String r3 = r3.optString(r5, r0)     // Catch: java.lang.Throwable -> L7b
            r5 = 11
            if (r4 == r5) goto L67
            r5 = 13
            if (r4 == r5) goto L5c
            r5 = 101(0x65, float:1.42E-43)
            if (r4 == r5) goto L51
            r5 = 102(0x66, float:1.43E-43)
            if (r4 == r5) goto L33
            goto L71
        L33:
            boolean r4 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L7b
            if (r4 != 0) goto L78
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7b
            java.lang.String r4 = "'"
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L7b
            r2.append(r3)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r3 = "'\\s*:\\s*'(.*?)'"
            r2.append(r3)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = com.tramini.plugin.o.om.om.n(r7, r2)     // Catch: java.lang.Throwable -> L7b
            goto L71
        L51:
            boolean r4 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L7b
            if (r4 != 0) goto L78
            java.lang.String r2 = com.tramini.plugin.o.om.om.m.o(r7, r3)     // Catch: java.lang.Throwable -> L7b
            goto L71
        L5c:
            boolean r4 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L7b
            if (r4 != 0) goto L78
            java.lang.String r2 = com.tramini.plugin.o.om.om.o0.m(r7, r3)     // Catch: java.lang.Throwable -> L7b
            goto L71
        L67:
            boolean r4 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L7b
            if (r4 != 0) goto L78
            java.lang.String r2 = com.tramini.plugin.o.om.om.o0.o(r7, r3)     // Catch: java.lang.Throwable -> L7b
        L71:
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L7b
            if (r3 != 0) goto L78
            return r2
        L78:
            int r6 = r6 + 1
            goto L9
        L7b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tramini.plugin.o.om.o.oo(java.lang.String, java.lang.String):java.lang.String");
    }

    private static JSONObject o(Object obj, Set<Object> set, String str, String str2) throws SecurityException {
        if (obj != null && !set.contains(obj)) {
            set.add(obj);
            Class<?> superclass = obj.getClass();
            ArrayList<Field> arrayList = new ArrayList();
            do {
                arrayList.addAll(Arrays.asList(superclass.getDeclaredFields()));
                superclass = superclass.getSuperclass();
            } while (superclass.getName().startsWith(str2));
            for (Field field : arrayList) {
                field.setAccessible(true);
                try {
                    Object obj2 = field.get(obj);
                    if (obj2 != null) {
                        if (!field.getType().getName().equals("interface") && !obj2.getClass().getName().startsWith(str2)) {
                            if (field.getType().getName().equals(oo0)) {
                                JSONObject jSONObject = (JSONObject) obj2;
                                if (jSONObject.has(str)) {
                                    return jSONObject;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            JSONObject jSONObjectO = o(obj2, set, str, str2);
                            if (jSONObjectO != null) {
                                return jSONObjectO;
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    private static String[] o(JSONArray jSONArray) {
        try {
            int length = jSONArray.length();
            String[] strArr = new String[length];
            for (int i = 0; i < length; i++) {
                try {
                    strArr[i] = jSONArray.getString(i);
                } catch (JSONException unused) {
                    return strArr;
                }
            }
            return strArr;
        } catch (JSONException unused2) {
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static String o(String str, String str2, String str3, JSONObject jSONObject) {
        switch (str2.hashCode()) {
            case -1852354744:
                if (str2.equals(o0)) {
                    String strOptString = jSONObject.optString("3");
                    String strOptString2 = jSONObject.optString("4");
                    String strO = om.m.o(str, strOptString);
                    if (!TextUtils.isEmpty(strO)) {
                        return oo(jSONObject.optJSONObject(str3).optString("3"), om.o0(strO));
                    }
                    return oo(jSONObject.optJSONObject(str3).optString("4"), om.m.o(str, strOptString2));
                }
                break;
            case -1851164744:
                str2.equals(mo);
                break;
            case -1747666366:
                if (str2.equals(n)) {
                    return oo(jSONObject.optJSONObject(str3).optString("2"), str);
                }
                break;
            case -1052935859:
                if (str2.equals(o)) {
                    return oo(jSONObject.optJSONObject(str3).optString("0"), str);
                }
                break;
            case -336860305:
                if (str2.equals(oo)) {
                    return oo(jSONObject.optJSONObject(str3).optString("5"), str);
                }
                break;
            case -336842123:
                if (str2.equals(om)) {
                    String strO2 = om.m.o(str, jSONObject.optString("6"));
                    if (!TextUtils.isEmpty(strO2)) {
                        return oo(jSONObject.optJSONObject(str3).optString("3"), om.o0(strO2));
                    }
                    return "";
                }
                break;
            case 3213227:
                if (str2.equals(m)) {
                    return oo(jSONObject.optJSONObject(str3).optString("1"), str);
                }
                break;
            case 45377598:
                if (str2.equals(m0)) {
                    return oo(jSONObject.optJSONObject(str3).optString("2"), om.m.o(str, jSONObject.optString("8")));
                }
                break;
            case 562203614:
                if (str2.equals(on)) {
                    return oo(jSONObject.optJSONObject(str3).optString("7"), str);
                }
                break;
        }
        return oo(jSONObject.optJSONObject(str3).optString("9"), str);
    }
}
