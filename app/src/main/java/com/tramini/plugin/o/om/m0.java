package com.tramini.plugin.o.om;

import android.text.TextUtils;
import com.tramini.plugin.o.om.om;
import com.unity3d.services.core.fid.Constants;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m0 extends om {

    /* renamed from: com.tramini.plugin.o.om.m0$1, reason: invalid class name */
    public class AnonymousClass1 implements om.n {
        final /* synthetic */ String m;
        final /* synthetic */ String o;

        public AnonymousClass1(String str, String str2) {
            this.o = str;
            this.m = str2;
        }

        @Override // com.tramini.plugin.o.om.om.n
        public final om.o m(Object obj) {
            Map map = (Map) obj;
            if (map == null || map.size() == 0) {
                return om.o.o();
            }
            if (!map.containsKey(this.o)) {
                return om.o.o();
            }
            Object obj2 = map.get(this.o);
            return obj2 == null ? om.o.o() : obj2.getClass().getName().contains(this.m) ? om.o.o(obj2) : om.o.m(obj2);
        }

        @Override // com.tramini.plugin.o.om.om.n
        public final boolean o(Object obj) {
            return obj instanceof Map;
        }
    }

    /* renamed from: com.tramini.plugin.o.om.m0$2, reason: invalid class name */
    public class AnonymousClass2 implements om.n {
        final /* synthetic */ String o;

        public AnonymousClass2(String str) {
            this.o = str;
        }

        @Override // com.tramini.plugin.o.om.om.n
        public final om.o m(Object obj) {
            Map map = (Map) obj;
            if (map == null || map.size() == 0) {
                return om.o.o();
            }
            Iterator it = map.entrySet().iterator();
            if (!it.hasNext()) {
                return om.o.o();
            }
            Object value = ((Map.Entry) it.next()).getValue();
            return value == null ? om.o.o() : value.getClass().getSimpleName().contains(this.o) ? om.o.o(value) : om.o.m(value);
        }

        @Override // com.tramini.plugin.o.om.om.n
        public final boolean o(Object obj) {
            return obj instanceof Map;
        }
    }

    /* renamed from: com.tramini.plugin.o.om.m0$3, reason: invalid class name */
    public class AnonymousClass3 implements om.n {
        final /* synthetic */ String m;
        final /* synthetic */ String o;

        public AnonymousClass3(String str, String str2) {
            this.o = str;
            this.m = str2;
        }

        @Override // com.tramini.plugin.o.om.om.n
        public final om.o m(Object obj) {
            try {
                String str = this.m;
                return (str == null || !str.contains(obj.getClass().getName())) ? om.o.m(obj) : om.o.o(obj);
            } catch (Throwable unused) {
                return om.o.o();
            }
        }

        @Override // com.tramini.plugin.o.om.om.n
        public final boolean o(Object obj) {
            return obj.getClass().getName().startsWith(this.o);
        }
    }

    /* renamed from: com.tramini.plugin.o.om.m0$4, reason: invalid class name */
    public class AnonymousClass4 implements om.n {
        final /* synthetic */ String m;
        final /* synthetic */ StringBuffer n;
        final /* synthetic */ String o;
        final /* synthetic */ String o0;

        public AnonymousClass4(String str, String str2, StringBuffer stringBuffer, String str3) {
            this.o = str;
            this.m = str2;
            this.n = stringBuffer;
            this.o0 = str3;
        }

        @Override // com.tramini.plugin.o.om.om.n
        public final om.o m(Object obj) {
            Map map;
            try {
                map = (Map) obj;
            } catch (Throwable unused) {
            }
            if (map != null && map.size() > 0) {
                if (!map.containsKey(this.o)) {
                    return om.o.o();
                }
                Object obj2 = map.get(this.o);
                if (obj2 == null) {
                    return om.o.o();
                }
                Object objO = om.o(obj2, this.m, this.n, new om.n() { // from class: com.tramini.plugin.o.om.m0.4.1
                    @Override // com.tramini.plugin.o.om.om.n
                    public final om.o m(Object obj3) {
                        String str = AnonymousClass4.this.o0;
                        return (str == null || !str.contains(obj3.getClass().getName())) ? om.o.m(obj3) : om.o.o(obj3);
                    }

                    @Override // com.tramini.plugin.o.om.om.n
                    public final boolean o(Object obj3) {
                        return obj3.getClass().getName().startsWith(AnonymousClass4.this.m);
                    }
                });
                if (objO != null) {
                    return om.o.o(objO);
                }
                return om.o.o();
            }
            return om.o.o();
        }

        @Override // com.tramini.plugin.o.om.om.n
        public final boolean o(Object obj) {
            return obj instanceof Map;
        }
    }

    public static com.tramini.plugin.o.o0.o o(JSONObject jSONObject, com.tramini.plugin.o.o0.n nVar, String str) {
        com.tramini.plugin.o.o0.o oVar;
        JSONObject jSONObject2 = jSONObject;
        String strOptString = jSONObject2.optString("pre1");
        String strOptString2 = jSONObject2.optString("pre2");
        String strOptString3 = jSONObject2.optString("clna");
        String strOptString4 = jSONObject2.optString("mena");
        String strOptString5 = jSONObject2.optString("adaptna");
        String strOptString6 = jSONObject2.optString("ctrlna");
        String strOptString7 = jSONObject2.optString("in_na");
        String strOptString8 = jSONObject2.optString("objna_arr");
        String strOptString9 = jSONObject2.optString("obj2na");
        String strOptString10 = jSONObject2.optString("html");
        Object objO0 = o0(strOptString7, str);
        com.tramini.plugin.o.o0.o oVar2 = null;
        String str2 = objO0 instanceof String ? (String) objO0 : null;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        String[] strArrSplit = strOptString3.split(",");
        int length = strArrSplit.length;
        int i = 0;
        while (i < length) {
            Object objM = om.m(strArrSplit[i], strOptString4);
            if (objM != null) {
                oVar = oVar2;
                com.tramini.plugin.o.o0.o oVarO = o(objM, strOptString, strOptString6, strOptString5, strOptString2, str2, strOptString8, strOptString9, strOptString10, jSONObject2, nVar.oo);
                if (oVarO != null) {
                    return oVarO;
                }
            } else {
                oVar = oVar2;
            }
            i++;
            jSONObject2 = jSONObject;
            oVar2 = oVar;
        }
        return oVar2;
    }

    private static Object o0(String str, String str2) {
        Map map;
        try {
            Object objInvoke = Class.forName(str).getMethod(Constants.GET_INSTANCE, null).invoke(null, null);
            Field[] declaredFields = objInvoke.getClass().getDeclaredFields();
            if (declaredFields != null) {
                for (Field field : declaredFields) {
                    field.setAccessible(true);
                    if ((field.get(objInvoke) instanceof Map) && (map = (Map) field.get(objInvoke)) != null && map.containsKey(str2)) {
                        return map.get(str2);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static com.tramini.plugin.o.o0.o o(Object obj, String str, String str2, JSONObject jSONObject, JSONArray jSONArray) {
        Object obj2;
        Object obj3;
        com.tramini.plugin.o.o0.o oVar;
        String str3;
        com.tramini.plugin.o.o0.o oVar2 = null;
        try {
            String[] strArrSplit = str2.split(":");
            if (strArrSplit.length != 2) {
                return null;
            }
            int i = 0;
            try {
                List list = (List) om.m(obj, str);
                obj2 = null;
                for (int i2 = 0; i2 < list.size() && (obj2 = list.get(i2)) == null; i2++) {
                    try {
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                obj2 = null;
            }
            Object objO = om.o(om.m(obj2, strArrSplit[0]), strArrSplit[1]);
            JSONObject jSONObject2 = new JSONObject();
            int i3 = 0;
            while (i3 < jSONArray.length()) {
                String strOptString = jSONArray.optString(i3);
                String strOptString2 = jSONObject.optString(strOptString);
                if (!TextUtils.isEmpty(strOptString2)) {
                    try {
                        str3 = (String) om.m(obj, strOptString2);
                    } catch (Throwable unused3) {
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObject2.put(strOptString, str3);
                    } else {
                        String str4 = (String) om.m(obj2, strOptString2);
                        if (!TextUtils.isEmpty(str4)) {
                            jSONObject2.put(strOptString, str4);
                        } else {
                            if (objO instanceof String) {
                                String string = objO.toString();
                                JSONArray jSONArray2 = new JSONArray(strOptString2);
                                int i4 = i;
                                int i5 = i4;
                                while (i4 < jSONArray2.length()) {
                                    Matcher matcher = Pattern.compile(jSONArray2.optString(i4)).matcher(string);
                                    while (true) {
                                        if (!matcher.find()) {
                                            oVar = oVar2;
                                            obj3 = objO;
                                            break;
                                        }
                                        oVar = oVar2;
                                        try {
                                            String strGroup = matcher.group();
                                            int iIndexOf = strGroup.indexOf(">");
                                            int iIndexOf2 = strGroup.indexOf("<");
                                            obj3 = objO;
                                            if (iIndexOf != -1 && iIndexOf2 != -1) {
                                                try {
                                                    String strSubstring = strGroup.substring(iIndexOf + 1, iIndexOf2);
                                                    if (!TextUtils.isEmpty(strSubstring)) {
                                                        jSONObject2.put(strOptString, strSubstring);
                                                        i5 = 1;
                                                        break;
                                                    }
                                                } catch (Throwable unused4) {
                                                }
                                            }
                                            oVar2 = oVar;
                                            objO = obj3;
                                        } catch (Throwable unused5) {
                                        }
                                    }
                                    if (i5 == 0) {
                                        i4++;
                                        oVar2 = oVar;
                                        objO = obj3;
                                    }
                                }
                            }
                            i3++;
                            oVar2 = oVar;
                            objO = obj3;
                            i = 0;
                        }
                    }
                }
                oVar = oVar2;
                obj3 = objO;
                i3++;
                oVar2 = oVar;
                objO = obj3;
                i = 0;
            }
            com.tramini.plugin.o.o0.o oVar3 = oVar2;
            try {
                if (jSONObject2.length() <= 0) {
                    return oVar3;
                }
                com.tramini.plugin.o.o0.o oVar4 = new com.tramini.plugin.o.o0.o();
                oVar4.o = jSONObject2;
                return oVar4;
            } catch (Throwable unused6) {
                return oVar3;
            }
        } catch (Throwable unused7) {
            return oVar2;
        }
    }

    private static Object o(Object obj, String str, String str2, String str3, String str4) {
        Object objO = om.o(obj, str, new StringBuffer(), new AnonymousClass1(str2, str3));
        if (objO == null) {
            return null;
        }
        return om.o(objO, str, new StringBuffer(), new AnonymousClass2(str4));
    }

    private static Object o(Object obj, String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer();
        Object objO = om.o(obj, str, stringBuffer, new AnonymousClass3(str, str3));
        return objO != null ? objO : om.o(obj, str, new StringBuffer(), new AnonymousClass4(str2, str, stringBuffer, str3));
    }

    private static com.tramini.plugin.o.o0.o o(Object obj, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, JSONObject jSONObject, JSONArray jSONArray) {
        try {
            Object objO = om.o(obj, str, new StringBuffer(), new AnonymousClass1(str5, str2));
            Object objO2 = objO == null ? null : om.o(objO, str, new StringBuffer(), new AnonymousClass2(str3));
            if (objO2 == null) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            Object objO3 = om.o(objO2, str4, stringBuffer, new AnonymousClass3(str4, str6));
            if (objO3 == null) {
                objO3 = om.o(objO2, str4, new StringBuffer(), new AnonymousClass4(str5, str4, stringBuffer, str6));
            }
            if (objO3 == null) {
                return null;
            }
            return o(objO3, str7, str8, jSONObject, jSONArray);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
