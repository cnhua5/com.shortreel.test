package com.thinkup.core.common.on;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class nnm implements Serializable {
    String[] m;
    String[] m0;
    String[] m00;
    Map<Integer, String[]> m0m;
    String[] m0n;
    String[] m0o;
    String[] mm;
    String mm0;
    String mmm;
    String mmn;
    String mmo;
    String[] mn;
    String mn0;
    String mnm;
    String mnn;
    String mno;
    String[] mo;
    String[] mo0;
    String mom;
    String mon;
    String moo;
    String[] n;
    String[] n0;
    String n00;
    String n0m;
    String n0n;
    String n0o;
    String[] nm;
    String nm0;
    String nmm;
    String nmn;
    String nmo;
    String[] nn;
    String nn0;
    String nnm;
    String nnn;
    String nno;
    String[] no;
    String no0;
    String nom;
    String non;
    String noo;
    String o;
    String[] o0;
    String[] o00;
    String o000;
    String o00m;
    String o00n;
    String o00o;
    String[] o0m;
    String[] o0n;
    String[] o0o;
    String o0o0;
    String o0om;
    String[] o0oo;
    String[] om;
    String[] om0;
    String[] omm;
    String[] omn;
    String[] omo;
    String[] on;
    String[] on0;
    String[] onm;
    String[] onn;
    String[] ono;
    String[] oo;
    String[] oo0;
    String[] oom;
    String[] oon;
    String[] ooo;

    public static final nnm o(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            nnm nnmVar = new nnm();
            nnmVar.o = jSONObject.optString("ks");
            nnmVar.m = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("nurl"));
            nnmVar.n = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("lurl"));
            nnmVar.o0 = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("imp"));
            nnmVar.oo = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("click"));
            nnmVar.on = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("vstart"));
            nnmVar.m0 = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("v25"));
            nnmVar.mo = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("v50"));
            nnmVar.mm = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("v75"));
            nnmVar.mn = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("v100"));
            nnmVar.n0 = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("vpaused"));
            nnmVar.no = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("vclick"));
            nnmVar.nm = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("vmute"));
            nnmVar.nn = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("vunmute"));
            nnmVar.o00 = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("ec_show"));
            nnmVar.o0o = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("ec_close"));
            nnmVar.o0m = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("apk_dl_star"));
            nnmVar.o0n = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("apk_dl_end"));
            nnmVar.oo0 = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray(com.thinkup.expressad.foundation.o0.mm.no0m));
            nnmVar.ooo = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("vresumed"));
            nnmVar.oom = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("vskip"));
            nnmVar.oon = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("vfail"));
            nnmVar.om0 = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("apk_start_install"));
            nnmVar.omo = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("dp_start"));
            nnmVar.omm = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("dp_succ"));
            nnmVar.omn = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("app_install"));
            nnmVar.on0 = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("app_uninstall"));
            nnmVar.ono = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("app_unknow"));
            nnmVar.onn = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("dp_inst_fail"));
            nnmVar.onm = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("dp_uninst_fail"));
            nnmVar.m00 = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("vd_succ"));
            nnmVar.m0o = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("vrewarded"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("v_p_tracking");
            if (jSONArrayOptJSONArray != null) {
                nnmVar.m0m = new HashMap();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    int iOptInt = jSONObjectOptJSONObject.optInt("play_sec");
                    nnmVar.m0m.put(Integer.valueOf(iOptInt), com.thinkup.core.common.ooo.o0o.o(jSONObjectOptJSONObject.optJSONArray("list")));
                }
            }
            nnmVar.m0n = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("load_success"));
            nnmVar.mo0 = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("load_fail"));
            nnmVar.moo = jSONObject.optString("tp_nurl");
            nnmVar.mom = jSONObject.optString("tp_imp");
            nnmVar.mon = jSONObject.optString("tp_click");
            nnmVar.mm0 = jSONObject.optString("tp_vstart");
            nnmVar.mmo = jSONObject.optString("tp_v25");
            nnmVar.mmm = jSONObject.optString("tp_v50");
            nnmVar.mmn = jSONObject.optString("tp_v75");
            nnmVar.mn0 = jSONObject.optString("tp_v100");
            nnmVar.mno = jSONObject.optString("tp_vpaused");
            nnmVar.mnm = jSONObject.optString("tp_vclick");
            nnmVar.mnn = jSONObject.optString("tp_vmute");
            nnmVar.n00 = jSONObject.optString("tp_vunmute");
            nnmVar.n0o = jSONObject.optString("tp_ec_show");
            nnmVar.n0m = jSONObject.optString("tp_ec_close");
            nnmVar.n0n = jSONObject.optString("tp_apk_dl_star");
            nnmVar.no0 = jSONObject.optString("tp_apk_dl_end");
            nnmVar.noo = jSONObject.optString("tp_apk_install");
            nnmVar.nom = jSONObject.optString("tp_vresumed");
            nnmVar.non = jSONObject.optString("tp_vskip");
            nnmVar.nm0 = jSONObject.optString("tp_vfail");
            nnmVar.nmo = jSONObject.optString("tp_apk_start_install");
            nnmVar.nmm = jSONObject.optString("tp_dp_start");
            nnmVar.nmn = jSONObject.optString("tp_dp_succ");
            nnmVar.nn0 = jSONObject.optString("tp_app_install");
            nnmVar.nno = jSONObject.optString("tp_app_uninstall");
            nnmVar.nnm = jSONObject.optString("tp_app_unknow");
            nnmVar.o000 = jSONObject.optString("tp_dp_inst_fail");
            nnmVar.nnn = jSONObject.optString("tp_dp_uninst_fail");
            nnmVar.o00o = jSONObject.optString("tp_vd_succ");
            nnmVar.o00m = jSONObject.optString("tp_vrewarded");
            nnmVar.o00n = jSONObject.optString("tp_load_success");
            nnmVar.o0o0 = jSONObject.optString("tp_load_fail");
            nnmVar.o0oo = com.thinkup.core.common.ooo.o0o.o(jSONObject.optJSONArray("vready"));
            nnmVar.o0om = jSONObject.optString("tp_ready");
            return nnmVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public final void m(String[] strArr) {
        this.o0m = strArr;
    }

    public final String[] m0() {
        return this.on;
    }

    public final String m00() {
        return this.mmm;
    }

    public final String m0m() {
        return this.mn0;
    }

    public final String m0n() {
        return this.mno;
    }

    public final String m0o() {
        return this.mmn;
    }

    public final String[] mm() {
        return this.mo;
    }

    public final String mm0() {
        return this.n0m;
    }

    public final String mmm() {
        return this.no0;
    }

    public final String mmn() {
        return this.noo;
    }

    public final String mmo() {
        return this.n0n;
    }

    public final String[] mn() {
        return this.mm;
    }

    public final String[] mn0() {
        return this.ooo;
    }

    public final String[] mnm() {
        return this.oon;
    }

    public final String[] mnn() {
        return this.om0;
    }

    public final String[] mno() {
        return this.oom;
    }

    public final String[] mo() {
        return this.m0;
    }

    public final String mo0() {
        return this.mnm;
    }

    public final String mom() {
        return this.n00;
    }

    public final String mon() {
        return this.n0o;
    }

    public final String moo() {
        return this.mnn;
    }

    public final void n(String[] strArr) {
        this.o0n = strArr;
    }

    public final String[] n0() {
        return this.mn;
    }

    public final String[] n00() {
        return this.omo;
    }

    public final String[] n0m() {
        return this.omn;
    }

    public final String[] n0n() {
        return this.on0;
    }

    public final String[] n0o() {
        return this.omm;
    }

    public final String[] nm() {
        return this.no;
    }

    public final String nm0() {
        return this.nmo;
    }

    public final String nmm() {
        return this.nmn;
    }

    public final String nmn() {
        return this.nn0;
    }

    public final String nmo() {
        return this.nmm;
    }

    public final String[] nn() {
        return this.nm;
    }

    public final String nn0() {
        return this.nno;
    }

    public final String nnm() {
        return this.nnn;
    }

    public final String nnn() {
        return this.o000;
    }

    public final String nno() {
        return this.nnm;
    }

    public final String[] no() {
        return this.n0;
    }

    public final String[] no0() {
        return this.ono;
    }

    public final String nom() {
        return this.non;
    }

    public final String non() {
        return this.nm0;
    }

    public final String noo() {
        return this.nom;
    }

    public final void o0(String[] strArr) {
        this.oo0 = strArr;
    }

    public final String[] o00() {
        return this.nn;
    }

    public final String o000() {
        return this.o00o;
    }

    public final String o00m() {
        return this.o00n;
    }

    public final String o00n() {
        return this.o0o0;
    }

    public final String o00o() {
        return this.o00m;
    }

    public final String[] o0m() {
        return this.o0o;
    }

    public final String[] o0n() {
        return this.o0m;
    }

    public final String[] o0o() {
        return this.o00;
    }

    public final String[] o0o0() {
        return this.o0oo;
    }

    public final String o0oo() {
        return this.o0om;
    }

    public final String[] om() {
        return this.o0;
    }

    public final String[] om0() {
        return this.m00;
    }

    public final Map<Integer, String[]> omm() {
        return this.m0m;
    }

    public final String omn() {
        return this.moo;
    }

    public final String[] omo() {
        return this.m0o;
    }

    public final String[] on() {
        String[] strArr = this.oo;
        String[] strArr2 = this.om;
        if (strArr == null || strArr.length == 0) {
            return strArr2;
        }
        if (strArr2 == null || strArr2.length == 0) {
            return strArr;
        }
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }

    public final String on0() {
        return this.mom;
    }

    public final String onm() {
        return this.mm0;
    }

    public final String onn() {
        return this.mmo;
    }

    public final String ono() {
        return this.mon;
    }

    public final String[] oo() {
        return this.n;
    }

    public final String[] oo0() {
        return this.o0n;
    }

    public final String[] oom() {
        return this.onm;
    }

    public final String[] oon() {
        return this.onn;
    }

    public final String[] ooo() {
        return this.oo0;
    }

    private void m00(String[] strArr) {
        this.m0o = strArr;
    }

    private void m0m(String[] strArr) {
        this.mo0 = strArr;
    }

    private void m0o(String[] strArr) {
        this.m0n = strArr;
    }

    private void o0m(String[] strArr) {
        this.n = strArr;
    }

    private void o0n(String[] strArr) {
        this.no = strArr;
    }

    private void o0o(String[] strArr) {
        this.m = strArr;
    }

    private void om0(String[] strArr) {
        this.omo = strArr;
    }

    private void omm(String[] strArr) {
        this.omn = strArr;
    }

    private void omn(String[] strArr) {
        this.on0 = strArr;
    }

    private void omo(String[] strArr) {
        this.omm = strArr;
    }

    private void on0(String[] strArr) {
        this.ono = strArr;
    }

    private void onm(String[] strArr) {
        this.onn = strArr;
    }

    private void onn(String[] strArr) {
        this.m00 = strArr;
    }

    private void ono(String[] strArr) {
        this.onm = strArr;
    }

    private void oo0(String[] strArr) {
        this.o00 = strArr;
    }

    private void oom(String[] strArr) {
        this.oom = strArr;
    }

    private void oon(String[] strArr) {
        this.om0 = strArr;
    }

    private void ooo(String[] strArr) {
        this.o0o = strArr;
    }

    public final String[] m() {
        return this.mo0;
    }

    public final void m0(String[] strArr) {
        this.m0 = strArr;
    }

    public final void mm(String[] strArr) {
        this.mm = strArr;
    }

    public final void mn(String[] strArr) {
        this.mn = strArr;
    }

    public final void mo(String[] strArr) {
        this.mo = strArr;
    }

    public final String n() {
        return this.o;
    }

    public final void n0(String[] strArr) {
        this.n0 = strArr;
    }

    public final void nm(String[] strArr) {
        this.nn = strArr;
    }

    public final void nn(String[] strArr) {
        this.ooo = strArr;
    }

    public final void no(String[] strArr) {
        this.nm = strArr;
    }

    public final String[] o0() {
        return this.m;
    }

    public final void o00(String[] strArr) {
        this.oon = strArr;
    }

    public final void om(String[] strArr) {
        this.oo = strArr;
    }

    public final void oo(String[] strArr) {
        this.o0 = strArr;
    }

    public final void on(String[] strArr) {
        this.on = strArr;
    }

    public final void o(String[] strArr) {
        this.om = strArr;
    }

    public final String[] o() {
        return this.m0n;
    }

    private void o(Map<Integer, String[]> map) {
        this.m0m = map;
    }

    private static String[] o(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0) {
            return strArr2;
        }
        if (strArr2 == null || strArr2.length == 0) {
            return strArr;
        }
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }
}
