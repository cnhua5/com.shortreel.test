package com.thinkup.expressad.om;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n {
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 1;
    public static final int o0 = 3;
    private int m00;
    private int m0m;
    private int m0o;
    private String mm;
    private int mm0;
    private int mmm;
    private int mmn;
    private List<Integer> mn;
    private String mo;
    private long n0;
    private int nm;
    private List<Integer> nn;
    private int o00;
    private int o0m;
    private int o0n;
    private int o0o;
    private int om;
    private int om0;
    private long omm;
    private String omn;
    private int omo;
    private int on;
    private int on0;
    private long onm;
    private long ono;
    private int oo;
    private String oo0;
    private int ooo;
    private int m0 = 30;
    private int no = 1;
    private int oom = 1;
    private int oon = 5000;
    private int onn = 60;
    private String m0n = "";
    private int mo0 = 10;
    private int moo = 60;
    private double mom = 1.0d;
    private int mon = 1;
    private int mmo = 0;

    private int m00() {
        return this.mmm;
    }

    private long m0m() {
        return this.onm;
    }

    private String m0n() {
        return this.omn;
    }

    private long m0o() {
        return this.ono;
    }

    private int mm0() {
        int i = this.m0;
        if (i <= 0 || i > 100) {
            this.m0 = 30;
        }
        return this.m0;
    }

    private int mmm() {
        return this.o0n;
    }

    private int mmn() {
        return this.oom;
    }

    private static n mmo() {
        return new n();
    }

    private int mn0() {
        return this.oon;
    }

    private int mnm() {
        return this.o0o;
    }

    private int mnn() {
        return this.o0m;
    }

    private int mno() {
        return this.o00;
    }

    private int mo0() {
        return this.on0;
    }

    private int mom() {
        return this.om;
    }

    private int mon() {
        return this.on;
    }

    private int moo() {
        return this.oo;
    }

    private String n00() {
        return this.mo;
    }

    private List<Integer> n0m() {
        return this.nn;
    }

    private long n0n() {
        return this.n0;
    }

    private List<Integer> n0o() {
        return this.mn;
    }

    private int no0() {
        return this.nm;
    }

    private int nom() {
        return this.mo0;
    }

    private int non() {
        return this.moo;
    }

    private String noo() {
        return this.m0n;
    }

    private void om(int i) {
        this.m00 = i;
    }

    private int omm() {
        return this.m0o;
    }

    private int omn() {
        return this.m0m;
    }

    public static n omo() {
        n nVar = new n();
        nVar.om0 = 0;
        return nVar;
    }

    private void on(int i) {
        this.ooo = i;
    }

    private int on0() {
        return this.mon;
    }

    private String onm() {
        return this.oo0;
    }

    private int onn() {
        return this.ooo;
    }

    private int ono() {
        return this.mmn;
    }

    private void oo(int i) {
        this.mon = i;
    }

    public final void m(int i) {
        this.m0m = i;
    }

    public final void m0() {
        this.mmm = 1;
    }

    public final void mm() {
        this.omo = 2;
    }

    public final int mn() {
        return this.om0;
    }

    public final long mo() {
        return this.omm;
    }

    public final void n() {
        this.onn = 60;
    }

    public final void n0() {
        this.om0 = 1;
    }

    public final void nm() {
        this.omm = com.thinkup.expressad.om.o.m.mmm;
    }

    public final void nn() {
        this.o0n = 5;
    }

    public final int no() {
        return this.omo;
    }

    public final double o() {
        return this.mom;
    }

    public final int o0() {
        return this.m00;
    }

    public final void o00() {
        this.o00 = 1;
    }

    public final void o0m() {
        this.o0m = -2;
    }

    public final JSONObject o0n() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            List<Integer> list = this.mn;
            if (list != null && list.size() > 0) {
                int size = this.mn.size();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < size; i++) {
                    jSONArray.put(this.mn.get(i));
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            List<Integer> list2 = this.nn;
            if (list2 != null && list2.size() > 0) {
                int size2 = this.nn.size();
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 = 0; i2 < size2; i2++) {
                    jSONArray2.put(this.nn.get(i2));
                }
                jSONObject.put("ad_source_timeout", jSONArray2);
            }
            jSONObject.put(com.thinkup.expressad.om.o.m.mo0, this.o00);
            jSONObject.put("aqn", this.o0o);
            jSONObject.put("acn", this.o0m);
            jSONObject.put(com.thinkup.expressad.om.o.m.mn0, this.o0n);
            jSONObject.put("current_time", this.n0);
            jSONObject.put("offset", this.no);
            jSONObject.put("dlct", this.omm);
            jSONObject.put(com.thinkup.expressad.om.o.m.omom, this.om0);
            jSONObject.put("dlnet", this.omo);
            jSONObject.put(com.thinkup.expressad.om.o.m.oomm, this.omn);
            jSONObject.put(com.thinkup.expressad.om.o.m.oomn, this.on0);
            jSONObject.put(com.thinkup.expressad.om.o.m.oon0, this.ono);
            jSONObject.put(com.thinkup.expressad.om.o.m.oono, this.onm);
            jSONObject.put("ready_rate", this.mm0);
            jSONObject.put("content", this.mmm);
            jSONObject.put(com.thinkup.expressad.om.o.m.m0om, this.mmn);
            jSONObject.put(com.thinkup.expressad.om.o.m.mm0n, this.ooo);
            jSONObject.put(com.thinkup.expressad.om.o.m.mm0o, this.oo0);
            jSONObject.put("playclosebtn_tm", this.oo);
            jSONObject.put("play_ctdown", this.om);
            jSONObject.put("close_alert", this.on);
            jSONObject.put(com.thinkup.expressad.om.o.m.nooo, this.m00);
            jSONObject.put(com.thinkup.expressad.om.o.m.no0n, this.onn);
            jSONObject.put(com.thinkup.expressad.om.o.m.non0, this.m0m);
            jSONObject.put(com.thinkup.expressad.om.o.m.nonm, this.m0o);
            jSONObject.put("tmorl", this.mon);
            jSONObject.put("unitId", this.mo);
            jSONObject.put("placementid", this.m0n);
            jSONObject.put("ltafemty", this.mo0);
            jSONObject.put("ltorwc", this.moo);
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public final void o0o() {
        this.o0o = -2;
    }

    public final void om0() {
        this.moo = 60;
    }

    public final int oo0() {
        return this.no;
    }

    public final void oom() {
        this.nm = 2;
    }

    public final void oon() {
        this.mo0 = 10;
    }

    public final void ooo() {
        this.no = 1;
    }

    public final String toString() {
        List<Integer> list = this.mn;
        String str = "";
        if (list != null && list.size() > 0) {
            Iterator<Integer> it = this.mn.iterator();
            while (it.hasNext()) {
                str = str + it.next() + ",";
            }
        }
        return "offset = " + this.no + " unitId = " + this.mo + " fbPlacementId = " + this.mm + str;
    }

    private void m0(int i) {
        this.on0 = i;
    }

    private void mm(int i) {
        this.om = i;
    }

    private void mn(int i) {
        this.on = i;
    }

    private void mo(int i) {
        this.oo = i;
    }

    private void n0(int i) {
        this.m0 = i;
    }

    private void nm(int i) {
        this.oon = i;
    }

    private void no(int i) {
        this.oom = i;
    }

    private void o(double d) {
        this.mom = d;
    }

    private void om(String str) {
        this.oo0 = str;
    }

    public final int m() {
        return this.onn;
    }

    public final void n(int i) {
        try {
            this.mm0 = i;
        } catch (Exception unused) {
            this.mm0 = 100;
        }
    }

    public final void o0(int i) {
        try {
            this.mmo = i;
        } catch (Exception unused) {
            this.mmo = 0;
        }
    }

    public final int on() {
        return this.mmo;
    }

    public final void oo() {
        this.mmn = 0;
    }

    private void m(long j) {
        this.onm = j;
    }

    private void on(String str) {
        this.omn = str;
    }

    public final void o(int i) {
        this.m0o = i;
    }

    public final int om() {
        return this.mm0;
    }

    public final void oo(String str) {
        this.m0n = str;
    }

    private void n(long j) {
        this.n0 = j;
    }

    private void o(long j) {
        this.ono = j;
    }

    public static n o0(String str) {
        n nVar = new n();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(1);
            nVar.mn = arrayList;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(30);
            nVar.nn = arrayList2;
            nVar.mo = str;
            nVar.no = 1;
            nVar.o00 = 1;
            nVar.o0m = -2;
            nVar.o0o = -2;
            nVar.o0n = 5;
            nVar.omm = com.thinkup.expressad.om.o.m.mmm;
            nVar.omo = 2;
            nVar.om0 = 3;
            return nVar;
        } catch (Exception e) {
            e.printStackTrace();
            return nVar;
        }
    }

    public final void m(List<Integer> list) {
        this.nn = list;
    }

    public static n m(String str) {
        n nVar = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            n nVar2 = new n();
            try {
                JSONObject jSONObject = new JSONObject(str);
                nVar2.mo = jSONObject.optString("unitId");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adSourceList");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                    }
                    nVar2.mn = arrayList;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("ad_source_timeout");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray2.optInt(i2)));
                    }
                    nVar2.nn = arrayList2;
                }
                nVar2.o00 = jSONObject.optInt(com.thinkup.expressad.om.o.m.mo0);
                nVar2.o0o = jSONObject.optInt("aqn");
                nVar2.o0m = jSONObject.optInt("acn");
                nVar2.o0n = jSONObject.optInt(com.thinkup.expressad.om.o.m.mn0);
                int i3 = 1;
                nVar2.oom = jSONObject.optInt(com.thinkup.expressad.om.o.m.mno, 1);
                nVar2.oon = jSONObject.optInt(com.thinkup.expressad.om.o.m.mnm, 5000);
                nVar2.n0 = jSONObject.optLong("current_time");
                nVar2.no = jSONObject.optInt("offset");
                nVar2.omm = jSONObject.optLong("dlct", com.thinkup.expressad.om.o.m.mmm);
                nVar2.om0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.omom, 0);
                nVar2.omo = jSONObject.optInt("dlnet", 2);
                nVar2.omn = jSONObject.optString(com.thinkup.expressad.om.o.m.oomm);
                nVar2.on0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.oomn);
                nVar2.ono = jSONObject.optLong(com.thinkup.expressad.om.o.m.oon0, com.thinkup.expressad.om.o.m.om0m);
                nVar2.onm = jSONObject.optLong(com.thinkup.expressad.om.o.m.oono, 300L);
                nVar2.n(jSONObject.optInt("ready_rate", 100));
                nVar2.o0(jSONObject.optInt("cd_rate", 0));
                nVar2.mmm = jSONObject.optInt("content", 1);
                nVar2.mmn = jSONObject.optInt(com.thinkup.expressad.om.o.m.m0om, 0);
                nVar2.ooo = jSONObject.optInt(com.thinkup.expressad.om.o.m.mm0n, 1);
                nVar2.oo0 = jSONObject.optString(com.thinkup.expressad.om.o.m.mm0o, "");
                nVar2.oo = jSONObject.optInt("playclosebtn_tm", -1);
                nVar2.om = jSONObject.optInt("play_ctdown", 0);
                nVar2.on = jSONObject.optInt("close_alert", 0);
                nVar2.m0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.mmnn, 30);
                nVar2.onn = jSONObject.optInt(com.thinkup.expressad.om.o.m.no0n, 60);
                nVar2.m00 = jSONObject.optInt(com.thinkup.expressad.om.o.m.nooo, 0);
                int iOptInt = jSONObject.optInt("tmorl", 1);
                if (iOptInt <= 2 && iOptInt > 0) {
                    i3 = iOptInt;
                }
                nVar2.mon = i3;
                nVar2.m0n = jSONObject.optString("placementid", "");
                nVar2.mo0 = jSONObject.optInt("ltafemty", 10);
                nVar2.moo = jSONObject.optInt("ltorwc", 60);
                return nVar2;
            } catch (Exception e) {
                e = e;
                nVar = nVar2;
                e.printStackTrace();
                return nVar;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static n n(String str) {
        n nVar = new n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        arrayList2.add(8);
        nVar.no = 1;
        nVar.mo = str;
        nVar.mn = arrayList;
        nVar.nn = arrayList2;
        nVar.o00 = 1;
        nVar.o0m = -2;
        nVar.o0o = -2;
        nVar.o0n = 5;
        nVar.omm = com.thinkup.expressad.om.o.m.mmm;
        nVar.omo = 2;
        nVar.om0 = 1;
        nVar.n(100);
        nVar.o0(0);
        nVar.mmm = 1;
        nVar.mmn = 0;
        nVar.onn = 60;
        nVar.mo0 = 10;
        nVar.moo = 60;
        return nVar;
    }

    public final void o(String str) {
        this.mo = str;
    }

    public final void o(List<Integer> list) {
        this.mn = list;
    }

    private Queue<Integer> o0(List<Integer> list) {
        LinkedList linkedList = new LinkedList();
        try {
            List<Integer> list2 = this.mn;
            if (list2 != null && list2.size() > 0) {
                for (Integer num : list) {
                    if (num != null) {
                        linkedList.add(Integer.valueOf(num.intValue() * 1000));
                    }
                }
            }
            return linkedList;
        } catch (Exception e) {
            e.printStackTrace();
            return linkedList;
        }
    }

    private static Queue<Integer> n(List<Integer> list) {
        LinkedList linkedList = new LinkedList();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (Integer num : list) {
                        if (num != null) {
                            linkedList.add(num);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return linkedList;
    }
}
