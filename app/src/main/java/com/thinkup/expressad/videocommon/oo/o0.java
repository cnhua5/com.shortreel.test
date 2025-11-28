package com.thinkup.expressad.videocommon.oo;

import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o0 {
    public static final int m = 4;
    public static final int m0 = 0;
    public static final int mm = 2;
    public static final int mn = 0;
    public static final int mo = 1;
    public static final int n = 5;
    public static final int n0 = -1;
    public static final int nm = 0;
    public static final int nn = 2;
    private static com.thinkup.expressad.foundation.n.n nnn = null;
    public static final int no = 5;
    public static final int o = 2;
    public static final int o0 = 6;
    public static final int o00 = 2;
    public static final int o0m = -2;
    public static final int o0n = -3;
    public static final int o0o = -1;
    public static final int om = -2;
    public static String om0 = null;
    public static final int on = 1;
    public static final int oo = 7;
    public static final int oo0 = 1;
    public static final int oom = 1;
    public static final int oon = 2;
    public static final int ooo = -1;
    private ArrayList<Integer> n00;
    private int nno;
    private int o000;
    private JSONArray o0mn;
    private JSONObject o0n0;
    private String omm;
    private List<com.thinkup.expressad.videocommon.n.m> omn;
    private String omo;
    private long on0;
    private int ono = -1;
    private int onm = 0;
    private int onn = 0;
    private int m00 = 1;
    private int m0o = 1;
    private int m0m = 1;
    private int m0n = 1;
    private double mo0 = 1.0d;
    private int moo = 2;
    private int mom = 5;
    private int mon = 1;
    private int mm0 = 3;
    private int mmo = 80;
    private int mmm = 100;
    private int mmn = 0;
    private double mn0 = 1.0d;
    private int mno = -1;
    private int mnm = 2;
    private double mnn = 1.0d;
    private int n0o = 3;
    private int n0m = 1;
    private int n0n = 0;
    private int no0 = 100;
    private int noo = 60;
    private String nom = "";
    private int non = 0;
    private int nm0 = 70;
    private int nmo = 0;
    private int nmm = -1;
    private int nmn = -1;
    private int nn0 = -1;
    private int nnm = 20;
    private int o00o = 0;
    private int o00m = 1;
    private String o00n = "";
    private int o0o0 = 1;
    private String o0oo = "";
    private int o0om = 1;
    private String o0on = "Virtual Item";
    private int o0m0 = 0;
    private int o0mo = 1;
    private int o0mm = 60;

    private void m(int i) {
        this.no0 = i;
    }

    public static String mo0() {
        return om0;
    }

    private void n(int i) {
        this.noo = i;
    }

    private int n0m() {
        return this.no0;
    }

    private int n0n() {
        return this.noo;
    }

    private String n0o() {
        return this.nom;
    }

    private int nm0() {
        return this.o00m;
    }

    private String nmm() {
        return this.o0oo;
    }

    private int nmn() {
        return this.o0om;
    }

    private String nmo() {
        return this.o00n;
    }

    private int nn0() {
        return this.mm0;
    }

    private int nnm() {
        return this.m0o;
    }

    private int nnn() {
        return this.m0n;
    }

    private int nno() {
        return this.mmo;
    }

    private ArrayList<Integer> no0() {
        return this.n00;
    }

    private int nom() {
        return this.onm;
    }

    private int non() {
        return this.o00o;
    }

    private int noo() {
        return this.nmo;
    }

    private void o0(String str) {
        this.nom = str;
    }

    private double o000() {
        return this.mo0;
    }

    private int o00m() {
        return this.m00;
    }

    private long o00n() {
        return this.on0;
    }

    private int o00o() {
        return this.moo;
    }

    private int o0m0() {
        return this.o0m0;
    }

    private JSONObject o0mm() {
        return this.o0n0;
    }

    private JSONArray o0mo() {
        return this.o0mn;
    }

    private String o0o0() {
        return this.omo;
    }

    private int o0om() {
        return this.n0o;
    }

    private Queue<Integer> o0on() {
        LinkedList linkedList;
        Exception e;
        try {
            List<com.thinkup.expressad.videocommon.n.m> list = this.omn;
            if (list == null || list.size() <= 0) {
                return null;
            }
            linkedList = new LinkedList();
            for (int i = 0; i < this.omn.size(); i++) {
                try {
                    linkedList.add(Integer.valueOf(this.omn.get(i).o()));
                } catch (Exception e2) {
                    e = e2;
                    if (com.thinkup.expressad.m.o) {
                        e.printStackTrace();
                    }
                    return linkedList;
                }
            }
            return linkedList;
        } catch (Exception e3) {
            linkedList = null;
            e = e3;
        }
    }

    private double o0oo() {
        return this.mn0;
    }

    public final int m0() {
        return this.nn0;
    }

    public final int m00() {
        return this.mon;
    }

    public final void m0m() {
        this.m00 = 1;
    }

    public final List<com.thinkup.expressad.videocommon.n.m> m0n() {
        return this.omn;
    }

    public final void m0o() {
        this.mon = 1;
    }

    public final int mm() {
        return this.ono;
    }

    public final void mm0() {
        this.n0m = 1;
    }

    public final void mmm() {
        this.n0o = 3;
    }

    public final Queue<Integer> mmn() {
        LinkedList linkedList;
        Exception e;
        try {
            List<com.thinkup.expressad.videocommon.n.m> list = this.omn;
            if (list == null || list.size() <= 0) {
                return null;
            }
            linkedList = new LinkedList();
            for (int i = 0; i < this.omn.size(); i++) {
                try {
                    linkedList.add(Integer.valueOf(this.omn.get(i).m()));
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    return linkedList;
                }
            }
            return linkedList;
        } catch (Exception e3) {
            linkedList = null;
            e = e3;
        }
    }

    public final String mmo() {
        return this.omm;
    }

    public final int mn() {
        return this.onn;
    }

    public final JSONObject mn0() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unitId", this.omo);
            jSONObject.put(m.on, this.m00);
            List<com.thinkup.expressad.videocommon.n.m> list = this.omn;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.thinkup.expressad.videocommon.n.m mVar : this.omn) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", mVar.o());
                    jSONObject2.put("timeout", mVar.m());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            jSONObject.put("aqn", this.m0o);
            jSONObject.put("acn", this.m0m);
            jSONObject.put("vcn", this.m0n);
            jSONObject.put("cbp", this.mo0);
            jSONObject.put("ttc_type", this.moo);
            jSONObject.put("offset", this.mom);
            jSONObject.put("dlnet", this.mon);
            jSONObject.put(m.mo0, this.mm0);
            jSONObject.put(m.moo, this.mmo);
            jSONObject.put("ready_rate", this.mmm);
            jSONObject.put("endscreen_type", this.o000);
            jSONObject.put(m.mmo, this.nmo);
            jSONObject.put(m.mmm, this.nmm);
            jSONObject.put(m.mmn, this.nmn);
            jSONObject.put(m.mn0, this.nn0);
            jSONObject.put("orientation", this.non);
            jSONObject.put(m.mno, this.nno);
            jSONObject.put("playclosebtn_tm", this.ono);
            jSONObject.put("play_ctdown", this.onm);
            jSONObject.put("close_alert", this.onn);
            jSONObject.put(m.non, this.mno);
            jSONObject.put(m.noo, this.mn0);
            jSONObject.put(m.o0om, this.mnm);
            jSONObject.put(m.o0on, this.mnn);
            JSONArray jSONArray2 = new JSONArray();
            ArrayList<Integer> arrayList = this.n00;
            if (arrayList != null) {
                if (arrayList.size() > 0) {
                    Iterator<Integer> it = this.n00.iterator();
                    while (it.hasNext()) {
                        jSONArray2.put(it.next());
                    }
                }
                jSONObject.put(m.o00n, jSONArray2);
            }
            jSONObject.put(m.o0o0, this.n0o);
            jSONObject.put("tmorl", this.n0m);
            jSONObject.put(m.o0n0, this.n0n);
            jSONObject.put("placementid", this.omm);
            jSONObject.put("ltafemty", this.no0);
            jSONObject.put("ltorwc", this.noo);
            jSONObject.put("amount_max", this.o00o);
            jSONObject.put("callback_rule", this.o00m);
            jSONObject.put("virtual_currency", this.o00n);
            jSONObject.put("amount", this.o0o0);
            jSONObject.put("icon", this.o0oo);
            jSONObject.put("currency_id", this.o0om);
            jSONObject.put("name", this.o0on);
            jSONObject.put("isDefault", this.o0m0);
            jSONObject.put(m.oon0, this.o0mo);
            jSONObject.put(m.oono, this.o0mm);
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public final void mnm() {
        this.nm0 = 70;
    }

    public final int mnn() {
        return this.o0mo;
    }

    public final int mno() {
        return this.nm0;
    }

    public final void mo() {
        this.nn0 = -1;
    }

    public final double mom() {
        return this.mnn;
    }

    public final int mon() {
        return this.n0m;
    }

    public final int moo() {
        return this.mnm;
    }

    public final void n0() {
        this.onn = 1;
    }

    public final int n00() {
        return this.o0mm;
    }

    public final String nm() {
        return this.o0on;
    }

    public final int nn() {
        return this.nnm;
    }

    public final int no() {
        return this.o0o0;
    }

    public final int o() {
        return this.n0n;
    }

    public final int o00() {
        return this.nno;
    }

    public final int o0m() {
        return this.o000;
    }

    public final void o0n() {
        this.o000 = 2;
    }

    public final void o0o() {
        this.nno = 1;
    }

    public final int om() {
        return this.nmn;
    }

    public final int om0() {
        return this.mmn;
    }

    public final void omm() {
        this.m0o = 1;
    }

    public final int omn() {
        return this.m0m;
    }

    public final void omo() {
        this.mmn = 0;
    }

    public final void on() {
        this.nmn = 2;
    }

    public final void on0() {
        this.m0m = 1;
    }

    public final int onm() {
        return this.mom;
    }

    public final void onn() {
        this.mom = 1;
    }

    public final void ono() {
        this.m0n = 1;
    }

    public final int oo() {
        return this.nmm;
    }

    public final void oo0() {
        this.mm0 = 3;
    }

    public final int oom() {
        return this.mmm;
    }

    public final void oon() {
        this.mmm = 100;
    }

    public final void ooo() {
        this.mmo = 80;
    }

    private void m0(int i) {
        this.o00m = i;
    }

    private void mm(int i) {
        this.o0om = i;
    }

    private void mn(int i) {
        this.nnm = i;
    }

    private void mo(int i) {
        if (i <= 0) {
            this.o0o0 = 1;
        } else {
            this.o0o0 = i;
        }
    }

    private void n0(int i) {
        this.moo = i;
    }

    private void nm(int i) {
        this.mnm = i;
    }

    private boolean nn(int i) {
        ArrayList<Integer> arrayList = this.n00;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        return this.n00.contains(Integer.valueOf(i));
    }

    private int no(int i) {
        int i2 = this.mno;
        if (i2 == -1) {
            if (i == 94) {
                return 2;
            }
            if (i == 287) {
                return 3;
            }
        }
        return i2;
    }

    private void o0(int i) {
        this.n0n = i;
    }

    private void o00(int i) {
        this.mno = i;
    }

    private void o0m(int i) {
        this.o0mo = i;
    }

    private void o0n(int i) {
        this.o0mm = i;
    }

    private void o0o(int i) {
        this.o0m0 = i;
    }

    private void om(int i) {
        this.onm = i;
    }

    private void on(int i) {
        this.o00o = i;
    }

    private void oo(int i) {
        this.ono = i;
    }

    public final int m() {
        return this.non;
    }

    public final void n() {
        this.non = 0;
    }

    public final void o(ArrayList<Integer> arrayList) {
        this.n00 = arrayList;
    }

    private void m(double d) {
        this.mn0 = d;
    }

    private static void m0(String str) {
        om0 = str;
    }

    private void n(double d) {
        this.mnn = d;
    }

    private void om(String str) {
        this.o0oo = str;
    }

    private void on(String str) {
        if (TextUtils.isEmpty(str)) {
            this.o0on = this.o00n;
        } else {
            this.o0on = str;
        }
    }

    private void oo(String str) {
        this.o00n = str;
    }

    public final void o(int i) {
        this.nmm = i;
    }

    public final void o0() {
        this.nmo = 0;
    }

    public static o0 n(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (nnn == null) {
            nnn = com.thinkup.expressad.foundation.n.n.o(o0n.m().on());
        }
        o0 o0Var = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("unitSetting");
                if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("unitId");
                    if (!TextUtils.isEmpty(strOptString)) {
                        o0 o0Var2 = new o0();
                        try {
                            List<com.thinkup.expressad.videocommon.n.m> listO = com.thinkup.expressad.videocommon.n.m.o(jSONObjectOptJSONObject.optJSONArray("adSourceList"));
                            o0Var2.omo = strOptString;
                            o0Var2.omn = listO;
                            o0Var2.m00 = jSONObjectOptJSONObject.optInt(m.on);
                            int iOptInt = jSONObjectOptJSONObject.optInt("aqn", 1);
                            if (iOptInt <= 0) {
                                iOptInt = 1;
                            }
                            o0Var2.m0o = iOptInt;
                            int iOptInt2 = jSONObjectOptJSONObject.optInt("acn", 1);
                            if (iOptInt2 < 0) {
                                iOptInt2 = 1;
                            }
                            o0Var2.m0m = iOptInt2;
                            o0Var2.m0n = jSONObjectOptJSONObject.optInt("vcn", 5);
                            o0Var2.mo0 = jSONObjectOptJSONObject.optDouble("cbp", 1.0d);
                            o0Var2.moo = jSONObjectOptJSONObject.optInt("ttc_type", 2);
                            o0Var2.mom = jSONObjectOptJSONObject.optInt("offset", 5);
                            o0Var2.mon = jSONObjectOptJSONObject.optInt("dlnet", 1);
                            o0Var2.o000 = jSONObjectOptJSONObject.optInt("endscreen_type", 2);
                            o0Var2.mm0 = jSONObjectOptJSONObject.optInt(m.mo0, 3);
                            o0Var2.mmo = jSONObjectOptJSONObject.optInt(m.moo, 80);
                            o0Var2.mmm = jSONObjectOptJSONObject.optInt("ready_rate", 100);
                            o0Var2.mmn = jSONObjectOptJSONObject.optInt("cd_rate", 0);
                            o0Var2.on0 = jSONObject.optLong("current_time");
                            o0Var2.non = jSONObjectOptJSONObject.optInt("orientation", 0);
                            o0Var2.nmo = jSONObjectOptJSONObject.optInt(m.mmo, 0);
                            o0Var2.nmm = jSONObjectOptJSONObject.optInt(m.mmm, -1);
                            o0Var2.nmn = jSONObjectOptJSONObject.optInt(m.mmn, 2);
                            o0Var2.nn0 = jSONObjectOptJSONObject.optInt(m.mn0, -1);
                            o0Var2.nno = jSONObjectOptJSONObject.optInt(m.mno, 1);
                            o0Var2.ono = jSONObjectOptJSONObject.optInt("playclosebtn_tm", -1);
                            o0Var2.onm = jSONObjectOptJSONObject.optInt("play_ctdown", 0);
                            o0Var2.onn = jSONObjectOptJSONObject.optInt("close_alert", 0);
                            o0Var2.nnm = jSONObjectOptJSONObject.optInt(m.m0n, 20);
                            o0Var2.nm0 = jSONObjectOptJSONObject.optInt(m.oo0o, 70);
                            o0Var2.mno = jSONObjectOptJSONObject.optInt(m.non, -1);
                            o0Var2.mn0 = jSONObjectOptJSONObject.optDouble(m.noo, 1.0d);
                            o0Var2.mnm = jSONObjectOptJSONObject.optInt(m.o0om, 2);
                            o0Var2.mnn = jSONObjectOptJSONObject.optDouble(m.o0on, 1.0d);
                            om0 = jSONObjectOptJSONObject.optString("atzu");
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(m.o00n);
                            ArrayList<Integer> arrayList = new ArrayList<>();
                            try {
                                if (jSONArrayOptJSONArray2 != null) {
                                    for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                                        arrayList.add(Integer.valueOf(jSONArrayOptJSONArray2.getInt(i)));
                                    }
                                } else {
                                    arrayList.add(4);
                                    arrayList.add(6);
                                }
                                o0Var2.n00 = arrayList;
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            int iOptInt3 = jSONObjectOptJSONObject.optInt(m.o0o0, 0);
                            o0Var2.n0o = iOptInt3 > 0 ? iOptInt3 : 3;
                            int iOptInt4 = jSONObjectOptJSONObject.optInt("tmorl", 1);
                            if (iOptInt4 > 2 || iOptInt4 <= 0) {
                                iOptInt4 = 1;
                            }
                            o0Var2.n0m = iOptInt4;
                            o0Var2.n0n = (o0Var2.mo0 != 1.0d && new Random().nextDouble() > o0Var2.mo0) ? 1 : 0;
                            o0Var2.omm = jSONObjectOptJSONObject.optString("placementid");
                            o0Var2.no0 = jSONObjectOptJSONObject.optInt("ltafemty", 10);
                            o0Var2.noo = jSONObjectOptJSONObject.optInt("ltorwc", 60);
                            o0Var2.nom = jSONObjectOptJSONObject.optString(com.thinkup.expressad.om.o.m.nno0);
                            o0Var2.o00o = jSONObjectOptJSONObject.optInt("amount_max", 0);
                            o0Var2.o00m = jSONObjectOptJSONObject.optInt("callback_rule", 1);
                            o0Var2.o00n = jSONObjectOptJSONObject.optString("virtual_currency", "");
                            o0Var2.mo(jSONObjectOptJSONObject.optInt("amount", 1));
                            o0Var2.o0oo = jSONObjectOptJSONObject.optString("icon", "");
                            o0Var2.o0om = jSONObjectOptJSONObject.optInt("currency_id", 1);
                            o0Var2.on(jSONObjectOptJSONObject.optString("name", "Virtual Item"));
                            o0Var2.o0mo = jSONObjectOptJSONObject.optInt(m.oon0, 1);
                            o0Var2.o0mm = jSONObjectOptJSONObject.optInt(m.oono, 60);
                            return o0Var2;
                        } catch (Exception e2) {
                            e = e2;
                            o0Var = o0Var2;
                            e.printStackTrace();
                            return o0Var;
                        }
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        return o0Var;
    }

    private void o(double d) {
        this.mo0 = d;
    }

    public final void m(String str) {
        this.omm = str;
    }

    private void m(JSONObject jSONObject) {
        this.o0n0 = jSONObject;
    }

    private void o(long j) {
        this.on0 = j;
    }

    public final void o(String str) {
        this.omo = str;
    }

    public final void o(List<com.thinkup.expressad.videocommon.n.m> list) {
        this.omn = list;
    }

    public static o0 o(JSONObject jSONObject) {
        o0 o0Var = null;
        if (jSONObject != null) {
            try {
                o0 o0Var2 = new o0();
                try {
                    o0Var2.omn = com.thinkup.expressad.videocommon.n.m.o(jSONObject.optJSONArray("adSourceList"));
                    o0Var2.m00 = jSONObject.optInt(m.on);
                    int iOptInt = jSONObject.optInt("aqn", 1);
                    if (iOptInt <= 0) {
                        iOptInt = 1;
                    }
                    o0Var2.m0o = iOptInt;
                    int iOptInt2 = jSONObject.optInt("acn", 1);
                    if (iOptInt2 < 0) {
                        iOptInt2 = 1;
                    }
                    o0Var2.m0m = iOptInt2;
                    o0Var2.m0n = jSONObject.optInt("vcn", 5);
                    o0Var2.mo0 = jSONObject.optDouble("cbp", 1.0d);
                    o0Var2.moo = jSONObject.optInt("ttc_type", 2);
                    o0Var2.mom = jSONObject.optInt("offset", 5);
                    o0Var2.mon = jSONObject.optInt("dlnet", 1);
                    o0Var2.o000 = jSONObject.optInt("endscreen_type", 2);
                    o0Var2.mm0 = jSONObject.optInt(m.mo0, 3);
                    o0Var2.mmo = jSONObject.optInt(m.moo, 80);
                    o0Var2.mmm = jSONObject.optInt("ready_rate", 100);
                    o0Var2.on0 = jSONObject.optLong("current_time");
                    o0Var2.non = jSONObject.optInt("orientation", 0);
                    o0Var2.nmo = jSONObject.optInt(m.mmo, 0);
                    o0Var2.nmm = jSONObject.optInt(m.mmm, -1);
                    o0Var2.nmn = jSONObject.optInt(m.mmn, 2);
                    o0Var2.nn0 = jSONObject.optInt(m.mn0, -1);
                    o0Var2.nno = jSONObject.optInt(m.mno, 1);
                    o0Var2.ono = jSONObject.optInt("playclosebtn_tm", -1);
                    o0Var2.onm = jSONObject.optInt("play_ctdown", 0);
                    o0Var2.onn = jSONObject.optInt("close_alert", 0);
                    o0Var2.nnm = jSONObject.optInt(m.m0n, 20);
                    o0Var2.mno = jSONObject.optInt(m.non, -1);
                    o0Var2.mn0 = jSONObject.optDouble(m.noo, 1.0d);
                    o0Var2.mnm = jSONObject.optInt(m.o0om, 2);
                    o0Var2.mnn = jSONObject.optDouble(m.o0on, 1.0d);
                    o0Var2.nm0 = jSONObject.optInt(m.oo0o, 70);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(m.o00n);
                    ArrayList<Integer> arrayList = new ArrayList<>();
                    try {
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i)));
                            }
                        } else {
                            arrayList.add(4);
                            arrayList.add(6);
                        }
                        o0Var2.n00 = arrayList;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    o0Var2.n0o = jSONObject.optInt(m.o0o0, 3);
                    int iOptInt3 = jSONObject.optInt("tmorl", 1);
                    if (iOptInt3 > 2 || iOptInt3 <= 0) {
                        iOptInt3 = 1;
                    }
                    o0Var2.n0m = iOptInt3;
                    o0Var2.n0n = (o0Var2.mo0 != 1.0d && new Random().nextDouble() > o0Var2.mo0) ? 1 : 0;
                    o0Var2.omm = jSONObject.optString("placementid");
                    o0Var2.no0 = jSONObject.optInt("ltafemty", 10);
                    o0Var2.noo = jSONObject.optInt("ltorwc", 60);
                    o0Var2.nom = jSONObject.optString(com.thinkup.expressad.om.o.m.nno0);
                    o0Var2.o00o = jSONObject.optInt("amount_max", 0);
                    o0Var2.o00m = jSONObject.optInt("callback_rule", 1);
                    o0Var2.o00n = jSONObject.optString("virtual_currency", "");
                    o0Var2.mo(jSONObject.optInt("amount", 1));
                    o0Var2.o0oo = jSONObject.optString("icon", "");
                    o0Var2.o0om = jSONObject.optInt("currency_id", 1);
                    o0Var2.on(jSONObject.optString("name", "Virtual Item"));
                    o0Var2.o0mo = jSONObject.optInt(m.oon0, 1);
                    o0Var2.o0mm = jSONObject.optInt(m.oono, 60);
                    return o0Var2;
                } catch (Exception e2) {
                    e = e2;
                    o0Var = o0Var2;
                    e.printStackTrace();
                    return o0Var;
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        return o0Var;
    }

    private void o(JSONArray jSONArray) {
        this.o0mn = jSONArray;
    }
}
