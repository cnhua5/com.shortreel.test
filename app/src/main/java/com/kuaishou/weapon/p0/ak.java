package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.thinkup.core.common.n.mo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ak {
    public static final String A = "b3JnLnNhbmRyb3Byb3h5LmRyb255";
    public static final String B = "aW8ueHVkd29mdGVuY2VudG1t";
    public static final String C = "Y29tLmp0anNiLnZpcnR1YWxkd3Nx";
    public static final String D = "Y29tLnR4eS5hbnl3aGVyZQ==";
    public static final String E = "Y29tLmRpbmd3ZWkueHVuaWpp";
    public static final String F = "bWUud2Vpc2h1LmV4cA==";
    public static final String G = "Y29tLnZhcmlhYmxlLmFwa2hvb2s=";
    public static final String H = "ZXUuZmFpcmNvZGUueGx1YQ==";
    public static final String I = "Y29tLnRvcGpvaG53dS5tYWdpc2s=";
    public static final String J = "Y29tLndpbmQuY290dGVy";
    public static final String K = "bW9iaS5hY3BtLmluc3BlY2thZ2U=";
    public static final String a = "Y29tLmdpdGh1Yi51aWF1dG9tYXRvcg==";
    public static final String b = "Y29tLmJ1c2NvZGUud2hhdHNpbnB1dA==";
    public static final String c = "b3JnLmF1dG9qcy5hdXRvanM=";
    public static final String d = "ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5pbnN0YWxsZXI=";
    public static final String e = "Y29tLnNhbmZlbmdhbmRyb2lkLmRhdGFmaWx0ZXI=";
    public static final String f = "aXQuZXZpbHNvY2tldC5kc3Bsb2l0";
    public static final String g = "dWsuZGlnaXRhbHNxdWlkLm5ldHNwb29mZXI=";
    public static final String h = "Y29tLm13ci5keg==";
    public static final String i = "Y29tLm1ldGFzcGxvaXQuc3RhZ2U=";
    public static final String j = "Y29tLng4enMuc2FuZGJveA==";
    public static final String k = "Y29tLmYxcGxheWVy";
    public static final String l = "Y29tLmNvZmZhY2UuaXZhZGVy";
    public static final String m = "Y29tLmRldmljZS5lbXVsYXRvci5wcnA=";
    public static final String n = "Y29tLnVuaXF1ZS5tb2JpbGVmYWtlcg==";
    public static final String o = "bmV0LmdkaS5tb2R1bGUuYXBweA==";
    public static final String p = "b3JnLm1va2VlLm1rc2V0dGluZ3M=";
    public static final String q = "Y29tLm1pbmkubGl2ZS5saXZl";
    public static final String r = "dG9wLm5pdW5haWp1bi5ibGFja2JveGEzMg==";
    public static final String s = "dG9wLm5pdW5haWp1bi5ibGFja2JveGE2NA==";
    public static final String t = "dG9wLm5pdW5haWp1bi5ibGFja2RleGEzMg==";
    public static final String u = "dG9wLm5pdW5haWp1bi5ibGFja2RleGE2NA==";
    public static final String v = "aW8udmlydHVhbGFwcC5zYW5kdnhwb3NlZDMy";
    public static final String w = "aW8udmlydHVhbGFwcC5zYW5kdnhwb3NlZDY0";
    public static final String x = "enBwLndqeS56cG9zZWQuaW5zdGFsbGVy";
    public static final String y = "Y29tLnNrLnNwcm9tb3Rlcg==";
    public static final String z = "Y29tLnNlc2FtZS5wcm94eQ==";

    public static String a() {
        try {
            StringBuilder sb = new StringBuilder();
            String[] strArr = {"/data/dalvik-cache/xposed_XResourcesSuperClass.dex", "data/dalvik-cache/xposed_XTypedArraySuperClass.dex", "/system/bin/androVM-prop", "/system/bin/nemuVM-prop", "/system/bin/ldmountsf", "/system/bin/noxspeedup", "/system/bin/nox-vbox-sf", "/system/bin/nox-prop", "/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd", "/system/bin/ttVM-prop", "/system/bin/3btrans", "/system/bin/droid4x-prop", "/ueventd.nox.rc", "/init.nox.rc"};
            for (int i2 = 0; i2 < 20; i2++) {
                sb.append(new File(strArr[i2]).exists() ? "1" : "0");
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    private JSONObject n(Context context) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (a(context, f)) {
                jSONObject.put("0", 1);
            }
            if (a(context, g)) {
                jSONObject.put("1", 1);
            }
            if (a(context, h)) {
                jSONObject.put("2", 1);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONObject o(Context context) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (a(context, a)) {
                jSONObject.put("0", 1);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONObject p(Context context) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (a(context, j)) {
                jSONObject.put("0", 1);
            }
            if (a(context, k)) {
                jSONObject.put("1", 1);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONObject q(Context context) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (a(context, l)) {
                jSONObject.put("0", 1);
            }
            if (a(context, m)) {
                jSONObject.put("1", 1);
            }
            if (a(context, n)) {
                jSONObject.put("2", 1);
            }
            if (a(context, o)) {
                jSONObject.put("3", 1);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONObject r(Context context) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (a(context, p)) {
                jSONObject.put("0", 1);
            }
            if (a(context, q)) {
                jSONObject.put("1", 1);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public int b(Context context) {
        return a(context, i) ? 1 : 0;
    }

    public JSONObject c(Context context) {
        try {
            JSONObject jSONObjectO = o(context);
            if (jSONObjectO == null) {
                return null;
            }
            if (jSONObjectO.length() > 0) {
                return jSONObjectO;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject d(Context context) {
        try {
            JSONObject jSONObjectN = n(context);
            if (jSONObjectN == null) {
                return null;
            }
            if (jSONObjectN.length() > 0) {
                return jSONObjectN;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject e(Context context) {
        try {
            JSONObject jSONObjectP = p(context);
            if (jSONObjectP == null) {
                return null;
            }
            if (jSONObjectP.length() > 0) {
                return jSONObjectP;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject f(Context context) {
        try {
            JSONObject jSONObjectQ = q(context);
            if (jSONObjectQ == null) {
                return null;
            }
            if (jSONObjectQ.length() > 0) {
                return jSONObjectQ;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject g(Context context) {
        try {
            JSONObject jSONObjectR = r(context);
            if (jSONObjectR == null) {
                return null;
            }
            if (jSONObjectR.length() > 0) {
                return jSONObjectR;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject h(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(r);
            arrayList.add(s);
            JSONObject jSONObjectA = a(context, arrayList);
            if (jSONObjectA == null) {
                return null;
            }
            if (jSONObjectA.length() > 0) {
                return jSONObjectA;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject i(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(v);
            arrayList.add(w);
            arrayList.add(J);
            arrayList.add(K);
            JSONObject jSONObjectA = a(context, arrayList);
            if (jSONObjectA == null) {
                return null;
            }
            if (jSONObjectA.length() > 0) {
                return jSONObjectA;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject j(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(x);
            arrayList.add(y);
            arrayList.add(G);
            arrayList.add(H);
            arrayList.add(I);
            JSONObject jSONObjectA = a(context, arrayList);
            if (jSONObjectA == null) {
                return null;
            }
            if (jSONObjectA.length() > 0) {
                return jSONObjectA;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject k(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(z);
            arrayList.add(A);
            JSONObject jSONObjectA = a(context, arrayList);
            if (jSONObjectA == null) {
                return null;
            }
            if (jSONObjectA.length() > 0) {
                return jSONObjectA;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject l(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(B);
            arrayList.add(C);
            arrayList.add(D);
            arrayList.add(E);
            arrayList.add(F);
            JSONObject jSONObjectA = a(context, arrayList);
            if (jSONObjectA == null) {
                return null;
            }
            if (jSONObjectA.length() > 0) {
                return jSONObjectA;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject m(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(t);
            arrayList.add(u);
            JSONObject jSONObjectA = a(context, arrayList);
            if (jSONObjectA == null) {
                return null;
            }
            if (jSONObjectA.length() > 0) {
                return jSONObjectA;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject a(Context context) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", a(context, a) ? 1 : 0);
            jSONObject.put("1", a(context, b) ? 1 : 0);
            jSONObject.put("2", a(context, c) ? 1 : 0);
            jSONObject.put("3", a(context, d) ? 1 : 0);
            jSONObject.put("4", a(context, e) ? 1 : 0);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONObject a(Context context, List<String> list) throws JSONException {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (a(context, list.get(i2))) {
                    jSONObject.put("" + i2, 1);
                }
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a(Context context, String str) throws PackageManager.NameNotFoundException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (!str.contains(mo.on0)) {
                str = new String(c.a(str.getBytes(), 2));
            }
            context.getPackageManager().getApplicationInfo(str, 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
