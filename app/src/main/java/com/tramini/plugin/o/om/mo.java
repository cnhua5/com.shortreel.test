package com.tramini.plugin.o.om;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class mo extends om {
    private static Method[] n(Object obj, String str) throws SecurityException {
        try {
            ArrayList arrayList = new ArrayList();
            for (Method method : obj.getClass().getDeclaredMethods()) {
                if (method.getGenericReturnType().toString().contains(str)) {
                    arrayList.add(method);
                }
            }
            return (Method[]) arrayList.toArray(new Method[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static com.tramini.plugin.o.o0.o o(JSONObject jSONObject, com.tramini.plugin.o.o0.n nVar, String str) {
        return o(om.o(jSONObject.optString("in_na"), str), "", jSONObject.optString("pre"), jSONObject.optString("mena"), jSONObject.optString("agu"), jSONObject, nVar.oo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static com.tramini.plugin.o.o0.o o(Object obj, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONArray jSONArray) {
        com.tramini.plugin.o.o0.o oVar;
        com.tramini.plugin.o.o0.o oVarO;
        Object obj2;
        Object objInvoke;
        Object obj3 = obj;
        com.tramini.plugin.o.o0.o oVar2 = null;
        oVar2 = null;
        oVar2 = null;
        oVar2 = null;
        oVar2 = null;
        if (obj3 != null) {
            String str5 = str2;
            if (obj3.getClass().getName().startsWith(str5)) {
                String str6 = str + obj3.getClass().getName() + ",";
                try {
                    ArrayList arrayList = new ArrayList();
                    om.o(obj3.getClass(), arrayList);
                    int size = arrayList.size();
                    Field[] fieldArr = new Field[size];
                    arrayList.toArray(fieldArr);
                    if (size != 0) {
                        int i = 0;
                        while (i < size) {
                            Field field = fieldArr[i];
                            boolean z = true;
                            field.setAccessible(true);
                            Object obj4 = field.get(obj3);
                            Method[] methodArrN = n(obj4, str3);
                            if (obj4 == null || methodArrN == null) {
                                oVar = oVar2;
                                if (obj4 != null) {
                                    try {
                                        if (!str6.contains(obj4.getClass().getName()) && (oVarO = o(obj4, str6, str5, str3, str4, jSONObject, jSONArray)) != null) {
                                            return oVarO;
                                        }
                                    } catch (Throwable unused) {
                                        return oVar;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                int length = methodArrN.length;
                                int i2 = 0;
                                Object[] objArr = oVar2;
                                while (i2 < length) {
                                    Method method = methodArrN[i2];
                                    method.setAccessible(z);
                                    try {
                                        objInvoke = method.invoke(obj4, objArr);
                                    } catch (Throwable unused2) {
                                    }
                                    if (objInvoke instanceof JSONObject) {
                                        obj2 = objArr;
                                        if (((JSONObject) objInvoke).has(str4)) {
                                            JSONObject jSONObject2 = new JSONObject();
                                            int i3 = 0;
                                            while (i3 < jSONArray.length()) {
                                                try {
                                                    String strOptString = jSONArray.optString(i3);
                                                    int i4 = i3;
                                                    String strOptString2 = jSONObject.optString(strOptString);
                                                    if (TextUtils.equals(strOptString2, "all")) {
                                                        jSONObject2.put(strOptString, objInvoke.toString());
                                                    } else {
                                                        jSONObject2.put(strOptString, o(strOptString2, (JSONObject) objInvoke));
                                                    }
                                                    i3 = i4 + 1;
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                            com.tramini.plugin.o.o0.o oVar3 = new com.tramini.plugin.o.o0.o();
                                            oVar3.o = jSONObject2;
                                            return oVar3;
                                        }
                                    } else {
                                        obj2 = objArr;
                                    }
                                    i2++;
                                    objArr = obj2;
                                    z = true;
                                }
                                oVar = objArr;
                            }
                            i++;
                            obj3 = obj;
                            str5 = str2;
                            oVar2 = oVar;
                        }
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        return oVar2;
    }

    private static String o(String str, JSONObject jSONObject) {
        String[] strArrSplit;
        int i;
        try {
            strArrSplit = str.split(":");
            i = 0;
        } catch (Throwable unused) {
            return "";
        }
        while (i < strArrSplit.length) {
            int i2 = i + 1;
            if (i2 == strArrSplit.length) {
                return jSONObject.optString(strArrSplit[i]);
            }
            try {
                jSONObject = new JSONObject(jSONObject.optString(strArrSplit[i]));
            } catch (JSONException unused2) {
                jSONObject = new JSONArray(jSONObject.optString(strArrSplit[i])).getJSONObject(0);
            }
            i = i2;
            return "";
        }
        return "";
    }
}
