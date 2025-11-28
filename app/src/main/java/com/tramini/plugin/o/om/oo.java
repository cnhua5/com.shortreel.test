package com.tramini.plugin.o.om;

import android.text.TextUtils;
import com.tramini.plugin.o.om.om;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class oo extends om {
    public static com.tramini.plugin.o.o0.o o(JSONObject jSONObject, com.tramini.plugin.o.o0.n nVar, String str, String str2) {
        return o(om.o(jSONObject.optString("in_na"), str), jSONObject.optString("pre"), jSONObject.optString("clna"), jSONObject, nVar.oo, str2);
    }

    private static com.tramini.plugin.o.o0.o o(Object obj, String str, final String str2, JSONObject jSONObject, JSONArray jSONArray, String str3) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            if (!TextUtils.equals(str3, "0")) {
                obj = om.o(obj, str, stringBuffer, new om.n() { // from class: com.tramini.plugin.o.om.oo.1
                    @Override // com.tramini.plugin.o.om.om.n
                    public final om.o m(Object obj2) {
                        try {
                            if (!(obj2 instanceof List)) {
                                return om.o.o(obj2);
                            }
                            List list = (List) obj2;
                            if (list.size() <= 0) {
                                return om.o.o();
                            }
                            for (int i = 0; i < list.size(); i++) {
                                Object obj3 = list.get(i);
                                if (obj3.getClass().getName().contains(str2)) {
                                    return om.o.o(obj3);
                                }
                            }
                            return om.o.o();
                        } catch (Throwable unused) {
                            return null;
                        }
                    }

                    @Override // com.tramini.plugin.o.om.om.n
                    public final boolean o(Object obj2) {
                        return (obj2 instanceof List) || obj2.getClass().getName().contains(str2);
                    }
                });
            }
        } catch (Throwable unused) {
        }
        if (obj == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                String strOptString = jSONArray.optString(i);
                Object objO = om.o(obj, jSONObject.optString(strOptString));
                if (objO != null) {
                    String string = objO.toString();
                    if (!TextUtils.isEmpty(string)) {
                        jSONObject2.put(strOptString, string);
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (jSONObject2.length() > 0) {
            com.tramini.plugin.o.o0.o oVar = new com.tramini.plugin.o.o0.o();
            oVar.o = jSONObject2;
            return oVar;
        }
        return null;
    }
}
