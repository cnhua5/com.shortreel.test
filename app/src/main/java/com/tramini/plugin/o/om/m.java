package com.tramini.plugin.o.om;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.thinkup.basead.n.m;
import com.tramini.plugin.o.o0.o;
import com.tramini.plugin.o.om.om;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m extends om {

    /* renamed from: com.tramini.plugin.o.om.m$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ ExecutorService m;
        final /* synthetic */ String[] n;
        final /* synthetic */ WebView o;

        public AnonymousClass1(WebView webView, ExecutorService executorService, String[] strArr) {
            this.o = webView;
            this.m = executorService;
            this.n = strArr;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (this.o == null) {
                    synchronized (this.m) {
                        this.m.notifyAll();
                    }
                }
                this.o.post(new Runnable() { // from class: com.tramini.plugin.o.om.m.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass1.this.o.evaluateJavascript("(function() { return (document.getElementsByTagName('html')[0].innerHTML); })();", new ValueCallback<String>() { // from class: com.tramini.plugin.o.om.m.1.1.1
                            private void o(String str) throws IOException {
                                Properties properties = new Properties();
                                try {
                                    properties.load(new StringReader("unicodedString=".concat(String.valueOf(str))));
                                } catch (IOException unused) {
                                }
                                String property = properties.getProperty("unicodedString");
                                if (property.length() > 2) {
                                    AnonymousClass1.this.n[0] = property.substring(1, property.length() - 1);
                                }
                                synchronized (AnonymousClass1.this.m) {
                                    AnonymousClass1.this.m.notifyAll();
                                }
                            }

                            @Override // android.webkit.ValueCallback
                            public final /* synthetic */ void onReceiveValue(String str) throws IOException {
                                Properties properties = new Properties();
                                try {
                                    properties.load(new StringReader("unicodedString=".concat(String.valueOf(str))));
                                } catch (IOException unused) {
                                }
                                String property = properties.getProperty("unicodedString");
                                if (property.length() > 2) {
                                    AnonymousClass1.this.n[0] = property.substring(1, property.length() - 1);
                                }
                                synchronized (AnonymousClass1.this.m) {
                                    AnonymousClass1.this.m.notifyAll();
                                }
                            }
                        });
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    private static String m(Object obj) {
        if (obj == null) {
            return "";
        }
        try {
            ArrayList<Field> arrayList = new ArrayList();
            om.o(obj.getClass(), arrayList);
            for (Field field : arrayList) {
                if (field != null) {
                    field.setAccessible(true);
                    Object obj2 = field.get(obj);
                    if (obj2 != null && (obj2 instanceof String) && ((String) obj2).contains("<!DOCTYPE html>")) {
                        return (String) obj2;
                    }
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static JSONObject n(Object obj, String str) {
        try {
            ArrayList<Field> arrayList = new ArrayList();
            om.o(obj.getClass(), arrayList);
            for (Field field : arrayList) {
                if (field != null) {
                    field.setAccessible(true);
                    Object obj2 = field.get(obj);
                    if (obj2 != null && (obj2 instanceof JSONObject) && !TextUtils.isEmpty(((JSONObject) obj2).optString(str, ""))) {
                        return (JSONObject) obj2;
                    }
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static com.tramini.plugin.o.o0.o o(JSONObject jSONObject, com.tramini.plugin.o.o0.n nVar, String str, String str2) {
        return o(om.o(jSONObject.optString("in_na"), str), "", jSONObject.optString("tobj_k"), jSONObject.optLong("bwt", 10000L), jSONObject.optLong("bswt", 2000L), jSONObject, jSONObject.optString("bu_k"), nVar.oo, str2);
    }

    private static String o0(String str, String str2) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            String strO = "";
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("action", -1);
                    String strOptString = jSONObjectOptJSONObject.optString("param", "");
                    if (iOptInt == 101) {
                        if (TextUtils.isEmpty(str2)) {
                            continue;
                        } else {
                            strO = om.m.o(str2, strOptString);
                        }
                    }
                    if (!TextUtils.isEmpty(strO)) {
                        return strO;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static com.tramini.plugin.o.o0.o o(Object obj, String str, String str2, long j, long j2, JSONObject jSONObject, String str3, JSONArray jSONArray, String str4) {
        JSONObject jSONObject2;
        String str5;
        String str6;
        String str7;
        JSONObject jSONObject3;
        String str8;
        String str9;
        String str10;
        String str11;
        JSONObject jSONObject4;
        String str12;
        String str13;
        String str14;
        boolean z;
        JSONObject jSONObject5;
        String strO;
        String str15;
        String str16;
        Object obj2 = obj;
        JSONObject jSONObject6 = jSONObject;
        JSONArray jSONArray2 = jSONArray;
        String str17 = str + obj2.getClass().getName() + ",";
        JSONObject jSONObject7 = new JSONObject();
        try {
            boolean zEquals = str4.equals("2");
            String str18 = "all";
            String str19 = m.o.omn;
            try {
                if (zEquals) {
                    if (!(obj2 instanceof ViewGroup) || ((ViewGroup) obj2).getChildCount() <= 0) {
                        jSONObject2 = null;
                        str6 = "";
                        str5 = "2";
                        jSONObject3 = jSONObject2;
                        str7 = str6;
                        str10 = str7;
                        str11 = str10;
                        str9 = str11;
                        str8 = str9;
                    } else {
                        View childAt = ((ViewGroup) obj2).getChildAt(0);
                        if (childAt instanceof WebView) {
                            str8 = "";
                            strO = o((WebView) childAt, j, j2);
                            if (!TextUtils.isEmpty(strO)) {
                                str15 = str8;
                                str10 = str15;
                                str16 = str10;
                                for (int i = 0; i < jSONArray2.length(); i++) {
                                    String strOptString = jSONArray2.optString(i);
                                    String strOptString2 = jSONObject6.optString(strOptString);
                                    if (TextUtils.equals(strOptString2, m.o.omn)) {
                                        str10 = strOptString;
                                    } else if (TextUtils.equals(strOptString2, "all")) {
                                        str16 = strOptString;
                                    } else {
                                        try {
                                            if (!TextUtils.isEmpty(strOptString2)) {
                                                String strO0 = o0(strOptString2, strO);
                                                if (!TextUtils.isEmpty(strO0)) {
                                                    jSONObject7.put(strOptString, strO0);
                                                }
                                                if (TextUtils.equals(strOptString, "i_lr")) {
                                                    str15 = strO0;
                                                }
                                            }
                                        } catch (Throwable unused) {
                                        }
                                    }
                                }
                                jSONObject5 = null;
                            }
                            jSONObject3 = jSONObject5;
                            str11 = str16;
                            str5 = "2";
                            str9 = str15;
                            str7 = strO;
                            str6 = str8;
                        } else {
                            str8 = "";
                        }
                        jSONObject5 = null;
                        strO = str8;
                        str15 = strO;
                        str10 = str15;
                        str16 = str10;
                        jSONObject3 = jSONObject5;
                        str11 = str16;
                        str5 = "2";
                        str9 = str15;
                        str7 = strO;
                        str6 = str8;
                    }
                } else {
                    String str20 = "";
                    jSONObject2 = null;
                    long j3 = j2;
                    ArrayList arrayList = new ArrayList();
                    om.o(obj2.getClass(), arrayList);
                    int size = arrayList.size();
                    str5 = "2";
                    Field[] fieldArr = new Field[size];
                    arrayList.toArray(fieldArr);
                    if (size != 0) {
                        JSONObject jSONObject8 = null;
                        int i2 = 0;
                        String str21 = str20;
                        String str22 = str21;
                        String str23 = str22;
                        String str24 = str23;
                        while (i2 < size) {
                            Field field = fieldArr[i2];
                            int i3 = i2;
                            field.setAccessible(true);
                            Object obj3 = field.get(obj2);
                            JSONObject jSONObjectN = n(obj3, str2);
                            if (jSONObjectN != null) {
                                try {
                                    String strOptString3 = jSONObjectN.optString("xml");
                                    String strM = m(obj3);
                                    try {
                                        String strOptString4 = jSONObjectN.optString("html");
                                        String strOptString5 = !TextUtils.isEmpty(str3) ? jSONObjectN.optString(str3) : str20;
                                        jSONObject4 = jSONObjectN;
                                        int i4 = 0;
                                        while (i4 < jSONArray2.length()) {
                                            try {
                                                String strOptString6 = jSONArray2.optString(i4);
                                                int i5 = i4;
                                                String strOptString7 = jSONObject6.optString(strOptString6);
                                                if (TextUtils.equals(strOptString7, str19)) {
                                                    str23 = strOptString6;
                                                } else if (TextUtils.equals(strOptString7, str18)) {
                                                    str24 = strOptString6;
                                                } else {
                                                    try {
                                                        if (!TextUtils.isEmpty(strOptString7)) {
                                                            String strO2 = o(strOptString7, obj3, jSONObject4, strOptString3, strM, strOptString4, strOptString5);
                                                            if (!TextUtils.isEmpty(strO2)) {
                                                                jSONObject7.put(strOptString6, strO2);
                                                            }
                                                            if (TextUtils.equals(strOptString6, "i_lr")) {
                                                                str22 = strO2;
                                                            }
                                                        }
                                                    } catch (Throwable unused2) {
                                                    }
                                                }
                                                i4 = i5 + 1;
                                            } catch (Throwable unused3) {
                                                str21 = strM;
                                                str12 = str18;
                                                str13 = str19;
                                                str14 = str20;
                                                z = false;
                                                i2 = i3 + 1;
                                                j3 = j2;
                                                jSONObject6 = jSONObject;
                                                jSONArray2 = jSONArray;
                                                str20 = str14;
                                                str18 = str12;
                                                str19 = str13;
                                                jSONObject8 = jSONObject4;
                                                obj2 = obj;
                                            }
                                        }
                                        str12 = str18;
                                        str13 = str19;
                                        str14 = str20;
                                        str21 = strM;
                                    } catch (Throwable unused4) {
                                        jSONObject4 = jSONObjectN;
                                    }
                                } catch (Throwable unused5) {
                                    jSONObject4 = jSONObjectN;
                                }
                                z = false;
                                i2 = i3 + 1;
                                j3 = j2;
                                jSONObject6 = jSONObject;
                                jSONArray2 = jSONArray;
                                str20 = str14;
                                str18 = str12;
                                str19 = str13;
                                jSONObject8 = jSONObject4;
                                obj2 = obj;
                            } else {
                                jSONObject4 = jSONObjectN;
                                if (obj3 != null && !str17.contains(obj3.getClass().getName())) {
                                    str12 = str18;
                                    str13 = str19;
                                    str14 = str20;
                                    z = false;
                                    com.tramini.plugin.o.o0.o oVarO = o(obj3, str17, str2, j, j3, jSONObject6, str3, jSONArray2, str4);
                                    if (oVarO != null && oVarO.o != null) {
                                        return oVarO;
                                    }
                                    i2 = i3 + 1;
                                    j3 = j2;
                                    jSONObject6 = jSONObject;
                                    jSONArray2 = jSONArray;
                                    str20 = str14;
                                    str18 = str12;
                                    str19 = str13;
                                    jSONObject8 = jSONObject4;
                                    obj2 = obj;
                                }
                            }
                            str12 = str18;
                            str13 = str19;
                            str14 = str20;
                            z = false;
                            i2 = i3 + 1;
                            j3 = j2;
                            jSONObject6 = jSONObject;
                            jSONArray2 = jSONArray;
                            str20 = str14;
                            str18 = str12;
                            str19 = str13;
                            jSONObject8 = jSONObject4;
                            obj2 = obj;
                        }
                        str6 = str20;
                        str7 = str6;
                        jSONObject3 = jSONObject8;
                        str8 = str21;
                        str9 = str22;
                        str10 = str23;
                        str11 = str24;
                    } else {
                        str6 = str20;
                        jSONObject3 = jSONObject2;
                        str7 = str6;
                        str10 = str7;
                        str11 = str10;
                        str9 = str11;
                        str8 = str9;
                    }
                }
                com.tramini.plugin.o.o0.o oVar = new com.tramini.plugin.o.o0.o();
                if (jSONObject7.length() > 0) {
                    if (!TextUtils.isEmpty(str9) && !TextUtils.isEmpty(str10)) {
                        String strO3 = om.o(str9);
                        if (!TextUtils.isEmpty(strO3)) {
                            jSONObject7.put(str10, strO3);
                        }
                    }
                    if (str4.equals(str5)) {
                        if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str11)) {
                            jSONObject7.put(str11, com.tramini.plugin.o.m0.n.o(str7.getBytes()));
                        }
                    } else if (jSONObject3 != null && !TextUtils.isEmpty(str11)) {
                        jSONObject7.put(str11, com.tramini.plugin.o.m0.n.o(jSONObject3.toString().getBytes()));
                    }
                    oVar.o = jSONObject7;
                } else {
                    String str25 = str5;
                    if (str4.equals(str25)) {
                        if (TextUtils.isEmpty(str7)) {
                            oVar.m = new o.C0642o("1", str6);
                        } else {
                            oVar.m = new o.C0642o(str25, str7);
                        }
                    } else if (jSONObject3 == null) {
                        oVar.m = new o.C0642o("1", str6);
                    } else {
                        if (!TextUtils.isEmpty(str8)) {
                            jSONObject3.put("obj_source_html", str8);
                        }
                        oVar.m = new o.C0642o(str25, jSONObject3.toString());
                    }
                }
                return oVar;
            } catch (Throwable unused6) {
                return str;
            }
        } catch (Throwable unused7) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String o(java.lang.String r8, java.lang.Object r9, org.json.JSONObject r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tramini.plugin.o.om.m.o(java.lang.String, java.lang.Object, org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    private static String o(Object obj) {
        if (obj != null) {
            try {
                ArrayList<Field> arrayList = new ArrayList();
                om.o(obj.getClass(), arrayList);
                for (Field field : arrayList) {
                    if (field != null) {
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null && (obj2 instanceof String) && ((String) obj2).endsWith(".mp4")) {
                            return (String) obj2;
                        }
                    }
                }
                return "";
            } catch (Throwable unused) {
                return "";
            }
        }
        return "";
    }

    private static String o(WebView webView, long j, long j2) throws InterruptedException {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
        String[] strArr = new String[1];
        try {
            executorServiceNewFixedThreadPool.submit(new AnonymousClass1(webView, executorServiceNewFixedThreadPool, strArr));
        } catch (Throwable unused2) {
        }
        try {
            synchronized (executorServiceNewFixedThreadPool) {
                executorServiceNewFixedThreadPool.wait(j + j2);
            }
            executorServiceNewFixedThreadPool.shutdown();
            String str = strArr[0];
            return str != null ? str : "";
        } catch (Exception unused3) {
            return "";
        }
    }
}
