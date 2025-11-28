package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.kwai.network.sdk.core.funnel.collector.model.Date;
import com.thinkup.core.common.o0.o;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

@SuppressLint({"ConstantName"})
/* loaded from: classes6.dex */
public class hs {
    public static Pattern H;
    public static Handler a;
    public static final AtomicInteger b = new AtomicInteger();
    public static final Map<String, Object> c = new ConcurrentHashMap();
    public static final SimpleDateFormat d = new SimpleDateFormat("yyyyMMdd");
    public static final cj e = new k("delay", 2);
    public static final cj f = new v("cancelDelay", 1);
    public static final cj g = new g0("getField", 2);
    public static final cj h = new o0("setField", 3);
    public static final cj i = new p0("runCodeAsync", 2);
    public static final cj j = new q0("getAbInt", 2);
    public static final cj k = new r0("getAbDouble", 2);
    public static final cj l = new s0("getAbString", 2);
    public static final cj m = new t0("getAbBool", 2);
    public static final cj n = new a("getKSwitchInt", 2);
    public static final cj o = new b("getKSwitchString", 2);
    public static final cj p = new c("getKSwitchValue", 2);
    public static final cj q = new d("getKSwitchBool", 2);
    public static final cj r = new e("getSharedPrefsInt", 3);
    public static final cj s = new f("getSharedPrefsLong", 3);
    public static final cj t = new g("getSharedPrefsString", 3);
    public static final cj u = new h("getSharedPrefsBool", 3);
    public static final cj v = new i("setSharedPrefsInt", 3);
    public static final cj w = new j("setSharedPrefsLong", 3);
    public static final cj x = new l("setSharedPrefsString", 3);
    public static final cj y = new m("setSharedPrefsBool", 3);
    public static final cj z = new n("getEncodeKeyBirth", 0);
    public static final cj A = new o("setEnvCollector", 2);
    public static final cj B = new p("getEnvCollector", 1);
    public static final cj C = new q("readFileToString", 2);
    public static final cj D = new r("mapKeySet", 1);
    public static final cj E = new s("timestampToDate", 1);
    public static final cj F = new t("dateToTimestamp", 1);
    public static final cj G = new u("formatTimeToString", 2);
    public static final cj I = new w("translateByBucket", 1);
    public static final cj J = new x("getDnsPingCache", 1);
    public static final cj K = new y("removeAppEnvConfig", 1);
    public static final cj L = new z("getCacheDir", 0);
    public static final cj M = new a0("getDslDeviceSlow", 0);
    public static final cj N = new b0("setDslDeviceSlow", 1);
    public static final cj O = new c0("getDslDeviceHigh", 0);
    public static final cj P = new d0("setDslDeviceHigh", 1);
    public static final cj Q = new e0("featurePreload", 1);
    public static final cj R = new f0("uriPercentEncode", 1);
    public static final cj S = new h0("uriPercentDecode", 1);
    public static final cj T = new i0("timeToDayStr", 1);
    public static final cj U = new j0("missDeviceSampling", 1);
    public static final cj V = new k0("timeToDayInt", 1);
    public static final cj W = new l0("isSupportAddWidget", 1);
    public static final cj X = new m0("showStatusDialog", 1);
    public static final cj Y = new n0("reportKwaiNetworkEvent", 2);

    public static class a extends cj {
        public a(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return -10000;
        }
    }

    public static class a0 extends cj {
        public a0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return null;
        }
    }

    public static class b extends cj {
        public b(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return null;
        }
    }

    public static class b0 extends cj {
        public b0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return -1;
        }
    }

    public static class c extends cj {
        public c(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return null;
        }
    }

    public static class c0 extends cj {
        public c0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return null;
        }
    }

    public static class d extends cj {
        public d(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Boolean.FALSE;
        }
    }

    public static class d0 extends cj {
        public d0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return -1;
        }
    }

    public static class e extends cj {
        public e(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return -10000;
        }
    }

    public static class e0 extends cj {
        public e0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return -1;
        }
    }

    public static class f extends cj {
        public f(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return -10000;
        }
    }

    public static class f0 extends cj {
        public f0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                return Uri.encode((String) objArr[0]);
            } catch (Throwable th) {
                throw new RuntimeException("uriPercentEncode fail", th);
            }
        }
    }

    public static class g extends cj {
        public g(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return null;
        }
    }

    public static class g0 extends cj {
        public g0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                Object obj = objArr[0];
                String str = (String) objArr[1];
                if (obj != null && !TextUtils.isEmpty(str)) {
                    return n8.a(obj, str);
                }
                return null;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
    }

    public static class h extends cj {
        public h(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return Boolean.FALSE;
        }
    }

    public static class h0 extends cj {
        public h0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                return Uri.decode((String) objArr[0]);
            } catch (Throwable th) {
                throw new RuntimeException("uriPercentDecode fail", th);
            }
        }
    }

    public static class i extends cj {
        public i(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return 1;
        }
    }

    public static class i0 extends cj {
        public i0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                return hs.a(objArr[0]);
            } catch (Throwable unused) {
                return 0;
            }
        }
    }

    public static class j extends cj {
        public j(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return 1;
        }
    }

    public static class j0 extends cj {
        public j0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return Boolean.TRUE;
        }
    }

    public static class k extends cj {
        public k(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(final aj ajVar, final Object obj, Object obj2) {
            if (!(obj instanceof bj)) {
                throw new IllegalArgumentException("delay() not a block: " + obj);
            }
            String str = "__delay_" + hs.b.incrementAndGet();
            hs.a().postAtTime(new Runnable() { // from class: com.kwai.network.a.OooooƞOooooלƞ
                @Override // java.lang.Runnable
                public final void run() {
                    gs.k().a(new Runnable() { // from class: com.kwai.network.a.OoooƝOoooैƝ
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((bj) obj).a(ajVar, "delay");
                        }
                    }, true);
                }
            }, str, SystemClock.uptimeMillis() + ((Integer) obj2).intValue());
            return str;
        }
    }

    public static class k0 extends cj {
        public k0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                return Integer.valueOf(hs.a(objArr[0]));
            } catch (Throwable unused) {
                return 0;
            }
        }
    }

    public static class l extends cj {
        public l(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return 1;
        }
    }

    public static class l0 extends cj {
        public l0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return Boolean.FALSE;
        }
    }

    public static class m extends cj {
        public m(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return 1;
        }
    }

    public static class m0 extends cj {
        public m0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return 0;
        }
    }

    public static class n extends cj {
        public n(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return null;
        }
    }

    public static class n0 extends cj {
        public n0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                String key = (String) objArr[0];
                String msg = (String) objArr[1];
                nd.a("KwaiEnv", "reportKwaiNetworkEvent key: " + key + " msg: " + msg);
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ((ja) ia.g).a(key, msg);
                return 0;
            } catch (Throwable th) {
                nd.b("KwaiEnv", "reportKwaiNetworkEvent fail", th);
                return 0;
            }
        }
    }

    public static class o extends cj {
        public o(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return 1;
        }
    }

    public static class o0 extends cj {
        public o0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                Object obj = objArr[0];
                String str = (String) objArr[1];
                Object obj2 = objArr[2];
                if (obj != null && !TextUtils.isEmpty(str)) {
                    n8.a(obj, str, obj2);
                    return 1;
                }
                return 0;
            } catch (Throwable th) {
                th.printStackTrace();
                return 0;
            }
        }
    }

    public static class p extends cj {
        public p(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return null;
        }
    }

    public static class p0 extends cj {
        public p0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return (!TextUtils.isEmpty((String) objArr[0]) && (objArr[1] instanceof zi)) ? 1 : 0;
        }
    }

    public static class q extends cj {
        public q(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Object obj;
            File file;
            try {
                obj = objArr[0];
            } catch (Throwable unused) {
            }
            if (!(obj instanceof String)) {
                if (obj instanceof File) {
                    file = (File) obj;
                }
                return null;
            }
            file = new File((String) obj);
            Object obj2 = objArr[1];
            return l8.a(file, obj2 instanceof String ? (String) obj2 : null);
        }
    }

    public static class q0 extends cj {
        public q0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return -10000;
        }
    }

    public static class r extends cj {
        public r(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Object obj = objArr[0];
            if (aa.d(obj)) {
                return Collections.synchronizedList(new ArrayList(aa.k(obj).keySet()));
            }
            throw new IllegalArgumentException("map(" + obj + ") is not supported");
        }
    }

    public static class r0 extends cj {
        public r0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return -10000;
        }
    }

    public static class s extends cj {
        public s(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(hs.b(objArr[0]));
            Date date = new Date();
            date.year = calendar.get(1);
            date.month = calendar.get(2) + 1;
            date.day = calendar.get(5);
            date.weekday = calendar.get(7);
            return date;
        }
    }

    public static class s0 extends cj {
        public s0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return null;
        }
    }

    public static class t extends cj {
        public t(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            int iIntValue;
            int iIntValue2;
            int iIntValue3;
            Object obj = objArr[0];
            if (obj instanceof Date) {
                Date date = (Date) obj;
                iIntValue = date.year;
                iIntValue2 = date.month;
                iIntValue3 = date.day;
            } else {
                Map mapK = aa.k(obj);
                iIntValue = ((Integer) mapK.get("year")).intValue();
                iIntValue2 = ((Integer) mapK.get(o.C0542o.mm)).intValue();
                iIntValue3 = ((Integer) mapK.get(o.C0542o.mn)).intValue();
            }
            while (iIntValue2 < 1) {
                iIntValue2 += 12;
                iIntValue--;
            }
            while (iIntValue2 > 12) {
                iIntValue2 -= 12;
                iIntValue++;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(1, iIntValue);
            calendar.set(2, iIntValue2 - 1);
            calendar.set(5, iIntValue3);
            return Integer.valueOf((int) (calendar.getTimeInMillis() / 1000));
        }
    }

    public static class t0 extends cj {
        public t0(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            return Boolean.FALSE;
        }
    }

    public static class u extends cj {
        public u(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return new SimpleDateFormat((String) objArr[0]).format(new java.util.Date(hs.b(objArr[1])));
        }
    }

    public static class v extends cj {
        public v(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            hs.a().removeCallbacksAndMessages(obj);
            return 1;
        }
    }

    public static class w extends cj {
        public w(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            String str = (String) objArr[0];
            if (hs.H == null) {
                hs.H = Pattern.compile("\\|(\\w{2,4}):");
            }
            Matcher matcher = hs.H.matcher(str);
            String strSubstring = null;
            int iEnd = -1;
            while (matcher.find()) {
                if (strSubstring == null) {
                    strSubstring = str.substring(0, matcher.start());
                } else if (iEnd > 0) {
                    return str.substring(iEnd, matcher.start());
                }
                if (matcher.group(1).equals("br")) {
                    iEnd = matcher.end();
                }
            }
            return iEnd > 0 ? str.substring(iEnd) : strSubstring;
        }
    }

    public static class x extends cj {
        public x(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return null;
        }
    }

    public static class y extends cj {
        public y(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                return hs.c.remove((String) objArr[0]);
            } catch (Throwable unused) {
                return -1;
            }
        }
    }

    public static class z extends cj {
        public z(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            return null;
        }
    }

    public static synchronized Handler a() {
        try {
            if (a == null) {
                a = new Handler(Looper.getMainLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static long b(Object obj) {
        long jIntValue;
        if (obj instanceof Integer) {
            jIntValue = ((Integer) obj).intValue();
        } else {
            if (!(obj instanceof Number)) {
                throw new IllegalArgumentException(obj + " is not a timestamp");
            }
            double dDoubleValue = ((Number) obj).doubleValue();
            if (dDoubleValue > 1.0E12d) {
                return (long) dDoubleValue;
            }
            jIntValue = (long) dDoubleValue;
        }
        return jIntValue * 1000;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:2:0x0000, B:4:0x0004, B:11:0x001c, B:15:0x002c, B:16:0x002f, B:5:0x0007, B:7:0x000b, B:8:0x0012, B:10:0x0016), top: B:20:0x0000 }] */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(@androidx.annotation.Nullable java.lang.Object r4) {
        /*
            boolean r0 = r4 instanceof java.lang.Long     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L7
            java.lang.Long r4 = (java.lang.Long) r4     // Catch: java.lang.Throwable -> L3b
            goto L1c
        L7:
            boolean r0 = r4 instanceof java.lang.Number     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L12
            java.lang.Number r4 = (java.lang.Number) r4     // Catch: java.lang.Throwable -> L3b
            long r0 = r4.longValue()     // Catch: java.lang.Throwable -> L3b
            goto L23
        L12:
            boolean r0 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L21
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L3b
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L3b
        L1c:
            long r0 = r4.longValue()     // Catch: java.lang.Throwable -> L3b
            goto L23
        L21:
            r0 = 0
        L23:
            r2 = 100000000000(0x174876e800, double:4.9406564584E-313)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L2f
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
        L2f:
            java.text.SimpleDateFormat r4 = com.kwai.network.a.hs.d     // Catch: java.lang.Throwable -> L3b
            java.util.Date r2 = new java.util.Date     // Catch: java.lang.Throwable -> L3b
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r4 = r4.format(r2)     // Catch: java.lang.Throwable -> L3b
            return r4
        L3b:
            java.lang.String r4 = "0"
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.hs.a(java.lang.Object):java.lang.String");
    }

    public static synchronized void b() {
        Handler handler = a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            a = null;
        }
    }

    public static void a(fj fjVar) {
        fjVar.a(ds.d, js.b, es.d, cs.c);
        fjVar.a(e);
        fjVar.a(f);
        fjVar.a(g);
        fjVar.a(h);
        fjVar.a(i);
        fjVar.a(m);
        fjVar.a(j);
        fjVar.a(k);
        fjVar.a(l);
        fjVar.a(q);
        fjVar.a(n);
        fjVar.a(o);
        fjVar.a(p);
        fjVar.a(u);
        fjVar.a(r);
        fjVar.a(s);
        fjVar.a(t);
        fjVar.a(D);
        fjVar.a(E);
        fjVar.a(F);
        fjVar.a(G);
        fjVar.a(I);
        fjVar.a(J);
        fjVar.a(K);
        fjVar.a(S);
        fjVar.a(R);
        fjVar.a(T);
        fjVar.a(U);
        fjVar.a(V);
        fjVar.a(W);
        fjVar.a(X);
        fjVar.a(L);
        fjVar.a(M);
        fjVar.a(N);
        fjVar.a(O);
        fjVar.a(P);
        fjVar.a(Q);
        fjVar.a(v);
        fjVar.a(w);
        fjVar.a(x);
        fjVar.a(y);
        fjVar.a(z);
        fjVar.a(A);
        fjVar.a(B);
        fjVar.a(C);
        fjVar.a(Y);
    }
}
