package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"MagicNumber"})
/* loaded from: classes6.dex */
public class ks {
    public static final j[] d = new j[0];
    public final SharedPreferences a;
    public final int b;
    public volatile boolean c;

    public class a extends cj {
        public a(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) throws JSONException {
            String str = (String) objArr[0];
            Object obj = objArr[1];
            int iIntValue = ((Integer) objArr[2]).intValue();
            int iIntValue2 = ((Integer) objArr[3]).intValue();
            int iIntValue3 = ((Integer) objArr[4]).intValue();
            ks ksVar = ks.this;
            j[] jVarArr = ks.d;
            if (ksVar.a.getString(str, null) != null) {
                try {
                    jVarArr = (j[]) ksVar.a(str, 0, 0, Integer.MAX_VALUE).toArray(new j[0]);
                } catch (Exception unused) {
                }
            }
            if (obj != null) {
                j jVar = new j();
                jVar.a = ks.a();
                jVar.b = ksVar.b;
                jVar.c = obj;
                j[] jVarArr2 = new j[jVarArr.length + 1];
                System.arraycopy(jVarArr, 0, jVarArr2, 0, jVarArr.length);
                jVarArr2[jVarArr.length] = jVar;
                jVarArr = jVarArr2;
            }
            j[] jVarArrA = ksVar.a(jVarArr, iIntValue, iIntValue2, iIntValue3);
            ksVar.a(str, jVarArrA);
            return ks.a((List<j>) Arrays.asList(jVarArrA));
        }
    }

    public class b extends cj {
        public b(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return ks.a(ks.this.a((String) objArr[0], ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue()));
        }
    }

    public class c extends cj {
        public c(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return ks.this.a((String) objArr[0], ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue());
        }
    }

    public class d extends cj {
        public d(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return ks.this.b((String) obj);
        }
    }

    public class e extends cj {
        public e(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return ks.this.a((String) obj);
        }
    }

    public class f extends cj {
        public f(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) throws JSONException {
            ks.this.a((String) obj, obj2);
            return 1;
        }
    }

    public class g extends cj {
        public g(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            ks.this.c((String) obj);
            return 1;
        }
    }

    public class h extends cj {
        public h(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) throws JSONException {
            String str = (String) obj;
            List<?> listJ = aa.j(obj2);
            if (listJ == null || listJ.isEmpty()) {
                ks.this.c(str);
            } else {
                ks.this.a(str, (j[]) listJ.toArray(new j[listJ.size()]));
            }
            return 1;
        }
    }

    public class i implements nj {
        public i() {
        }

        @Override // com.kwai.network.a.nj
        public int a() {
            return 19;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (!str.startsWith("pstore.") || str.length() <= 7) {
                return null;
            }
            String strSubstring = str.substring(7);
            int iIndexOf = strSubstring.indexOf(46);
            return iIndexOf < 0 ? ks.this.new k(str, strSubstring, null) : ks.this.new k(str, strSubstring.substring(0, iIndexOf), strSubstring.substring(iIndexOf + 1));
        }
    }

    public static class j implements uj {
        public long a;
        public int b;
        public Object c;

        @Override // com.kwai.network.a.uj
        public boolean canSetPath() {
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
        @Override // com.kwai.network.a.uj
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object getPath(java.lang.String r5) {
            /*
                r4 = this;
                int r0 = r5.hashCode()
                r1 = -1109843021(0xffffffffbdd923b3, float:-0.10602512)
                r2 = 2
                r3 = 1
                if (r0 == r1) goto L2a
                r1 = 3560141(0x3652cd, float:4.98882E-39)
                if (r0 == r1) goto L20
                r1 = 111972721(0x6ac9171, float:6.4912916E-35)
                if (r0 == r1) goto L16
                goto L34
            L16:
                java.lang.String r0 = "value"
                boolean r0 = r5.equals(r0)
                if (r0 == 0) goto L34
                r0 = 0
                goto L35
            L20:
                java.lang.String r0 = "time"
                boolean r0 = r5.equals(r0)
                if (r0 == 0) goto L34
                r0 = r3
                goto L35
            L2a:
                java.lang.String r0 = "launch"
                boolean r0 = r5.equals(r0)
                if (r0 == 0) goto L34
                r0 = r2
                goto L35
            L34:
                r0 = -1
            L35:
                if (r0 == 0) goto L5f
                if (r0 == r3) goto L58
                if (r0 == r2) goto L51
                java.lang.String r0 = "value."
                boolean r0 = r5.startsWith(r0)
                if (r0 == 0) goto L4f
                java.lang.Object r0 = r4.c
                r1 = 6
                java.lang.String r5 = r5.substring(r1)
                java.lang.Object r5 = com.kwai.network.a.aa.c(r0, r5)
                return r5
            L4f:
                r5 = 0
                return r5
            L51:
                int r5 = r4.b
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                return r5
            L58:
                long r0 = r4.a
                java.lang.Long r5 = java.lang.Long.valueOf(r0)
                return r5
            L5f:
                java.lang.Object r5 = r4.c
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.ks.j.getPath(java.lang.String):java.lang.Object");
        }

        @Override // com.kwai.network.a.uj
        public void setPath(String str, Object obj) {
            if ("value".equals(str)) {
                this.c = obj;
                return;
            }
            if (str != null && str.startsWith("value.")) {
                aa.a(this.c, str.substring(6), obj);
                return;
            }
            throw new IllegalArgumentException("set " + str + " is not supported");
        }

        @NonNull
        public String toString() {
            return "{time:" + this.a + ",launch:" + this.b + ",value:" + this.c + "}";
        }
    }

    public class k extends mj {
        public final String b;
        public final String c;

        public k(String str, String str2, String str3) {
            super(str);
            this.b = str2;
            this.c = str3;
        }

        @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
        public Object a(aj ajVar, Object obj) {
            return aa.c(ks.this.b(this.b), this.c);
        }

        @Override // com.kwai.network.a.mj
        public void b(aj ajVar, Object obj) throws JSONException {
            if (this.c == null) {
                ks.this.a(this.b, obj);
                return;
            }
            Object objB = ks.this.b(this.b);
            if (!(objB instanceof JSONObject)) {
                objB = new JSONObject();
            }
            aa.a(objB, this.c, obj);
            ks.this.a(this.b, objB);
        }
    }

    public ks(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
        this.b = sharedPreferences.getInt("__launchid", 0) + 1;
    }

    public static long a() {
        return System.currentTimeMillis() / 1000;
    }

    public Object b(String str) throws JSONException {
        j jVarA = a(str);
        if (jVarA == null) {
            return null;
        }
        return jVarA.c;
    }

    public void c(String str) {
        this.a.edit().remove(str).apply();
    }

    public j a(String str) throws JSONException {
        List<j> listA = a(str, 0, 0, 1);
        if (listA.isEmpty()) {
            return null;
        }
        return listA.get(0);
    }

    public final Object a(Object obj) {
        StringBuilder sb;
        String str;
        if (obj instanceof Long) {
            sb = new StringBuilder();
            str = "__l_";
        } else if (obj instanceof Float) {
            sb = new StringBuilder();
            str = "__f_";
        } else {
            if (!(obj instanceof Double)) {
                return obj;
            }
            sb = new StringBuilder();
            str = "__d_";
        }
        sb.append(str);
        sb.append(obj);
        return sb.toString();
    }

    public static List a(List<j> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<j> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c);
        }
        return arrayList;
    }

    public void a(fj fjVar) {
        fjVar.a(new a("addPValue", 5));
        fjVar.a(new b("getPValues", 4));
        fjVar.a(new c("getPItems", 4));
        fjVar.a(new d("getPValue", 1));
        fjVar.a(new e("getPItem", 1));
        fjVar.a(new f("setPValue", 2));
        fjVar.a(new g("removePKey", 1));
        fjVar.a(new h("setPItems", 2));
        fjVar.a(new i());
    }

    public void a(String str, j[] jVarArr) throws JSONException {
        try {
            JSONArray jSONArray = new JSONArray();
            for (j jVar : jVarArr) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IVideoEventLogger.LOG_CALLBACK_TIME, jVar.a);
                jSONObject.put("l", jVar.b);
                jSONObject.put("v", a(jVar.c));
                jSONArray.put(jSONObject);
            }
            this.a.edit().putString(str, jSONArray.toString()).apply();
        } catch (JSONException unused) {
        }
    }

    public j[] a(j[] jVarArr, int i2, int i3, int i4) {
        int length = jVarArr.length;
        int i5 = (i4 <= 0 || i4 >= length) ? 0 : length - i4;
        if (i2 > 0 || i3 > 0) {
            long jA = a() - i2;
            int i6 = this.b - i3;
            int i7 = i5;
            while (i5 < length) {
                j jVar = jVarArr[i5];
                if ((i2 <= 0 || jVar.a >= jA) && (i3 <= 0 || jVar.b > i6)) {
                    break;
                }
                i7 = i5 + 1;
                i5 = i7;
            }
            i5 = i7;
        }
        if (i5 == 0) {
            return jVarArr;
        }
        if (i5 == length) {
            return d;
        }
        int i8 = length - i5;
        j[] jVarArr2 = new j[i8];
        System.arraycopy(jVarArr, i5, jVarArr2, 0, i8);
        return jVarArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Float] */
    public List<j> a(String str, int i2, int i3, int i4) throws JSONException {
        String string = this.a.getString(str, null);
        if (string == null) {
            return new ArrayList();
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            j[] jVarArr = new j[jSONArray.length()];
            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                j jVar = new j();
                jVar.a = jSONObject.getLong(IVideoEventLogger.LOG_CALLBACK_TIME);
                jVar.b = jSONObject.getInt("l");
                Object objValueOf = jSONObject.get("v");
                if (objValueOf instanceof String) {
                    objValueOf = (String) objValueOf;
                    if (objValueOf.startsWith("__l_")) {
                        objValueOf = Long.valueOf(Long.parseLong(objValueOf.substring(4)));
                    } else if (objValueOf.startsWith("__f_")) {
                        objValueOf = Float.valueOf(Float.parseFloat(objValueOf.substring(4)));
                    } else if (objValueOf.startsWith("__d_")) {
                        objValueOf = Double.valueOf(Double.parseDouble(objValueOf.substring(4)));
                    }
                }
                jVar.c = objValueOf;
                jVarArr[i5] = jVar;
            }
            return Arrays.asList(a(jVarArr, i2, i3, i4));
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public void a(String str, Object obj) throws JSONException {
        if (obj == null) {
            this.a.edit().remove(str).apply();
            return;
        }
        j jVar = new j();
        jVar.a = a();
        jVar.b = this.b;
        jVar.c = obj;
        a(str, new j[]{jVar});
    }
}
