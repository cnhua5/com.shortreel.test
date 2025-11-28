package com.thinkup.expressad.foundation.o0;

import android.net.Uri;
import android.text.TextUtils;
import com.thinkup.expressad.foundation.m0.oom;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class mm extends com.thinkup.expressad.out.oo implements com.thinkup.expressad.on.o, Serializable {
    public static final String mnmm = "mm";
    public static final String mnmn = "apk_alt";
    public static final String mnn0 = "disableApkAlt";
    public static final String mnnm = "ntbarpt";
    public static final String mnnn = "ntbarpasbl";
    public static final String mnno = "apk_info";
    private static final long n0 = 1;
    public static final String n000 = "atat_type";
    public static final String n00m = "ttc";
    public static final String n00n = "ttc_ct";
    public static final String n00o = "akdlui";
    public static final String n0m0 = "ttc_ct2";
    public static final String n0mm = "gh_path";
    public static final String n0mn = "bind_id";
    public static final String n0mo = "gh_id";
    public static final String n0n0 = "mark";
    public static final int n0nm = 604800;
    public static final int n0nn = 1800;
    public static final String n0no = "isPost";
    public static final String n0o0 = "ttc_pe";
    public static final String n0om = "adv_id";
    public static final String n0on = "ttc_type";
    public static final String n0oo = "ttc_po";
    public static final String no00 = "apk_download_start";
    public static final String no0m = "apk_install";
    public static final String no0n = "loopback";
    public static final String no0o = "apk_download_end";
    public static final String noo0 = "domain";
    public static final String noom = "value";
    public static final String nooo = "key";
    private String mm;
    private String mn;
    private String mo;
    private int nm;
    private String nn;
    private m o0;
    private int o00;
    private String o0m;
    private String o0n;
    private Map<String, String> o0o;
    private int oo0;
    private com.thinkup.expressad.m.o.m oom;
    private int ooo;
    private int o = 0;
    private int m = 0;
    private String n = "";
    private int oo = 0;
    private int om = 0;
    private int on = 0;
    private String m0 = "";
    private boolean no = false;

    private void m(int i) {
        this.o = i;
    }

    private void m0(int i) {
        this.oo0 = i;
    }

    private void mo(int i) {
        this.nm = i;
    }

    private void n(int i) {
        this.oo = i;
    }

    private void o(m mVar) {
        this.o0 = mVar;
    }

    private void o0(int i) {
        this.om = i;
    }

    private void om(String str) {
        this.nn = str;
    }

    private void on(int i) {
        this.ooo = i;
    }

    private void oo(int i) {
        this.on = i;
    }

    public com.thinkup.expressad.m.o.m o000() {
        return this.oom;
    }

    public final int om00() {
        return this.oo;
    }

    public final int om0m() {
        return this.on;
    }

    public final String om0n() {
        return this.m0;
    }

    public final int om0o() {
        return this.om;
    }

    public final int omm0() {
        return this.o00;
    }

    public final int ommm() {
        return this.oo0;
    }

    public final String ommn() {
        return this.o0n;
    }

    public final int ommo() {
        return this.ooo;
    }

    public final int omn0() {
        return this.nm;
    }

    public final boolean omno() {
        return this.no;
    }

    public final String omo0() {
        return this.mo;
    }

    @Deprecated
    public final String omom() {
        return this.mn;
    }

    public final String omon() {
        return this.nn;
    }

    public final String omoo() {
        return this.mm;
    }

    public final String oom(String str) {
        Map<String, String> map;
        try {
            if (TextUtils.isEmpty(str) || (map = this.o0o) == null || map.size() <= 0) {
                return str;
            }
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            String str2 = map.get("domain");
            if (TextUtils.isEmpty(host) || !host.contains(str2)) {
                return str;
            }
            String str3 = map.get("key");
            String str4 = map.get("value");
            if (!str.contains(str3) && TextUtils.isEmpty(uri.getQueryParameter(str3)) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                return str + "&" + str3 + "=" + str4;
            }
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return str;
            }
            return str.replace(str3 + "=" + (TextUtils.isEmpty(uri.getQueryParameter(str3)) ? "" : uri.getQueryParameter(str3)), str3 + "=" + str4);
        } catch (Throwable unused) {
            return str;
        }
    }

    public final int oonm() {
        return this.m;
    }

    public final int oonn() {
        return this.o;
    }

    public final m oono() {
        return this.o0;
    }

    private void m(String str) {
        this.mo = str;
    }

    private static Map<String, String> m0(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            HashMap map = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject(str);
                map.put("domain", jSONObject.getString("domain"));
                map.put("key", jSONObject.getString("key"));
                map.put("value", jSONObject.getString("value"));
                return map;
            } catch (Throwable unused) {
                return map;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    private void n(String str) {
        this.mm = str;
    }

    private void o(int i) {
        this.m = i;
    }

    private void o0(String str) {
        this.mn = str;
    }

    private void om(int i) {
        this.o00 = i;
    }

    private void on(String str) {
        this.o0n = str;
    }

    private void oo(String str) {
        this.o0m = str;
    }

    private String m() {
        return this.o0m;
    }

    private static JSONObject n(JSONObject jSONObject, o0 o0Var) throws JSONException {
        if (o0Var == null) {
            return jSONObject;
        }
        jSONObject.put(n00m, ((mm) o0Var).no);
        jSONObject.put(n00n, ((mm) o0Var).nm);
        jSONObject.put(n0om, ((mm) o0Var).o0n);
        jSONObject.put("ttc_type", ((mm) o0Var).oo0);
        jSONObject.put(n0m0, ((mm) o0Var).ooo);
        jSONObject.put("gh_id", ((mm) o0Var).mo);
        jSONObject.put("gh_path", com.thinkup.core.express.o.o.o(((mm) o0Var).mm));
        jSONObject.put("bind_id", ((mm) o0Var).mn);
        jSONObject.put(mnmn, ((mm) o0Var).o);
        jSONObject.put(mnn0, ((mm) o0Var).m);
        m mVar = ((mm) o0Var).o0;
        if (mVar != null) {
            jSONObject.put(mnno, mVar.on());
        }
        jSONObject.put(n0n0, ((mm) o0Var).nn);
        jSONObject.put(n0no, ((mm) o0Var).o00);
        jSONObject.put("nv_t2", o0Var.omo());
        jSONObject.put(mnnn, ((mm) o0Var).om);
        jSONObject.put(mnnm, ((mm) o0Var).oo);
        jSONObject.put(n000, ((mm) o0Var).on);
        jSONObject.put(n00o, ((mm) o0Var).m0);
        return jSONObject;
    }

    private void o(String str) {
        this.m0 = str;
    }

    public static o0 m(JSONObject jSONObject, o0 o0Var) {
        if (jSONObject == null) {
            return null;
        }
        try {
            ((mm) o0Var).no = jSONObject.optBoolean(n00m);
            ((mm) o0Var).nm = jSONObject.optInt(n00n, 604800);
            ((mm) o0Var).o0n = jSONObject.optString(n0om);
            ((mm) o0Var).oo0 = jSONObject.optInt("ttc_type", 3);
            ((mm) o0Var).ooo = jSONObject.optInt(n0m0, 1800);
            ((mm) o0Var).nn = jSONObject.optString(n0n0);
            ((mm) o0Var).o00 = jSONObject.optInt(n0no);
            try {
                if (jSONObject.has(no0n)) {
                    String strOptString = jSONObject.optString(no0n);
                    if (!TextUtils.isEmpty(strOptString)) {
                        ((mm) o0Var).o0m = strOptString;
                        ((mm) o0Var).o0o = m0(strOptString);
                    }
                }
            } catch (Exception unused) {
            }
            String strOptString2 = jSONObject.optString("gh_id");
            if (!TextUtils.isEmpty(strOptString2)) {
                ((mm) o0Var).mo = strOptString2;
                String strOptString3 = jSONObject.optString("gh_path");
                if (!TextUtils.isEmpty(strOptString3)) {
                    ((mm) o0Var).mm = com.thinkup.core.express.o.o.m(strOptString3);
                }
                ((mm) o0Var).mn = jSONObject.optString("bind_id");
            }
            o0Var.oo(jSONObject.optString("cam_html"));
            o0Var.m(jSONObject.optString("cam_html"));
            ((mm) o0Var).o = jSONObject.optInt(mnmn, 0);
            ((mm) o0Var).m = jSONObject.optInt(mnn0, 0);
            ((mm) o0Var).o0 = m.o(jSONObject.optString(mnno));
            ((mm) o0Var).om = jSONObject.optInt(mnnn, 0);
            ((mm) o0Var).oo = jSONObject.optInt(mnnm, 0);
            ((mm) o0Var).on = jSONObject.optInt(n000, 0);
            ((mm) o0Var).m0 = jSONObject.optString(n00o, "");
            return o0Var;
        } catch (Exception e) {
            e.printStackTrace();
            e.getLocalizedMessage();
            return o0Var;
        }
    }

    private Map<String, String> o() {
        return this.o0o;
    }

    private void o(Map<String, String> map) {
        this.o0o = map;
    }

    private void o(boolean z) {
        this.no = z;
    }

    public void o(com.thinkup.expressad.m.o.m mVar) {
        this.oom = mVar;
    }

    public static o0 o(JSONObject jSONObject, o0 o0Var) {
        if (jSONObject == null) {
            return null;
        }
        try {
            ((mm) o0Var).no = jSONObject.optBoolean(n00m);
            ((mm) o0Var).nm = jSONObject.optInt(n00n, 604800);
            ((mm) o0Var).o0n = jSONObject.optString(n0om);
            ((mm) o0Var).oo0 = jSONObject.optInt("ttc_type", 3);
            ((mm) o0Var).ooo = jSONObject.optInt(n0m0, 1800);
            o0Var.o(System.currentTimeMillis());
            o0Var.no(jSONObject.optString("html_url"));
            o0Var.nm(jSONObject.optString("end_screen_url"));
            ((mm) o0Var).nn = jSONObject.optString(n0n0);
            ((mm) o0Var).o00 = jSONObject.optInt(n0no);
            try {
                if (jSONObject.has(no0n)) {
                    String strOptString = jSONObject.optString(no0n);
                    if (!TextUtils.isEmpty(strOptString)) {
                        ((mm) o0Var).o0m = strOptString;
                        ((mm) o0Var).o0o = m0(strOptString);
                    }
                }
            } catch (Exception unused) {
            }
            String strOptString2 = jSONObject.optString("gh_id");
            if (!TextUtils.isEmpty(strOptString2)) {
                ((mm) o0Var).mo = strOptString2;
                String strOptString3 = jSONObject.optString("gh_path");
                if (!TextUtils.isEmpty(strOptString3)) {
                    ((mm) o0Var).mm = com.thinkup.core.express.o.o.m(strOptString3);
                }
                ((mm) o0Var).mn = jSONObject.optString("bind_id");
            }
            ((mm) o0Var).o = jSONObject.optInt(mnmn, 0);
            ((mm) o0Var).m = jSONObject.optInt(mnn0, 0);
            ((mm) o0Var).o0 = m.o(jSONObject.optString(mnno));
            ((mm) o0Var).om = jSONObject.optInt(mnnn, 0);
            ((mm) o0Var).oo = jSONObject.optInt(mnnm, 0);
            ((mm) o0Var).on = jSONObject.optInt(n000, 0);
            ((mm) o0Var).m0 = jSONObject.optString(n00o, "");
            return o0Var;
        } catch (Exception e) {
            e.printStackTrace();
            e.getLocalizedMessage();
            return o0Var;
        }
    }

    public final boolean m(o0 o0Var) {
        boolean z = this.o == 1 && o0Var.mn0() == 3 && ((mm) o0Var).m != 1;
        if (z) {
            try {
                if (oom.o(com.thinkup.core.common.n.o0n.m().on(), on0o())) {
                    return false;
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return z;
    }

    public static String o(oo ooVar, o0 o0Var, String str) {
        if (ooVar != null && !TextUtils.isEmpty(str)) {
            try {
                HashMap<String, String> mapO = ooVar.o();
                if (mapO != null) {
                    mapO.entrySet().iterator();
                    for (Map.Entry<String, String> entry : mapO.entrySet()) {
                        String key = entry.getKey();
                        str = str.replaceAll("\\{" + key + "\\}", entry.getValue());
                    }
                }
                HashMap<String, String> mapOmn = o0Var.omn();
                if (mapOmn != null) {
                    mapOmn.entrySet().iterator();
                    for (Map.Entry<String, String> entry2 : mapOmn.entrySet()) {
                        String key2 = entry2.getKey();
                        str = str.replaceAll("\\{" + key2 + "\\}", entry2.getValue());
                    }
                }
                HashMap<String, String> mapM = ooVar.m();
                if (mapM != null) {
                    for (Map.Entry<String, String> entry3 : mapM.entrySet()) {
                        String key3 = entry3.getKey();
                        str = str.replaceAll("\\{" + key3 + "\\}", entry3.getValue());
                    }
                }
                str = str.replaceAll("\\{c\\}", URLEncoder.encode(ooVar.oo(), com.thinkup.expressad.foundation.on.o.moo0));
                Matcher matcher = Pattern.compile("=\\{.*?\\}").matcher(str);
                while (matcher.find()) {
                    str = str.replace(matcher.group(0), "=");
                }
                return str;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return str;
    }
}
