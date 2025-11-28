package com.tramini.plugin.o.om;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n extends om {
    public static com.tramini.plugin.o.o0.o o(JSONObject jSONObject, com.tramini.plugin.o.o0.n nVar, String str) {
        return o(om.o(jSONObject.optString("in_na"), str), "", jSONObject.optString("pre"), jSONObject, nVar.oo);
    }

    private static com.tramini.plugin.o.o0.o o(Object obj, String str, String str2, JSONObject jSONObject, JSONArray jSONArray) {
        com.tramini.plugin.o.o0.o oVarO;
        if (obj == null || !obj.getClass().getName().startsWith(str2)) {
            return null;
        }
        String str3 = str + obj.getClass().getName() + ",";
        try {
            ArrayList arrayList = new ArrayList();
            om.o(obj.getClass(), arrayList);
            int size = arrayList.size();
            Field[] fieldArr = new Field[size];
            arrayList.toArray(fieldArr);
            if (size == 0) {
                return null;
            }
            for (int i = 0; i < size; i++) {
                Field field = fieldArr[i];
                field.setAccessible(true);
                Object obj2 = field.get(obj);
                if (obj2 != null && (obj2 instanceof JSONObject)) {
                    try {
                        String str4 = "";
                        JSONObject jSONObject2 = new JSONObject();
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            String strOptString = jSONArray.optString(i2);
                            String strOptString2 = jSONObject.optString(strOptString);
                            if (TextUtils.equals(strOptString2, "all")) {
                                str4 = strOptString;
                            } else {
                                String strO = o(strOptString2, (JSONObject) obj2);
                                if (!TextUtils.isEmpty(strO)) {
                                    jSONObject2.put(strOptString, strO);
                                }
                            }
                        }
                        if (jSONObject2.length() != 0) {
                            com.tramini.plugin.o.o0.o oVar = new com.tramini.plugin.o.o0.o();
                            if (!TextUtils.isEmpty(str4)) {
                                jSONObject2.put(str4, obj2.toString());
                            }
                            oVar.o = jSONObject2;
                            return oVar;
                        }
                        continue;
                    } catch (Throwable unused) {
                        continue;
                    }
                } else if (obj2 != null && !str3.contains(obj2.getClass().getName()) && (oVarO = o(obj2, str3, str2, jSONObject, jSONArray)) != null) {
                    return oVarO;
                }
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private static String o(String str, JSONObject jSONObject) {
        try {
            String[] strArrSplit = str.split(":");
            int i = 0;
            while (i < strArrSplit.length) {
                int i2 = i + 1;
                if (i2 == strArrSplit.length) {
                    return jSONObject.optString(strArrSplit[i]);
                }
                jSONObject = jSONObject.optJSONObject(strArrSplit[i]);
                i = i2;
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }
}
