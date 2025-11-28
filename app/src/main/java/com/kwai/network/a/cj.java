package com.kwai.network.a;

import android.util.Log;
import androidx.camera.video.AudioStats;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.kwai.network.a.vj;
import com.kwai.network.library.neo2.rpn.util.KeyValuePair;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class cj extends dj {
    public static final cj C = new k(AppLovinMediationProvider.MAX, 2);
    public static final cj D = new v("min", 2);
    public static final cj E = new g0("round", 1);
    public static final cj F = new r0("ceil", 1);
    public static final cj G = new c1("floor", 1);
    public static final cj H = new i1("abs", 1);
    public static final cj I = new j1("isNan", 1);
    public static final cj J = new k1("length", 1);
    public static final cj K = new l1("contains", 2);
    public static final cj L = new a("startsWith", 2);
    public static final cj M = new b("endsWith", 2);
    public static final cj N = new c("toUpperCase", 1);
    public static final cj O = new d("toLowerCase", 1);
    public static final cj P = new e("split", 2);
    public static final cj Q = new f("join", 2);
    public static final cj R = new g("replace", 3);
    public static final cj S = new h("regexMatches", 2);
    public static final cj T = new i("regexFound", 2);
    public static final cj U = new j("regexMatchGroup", 3);
    public static final cj V = new l("regexFindGroup", 3);
    public static final cj W = new m("substring", 3);
    public static final cj X = new n("arrayGet", 2);
    public static final cj Y = new o("arraySet", 3);
    public static final cj Z = new p("arrayAdd", 2);
    public static final cj a0 = new q("arrayInsert", 3);
    public static final cj b0 = new r("arrayRemoveAt", 2);
    public static final cj c0 = new s("arrayRemoveItem", 2);
    public static final cj d0 = new t("arrayIndexOf", 2);
    public static final cj e0 = new u("while", 2);
    public static final cj f0 = new w("map", 2);
    public static final cj g0 = new x("reversed", 1);
    public static final cj h0 = new y("sorted", 1);
    public static final cj i0 = new z("sortedBy", 2);
    public static final cj j0 = new a0(com.thinkup.expressad.foundation.on.on.o.m.oonm, 2);
    public static final cj k0 = new b0("filterFirst", 2);
    public static final cj l0 = new c0(MetricsSQLiteCacheKt.METRICS_SUM, 1);
    public static final cj m0 = new d0("distinctCount", 1);
    public static final cj n0 = new e0("shuffle", 1);
    public static final cj o0 = new f0("sublist", 3);
    public static final cj p0 = new h0("toMutableCopy", 1);
    public static final cj q0 = new i0("toString", 1);
    public static final cj r0 = new j0("toInt", 1);
    public static final cj s0 = new k0("toDouble", 1);
    public static final cj t0 = new l0("toBool", 1);
    public static final cj u0 = new m0("toJsonObject", 1);
    public static final cj v0 = new n0("toJsonArray", 1);
    public static final cj w0 = new o0("newList", 0);
    public static final cj x0 = new p0("newMap", 0);
    public static final cj y0 = new q0("newLRUMap", 1);
    public static final cj z0 = new s0("return", 1);
    public static final cj A0 = new t0("try", 2);
    public static final cj B0 = new u0("time", 0);
    public static final cj C0 = new v0("print", 1);
    public static final cj D0 = new w0("eval", 1);
    public static final cj E0 = new x0("eval2", 2);
    public static final cj F0 = new y0("if", 3);
    public static final cj G0 = new z0("coalesce", 2);
    public static final cj H0 = new a1("compareVersion", 2);
    public static final cj I0 = new b1("getPath", 2);
    public static final cj J0 = new d1("setPath", 3);
    public static final cj K0 = new e1("ttl", 2, 4);
    public static final cj L0 = new f1("random", 1);
    public static final cj M0 = new g1("weakify", 1);
    public static final cj N0 = new h1("strongify", 1);
    public static Random O0 = null;

    public static class a extends cj {
        public a(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj2 instanceof String)) {
                if (obj2 == null) {
                    return 0;
                }
                throw new IllegalArgumentException("startsWith() must be string: " + obj2);
            }
            if (obj instanceof String) {
                return Integer.valueOf(((String) obj).startsWith((String) obj2) ? 1 : 0);
            }
            if (obj == null) {
                return 0;
            }
            throw new IllegalArgumentException("startsWith() must be string: " + obj);
        }
    }

    public static class a0 extends cj {
        public a0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj2 instanceof zi)) {
                throw new IllegalArgumentException("filter() arg2 must be a block: " + obj2);
            }
            zi ziVar = (zi) obj2;
            if (aa.c(obj)) {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : aa.j(obj)) {
                    aj ajVar2 = new aj();
                    ajVar2.a = ajVar.a;
                    if (ajVar.b != null) {
                        ajVar2.b = ajVar.b;
                    }
                    ajVar2.a = obj3;
                    if (aa.i(ziVar.a(ajVar2, "filterBlock"))) {
                        arrayList.add(obj3);
                    }
                }
                return arrayList;
            }
            if (!aa.d(obj)) {
                throw new IllegalArgumentException("filter(" + obj + ") is not supported");
            }
            HashMap map = new HashMap();
            for (Map.Entry entry : aa.k(obj).entrySet()) {
                KeyValuePair keyValuePair = new KeyValuePair(entry.getKey(), entry.getValue());
                aj ajVar3 = new aj();
                ajVar3.a = ajVar.a;
                if (ajVar.b != null) {
                    ajVar3.b = ajVar.b;
                }
                ajVar3.a = keyValuePair;
                if (aa.i(ziVar.a(ajVar3, "filterBlock"))) {
                    map.put(keyValuePair.key, keyValuePair.value);
                }
            }
            return map;
        }
    }

    public static class a1 extends cj {
        public a1(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            int iSignum;
            if (obj == null) {
                return Integer.valueOf(obj2 != null ? -1 : 0);
            }
            if (obj2 == null) {
                return 1;
            }
            if (!(obj instanceof String) || !(obj2 instanceof String)) {
                throw new IllegalArgumentException("compareVersion " + obj + "," + obj2 + " is not supported");
            }
            String[] strArrSplit = ((String) obj).split("\\.");
            String[] strArrSplit2 = ((String) obj2).split("\\.");
            while (i < strArrSplit.length && i < strArrSplit2.length && strArrSplit[i].equals(strArrSplit2[i])) {
                i++;
            }
            if (i >= strArrSplit.length || i >= strArrSplit2.length) {
                iSignum = Integer.signum(strArrSplit.length - strArrSplit2.length);
            } else {
                try {
                    iSignum = Integer.signum(Integer.valueOf(strArrSplit[i]).compareTo(Integer.valueOf(strArrSplit2[i])));
                } catch (NumberFormatException unused) {
                    iSignum = strArrSplit[i].compareTo(strArrSplit2[i]);
                }
            }
            return Integer.valueOf(iSignum);
        }
    }

    public static class b extends cj {
        public b(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj2 instanceof String)) {
                if (obj2 == null) {
                    return 0;
                }
                throw new IllegalArgumentException("endsWith() must be string: " + obj2);
            }
            if (obj instanceof String) {
                return Integer.valueOf(((String) obj).endsWith((String) obj2) ? 1 : 0);
            }
            if (obj == null) {
                return 0;
            }
            throw new IllegalArgumentException("endsWith() must be string: " + obj);
        }
    }

    public static class b0 extends cj {
        public b0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj2 instanceof zi)) {
                throw new IllegalArgumentException("filterFirst() arg2 must be a block: " + obj2);
            }
            zi ziVar = (zi) obj2;
            if (aa.c(obj)) {
                for (Object obj3 : aa.j(obj)) {
                    aj ajVar2 = new aj();
                    ajVar2.a = ajVar.a;
                    if (ajVar.b != null) {
                        ajVar2.b = ajVar.b;
                    }
                    ajVar2.a = obj3;
                    if (aa.i(ziVar.a(ajVar2, "filterFirstBlock"))) {
                        return obj3;
                    }
                }
                return null;
            }
            if (!aa.d(obj)) {
                throw new IllegalArgumentException("filterFirst(" + obj + ") is not supported");
            }
            for (Map.Entry entry : aa.k(obj).entrySet()) {
                KeyValuePair keyValuePair = new KeyValuePair(entry.getKey(), entry.getValue());
                aj ajVar3 = new aj();
                ajVar3.a = ajVar.a;
                if (ajVar.b != null) {
                    ajVar3.b = ajVar.b;
                }
                ajVar3.a = keyValuePair;
                if (aa.i(ziVar.a(ajVar3, "filterFirstBlock"))) {
                    return keyValuePair.value;
                }
            }
            return null;
        }
    }

    public static class b1 extends cj {
        public b1(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj2 instanceof String) {
                return aa.c(obj, (String) obj2);
            }
            if (obj2 == null) {
                return null;
            }
            throw new IllegalArgumentException("not valid path: " + obj2);
        }
    }

    public static class c extends cj {
        public c(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj instanceof String) {
                return ((String) obj).toUpperCase(Locale.US);
            }
            if (obj == null) {
                return null;
            }
            throw new IllegalArgumentException("toUpperCase() must be string: " + obj2);
        }
    }

    public static class c0 extends cj {
        public c0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            boolean z = false;
            double dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
            int i = 0;
            for (Object obj3 : aa.j(obj)) {
                if (obj3 instanceof Integer) {
                    int iIntValue = ((Integer) obj3).intValue();
                    i += iIntValue;
                    dDoubleValue += iIntValue;
                } else {
                    if (!(obj3 instanceof Number)) {
                        throw new IllegalArgumentException("sum doesn't support " + obj3);
                    }
                    dDoubleValue += ((Number) obj3).doubleValue();
                    z = true;
                }
            }
            return z ? Double.valueOf(dDoubleValue) : Integer.valueOf(i);
        }
    }

    public static class c1 extends cj {
        public c1(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj instanceof Integer) {
                return obj;
            }
            if (obj instanceof Number) {
                double dFloor = Math.floor(((Number) obj).doubleValue());
                return (dFloor > 2.147483647E9d || dFloor < -2.147483648E9d) ? Double.valueOf(dFloor) : Integer.valueOf((int) dFloor);
            }
            throw new IllegalArgumentException("floor " + obj);
        }
    }

    public static class d extends cj {
        public d(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj instanceof String) {
                return ((String) obj).toLowerCase(Locale.US);
            }
            if (obj == null) {
                return null;
            }
            throw new IllegalArgumentException("toLowerCase() must be string: " + obj2);
        }
    }

    public static class d0 extends cj {
        public d0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            List<?> listJ = aa.j(obj);
            HashSet hashSet = new HashSet();
            Iterator<?> it = listJ.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next());
            }
            return Integer.valueOf(hashSet.size());
        }
    }

    public static class d1 extends cj {
        public d1(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Object obj = objArr[1];
            if (obj instanceof String) {
                aa.a(objArr[0], (String) obj, objArr[2]);
                return 1;
            }
            if (obj == null) {
                return 0;
            }
            throw new IllegalArgumentException("not valid path: " + objArr[1]);
        }
    }

    public static class e extends cj {
        public e(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj2 instanceof String)) {
                throw new IllegalArgumentException("split() must be string: " + obj2);
            }
            if (obj instanceof String) {
                return ((String) obj).split((String) obj2);
            }
            if (obj == null) {
                return null;
            }
            throw new IllegalArgumentException("split() must be string: " + obj);
        }
    }

    public static class e0 extends cj {
        public e0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            ArrayList arrayList = new ArrayList(aa.j(obj));
            if (cj.O0 == null) {
                cj.O0 = new Random(System.currentTimeMillis());
            }
            Collections.shuffle(arrayList, cj.O0);
            return arrayList;
        }
    }

    public static class e1 extends cj {
        public e1(String str, int i, int i2) {
            super(str, i, i2);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj instanceof ij)) {
                throw new IllegalArgumentException("ttl only support global ref, " + obj);
            }
            if (obj2 instanceof Number) {
                oj.a(((ij) obj).b, (long) (((Number) obj2).doubleValue() * 1000.0d));
                return 1;
            }
            throw new IllegalArgumentException("not a valid ttl: " + obj2);
        }
    }

    public static class f extends cj {
        public f(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj instanceof String) {
                return aa.a((Collection) aa.j(obj2), (String) obj);
            }
            if (obj2 instanceof String) {
                return aa.a((Collection) aa.j(obj), (String) obj2);
            }
            throw new IllegalArgumentException("join() must be string: " + obj);
        }
    }

    public static class f0 extends cj {
        public f0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return aa.j(objArr[0]).subList(((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
        }
    }

    public static class f1 extends cj {
        public f1(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            int iIntValue = ((Integer) obj).intValue();
            if (cj.O0 == null) {
                cj.O0 = new Random(System.currentTimeMillis());
            }
            return Integer.valueOf(cj.O0.nextInt(iIntValue));
        }
    }

    public static class g extends cj {
        public g(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Object obj = objArr[0];
            if (obj == null) {
                return null;
            }
            if (obj instanceof String) {
                Object obj2 = objArr[1];
                if (obj2 instanceof String) {
                    Object obj3 = objArr[2];
                    if (obj3 instanceof String) {
                        return ((String) obj).replace((String) obj2, (String) obj3);
                    }
                }
            }
            throw new IllegalArgumentException("replace() must be string: " + objArr[0] + ", " + objArr[1] + ", " + objArr[2]);
        }
    }

    public static class g0 extends cj {
        public g0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj instanceof Integer) {
                return obj;
            }
            if (obj instanceof Number) {
                long jRound = Math.round(((Number) obj).doubleValue());
                return (jRound > 2147483647L || jRound < -2147483648L) ? Double.valueOf(jRound) : Integer.valueOf((int) jRound);
            }
            throw new IllegalArgumentException("round " + obj);
        }
    }

    public static class g1 extends cj {
        public g1(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return new WeakReference(obj);
        }
    }

    public static class h extends cj {
        public h(String str, int i) {
            super(str, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            int iB;
            if (!(obj instanceof String)) {
                throw new IllegalArgumentException("regex() must be string: " + obj);
            }
            if (obj2 instanceof String) {
                iB = vj.a((String) obj, (String) obj2).b();
            } else {
                if (obj2 != null) {
                    throw new IllegalArgumentException("regex() must be string: " + obj2);
                }
                iB = 0;
            }
            return Integer.valueOf(iB);
        }
    }

    public static class h0 extends cj {
        public h0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if ((obj instanceof JSONObject) || (obj instanceof JSONArray)) {
                try {
                    return obj instanceof JSONObject ? new JSONObject(obj.toString()) : new JSONArray(obj.toString());
                } catch (JSONException unused) {
                    throw new IllegalArgumentException("JSON copy failed");
                }
            }
            if (obj instanceof Map) {
                return new JSONObject((Map) obj);
            }
            if (obj instanceof List) {
                return new JSONArray((Collection) obj);
            }
            throw new IllegalArgumentException("Unsupported type: " + obj.getClass());
        }
    }

    public static class h1 extends cj {
        public h1(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return obj instanceof WeakReference ? ((WeakReference) obj).get() : obj;
        }
    }

    public static class i extends cj {
        public i(String str, int i) {
            super(str, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            int iA;
            if (!(obj instanceof String)) {
                throw new IllegalArgumentException("regex() must be string: " + obj);
            }
            if (obj2 instanceof String) {
                iA = vj.a((String) obj, (String) obj2).a();
            } else {
                if (obj2 != null) {
                    throw new IllegalArgumentException("regex() must be string: " + obj2);
                }
                iA = 0;
            }
            return Integer.valueOf(iA);
        }
    }

    public static class i0 extends cj {
        public i0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return obj == null ? "" : String.valueOf(obj);
        }
    }

    public static class i1 extends cj {
        public i1(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj instanceof Integer) {
                return Integer.valueOf(Math.abs(((Integer) obj).intValue()));
            }
            if (obj instanceof Number) {
                return Double.valueOf(Math.abs(((Number) obj).doubleValue()));
            }
            throw new IllegalArgumentException("abs " + obj);
        }
    }

    public static class j extends cj {
        public j(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                Object obj2 = objArr[2];
                if (obj2 instanceof Integer) {
                    Object obj3 = objArr[1];
                    if (obj3 instanceof String) {
                        int iIntValue = ((Integer) obj2).intValue();
                        vj.a aVarA = vj.a((String) obj, (String) obj3);
                        if (aVarA.b()) {
                            return aVarA.d.group(iIntValue);
                        }
                        return null;
                    }
                    if (obj3 == null) {
                        return null;
                    }
                    throw new IllegalArgumentException("regex() must be string: " + objArr[1]);
                }
            }
            throw new IllegalArgumentException("regexGroup()" + objArr[0] + "," + objArr[2]);
        }
    }

    public static class j0 extends cj {
        public j0(String str, int i) {
            super(str, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Integer.valueOf(obj == null ? 0 : obj instanceof Number ? ((Number) obj).intValue() : obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Integer.parseInt(String.valueOf(obj)));
        }
    }

    public static class j1 extends cj {
        public j1(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj instanceof Integer) && (obj instanceof Number)) {
                return Integer.valueOf(Double.isNaN(((Number) obj).doubleValue()) ? 1 : 0);
            }
            return 0;
        }
    }

    public static class k extends cj {
        public k(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if ((obj instanceof Integer) && (obj2 instanceof Integer)) {
                return Integer.valueOf(Math.max(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            }
            if ((obj instanceof Number) || (obj2 instanceof Number)) {
                return obj == null ? obj2 : obj2 == null ? obj : Double.valueOf(Math.max(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            throw new IllegalArgumentException("max " + obj + "," + obj2);
        }
    }

    public static class k0 extends cj {
        public k0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj == null) {
                return 0;
            }
            if (obj instanceof Number) {
                return Double.valueOf(((Number) obj).doubleValue());
            }
            if (obj instanceof Boolean) {
                return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : AudioStats.AUDIO_AMPLITUDE_NONE);
            }
            return Double.valueOf(Double.parseDouble(String.valueOf(obj)));
        }
    }

    public static class k1 extends cj {
        public k1(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            int size;
            if (obj instanceof String) {
                size = ((String) obj).length();
            } else if (obj == null) {
                size = 0;
            } else if (aa.c(obj)) {
                size = aa.j(obj).size();
            } else {
                if (!aa.d(obj)) {
                    throw new IllegalArgumentException("length(" + obj + ") is not supported");
                }
                size = aa.k(obj).size();
            }
            return Integer.valueOf(size);
        }
    }

    public static class l extends cj {
        public l(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                Object obj2 = objArr[2];
                if (obj2 instanceof Integer) {
                    Object obj3 = objArr[1];
                    if (obj3 instanceof String) {
                        int iIntValue = ((Integer) obj2).intValue();
                        vj.a aVarA = vj.a((String) obj, (String) obj3);
                        if (aVarA.a()) {
                            return aVarA.d.group(iIntValue);
                        }
                        return null;
                    }
                    if (obj3 == null) {
                        return null;
                    }
                    throw new IllegalArgumentException("regex() must be string: " + objArr[1]);
                }
            }
            throw new IllegalArgumentException("regexGroup()" + objArr[0] + "," + objArr[2]);
        }
    }

    public static class l0 extends cj {
        public l0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Boolean.valueOf(aa.i(obj));
        }
    }

    public static class l1 extends cj {
        public l1(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj2 instanceof String)) {
                if (obj2 == null) {
                    return 0;
                }
                throw new IllegalArgumentException("contains() must be string: " + obj2);
            }
            if (obj instanceof String) {
                return Integer.valueOf(((String) obj).contains((String) obj2) ? 1 : 0);
            }
            if (obj == null) {
                return 0;
            }
            throw new IllegalArgumentException("contains() must be string: " + obj);
        }
    }

    public static class m extends cj {
        public m(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Object obj = objArr[0];
            if (obj == null) {
                return null;
            }
            if (obj instanceof String) {
                Object obj2 = objArr[1];
                if ((obj2 instanceof Integer) && (objArr[2] instanceof Integer)) {
                    return ((String) objArr[0]).substring(((Integer) obj2).intValue(), ((Integer) objArr[2]).intValue());
                }
            }
            throw new IllegalArgumentException("substring() must be string: " + objArr[0] + ", " + objArr[1] + ", " + objArr[2]);
        }
    }

    public static class m0 extends cj {
        public m0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj instanceof Map) {
                return new JSONObject((Map) obj);
            }
            if (!(obj instanceof String)) {
                throw new IllegalArgumentException("Unsupported type: " + obj.getClass());
            }
            try {
                return new JSONObject((String) obj);
            } catch (JSONException unused) {
                throw new IllegalArgumentException("Invalid JSON: " + obj);
            }
        }
    }

    public static class m1 implements Comparable {
        public Object a;
        public Comparable b;

        public m1(Object obj, Comparable comparable) {
            this.a = obj;
            this.b = comparable;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.b.compareTo(((m1) obj).b);
        }
    }

    public static class n extends cj {
        public n(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj2 instanceof Integer) {
                return aa.j(obj).get(((Integer) obj2).intValue());
            }
            throw new IllegalArgumentException("array index must be int:" + obj2);
        }
    }

    public static class n0 extends cj {
        public n0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj instanceof List) {
                return new JSONArray((Collection) obj);
            }
            if (!(obj instanceof String)) {
                throw new IllegalArgumentException("Unsupported type: " + obj.getClass());
            }
            try {
                return new JSONArray((String) obj);
            } catch (JSONException unused) {
                throw new IllegalArgumentException("Invalid JSON Array: " + obj);
            }
        }
    }

    public static class o extends cj {
        public o(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            if (objArr[1] instanceof Integer) {
                return aa.j(objArr[0]).set(((Integer) objArr[1]).intValue(), objArr[2]);
            }
            throw new IllegalArgumentException("array index must be int:" + objArr[1]);
        }
    }

    public static class o0 extends cj {
        public o0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Collections.synchronizedList(new ArrayList());
        }
    }

    public static class p extends cj {
        public p(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Integer.valueOf(aa.j(obj).add(obj2) ? 1 : 0);
        }
    }

    public static class p0 extends cj {
        public p0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Collections.synchronizedMap(new HashMap());
        }
    }

    public static class q extends cj {
        public q(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            if (objArr[1] instanceof Integer) {
                aa.j(objArr[0]).add(((Integer) objArr[1]).intValue(), objArr[2]);
                return 1;
            }
            throw new IllegalArgumentException("array index must be int:" + objArr[1]);
        }
    }

    public static class q0 extends cj {
        public q0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return new rj(((Number) obj).intValue());
        }
    }

    public static class r extends cj {
        public r(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj2 instanceof Integer) {
                return aa.j(obj).remove(((Integer) obj2).intValue());
            }
            throw new IllegalArgumentException("array index must be int:" + obj2);
        }
    }

    public static class r0 extends cj {
        public r0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj instanceof Integer) {
                return obj;
            }
            if (obj instanceof Number) {
                double dCeil = Math.ceil(((Number) obj).doubleValue());
                return (dCeil > 2.147483647E9d || dCeil < -2.147483648E9d) ? Double.valueOf(dCeil) : Integer.valueOf((int) dCeil);
            }
            throw new IllegalArgumentException("ceil " + obj);
        }
    }

    public static class s extends cj {
        public s(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Integer.valueOf(aa.j(obj).remove(obj2) ? 1 : 0);
        }
    }

    public static class s0 extends cj {
        public s0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return new wj(obj);
        }
    }

    public static class t extends cj {
        public t(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Integer.valueOf(aa.j(obj).indexOf(obj2));
        }
    }

    public static class t0 extends cj {
        public t0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj instanceof zi)) {
                throw new IllegalArgumentException("try() must be block: " + obj);
            }
            try {
                return ((zi) obj).a(ajVar, "try");
            } catch (Throwable th) {
                if (!(obj2 instanceof zi)) {
                    return obj2;
                }
                aj ajVar2 = new aj();
                ajVar2.a = ajVar.a;
                if (ajVar.b != null) {
                    ajVar2.b = ajVar.b;
                }
                ajVar2.a = th;
                return ((zi) obj2).a(ajVar2, "try_catch");
            }
        }
    }

    public static class u extends cj {
        public u(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj instanceof zi) || !(obj2 instanceof zi)) {
                throw new IllegalArgumentException("while() arg must be a block");
            }
            zi ziVar = (zi) obj;
            zi ziVar2 = (zi) obj2;
            Object objA = null;
            while (aa.i(ziVar.a(ajVar, "while()"))) {
                objA = ziVar2.a(ajVar, "while{}");
            }
            return objA;
        }
    }

    public static class u0 extends cj {
        public u0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Double.valueOf(System.currentTimeMillis() / 1000.0d);
        }
    }

    public static class v extends cj {
        public v(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if ((obj instanceof Integer) && (obj2 instanceof Integer)) {
                return Integer.valueOf(Math.min(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            }
            if ((obj instanceof Number) || (obj2 instanceof Number)) {
                return obj == null ? obj2 : obj2 == null ? obj : Double.valueOf(Math.min(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            throw new IllegalArgumentException("min " + obj + "," + obj2);
        }
    }

    public static class v0 extends cj {
        public v0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            Log.i("CollectorPrint", String.valueOf(obj));
            return 1;
        }
    }

    public static class w extends cj {
        public w(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj2 instanceof zi)) {
                throw new IllegalArgumentException("map() arg2 must be a block: " + obj2);
            }
            zi ziVar = (zi) obj2;
            if (aa.c(obj)) {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : aa.j(obj)) {
                    aj ajVar2 = new aj();
                    ajVar2.a = ajVar.a;
                    if (ajVar.b != null) {
                        ajVar2.b = ajVar.b;
                    }
                    ajVar2.a = obj3;
                    Object objA = ziVar.a(ajVar2, "mapBlock");
                    if (objA != null) {
                        arrayList.add(objA);
                    }
                }
                return arrayList;
            }
            if (!aa.d(obj)) {
                throw new IllegalArgumentException("map(" + obj + ") is not supported");
            }
            HashMap map = new HashMap();
            for (Map.Entry entry : aa.k(obj).entrySet()) {
                KeyValuePair keyValuePair = new KeyValuePair(entry.getKey(), entry.getValue());
                aj ajVar3 = new aj();
                ajVar3.a = ajVar.a;
                if (ajVar.b != null) {
                    ajVar3.b = ajVar.b;
                }
                ajVar3.a = keyValuePair;
                Object objA2 = ziVar.a(ajVar3, "mapBlock");
                if (objA2 != null) {
                    map.put(keyValuePair.key, objA2);
                }
            }
            return map;
        }
    }

    public static class w0 extends cj {
        public w0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (obj instanceof bj) {
                return ((bj) obj).a(ajVar, "eval");
            }
            throw new IllegalArgumentException("eval() must be block: " + obj);
        }
    }

    public static class x extends cj {
        public x(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (aa.c(obj)) {
                ArrayList arrayList = new ArrayList(aa.j(obj));
                Collections.reverse(arrayList);
                return arrayList;
            }
            throw new IllegalArgumentException("reverse(" + obj + ") is not supported");
        }
    }

    public static class x0 extends cj {
        public x0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj instanceof bj)) {
                throw new IllegalArgumentException("eval2() must be block: " + obj);
            }
            aj ajVar2 = new aj();
            ajVar2.a = ajVar.a;
            if (ajVar.b != null) {
                ajVar2.b = ajVar.b;
            }
            ajVar2.a = obj2;
            return ((bj) obj).a(ajVar2, "eval2");
        }
    }

    public static class y extends cj {
        public y(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (aa.c(obj)) {
                ArrayList arrayList = new ArrayList(aa.j(obj));
                Collections.sort(arrayList);
                return arrayList;
            }
            throw new IllegalArgumentException("sorted(" + obj + ") is not supported");
        }
    }

    public static class y0 extends cj {
        public y0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            bj bjVar;
            String str;
            if (aa.i(objArr[0])) {
                Object obj = objArr[1];
                if (!(obj instanceof bj)) {
                    return obj;
                }
                bjVar = (bj) obj;
                str = "if";
            } else {
                Object obj2 = objArr[2];
                if (!(obj2 instanceof bj)) {
                    return obj2;
                }
                bjVar = (bj) obj2;
                str = "if.else";
            }
            return bjVar.a(ajVar, str);
        }
    }

    public static class z extends cj {
        public z(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            if (!(obj2 instanceof zi)) {
                throw new IllegalArgumentException("sortedBy() arg2 must be a block: " + obj2);
            }
            zi ziVar = (zi) obj2;
            if (!aa.c(obj)) {
                throw new IllegalArgumentException("sortedBy(" + obj + ") is not supported");
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : aa.j(obj)) {
                aj ajVar2 = new aj();
                ajVar2.a = ajVar.a;
                if (ajVar.b != null) {
                    ajVar2.b = ajVar.b;
                }
                ajVar2.a = obj3;
                Object objA = ziVar.a(ajVar2, "sortedByBlock");
                if (!(objA instanceof Comparable)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("sortedBy ");
                    sb.append(objA);
                    sb.append("(");
                    sb.append(objA == null ? AbstractJsonLexerKt.NULL : objA.getClass().getSimpleName());
                    sb.append(") is not supported");
                    throw new IllegalArgumentException(sb.toString());
                }
                arrayList.add(new m1(obj3, (Comparable) objA));
            }
            Collections.sort(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((m1) it.next()).a);
            }
            return arrayList2;
        }
    }

    public static class z0 extends cj {
        public z0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return obj != null ? obj : obj2;
        }
    }

    public cj(String str, int i2) {
        this(str, i2, 0);
    }

    @Override // com.kwai.network.a.dj
    @Deprecated
    public Object a(aj ajVar, Object obj, Object obj2) {
        return a(ajVar, obj, obj2);
    }

    public cj(String str, int i2, int i3) {
        super(str, 0, 0, i2, i3 | 1);
    }

    public Object a(aj ajVar, Object... objArr) {
        throw new IllegalStateException("argc>2 not implemented");
    }
}
