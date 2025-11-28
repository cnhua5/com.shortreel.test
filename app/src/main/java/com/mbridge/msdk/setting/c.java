package com.mbridge.msdk.setting;

import com.thinkup.expressad.om.o.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c {
    private String A;
    private int D;
    private int E;
    private int I;
    private String K;
    private int N;
    private List<Integer> b;
    private List<Integer> c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private long k;
    private long l;
    private int m;
    private int n;
    private int o;
    private long p;
    private long q;
    private int r;
    private String s;
    private int t;
    private int u;
    private String z;
    private String a = "";
    private int j = 0;
    private int v = 30;
    private int w = 1;
    private int x = 10;
    private int y = 60;
    private int B = 1;
    private String C = "";
    private int F = 100;
    private int G = 60;
    private int H = 5000;
    private int J = 1;
    private String L = "";
    private String M = "";

    public static l a(JSONObject jSONObject) {
        l lVar;
        l lVar2 = null;
        if (jSONObject != null) {
            try {
                lVar = new l();
            } catch (Exception e) {
                e = e;
            }
            try {
                lVar.e(jSONObject.optString("unitId"));
                lVar.a(jSONObject.optString(m.nno0));
                lVar.f(jSONObject.optString("rid"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adSourceList");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                    }
                    lVar.a(arrayList);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("ad_source_timeout");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray2.optInt(i2)));
                    }
                    lVar.b(arrayList2);
                }
                lVar.x(jSONObject.optInt(m.mo0));
                lVar.c(jSONObject.optInt("aqn"));
                lVar.b(jSONObject.optInt("acn"));
                lVar.z(jSONObject.optInt(m.mn0));
                int i3 = 1;
                lVar.o(jSONObject.optInt(m.mno, 1));
                lVar.w(jSONObject.optInt(m.mnm, 5000));
                lVar.c(jSONObject.optLong("current_time"));
                lVar.r(jSONObject.optInt("offset"));
                lVar.d(jSONObject.optLong("dlct", m.mmm));
                lVar.d(jSONObject.optInt(m.omom, 0));
                lVar.k(jSONObject.optInt("dlnet", 2));
                lVar.c(jSONObject.optString(m.oomm));
                lVar.f(jSONObject.optInt(m.oomn));
                lVar.b(jSONObject.optLong(m.oon0, m.om0m));
                lVar.a(jSONObject.optLong(m.oono, 300L));
                lVar.u(jSONObject.optInt("ready_rate", 100));
                lVar.g(jSONObject.optInt("cd_rate", 0));
                lVar.i(jSONObject.optInt("content", 1));
                lVar.m(jSONObject.optInt(m.m0om, 0));
                lVar.l(jSONObject.optInt(m.mm0n, 1));
                lVar.b(jSONObject.optString(m.mm0o, ""));
                lVar.t(jSONObject.optInt("playclosebtn_tm", -1));
                lVar.s(jSONObject.optInt("play_ctdown", 0));
                lVar.h(jSONObject.optInt("close_alert", 0));
                lVar.n(jSONObject.optInt(m.mmnn, 30));
                lVar.v(jSONObject.optInt(m.no0n, 60));
                lVar.e(jSONObject.optInt(m.nooo, 0));
                int iOptInt = jSONObject.optInt("tmorl", 1);
                if (iOptInt <= 2 && iOptInt > 0) {
                    i3 = iOptInt;
                }
                lVar.y(i3);
                lVar.d(jSONObject.optString("placementid", ""));
                lVar.p(jSONObject.optInt("ltafemty", 10));
                lVar.q(jSONObject.optInt("ltorwc", 60));
                lVar.g(jSONObject.optString("vtag", ""));
                return lVar;
            } catch (Exception e2) {
                e = e2;
                lVar2 = lVar;
                e.printStackTrace();
                return lVar2;
            }
        }
        return lVar2;
    }

    public int A() {
        return this.D;
    }

    public int B() {
        return this.E;
    }

    public int C() {
        return this.F;
    }

    public int D() {
        return this.G;
    }

    public int E() {
        return this.H;
    }

    public int F() {
        return this.I;
    }

    public int G() {
        return this.J;
    }

    public String H() {
        return this.K;
    }

    public String I() {
        return this.L;
    }

    public String J() {
        return this.M;
    }

    public int K() {
        return this.N;
    }

    public int L() {
        return this.g;
    }

    public JSONObject M() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            List<Integer> listB = b();
            if (listB != null && listB.size() > 0) {
                int size = listB.size();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < size; i++) {
                    jSONArray.put(listB.get(i));
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            List<Integer> listC = c();
            if (listC != null && listC.size() > 0) {
                int size2 = listC.size();
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 = 0; i2 < size2; i2++) {
                    jSONArray2.put(listC.get(i2));
                }
                jSONObject.put("ad_source_timeout", jSONArray2);
            }
            jSONObject.put(m.mo0, F());
            jSONObject.put("aqn", f());
            jSONObject.put("acn", e());
            jSONObject.put(m.mn0, K());
            jSONObject.put("current_time", o());
            jSONObject.put("offset", y());
            jSONObject.put("dlct", p());
            jSONObject.put(m.omom, L());
            jSONObject.put("dlnet", q());
            jSONObject.put(m.oomm, x());
            jSONObject.put(m.oomn, h());
            jSONObject.put(m.oon0, k());
            jSONObject.put(m.oono, j());
            jSONObject.put("ready_rate", C());
            jSONObject.put("content", m());
            jSONObject.put(m.m0om, s());
            jSONObject.put(m.mm0n, r());
            jSONObject.put(m.mm0o, w());
            jSONObject.put("playclosebtn_tm", B());
            jSONObject.put("play_ctdown", A());
            jSONObject.put("close_alert", l());
            jSONObject.put(m.nooo, g());
            jSONObject.put(m.no0n, D());
            jSONObject.put(m.non0, n());
            jSONObject.put(m.nonm, d());
            jSONObject.put("tmorl", G());
            jSONObject.put("unitId", H());
            jSONObject.put("placementid", z());
            jSONObject.put("ltafemty", u());
            jSONObject.put("ltorwc", v());
            jSONObject.put("vtag", J());
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public List<Integer> b() {
        return this.b;
    }

    public void c(String str) {
        this.A = str;
    }

    public void d(int i) {
        this.g = i;
    }

    public int e() {
        return this.e;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.h;
    }

    public int h() {
        return this.i;
    }

    public int i() {
        return this.j;
    }

    public long j() {
        return this.k;
    }

    public long k() {
        return this.l;
    }

    public int l() {
        return this.m;
    }

    public int m() {
        return this.n;
    }

    public int n() {
        return this.o;
    }

    public long o() {
        return this.p;
    }

    public long p() {
        return this.q;
    }

    public int q() {
        return this.r;
    }

    public int r() {
        return this.t;
    }

    public int s() {
        return this.u;
    }

    public int t() {
        return this.w;
    }

    public String toString() {
        List<Integer> list = this.b;
        String str = "";
        if (list != null && list.size() > 0) {
            Iterator<Integer> it = this.b.iterator();
            while (it.hasNext()) {
                str = str + it.next() + ",";
            }
        }
        return "offset = " + y() + " unitId = " + this.K + " fbPlacementId = " + this.s + str;
    }

    public int u() {
        return this.x;
    }

    public int v() {
        return this.y;
    }

    public String w() {
        return this.z;
    }

    public String x() {
        return this.A;
    }

    public void y(int i) {
        this.J = i;
    }

    public String z() {
        return this.C;
    }

    public void b(List<Integer> list) {
        this.c = list;
    }

    public List<Integer> c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public void e(int i) {
        this.h = i;
    }

    public void f(int i) {
        this.i = i;
    }

    public void g(int i) {
        this.j = i;
    }

    public void h(int i) {
        this.m = i;
    }

    public void i(int i) {
        this.n = i;
    }

    public void j(int i) {
        this.o = i;
    }

    public void k(int i) {
        this.r = i;
    }

    public void l(int i) {
        this.t = i;
    }

    public void m(int i) {
        this.u = i;
    }

    public void n(int i) {
        this.v = i;
    }

    public void o(int i) {
        this.w = i;
    }

    public void p(int i) {
        this.x = i;
    }

    public void q(int i) {
        this.y = i;
    }

    public void r(int i) {
        this.B = i;
    }

    public void s(int i) {
        this.D = i;
    }

    public void t(int i) {
        this.E = i;
    }

    public void u(int i) {
        this.F = i;
    }

    public void v(int i) {
        this.G = i;
    }

    public void w(int i) {
        this.H = i;
    }

    public void x(int i) {
        this.I = i;
    }

    public int y() {
        return this.B;
    }

    public void z(int i) {
        this.N = i;
    }

    public void b(int i) {
        this.e = i;
    }

    public void c(int i) {
        this.f = i;
    }

    public void d(long j) {
        this.q = j;
    }

    public void e(String str) {
        this.K = str;
    }

    public void f(String str) {
        this.L = str;
    }

    public void g(String str) {
        this.M = str;
    }

    public void b(long j) {
        this.l = j;
    }

    public void c(long j) {
        this.p = j;
    }

    public void d(String str) {
        this.C = str;
    }

    public void b(String str) {
        this.z = str;
    }

    public String a() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
        com.mbridge.msdk.foundation.controller.a.r.put(this.K, str);
    }

    public void a(List<Integer> list) {
        this.b = list;
    }

    public void a(int i) {
        this.d = i;
    }

    public void a(long j) {
        this.k = j;
    }
}
