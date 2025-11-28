package com.tramini.plugin.m;

import android.text.TextUtils;
import com.thinkup.core.common.n0.oo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class m extends com.tramini.plugin.m.o {
    public static final String o = "m";
    private String m;
    private String m0;
    private String mm;
    private String mn;
    private String mo;
    private long n;
    private String n0;
    private int nm;
    private int nn;
    private String no;
    private List o0;
    private String o00;
    private String o0m;
    private String o0n;
    private String o0o;
    private String om;
    private String on;
    private ConcurrentHashMap<String, com.tramini.plugin.o.o0.n> oo;

    public static class o {
        public static String m = "n_cache";
        private static String m0 = "att_sw";
        private static String mm = "pltk_addr";
        private static String mn = "cn_plst_addr";
        private static String mo = "plst_addr";
        private static String n = "si";
        private static String n0 = "cn_pltk_addr";
        public static String o = "cached";
        private static String o0 = "scto";
        private static String om = "nl";
        private static String on = "t_sw";
        private static String oo = "tf";
    }

    private void o(int i) {
        this.nn = i;
    }

    private String o0m() {
        return this.o0m;
    }

    private String o0n() {
        return this.o0n;
    }

    private String o0o() {
        return this.mn;
    }

    public final int m() {
        return this.nn;
    }

    public final String m0() {
        return this.on;
    }

    public final String mm() {
        return this.mo;
    }

    public final String mn() {
        return this.mm;
    }

    public final String mo() {
        return this.m0;
    }

    public final String n() {
        return this.m;
    }

    public final String n0() {
        return this.n0;
    }

    public final int nm() {
        return this.nm;
    }

    public final String nn() {
        return this.o00;
    }

    public final String no() {
        return this.no;
    }

    public final long o0() {
        return this.n;
    }

    public final String o00() {
        return this.o0o;
    }

    public final ConcurrentHashMap<String, com.tramini.plugin.o.o0.n> om() {
        return this.oo;
    }

    public final String on() {
        return this.om;
    }

    public final List<String> oo() {
        return this.o0;
    }

    private void m(String str) {
        this.m = str;
    }

    private void m0(String str) {
        this.mn = str;
    }

    private void mm(String str) {
        this.no = str;
    }

    private void mn(String str) {
        this.o00 = str;
    }

    private void mo(String str) {
        this.n0 = str;
    }

    private void n(String str) {
        this.om = str;
    }

    private void n0(String str) {
        this.o0o = str;
    }

    private void nm(String str) {
        this.o0n = str;
    }

    private void no(String str) {
        this.o0m = str;
    }

    private void o(long j) {
        this.n = j;
    }

    private void o0(String str) {
        this.on = str;
    }

    private void om(String str) {
        this.mo = str;
    }

    private void on(String str) {
        this.mm = str;
    }

    private void oo(String str) {
        this.m0 = str;
    }

    private void m(int i) {
        this.nm = i;
    }

    private void o(List list) {
        this.o0 = list;
    }

    private void o(ConcurrentHashMap<String, com.tramini.plugin.o.o0.n> concurrentHashMap) {
        this.oo = concurrentHashMap;
    }

    public static m o(String str) {
        JSONArray jSONArray;
        int length;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        m mVar = new m();
        try {
            JSONObject jSONObject = new JSONObject(str);
            mVar.m(jSONObject);
            mVar.n(jSONObject);
            mVar.o0(jSONObject);
            if (jSONObject.isNull(o.n)) {
                mVar.m = "";
            } else {
                mVar.m = jSONObject.optString(o.n);
            }
            if (jSONObject.isNull(o.o0)) {
                mVar.n = 3600000L;
            } else {
                mVar.n = jSONObject.optInt(o.o0);
            }
            if (jSONObject.isNull(o.m0)) {
                mVar.nn = 0;
            } else {
                mVar.nn = jSONObject.optInt(o.m0);
            }
            if (!jSONObject.isNull(o.mo)) {
                mVar.o00 = jSONObject.optString(o.mo);
            }
            if (!jSONObject.isNull(o.mm)) {
                mVar.o0o = jSONObject.optString(o.mm);
            }
            if (!jSONObject.isNull(o.mn)) {
                mVar.o0m = jSONObject.optString(o.mn);
            }
            if (!jSONObject.isNull(o.n0)) {
                mVar.o0n = jSONObject.optString(o.n0);
            }
            if (!jSONObject.isNull(o.oo)) {
                ConcurrentHashMap<String, com.tramini.plugin.o.o0.n> concurrentHashMap = new ConcurrentHashMap<>();
                try {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString(o.oo));
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        try {
                            String next = itKeys.next();
                            com.tramini.plugin.o.o0.n nVar = new com.tramini.plugin.o.o0.n();
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                            nVar.o0 = jSONObjectOptJSONObject.optString("pml");
                            nVar.o = jSONObjectOptJSONObject.optString("uu");
                            nVar.m = jSONObjectOptJSONObject.optInt("dmin");
                            nVar.n = jSONObjectOptJSONObject.optInt("dmax");
                            if (jSONObjectOptJSONObject.has("p_s") && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("p_s"))) {
                                nVar.oo = new JSONArray(jSONObjectOptJSONObject.optString("p_s"));
                            }
                            concurrentHashMap.put(next, nVar);
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                }
                mVar.oo = concurrentHashMap;
            }
            if (!jSONObject.isNull(o.om)) {
                JSONObject jSONObject3 = new JSONObject(jSONObject.optString(o.om));
                mVar.om = jSONObject3.optString("p1");
                mVar.on = jSONObject3.optString(oo.n0o);
                mVar.m0 = jSONObject3.optString("p3");
                mVar.mo = jSONObject3.optString("p4");
                mVar.mm = jSONObject3.optString("p5");
                mVar.mn = jSONObject3.optString("p6");
                mVar.n0 = jSONObject3.optString("p7");
                mVar.no = jSONObject3.optString("p8");
                if (!jSONObject3.isNull("notifications") && (length = (jSONArray = new JSONArray(jSONObject3.optString("notifications"))).length()) > 0) {
                    ArrayList arrayList = new ArrayList(length);
                    for (int i = 0; i < length; i++) {
                        arrayList.add(jSONArray.optString(i));
                    }
                    mVar.o0 = arrayList;
                }
            }
            if (jSONObject.isNull(o.on)) {
                mVar.nm = 0;
            } else {
                mVar.nm = jSONObject.optInt(o.on);
            }
            return mVar;
        } catch (JSONException unused3) {
            return null;
        }
    }
}
