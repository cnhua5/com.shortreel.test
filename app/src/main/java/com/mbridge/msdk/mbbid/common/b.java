package com.mbridge.msdk.mbbid.common;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.f0;
import com.mbridge.msdk.foundation.tools.j0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.w0;
import com.mbridge.msdk.mbbid.out.BidConstants;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.expressad.foundation.on.o;
import com.thinkup.expressad.foundation.on.on.o.m;
import com.thinkup.expressad.foundation.on.on.o.n;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b extends a {
    public static Map<String, String> a = new HashMap();
    public static JSONArray b;

    public static String a(Context context, String str) {
        HashMap map = new HashMap();
        map.put(BidConstants.BID_FILTER_KEY_UNIT_ID, str);
        return a(context, map);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0094, code lost:
    
        r0 = 0;
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0097, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0098, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x009d, code lost:
    
        a(r19, r9, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x00a1, code lost:
    
        r5 = r2;
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x00a4, code lost:
    
        r5 = r2;
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x00b3, code lost:
    
        if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x00b5, code lost:
    
        com.mbridge.msdk.foundation.tools.p0.b("BidCommon", r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x00be, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x004b, code lost:
    
        r14 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0051, code lost:
    
        if (r12 <= 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0062, code lost:
    
        if ((r14 - r12) >= (r7.optInt("ttl") * 1000)) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0064, code lost:
    
        r8 = r7.optDouble("rate");
        r0 = new java.util.Random().nextInt(100);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0079, code lost:
    
        if (r8 == androidx.camera.video.AudioStats.AUDIO_AMPLITUDE_NONE) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0081, code lost:
    
        if ((r8 * 100.0d) < r0) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0083, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0086, code lost:
    
        r0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0088, code lost:
    
        r4 = r0;
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x008e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x008f, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0091, code lost:
    
        a(r19, r9, r14);
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(android.content.Context r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbid.common.b.b(android.content.Context, java.lang.String):boolean");
    }

    public static String a(Context context, Map<String, String> map) {
        String md5;
        String str;
        a = map;
        try {
            if (com.mbridge.msdk.foundation.controller.c.m().d() == null) {
                com.mbridge.msdk.foundation.controller.c.m().b(context);
            }
            if (b == null) {
                b = h.b().b(com.mbridge.msdk.foundation.controller.c.m().b()).i0();
            }
            md5 = SameMD5.getMD5(u0.d());
        } catch (Exception unused) {
            md5 = "";
        }
        try {
            if (b(context, md5)) {
                return "";
            }
            Map<String, String> map2 = a;
            if (map2 == null || !map2.containsKey(BidConstants.BID_FILTER_KEY_UNIT_ID)) {
                str = "";
            } else {
                str = a.get(BidConstants.BID_FILTER_KEY_UNIT_ID);
            }
            return a(context, str, md5);
        } catch (Exception unused2) {
            return a(context, "", md5);
        }
    }

    public static String a(Context context, String str, String str2) {
        long jA;
        StringBuffer stringBuffer = new StringBuffer();
        if (context != null) {
            try {
                if (com.mbridge.msdk.foundation.controller.c.m().d() == null) {
                    com.mbridge.msdk.foundation.controller.c.m().b(context);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("BidCommon", e.getMessage());
                }
            }
        }
        g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
        if (gVarD == null) {
            gVarD = h.b().a();
        }
        stringBuffer.append(f.d());
        stringBuffer.append(o.moon);
        stringBuffer.append(a.a(1, gVarD, context));
        stringBuffer.append(o.moon);
        stringBuffer.append(a.a(2, gVarD, context));
        stringBuffer.append(o.moon);
        stringBuffer.append(o.moon);
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.s());
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.t());
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.s(context));
        stringBuffer.append(o.moon);
        stringBuffer.append(MBConfiguration.SDK_VERSION);
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.n(context));
        stringBuffer.append(TextureRenderKeys.KEY_IS_X);
        stringBuffer.append(l0.m(context));
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.i());
        stringBuffer.append(o.moon);
        stringBuffer.append(a.a(3, gVarD, context));
        stringBuffer.append(o.moon);
        stringBuffer.append(u0.b(20));
        stringBuffer.append(o.moon);
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append(o.moon);
        stringBuffer.append(com.mbridge.msdk.foundation.same.a.d);
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.v());
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.h());
        stringBuffer.append(o.moon);
        stringBuffer.append(a.a(4, gVarD, context));
        stringBuffer.append(o.moon);
        stringBuffer.append(a.a(5, gVarD, context));
        stringBuffer.append(o.moon);
        stringBuffer.append(a.a(6, gVarD, context));
        stringBuffer.append(o.moon);
        stringBuffer.append(s0.c());
        stringBuffer.append(o.moon);
        stringBuffer.append(s0.a());
        stringBuffer.append(o.moon);
        try {
            jA = k0.a();
        } catch (Exception unused) {
            jA = 0;
        }
        if (jA > 0) {
            stringBuffer.append(jA);
            stringBuffer.append(o.moon);
        } else {
            stringBuffer.append("");
            stringBuffer.append(o.moon);
        }
        stringBuffer.append(o.moon);
        stringBuffer.append(o.moon);
        stringBuffer.append(com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b"));
        stringBuffer.append(o.moon);
        stringBuffer.append(com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("c"));
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.j());
        String strA = gVarD != null ? gVarD.a() : "";
        stringBuffer.append(o.moon);
        stringBuffer.append(strA);
        stringBuffer.append(o.moon);
        stringBuffer.append(u0.a());
        stringBuffer.append(o.moon);
        String strC = u0.c();
        if (TextUtils.isEmpty(strC)) {
            strC = "";
        }
        stringBuffer.append(strC);
        stringBuffer.append(o.moon);
        stringBuffer.append(u0.c(str));
        stringBuffer.append(o.moon);
        if (gVarD != null && gVarD.s0() == 1 && com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            stringBuffer.append(a.a(7, gVarD, context));
        }
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.D());
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.D(context));
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.B() + "");
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.e(com.mbridge.msdk.foundation.controller.c.m().i()) + "");
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.C());
        stringBuffer.append(o.moon);
        stringBuffer.append(com.mbridge.msdk.foundation.controller.authoritycontroller.b.i() ? "1" : "2");
        stringBuffer.append(o.moon);
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            stringBuffer.append(a.a(8, gVarD, context));
        }
        stringBuffer.append(o.moon);
        stringBuffer.append("");
        stringBuffer.append(o.moon);
        stringBuffer.append("");
        stringBuffer.append(o.moon);
        stringBuffer.append("");
        stringBuffer.append(o.moon);
        stringBuffer.append("1");
        stringBuffer.append(o.moon);
        stringBuffer.append(com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c());
        stringBuffer.append(o.moon);
        if (l0.y() != 0) {
            stringBuffer.append(l0.y() + "");
        }
        if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
            stringBuffer.append(o.moon);
            stringBuffer.append(1);
        } else {
            stringBuffer.append(o.moon);
            stringBuffer.append("");
        }
        stringBuffer.append(o.moon);
        stringBuffer.append("");
        stringBuffer.append(o.moon);
        stringBuffer.append(str2);
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.r(context));
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.q(context));
        stringBuffer.append(o.moon);
        stringBuffer.append(f.e());
        stringBuffer.append(o.moon);
        stringBuffer.append(f.a());
        stringBuffer.append(o.moon);
        stringBuffer.append(com.mbridge.msdk.util.c.b);
        stringBuffer.append(o.moon);
        stringBuffer.append("");
        stringBuffer.append(o.moon);
        stringBuffer.append(f0.a().b());
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.k(context));
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.u(context));
        stringBuffer.append(o.moon);
        stringBuffer.append(l0.o(context));
        return j0.b(stringBuffer.toString());
    }

    public static void a(Context context, String str, long j) {
        w0.b(context, str, Long.valueOf(j));
    }

    public static boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        for (String str3 : str.split("-")) {
            if (!TextUtils.isEmpty(str3) && str3.length() > 2 && str3.startsWith("{") && str3.endsWith("}")) {
                String strSubstring = str3.substring(1, str3.length() - 1);
                Map<String, String> map = a;
                if (map != null && map.containsKey(strSubstring)) {
                    String strValueOf = String.valueOf(a.get(strSubstring));
                    if (!TextUtils.isEmpty(strValueOf)) {
                        str = str.replace(str3, strValueOf + "");
                    }
                } else if (BidConstants.BID_FILTER_KEY_NETWORK.equals(str3)) {
                    str = str.replace(str3, l0.s(com.mbridge.msdk.foundation.controller.c.m().d()) + "");
                }
            }
        }
        return str.equals(str2);
    }

    private static void a(int i, JSONObject jSONObject, int i2, int i3) {
        try {
            Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
            if (contextD != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("key", "2000122");
                jSONObject2.put(m.oonm, i);
                jSONObject2.put("network_type", l0.s(contextD));
                jSONObject2.put("timeout", i2);
                if (jSONObject != null && jSONObject.length() > 0) {
                    jSONObject2.put("hitNode", jSONObject);
                }
                jSONObject2.put("hitRate", i3);
                Map<String, String> map = a;
                if (map != null) {
                    if (map.containsKey(BidConstants.BID_FILTER_KEY_UNIT_ID)) {
                        jSONObject2.put("unit_id", a.get(BidConstants.BID_FILTER_KEY_UNIT_ID));
                    }
                    if (a.containsKey(BidConstants.BID_FILTER_KEY_PLACEMENT_ID)) {
                        jSONObject2.put("placementId", a.get(BidConstants.BID_FILTER_KEY_PLACEMENT_ID));
                    }
                    if (a.containsKey(BidConstants.BID_FILTER_KEY_AD_TYPE)) {
                        jSONObject2.put("adType", a.get(BidConstants.BID_FILTER_KEY_AD_TYPE));
                    }
                }
                d.b().a(jSONObject2);
            }
        } catch (Throwable th) {
            p0.b("BidCommon", th.getMessage());
        }
    }

    private static void a(String str, int i) {
        e eVar = new e();
        eVar.a(m.oonm, Integer.valueOf(i));
        eVar.a(m.m0, str);
        d.b().b(n.n, eVar);
    }
}
