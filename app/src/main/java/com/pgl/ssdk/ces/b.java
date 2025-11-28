package com.pgl.ssdk.ces;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.pgl.ssdk.a5;
import com.pgl.ssdk.aa;
import com.pgl.ssdk.ab;
import com.pgl.ssdk.ac;
import com.pgl.ssdk.ad;
import com.pgl.ssdk.ae;
import com.pgl.ssdk.af;
import com.pgl.ssdk.ag;
import com.pgl.ssdk.ah;
import com.pgl.ssdk.ai;
import com.pgl.ssdk.aj;
import com.pgl.ssdk.ak;
import com.pgl.ssdk.al;
import com.pgl.ssdk.am;
import com.pgl.ssdk.an;
import com.pgl.ssdk.ao;
import com.pgl.ssdk.ar;
import com.pgl.ssdk.aw;
import com.pgl.ssdk.ax;
import com.pgl.ssdk.ay;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.f;
import com.pgl.ssdk.u;
import com.pgl.ssdk.v;
import com.pgl.ssdk.w;
import com.pgl.ssdk.x;
import com.pgl.ssdk.y;
import com.pgl.ssdk.z;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b {
    private static volatile b a = null;
    private static boolean b = false;
    private static Map<String, Object> c = null;
    private static int d = 1;
    private static aw.a e;
    public Context g;
    private String h;
    private int i;
    private String j;
    private String n;
    public boolean f = false;
    private String k = null;
    private String l = null;
    private boolean m = false;
    private boolean o = false;
    public int p = 2;
    public boolean q = true;

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            z.b(z.b());
        }
    }

    /* renamed from: com.pgl.ssdk.ces.b$b */
    public class RunnableC0452b implements Runnable {
        public RunnableC0452b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f.c();
            } catch (Throwable unused) {
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            al.a(b.this.g).a();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ab.b(b.this.g);
        }
    }

    private b(Context context, String str) {
        this.g = context;
        this.h = str;
    }

    public static b a(Context context, String str, int i, int i2, String str2) {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        if (context == null) {
                            context = ab.a().getApplicationContext();
                        }
                        if (context == null) {
                            d = 4;
                            return null;
                        }
                        a(i);
                        aw.a aVarB = aw.b(context, "nms");
                        if (aVarB != null) {
                            d = aVarB.a;
                            e = aVarB;
                            return null;
                        }
                        b bVar = new b(context, str);
                        a = bVar;
                        bVar.i = i2;
                        a.j = str2;
                        a.b(context);
                        a.d(a(context));
                        z.c(context);
                        d = 0;
                        ar.b(new a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private void b(Context context) {
        if (context == null || b) {
            return;
        }
        try {
            com.pgl.ssdk.ces.a.meta(101, null, "1");
            com.pgl.ssdk.ces.a.meta(102, null, this.h);
            com.pgl.ssdk.ces.a.meta(114, null, Integer.valueOf(this.i));
            StringBuilder sb = new StringBuilder();
            sb.append(ab.h(context));
            com.pgl.ssdk.ces.a.meta(105, null, sb.toString());
            com.pgl.ssdk.ces.a.meta(152, null, ab.i(context));
            com.pgl.ssdk.ces.a.meta(153, null, ab.d(context));
            com.pgl.ssdk.ces.a.meta(106, null, ab.f(context));
            com.pgl.ssdk.ces.a.meta(107, null, ab.e(context));
            com.pgl.ssdk.ces.a.meta(108, null, ab.c(context));
            com.pgl.ssdk.ces.a.meta(109, null, ab.d());
            com.pgl.ssdk.ces.a.meta(110, null, ab.c());
            com.pgl.ssdk.ces.a.meta(115, null, this.j);
            b = true;
        } catch (Throwable unused) {
        }
    }

    public static String c() {
        if (h() != null) {
            return h().h;
        }
        return null;
    }

    public static String d() {
        if (h() != null) {
            return h().k;
        }
        return null;
    }

    public static String f() {
        b bVarH = h();
        if (bVarH == null || !bVarH.m || TextUtils.isEmpty(bVarH.l)) {
            return null;
        }
        return bVarH.l;
    }

    public static int g() {
        return d;
    }

    public static b h() {
        return a;
    }

    public static aw.a i() {
        return e;
    }

    public long e() {
        return z.a(this.g);
    }

    public String j() {
        return z.c();
    }

    public String k() {
        return a5.a();
    }

    public void l() {
        this.o = true;
        a5.a(this.g, this.h);
        a("Start", (Map<String, Object>) null);
    }

    private void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.n = str;
        com.pgl.ssdk.ces.a.meta(104, null, str);
    }

    public synchronized void c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.l)) {
            com.pgl.ssdk.ces.a.meta(111, null, str);
            this.l = str;
            a5.b();
        }
    }

    public synchronized void b(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.k)) {
            this.k = str;
            com.pgl.ssdk.ces.a.meta(103, null, str);
            a5.b();
        }
    }

    public void b() {
        ar.b(new d());
    }

    private static String a(Context context) {
        String strA = ax.a(context, "iid");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String string = UUID.randomUUID().toString();
        ax.b(context, "iid", string);
        return string;
    }

    public static void a(int i) {
        an.a(i);
    }

    public void a(String str, String str2, String str3, String str4) {
        b(str2);
        c(str4);
        try {
            l();
        } catch (Throwable unused) {
        }
    }

    public Map<String, String> a(String str, byte[] bArr) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        String str2 = (String) com.pgl.ssdk.ces.a.meta(224, this.g, new Object[]{str, bArr});
        if (!TextUtils.isEmpty(str2)) {
            map.put("X-Armors", str2);
        }
        return map;
    }

    public void a(String str, Map<String, Object> map) {
        try {
            long j = "Start".equals(str) ? 10000L : 0L;
            Handler handlerB = ar.b();
            if (handlerB != null) {
                handlerB.postDelayed(new ao(this.g, 222, new Object[]{str, map}), j);
                if (this.q && "Start".equals(str)) {
                    handlerB.postDelayed(new RunnableC0452b(), j * 2);
                }
            }
            a();
            z.a();
        } catch (Throwable unused) {
        }
    }

    public Object a(int i, Object obj) {
        if (i == 123) {
            return af.a(this.g);
        }
        if (i == 121) {
            return ad.a();
        }
        if (i == 122) {
            return ad.b();
        }
        if (i == 126) {
            return ad.b(this.g);
        }
        if (i == 128) {
            return ad.c(this.g);
        }
        if (i == 120) {
            return ac.c();
        }
        if (i == 124) {
            return ag.c(this.g);
        }
        if (i == 130) {
            return ag.a(this.g);
        }
        if (i == 145) {
            return ah.c(this.g);
        }
        if (i == 125) {
            return ag.b(this.g);
        }
        if (i == 129) {
            return ae.f(this.g);
        }
        if (i == 141) {
            return ae.e(this.g);
        }
        if (i == 134) {
            return ak.a(this.g).b();
        }
        if (i == 140) {
            return al.a(this.g).e();
        }
        if (i == 144) {
            return al.a(this.g).d();
        }
        if (i == 133) {
            return a(obj);
        }
        if (i == 135) {
            return v.f();
        }
        if (i == 201) {
            return ad.a(this.g);
        }
        if (i == 202) {
            return ad.c();
        }
        if (i == 236) {
            return ay.a((String) obj);
        }
        if (i == 142) {
            return ab.g(this.g);
        }
        if (i == 143) {
            return ah.a(this.g);
        }
        if (i == 146) {
            try {
                return v.b();
            } catch (Throwable unused) {
                return null;
            }
        }
        if (i == 147) {
            return Boolean.valueOf(ab.j(this.g));
        }
        if (i == 148) {
            return u.b(this.g);
        }
        if (i == 149) {
            return w.a(this.g);
        }
        if (i == 150) {
            return Integer.valueOf(x.a());
        }
        if (i == 151) {
            return w.c();
        }
        if (i == 161) {
            return Boolean.valueOf(v.g());
        }
        if (i == 163) {
            return aj.a();
        }
        if (i == 169) {
            return Boolean.valueOf(aa.a(this.g));
        }
        if (i == 170) {
            return Integer.valueOf(y.b((String) obj));
        }
        if (i == 203) {
            return ab.b();
        }
        if (i == 205) {
            return Integer.valueOf(ab.k(this.g));
        }
        if (i == 204) {
            return Integer.valueOf(ae.a(this.g));
        }
        if (i == 206) {
            return ah.b(this.g);
        }
        return null;
    }

    public void a(MotionEvent motionEvent) {
        y.a(motionEvent, this.g);
    }

    public synchronized void a(Map<String, Object> map) {
        if (map != null) {
            try {
            } finally {
            }
            if (!map.isEmpty()) {
                try {
                    for (String str : map.keySet()) {
                        Object obj = map.get(str);
                        if (obj != null) {
                            switch (str.hashCode()) {
                                case -2021683300:
                                    if (str.equals(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST)) {
                                        if (obj instanceof String) {
                                            an.a((String) obj);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                case -1195280656:
                                    if (str.equals(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR)) {
                                        if (obj instanceof String) {
                                            a((String) obj);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                case 156851746:
                                    if (str.equals(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS)) {
                                        if (obj instanceof Set) {
                                            try {
                                                Set set = (Set) obj;
                                                com.pgl.ssdk.ces.a.meta(165, null, Boolean.valueOf(set.contains("boot")));
                                                com.pgl.ssdk.ces.a.meta(166, null, Boolean.valueOf(set.contains("mnc")));
                                                com.pgl.ssdk.ces.a.meta(167, null, Boolean.valueOf(set.contains("mcc")));
                                                com.pgl.ssdk.ces.a.meta(IVideoEventLogger.LOGGER_OPTION_ENGINE_CODE_OPTIMIZATION, null, Boolean.valueOf(set.contains("gaid")));
                                                this.m = set.contains("gaid");
                                                break;
                                            } catch (Throwable unused) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                case 398905722:
                                    if (str.equals(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ)) {
                                        if (obj instanceof String) {
                                            String strA = ai.a((String) obj);
                                            if (TextUtils.isEmpty(strA)) {
                                                break;
                                            } else {
                                                com.pgl.ssdk.ces.a.meta(159, null, strA);
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                case 485444716:
                                    if (str.equals(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC)) {
                                        if (obj instanceof String) {
                                            an.b((String) obj);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                case 500804551:
                                    if (str.equals(PglSSConfig.CUSTOMINFO_KEY_IPV6)) {
                                        if (obj instanceof String) {
                                            String str2 = (String) obj;
                                            if (TextUtils.isEmpty(str2)) {
                                                break;
                                            } else {
                                                am.a(str2);
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                default:
                                    continue;
                            }
                        }
                    }
                    if (c == null) {
                        c = new HashMap();
                    }
                    c.putAll(map);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void a(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                switch (next.hashCode()) {
                    case -417749689:
                        if (!next.equals("touch_trace_enabled") || !(obj instanceof Boolean)) {
                            break;
                        } else {
                            y.g = ((Boolean) obj).booleanValue();
                            break;
                        }
                        break;
                    case -93508180:
                        if (!next.equals("autoctl_detect_enable") || !(obj instanceof Boolean)) {
                            break;
                        } else {
                            ak.b = ((Boolean) obj).booleanValue();
                            break;
                        }
                    case 449342513:
                        if (!next.equals("craw_ratio") || !(obj instanceof Integer) || ((Integer) obj).intValue() <= 0) {
                            break;
                        } else {
                            f.b = ((Integer) obj).intValue();
                            break;
                        }
                        break;
                    case 944591168:
                        if (!next.equals("report_ratio") || !(obj instanceof Integer) || ((Integer) obj).intValue() <= 0) {
                            break;
                        } else {
                            this.p = ((Integer) obj).intValue();
                            break;
                        }
                    case 1286849298:
                        if (!next.equals("app_switch") || !(obj instanceof Boolean)) {
                            break;
                        } else {
                            this.q = ((Boolean) obj).booleanValue();
                            break;
                        }
                }
            }
        } catch (JSONException unused) {
        }
    }

    private String a(Object obj) {
        Map<String, Object> map;
        if (!(obj instanceof String) || !"Start".equals((String) obj) || (map = c) == null || map.isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        try {
            return new JSONObject(c).toString();
        } catch (Exception unused) {
            return JsonUtils.EMPTY_JSON;
        }
    }

    public void a() {
        ar.b(new c());
    }
}
