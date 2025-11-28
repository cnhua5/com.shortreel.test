package com.thinkup.expressad.foundation.on.on.o;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class oo implements Serializable, Cloneable {
    private Map<String, Map<String, String>> m;
    private long m0;
    private int mm;
    private String mn;
    private String mo;
    private Map<String, Map<String, String>> n;
    private String n0;
    private String nm;
    private String nn;
    private String no;
    private boolean o;
    private Map<String, Long> o0;
    private String o00;
    private String o0m;
    private String o0n;
    private String o0o;
    private String om;
    private boolean om0;
    private boolean omm;
    private boolean omn;
    private boolean omo;
    private List<com.thinkup.expressad.foundation.o0.o0> on;
    private com.thinkup.expressad.foundation.o0.o0 on0;
    private List<com.thinkup.expressad.foundation.o0.o0> ono;
    private com.thinkup.expressad.foundation.oo.n oo;
    private String oo0;
    private int oom;
    private int oon;
    private String ooo;

    public oo() {
        this.o = false;
        this.m = new HashMap();
        this.n = new HashMap();
        this.o0 = new HashMap();
        this.om = "";
        this.oom = -1;
        this.om0 = false;
        this.omm = false;
    }

    private void m(String str) {
        this.oo0 = str;
    }

    private List<com.thinkup.expressad.foundation.o0.o0> m0() {
        return this.on;
    }

    private com.thinkup.expressad.foundation.o0.o0 mm() {
        return this.on0;
    }

    private List<com.thinkup.expressad.foundation.o0.o0> mn() {
        return this.ono;
    }

    private String mo() {
        return this.om;
    }

    private boolean n() {
        return this.o;
    }

    private long n0() {
        return this.m0;
    }

    private int nm() {
        return this.mm;
    }

    private String nn() {
        return this.mn;
    }

    private String no() {
        Map<String, String> map;
        if (!TextUtils.isEmpty(this.mo)) {
            return this.mo;
        }
        try {
            if (TextUtils.isEmpty(this.mo)) {
                String str = this.om + this.ooo;
                Map<String, Map<String, String>> map2 = this.m;
                if (map2 != null && map2.containsKey(str) && (map = this.m.get(str)) != null && map.containsKey("unit_id")) {
                    this.mo = map.get("unit_id");
                }
            }
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
        return this.mo;
    }

    private void o(boolean z) {
        this.om0 = z;
    }

    private boolean o0() {
        return this.om0;
    }

    private String o00() {
        return this.n0;
    }

    private String o0m() {
        return this.o0o;
    }

    private int o0n() {
        return this.oon;
    }

    private String o0o() {
        return this.nm;
    }

    private String om() {
        return this.ooo;
    }

    private Map<String, Map<String, String>> om0() {
        return this.m;
    }

    private boolean omm() {
        return this.omo;
    }

    private boolean omn() {
        return this.omm;
    }

    private Map<String, Map<String, String>> omo() {
        return this.n;
    }

    private String on() {
        return this.oo0;
    }

    private boolean on0() {
        return this.omn;
    }

    private String ono() {
        return this.nn;
    }

    private int oo() {
        return this.oom;
    }

    private String oo0() {
        return this.o0m;
    }

    private void oom() {
        Map<String, Map<String, String>> map = this.m;
        if (map != null) {
            map.clear();
        }
        Map<String, Map<String, String>> map2 = this.n;
        if (map2 != null) {
            map2.clear();
        }
        List<com.thinkup.expressad.foundation.o0.o0> list = this.ono;
        if (list != null) {
            list.clear();
        }
        this.om = "";
    }

    private com.thinkup.expressad.foundation.oo.n oon() {
        return this.oo;
    }

    private static void ooo() {
    }

    public final Object clone() {
        return super.clone();
    }

    private void m(List<com.thinkup.expressad.foundation.o0.o0> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.ono = list;
    }

    private void m0(String str) {
        this.o0o = str;
    }

    private Map<String, String> mm(String str) {
        com.thinkup.expressad.foundation.oo.n nVar;
        com.thinkup.expressad.foundation.oo.n nVar2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        om omVar = new om();
        try {
            this.ooo = str;
            omVar.o("ts", Long.valueOf(System.currentTimeMillis()));
            if (!TextUtils.isEmpty(no())) {
                omVar.o("unit_id", no());
            }
            int i = this.mm;
            if (i != 0) {
                omVar.o(m.oo, Integer.valueOf(i));
            }
            if (!TextUtils.isEmpty(this.o0m)) {
                omVar.o("hb", this.o0m);
            }
            if (!TextUtils.isEmpty(this.mn)) {
                omVar.o(m.o0o, this.mn);
            }
            if (!TextUtils.isEmpty(str)) {
                omVar.o("key", str);
            }
            if (Arrays.asList(o0.n0).contains(str)) {
                omVar.o(m.om00, this.om0 ? "1" : "2");
            }
            if (n.onm.contains(str) && (nVar2 = this.oo) != null) {
                omVar.o("type", Integer.valueOf(nVar2.o0()));
                omVar.o("reason", nVar2.o());
                if (!TextUtils.isEmpty(nVar2.om())) {
                    omVar.o(m.o00o, nVar2.om());
                    omVar.o(m.o000, Integer.valueOf(nVar2.oo()));
                }
            }
            if (n.onn.contains(str) && (nVar = this.oo) != null && !TextUtils.isEmpty(nVar.om())) {
                omVar.o("type", Integer.valueOf(nVar.oo()));
                omVar.o("reason", nVar.om());
            }
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
        return omVar.o();
    }

    private void mn(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String str2 = this.om + str;
            Map<String, Map<String, String>> map = this.m;
            if (map == null || !map.containsKey(str2)) {
                return;
            }
            this.m.remove(str2);
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
    }

    private void mo(String str) {
        this.o0m = str;
    }

    private void n(String str) {
        this.om = str;
    }

    private long n0(String str) {
        Map<String, Long> map;
        try {
            if (!TextUtils.isEmpty(str) && (map = this.o0) != null && map.containsKey(str)) {
                Long l = this.o0.get(str);
                return System.currentTimeMillis() - (l != null ? l.longValue() : 0L);
            }
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
        return 0L;
    }

    private void nm(String str) {
        this.nn = str;
    }

    private void o0(String str) {
        this.mo = str;
    }

    private void om(String str) {
        this.n0 = str;
    }

    private void on(String str) {
        this.nm = str;
    }

    private void oo(String str) {
        this.mn = str;
    }

    public final void o() {
        this.oom = 2;
    }

    private void n(boolean z) {
        this.omm = z;
    }

    private void o(String str) {
        this.ooo = str;
    }

    private void o0(boolean z) {
        this.omn = z;
    }

    private void o(List<com.thinkup.expressad.foundation.o0.o0> list) {
        this.on = list;
    }

    public final void m() {
        this.mm = 297;
    }

    private void m(boolean z) {
        this.omo = z;
    }

    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.on0 = o0Var;
    }

    private void o(long j) {
        this.m0 = j;
    }

    public final void o(int i) {
        this.oon = i;
    }

    public final void o(String str, om omVar) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String str2 = this.om + str;
            Map<String, Map<String, String>> map2 = this.m;
            if (map2 != null) {
                if (map2.containsKey(str2) && (map = this.m.get(str2)) != null) {
                    map.putAll(omVar.o());
                } else {
                    this.m.put(str2, omVar.o());
                }
            }
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
    }

    private oo(boolean z) {
        this.o = false;
        this.m = new HashMap();
        this.n = new HashMap();
        this.o0 = new HashMap();
        this.om = "";
        this.oom = -1;
        this.om0 = false;
        this.omm = false;
        this.o = z;
    }

    private void no(String str) {
        if (this.o0 == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.o0.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    private void o(String str, om omVar, int i) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || omVar == null) {
            return;
        }
        try {
            String str2 = this.om + "_" + i + "_" + str;
            Map<String, Map<String, String>> map2 = this.n;
            if (map2 != null) {
                if (map2.containsKey(str2) && (map = this.n.get(str2)) != null) {
                    map.putAll(omVar.o());
                } else {
                    this.n.put(str2, omVar.o());
                }
            }
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
    }

    private void o(com.thinkup.expressad.foundation.oo.n nVar) {
        this.oo = nVar;
    }
}
