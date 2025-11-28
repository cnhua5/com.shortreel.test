package com.thinkup.expressad.om;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.no;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.foundation.o0.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o {
    private String m;
    private Map<String, String> m0;
    private long m00;
    private int m0m;
    private int m0n;
    private int m0o;
    private long mm;
    private List<com.thinkup.expressad.foundation.o0.n> mm0;
    private int mn0;
    private LinkedList<String> mno;
    private boolean mo;
    private String mo0;
    private int mom;
    private List<o0> mon;
    private String moo;
    private long n;
    private List<n> n0;
    private int n0n;
    private long nm;
    private int nm0;
    private String nmm;
    private String nmo;
    private long nn;
    private boolean no;
    private List<String> no0;
    private int nom;
    private int non;
    private int noo;
    private int o0;
    private long o00;
    private String o00n;
    private int o0m;
    private int o0n;
    private boolean o0o;
    private int om;
    private int om0;
    private int omm;
    private int omn;
    private m omnn;
    private Map<String, C0581o> omno;
    private int omo;
    private boolean on;
    private String on0;
    private int onm;
    private long onn;
    private long ono;
    private String ono0;
    private String onoo;
    private int oo0;
    private int oo0n;
    private List<String> oom;
    private int oom0;
    private int oomn;
    private long oomo;
    private int oon;
    private long ooo;
    private long ooom;
    private int ooon;
    private long oooo;
    private int o = 0;
    private long oo = com.thinkup.expressad.om.o.m.om0m;
    private String mn = "";
    private boolean mmo = false;
    private int mmm = 3;
    private boolean mmn = true;
    private int mnm = 0;
    private int mnn = com.thinkup.expressad.om.o.m.mmm0;
    private int n00 = 10;
    private int n0o = 120;
    private String n0m = "";
    private int nmn = 1;
    private int nn0 = 1;
    private int nno = 1;
    private int nnm = 0;
    private int nnn = 1;
    private String o000 = "";
    private int o00o = 0;
    private int o00m = 2;
    private int o0o0 = 86400;
    private String o0oo = "LdxThdi1WBK\\/WgfPhbxQYkeXHBPwHZKAJ7eXHM==";
    private String o0om = "LdxThdi1WBK\\/WgfPhbxQYkeXHBPwHZKsYFh=";
    private int o0on = 1;
    private int o0m0 = 30;
    private int o0mo = 5;
    private int o0mm = 0;
    private int o0mn = 0;
    private int o0n0 = mo.on.m.o;
    private int o0no = 0;
    private int o0nm = 0;
    private int o0nn = 0;
    private int oo00 = 2;
    private int oo0o = 10;
    private List<Integer> oo0m = new ArrayList();
    private int ooo0 = 1;
    private int oomm = 3;
    private String oon0 = "";
    private String oono = "";
    private String oonm = "";
    private String oonn = "";
    private String om00 = "";
    private int om0o = 0;
    private int om0m = 21600;
    private int om0n = 2;
    private int omo0 = 0;
    private int omoo = 0;
    private int omom = 604800;
    private int omon = 0;
    private String omm0 = "";
    private String ommo = "";
    private String ommm = "";
    private String ommn = "";
    private String omn0 = "";
    private int omnm = 0;
    private int on00 = 0;
    private String on0o = "";
    private int on0m = 2;
    private int on0n = 7200;
    private int onom = 0;
    private boolean onon = false;
    private int onm0 = 1;
    private int onmo = 0;
    private int onmm = 0;
    private int onmn = 0;
    private int onn0 = 3;
    private int onno = 600;
    private int onnm = 10;

    public static class m {
        private String m;
        private String n;
        private String o;
        private JSONArray o0;

        public static m o(JSONObject jSONObject) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            m mVar = new m();
            Context contextOn = o0n.m().on();
            mVar.o = jSONObject.optString("title", contextOn.getString(mn.o(contextOn, "thinkup_cm_feedback_dialog_title", "string")));
            mVar.m = jSONObject.optString(com.thinkup.expressad.om.o.m.nnmm, contextOn.getString(mn.o(contextOn, "thinkup_cm_feedback_dialog_close_close", "string")));
            mVar.n = jSONObject.optString(com.thinkup.expressad.om.o.m.nnmn, contextOn.getString(mn.o(contextOn, "thinkup_cm_feedback_dialog_close_submit", "string")));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content");
            mVar.o0 = jSONArrayOptJSONArray;
            if (jSONArrayOptJSONArray == null) {
                JSONArray jSONArray = new JSONArray();
                mVar.o0 = jSONArray;
                jSONArray.put(contextOn.getString(mn.o(contextOn, "thinkup_cm_feedback_dialog_content_stuck", "string")));
                mVar.o0.put(contextOn.getString(mn.o(contextOn, "thinkup_cm_feedback_dialog_content_cnr", "string")));
                mVar.o0.put(contextOn.getString(mn.o(contextOn, "thinkup_cm_feedback_dialog_content_balck_screen", "string")));
                mVar.o0.put(contextOn.getString(mn.o(contextOn, "thinkup_cm_feedback_dialog_content_other", "string")));
            }
            return mVar;
        }

        public final String m() {
            return this.m;
        }

        public final String n() {
            return this.n;
        }

        public final JSONArray o0() {
            return this.o0;
        }

        private void m(String str) {
            this.m = str;
        }

        private void n(String str) {
            this.n = str;
        }

        public final String o() {
            return this.o;
        }

        private void o(String str) {
            this.o = str;
        }

        private void o(JSONArray jSONArray) {
            this.o0 = jSONArray;
        }
    }

    /* renamed from: com.thinkup.expressad.om.o$o */
    public static class C0581o {
        private List<String> m;
        private List<String> n;
        private List<String> o;
        private List<String> o0;

        private List<String> m() {
            return this.m;
        }

        private List<String> n() {
            return this.n;
        }

        private List<String> o() {
            return this.o;
        }

        private List<String> o0() {
            return this.o0;
        }

        private void m(List<String> list) {
            this.m = list;
        }

        private void n(List<String> list) {
            this.n = list;
        }

        private void o(List<String> list) {
            this.o = list;
        }

        private void o0(List<String> list) {
            this.o0 = list;
        }

        public final void o(JSONObject jSONObject) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(TextureRenderKeys.KEY_IS_X);
                if (jSONArrayOptJSONArray != null) {
                    this.o = com.thinkup.expressad.foundation.m0.mo.o(jSONArrayOptJSONArray);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(TextureRenderKeys.KEY_IS_Y);
                if (jSONArrayOptJSONArray2 != null) {
                    this.m = com.thinkup.expressad.foundation.m0.mo.o(jSONArrayOptJSONArray2);
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("width");
                if (jSONArrayOptJSONArray3 != null) {
                    this.n = com.thinkup.expressad.foundation.m0.mo.o(jSONArrayOptJSONArray3);
                }
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("height");
                if (jSONArrayOptJSONArray4 != null) {
                    this.o0 = com.thinkup.expressad.foundation.m0.mo.o(jSONArrayOptJSONArray4);
                }
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void m0(int i) {
        this.mnm = i;
    }

    private void m00(int i) {
        this.oomm = i;
    }

    private int m000() {
        return this.omo0;
    }

    private int m00m() {
        return this.omom;
    }

    private String m00n() {
        return this.ommn;
    }

    private int m00o() {
        return this.omoo;
    }

    private void m0m(int i) {
        this.oom0 = i;
    }

    private int m0m0() {
        return this.o0mo;
    }

    private int m0mm() {
        return this.o0mn;
    }

    private int m0mn() {
        return this.o0n0;
    }

    private int m0mo() {
        return this.o0mm;
    }

    private void m0n(int i) {
        this.om = i;
    }

    private boolean m0n0() {
        return this.mmo;
    }

    private boolean m0nm() {
        return this.mmn;
    }

    private int m0nn() {
        return this.on00;
    }

    private int m0no() {
        return this.mmm;
    }

    private void m0o(int i) {
        this.ooon = i;
    }

    private String m0o0() {
        return this.omn0;
    }

    private boolean m0om() {
        return (TextUtils.isEmpty(this.omm0) || TextUtils.isEmpty(this.ommm) || TextUtils.isEmpty(this.ommo)) ? false : true;
    }

    private int m0on() {
        return this.o0m0;
    }

    private Map<String, C0581o> m0oo() {
        return this.omno;
    }

    private void mm(int i) {
        this.oo0m.add(Integer.valueOf(i));
    }

    private void mm0(int i) {
        this.om0m = i;
    }

    private void mmm(int i) {
        this.omo0 = i;
    }

    private void mmn(int i) {
        this.omoo = i;
    }

    private void mmo(int i) {
        this.om0n = i;
    }

    private boolean mn(int i) {
        return this.oo0m.contains(Integer.valueOf(i));
    }

    private void mn0(int i) {
        this.omom = i;
    }

    private void mnm(int i) {
        this.o0mo = i;
    }

    private void mnn(int i) {
        this.o0mm = i;
    }

    private void mno(int i) {
        this.o0m0 = i;
    }

    private void mo(int i) {
        this.mnn = i;
    }

    private void mo0(int i) {
        this.o0m = i;
    }

    private String mo00() {
        return this.on0o;
    }

    private int mo0m() {
        return this.on0n;
    }

    private String mo0n() {
        return this.ono0;
    }

    private int mo0o() {
        return this.on0m;
    }

    private void mom(int i) {
        this.omon = i;
    }

    private void mon(int i) {
        this.om0o = i;
    }

    private void moo(int i) {
        this.o0n = i;
    }

    private String moo0() {
        return this.onoo;
    }

    private boolean moom() {
        return this.onon;
    }

    private int moon() {
        return this.onmo;
    }

    private int mooo() {
        return this.onom;
    }

    private void n0(int i) {
        this.o0on = i;
    }

    private void n00(int i) {
        this.o0mn = i;
    }

    private List<com.thinkup.expressad.foundation.o0.n> n0m() {
        return this.mm0;
    }

    private String n0n() {
        return this.n0m;
    }

    private int n0o() {
        return this.mn0;
    }

    private void nm(int i) {
        this.o00m = i;
    }

    private int nm0() {
        return this.mnn * 1000;
    }

    private int nmm() {
        return this.o0no;
    }

    private int nmn() {
        return this.o0nm;
    }

    private int nmo() {
        return this.oo0o;
    }

    private void nn(int i) {
        this.ooo0 = i;
    }

    private int nn0() {
        return this.o0nn;
    }

    private int nnm() {
        return this.o0on;
    }

    private String nnn() {
        return this.o0oo;
    }

    private int nno() {
        return this.oo00;
    }

    private void no(int i) {
        this.o0o0 = i;
    }

    private int no0() {
        return this.n00;
    }

    private int nom() {
        return this.o;
    }

    private int non() {
        return this.mnm;
    }

    private LinkedList<String> noo() {
        return this.mno;
    }

    private void o00(int i) {
        this.oo0n = i;
    }

    private String o000() {
        return this.o0om;
    }

    private int o00m() {
        return this.o00m;
    }

    private String o00n() {
        return this.o00n;
    }

    private int o00o() {
        return this.o0o0;
    }

    private void o0m(int i) {
        this.noo = i;
    }

    private int o0m0() {
        return this.nnn;
    }

    private int o0mm() {
        return this.o00o;
    }

    private int o0mn() {
        return this.mom;
    }

    private String o0mo() {
        return this.o000;
    }

    private void o0n(int i) {
        this.nom = i;
    }

    private String o0n0() {
        return this.moo;
    }

    private int o0nm() {
        return this.oo0n;
    }

    private int o0nn() {
        return this.n0n;
    }

    private int o0no() {
        return this.ooo0;
    }

    private void o0o(int i) {
        this.n0n = i;
    }

    private int o0o0() {
        return this.nmn;
    }

    private int o0om() {
        return this.nno;
    }

    private int o0on() {
        return this.nnm;
    }

    private int o0oo() {
        return this.nn0;
    }

    private void om0(int i) {
        this.m0n = i;
    }

    private String om00() {
        return this.on0;
    }

    private int om0m() {
        return this.omo;
    }

    private int om0n() {
        return this.omm;
    }

    private int om0o() {
        return this.om0;
    }

    private void omm(int i) {
        this.m00 = i;
    }

    private long omm0() {
        return this.oooo * 1000;
    }

    private long ommm() {
        return this.nn;
    }

    private long ommn() {
        return this.n;
    }

    private long ommo() {
        return this.o00;
    }

    private void omn(int i) {
        this.oo0 = i;
    }

    private int omn0() {
        return this.o0;
    }

    private int omnm() {
        return this.om;
    }

    private List<n> omnn() {
        return this.n0;
    }

    private long omno() {
        return this.oo;
    }

    private void omo(int i) {
        this.onm = i;
    }

    private int omo0() {
        return this.oomm;
    }

    private int omom() {
        return this.ooon;
    }

    private int omon() {
        return this.oom0;
    }

    private long omoo() {
        return this.oomo;
    }

    private void on(int i) {
        this.n00 = i;
    }

    private void on0(int i) {
        this.omn = i;
    }

    private String on00() {
        return this.nmm;
    }

    private long on0m() {
        return this.mm;
    }

    private Map<String, String> on0n() {
        return this.m0;
    }

    private String on0o() {
        return this.mn;
    }

    private void onm(int i) {
        this.omo = i;
    }

    private static boolean onm0() {
        try {
            com.thinkup.expressad.om.m.o();
            com.thinkup.expressad.foundation.m.m.n().om();
            o oVarM = com.thinkup.expressad.om.m.m();
            if (oVarM != null) {
                return oVarM.on;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    private boolean onmm() {
        return (TextUtils.isEmpty(this.oon0) || TextUtils.isEmpty(this.oono) || TextUtils.isEmpty(this.oonm) || TextUtils.isEmpty(this.oonn)) ? false : true;
    }

    private boolean onmn() {
        return (TextUtils.isEmpty(this.oon0) || TextUtils.isEmpty(this.oono) || TextUtils.isEmpty(this.oonm) || TextUtils.isEmpty(this.om00)) ? false : true;
    }

    private String onmo() {
        return this.oonn;
    }

    private void onn(int i) {
        this.omm = i;
    }

    private int onn0() {
        return this.omon;
    }

    private int onnm() {
        return this.om0m;
    }

    private int onnn() {
        return this.om0n;
    }

    private int onno() {
        return this.om0o;
    }

    private void ono(int i) {
        this.om0 = i;
    }

    private boolean ono0() {
        return this.on;
    }

    private int onom() {
        return this.o0m;
    }

    private int onon() {
        return this.o0n;
    }

    private boolean onoo() {
        return this.mo;
    }

    private void oo(String str) {
        this.n0m = str;
    }

    private void oo0(int i) {
        this.non = i;
    }

    private List<String> oo00() {
        return this.no0;
    }

    private int oo0m() {
        return this.nom;
    }

    private int oo0n() {
        return this.non;
    }

    private int oo0o() {
        return this.noo;
    }

    private void oom(int i) {
        this.m0o = i;
    }

    private List<o0> oom0() {
        return this.mon;
    }

    private String oomm() {
        return this.mo0;
    }

    private int oomn() {
        return this.onm;
    }

    private int oomo() {
        return this.m0n;
    }

    private void oon(int i) {
        this.m0m = i;
    }

    private long oon0() {
        return this.onn;
    }

    private long oonm() {
        return this.ono * 1000;
    }

    private int oonn() {
        return this.oo0;
    }

    private long oono() {
        return this.m00;
    }

    private void ooo(int i) {
        this.nm0 = i;
    }

    private int ooo0() {
        return this.nm0;
    }

    private int ooom() {
        return this.m0o;
    }

    private int ooon() {
        return this.m0m;
    }

    private String oooo() {
        return this.nmo;
    }

    public final int m() {
        return this.n0o;
    }

    public final void n() {
        this.o = 0;
    }

    public final void o() {
        this.mn0 = 10;
    }

    public final void o0(int i) {
        this.o0nm = i;
    }

    public final void om(int i) {
        this.oo00 = i;
    }

    public final String toString() {
        return "cc=" + this.m + " upal=" + this.n + " cfc=" + this.o0 + " getpf=" + this.oo + " uplc=" + this.om + " rurl=" + this.no;
    }

    private void m0(String str) {
        this.o00n = str;
    }

    private void mn(String str) {
        this.mo0 = str;
    }

    private void mo(String str) {
        this.o000 = str;
    }

    private void n0(String str) {
        this.on0 = str;
    }

    private void n0m(int i) {
        this.mmm = i;
    }

    private void n0n(int i) {
        this.omnm = i;
    }

    private void n0o(int i) {
        this.o0n0 = i;
    }

    private void nm0(int i) {
        this.onmm = i;
    }

    private void nmm(int i) {
        this.onn0 = i;
    }

    private void nmn(int i) {
        this.onno = i;
    }

    private void nmo(int i) {
        this.onmn = i;
    }

    private void nn0(int i) {
        this.onnm = i;
    }

    private void no0(int i) {
        this.on00 = i;
    }

    private void nom(int i) {
        this.on0n = i;
    }

    private void non(int i) {
        this.onm0 = i;
    }

    private void noo(int i) {
        this.on0m = i;
    }

    private void om(String str) {
        this.o0oo = str;
    }

    private void on(String str) {
        this.o0om = str;
    }

    public final void m(int i) {
        if (i > 0) {
            this.oo0o = i;
        }
    }

    public final String m00() {
        return this.om00;
    }

    public final String m0m() {
        return this.omm0;
    }

    public final String m0n() {
        return this.ommo;
    }

    public final void m0o() {
        Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(this.oon0) || TextUtils.isEmpty(this.oono) || TextUtils.isEmpty(this.oonm) || TextUtils.isEmpty(this.oonn)) {
            this.oon0 = "Confirm to close? ";
            this.oono = "You will not be rewarded after closing the window";
            this.oonm = "Close it";
            this.oonn = "Continue";
        }
        if (TextUtils.isEmpty(this.oon0) || TextUtils.isEmpty(this.oono) || TextUtils.isEmpty(this.oonm) || TextUtils.isEmpty(this.om00)) {
            this.oon0 = "Confirm to close? ";
            this.oono = "You will not be rewarded after closing the window";
            this.oonm = "Close it";
            this.om00 = "Continue";
        }
    }

    public final void mm() {
        this.mom = 1;
    }

    public final void mm0() {
        this.onon = false;
    }

    public final void mmm() {
        this.onmo = 1;
    }

    public final String mmn() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.thinkup.expressad.om.o.m.m0, this.m);
            jSONObject.put(com.thinkup.expressad.om.o.m.n0, this.n);
            jSONObject.put(com.thinkup.expressad.om.o.m.no, this.o0);
            jSONObject.put(com.thinkup.expressad.om.o.m.o00, this.om);
            jSONObject.put(com.thinkup.expressad.om.o.m.oon, this.on);
            jSONObject.put(com.thinkup.expressad.om.o.m.nn, this.mo);
            jSONObject.put("plct", this.nm);
            jSONObject.put(com.thinkup.expressad.om.o.m.on0, this.nn);
            jSONObject.put(com.thinkup.expressad.om.o.m.ono, this.no);
            jSONObject.put(com.thinkup.expressad.om.o.m.m0o, this.o0o);
            jSONObject.put("plctb", this.ooo);
            jSONObject.put(com.thinkup.expressad.om.o.m.nom, this.oooo);
            jSONObject.put(com.thinkup.expressad.om.o.m.non, this.ooom);
            jSONObject.put(com.thinkup.expressad.om.o.m.nmm, this.omo);
            jSONObject.put(com.thinkup.expressad.om.o.m.nmn, this.omm);
            jSONObject.put(com.thinkup.expressad.om.o.m.mo, this.mo0);
            jSONObject.put(com.thinkup.expressad.om.o.m.mm, this.moo);
            jSONObject.put(com.thinkup.expressad.om.o.m.mn, this.mom);
            jSONObject.put(com.thinkup.expressad.om.o.m.nno, this.oomo);
            jSONObject.put(com.thinkup.expressad.om.o.m.noo, this.om0);
            jSONObject.put(com.thinkup.expressad.om.o.m.oooo, this.m00);
            jSONObject.put(com.thinkup.expressad.om.o.m.oo0n, this.onm);
            jSONObject.put(com.thinkup.expressad.om.o.m.ooo0, this.onn);
            jSONObject.put(com.thinkup.expressad.om.o.m.nmo, this.oom0);
            jSONObject.put(com.thinkup.expressad.om.o.m.onon, this.oomm);
            jSONObject.put(com.thinkup.expressad.om.o.m.onnn, this.ooo0);
            jSONObject.put("iex", this.m0n);
            jSONObject.put(com.thinkup.expressad.om.o.m.o00n, this.m0o);
            jSONObject.put(com.thinkup.expressad.om.o.m.o0o0, this.m0m);
            jSONObject.put(com.thinkup.expressad.om.o.m.o0m0, this.oomn);
            jSONObject.put(com.thinkup.expressad.om.o.m.o000, this.oo0n);
            jSONObject.put("pf", this.n0n);
            jSONObject.put(com.thinkup.expressad.om.o.m.o0nn, this.noo);
            jSONObject.put("pid", this.nmo);
            jSONObject.put(com.thinkup.expressad.om.o.m.o0n0, this.nom);
            jSONObject.put(com.thinkup.expressad.om.o.m.o0no, this.non);
            jSONObject.put(com.thinkup.expressad.om.o.m.o0nm, this.nm0);
            jSONObject.put(com.thinkup.expressad.om.o.m.nm0, this.ooon);
            jSONObject.put(com.thinkup.expressad.om.o.m.m0m0, this.nn0);
            jSONObject.put(com.thinkup.expressad.om.o.m.m0mo, this.nmn);
            jSONObject.put(com.thinkup.expressad.om.o.m.m0mm, this.nno);
            jSONObject.put("sc", this.nnm);
            jSONObject.put(com.thinkup.expressad.om.o.m.m0n0, this.nnn);
            jSONObject.put(com.thinkup.expressad.om.o.m.m0nm, this.o00o);
            jSONObject.put(com.thinkup.expressad.om.o.m.m0no, this.o000);
            jSONObject.put(com.thinkup.expressad.om.o.m.momo, this.o00m);
            jSONObject.put(com.thinkup.expressad.om.o.m.mon0, this.o0o0);
            jSONObject.put(com.thinkup.expressad.om.o.m.n0om, this.o);
            jSONObject.put(com.thinkup.expressad.om.o.m.n0mn, this.on0o);
            jSONObject.put(com.thinkup.expressad.om.o.m.nomm, this.n0o);
            jSONObject.put(com.thinkup.expressad.om.o.m.nom0, this.n00);
            jSONObject.put(com.thinkup.expressad.om.o.m.nmm0, this.onon);
            jSONObject.put(com.thinkup.expressad.om.o.m.nmoo, this.onom);
            jSONObject.put("isDefault", this.onmo);
            return jSONObject.toString();
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public final int mmo() {
        return this.onm0;
    }

    public final int mn0() {
        return this.onmm;
    }

    public final int mnm() {
        return this.onn0;
    }

    public final int mnn() {
        return this.onno;
    }

    public final int mno() {
        return this.onmn;
    }

    public final String mo0() {
        return this.ommm;
    }

    public final m mom() {
        return this.omnn;
    }

    public final void mon() {
        this.onom = 0;
    }

    public final int moo() {
        return this.omnm;
    }

    public final void n(int i) {
        this.o0no = i;
    }

    public final int n00() {
        return this.onnm;
    }

    public final int nm() {
        return this.oomn;
    }

    public final void nn() {
        this.oomn = com.thinkup.expressad.om.o.m.m00o;
    }

    public final void no() {
        this.ooo = com.thinkup.expressad.om.o.m.mmn;
    }

    public final void o(int i) {
        this.n0o = i;
    }

    public final void o0() {
        this.nmn = 1;
    }

    public final void o00() {
        this.oomo = com.thinkup.expressad.om.o.m.oo0o;
    }

    public final void o0m() {
        this.ooom = 10L;
    }

    public final boolean o0n() {
        return this.o0o;
    }

    public final long o0o() {
        return this.ooom * 1000;
    }

    public final void om0() {
        this.nm = com.thinkup.expressad.om.o.m.mmm;
    }

    public final String omm() {
        return this.m;
    }

    public final void omn() {
        this.o0 = 1;
    }

    public final void omo() {
        this.nn = 0L;
    }

    public final void on0() {
        this.mo = true;
    }

    public final String onm() {
        return this.oono;
    }

    public final String onn() {
        return this.oonm;
    }

    public final String ono() {
        return this.oon0;
    }

    public final void oo(int i) {
        this.o0nn = i;
    }

    public final void oo0() {
        this.o0o = false;
    }

    public final void oom() {
        this.no = false;
    }

    public final long oon() {
        return this.nm;
    }

    public final boolean ooo() {
        return this.no;
    }

    private void m(List<String> list) {
        this.no0 = list;
    }

    private void mm(String str) {
        this.nmo = str;
    }

    private void n(List<o0> list) {
        this.mon = list;
    }

    private void nm(String str) {
        this.nmm = str;
    }

    private void nn(String str) {
        this.mn = str;
    }

    private void no(String str) {
        this.m = str;
    }

    private void o(LinkedList<String> linkedList) {
        this.mno = linkedList;
    }

    private void o0(long j) {
        this.o00 = j;
    }

    private void o00(String str) {
        this.oon0 = str;
    }

    private void o0m(String str) {
        this.oonm = str;
    }

    private void o0n(String str) {
        this.oonn = str;
    }

    private void o0o(String str) {
        this.oono = str;
    }

    private void om0(String str) {
        this.ommn = str;
    }

    private static Map<String, C0581o> omm(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                C0581o c0581o = new C0581o();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    c0581o.o(jSONObjectOptJSONObject);
                }
                map.put(next, c0581o);
            }
            return map;
        } catch (JSONException e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
            return null;
        } catch (Exception e2) {
            if (com.thinkup.expressad.m.o) {
                e2.printStackTrace();
            }
            return null;
        }
    }

    private void omn(String str) {
        this.ono0 = str;
    }

    private void omo(String str) {
        this.omn0 = str;
    }

    private void on0(String str) {
        this.onoo = str;
    }

    private void oo0(String str) {
        this.om00 = str;
    }

    private void oom(String str) {
        this.ommo = str;
    }

    private void oon(String str) {
        this.ommm = str;
    }

    private void ooo(String str) {
        this.omm0 = str;
    }

    public final void m0() {
        this.nnn = 1;
    }

    public final int mn() {
        return this.omn;
    }

    public final void mo() {
        this.o00o = -1;
    }

    public final long n0() {
        if (this.ooo <= 0) {
            this.ooo = com.thinkup.expressad.om.o.m.mmn;
        }
        return this.ooo;
    }

    public final void om() {
        this.nno = 1;
    }

    public final void on() {
        this.nnm = 0;
    }

    public final void oo() {
        this.nn0 = 1;
    }

    private void m(long j) {
        this.ono = j;
    }

    private void n(long j) {
        this.oooo = j;
    }

    private void o(List<com.thinkup.expressad.foundation.o0.n> list) {
        this.mm0 = list;
    }

    private void o0(List<n> list) {
        this.n0 = list;
    }

    private void om(long j) {
        this.oo = j;
    }

    private void on(long j) {
        this.mm = j;
    }

    private void oo(long j) {
        this.n = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static o m(String str) {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                o oVar = new o();
                try {
                    oVar.m = jSONObject.optString(com.thinkup.expressad.om.o.m.m0);
                    oVar.moo = jSONObject.optString(com.thinkup.expressad.om.o.m.mm, "thinkup");
                    oVar.n = jSONObject.optLong(com.thinkup.expressad.om.o.m.n0);
                    oVar.o0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.no);
                    oVar.oo = jSONObject.optLong("getpf");
                    oVar.om = jSONObject.optInt(com.thinkup.expressad.om.o.m.o00);
                    oVar.on = jSONObject.optBoolean(com.thinkup.expressad.om.o.m.oon);
                    oVar.mm = jSONObject.optLong("current_time");
                    oVar.mo = jSONObject.optBoolean(com.thinkup.expressad.om.o.m.nn);
                    oVar.nn = jSONObject.optLong(com.thinkup.expressad.om.o.m.on0);
                    oVar.nm = jSONObject.optLong("plct") == 0 ? com.thinkup.expressad.om.o.m.mmm : jSONObject.optLong("plct");
                    oVar.no = jSONObject.optBoolean(com.thinkup.expressad.om.o.m.ono);
                    oVar.o00 = jSONObject.optLong(com.thinkup.expressad.om.o.m.m00);
                    oVar.o0o = jSONObject.optBoolean(com.thinkup.expressad.om.o.m.m0o);
                    oVar.o0m = jSONObject.optInt(com.thinkup.expressad.om.o.m.n0m);
                    oVar.o0n = jSONObject.optInt(com.thinkup.expressad.om.o.m.n0n);
                    oVar.mom = jSONObject.optInt(com.thinkup.expressad.om.o.m.mn);
                    oVar.oo0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.no0, 1800);
                    oVar.om0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.noo);
                    oVar.ooo = jSONObject.optLong("plctb") == 0 ? com.thinkup.expressad.om.o.m.mmn : jSONObject.optLong("plctb");
                    oVar.ooon = jSONObject.optInt(com.thinkup.expressad.om.o.m.nm0);
                    oVar.oom0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.nmo);
                    oVar.om0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.noo, 100);
                    oVar.omo = jSONObject.optInt(com.thinkup.expressad.om.o.m.nmm, 2);
                    oVar.omm = jSONObject.optInt(com.thinkup.expressad.om.o.m.nmn, 2);
                    boolean z = true;
                    oVar.omn = jSONObject.optInt(com.thinkup.expressad.om.o.m.nn0, 1);
                    oVar.oomo = jSONObject.optLong(com.thinkup.expressad.om.o.m.nno, com.thinkup.expressad.om.o.m.oo0o);
                    oVar.on0 = jSONObject.optString(com.thinkup.expressad.om.o.m.nnm);
                    oVar.ono = jSONObject.optLong(com.thinkup.expressad.om.o.m.nnn, com.thinkup.expressad.om.o.m.oo0m);
                    oVar.onm = jSONObject.optInt(com.thinkup.expressad.om.o.m.oo0n, 1);
                    oVar.onn = jSONObject.optInt(com.thinkup.expressad.om.o.m.ooo0, 604800);
                    oVar.m00 = jSONObject.optInt(com.thinkup.expressad.om.o.m.oooo, com.thinkup.expressad.om.o.m.oomo);
                    oVar.oomm = jSONObject.optInt(com.thinkup.expressad.om.o.m.onon, 3);
                    oVar.ooo0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.onnn, 1);
                    oVar.nmm = jSONObject.optString(com.thinkup.expressad.om.o.m.ooom, "");
                    oVar.oo0n = jSONObject.optInt(com.thinkup.expressad.om.o.m.o000, 1);
                    oVar.nn0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.m0m0, 1);
                    oVar.nmn = jSONObject.optInt(com.thinkup.expressad.om.o.m.m0mo, 1);
                    oVar.nno = jSONObject.optInt(com.thinkup.expressad.om.o.m.m0mm, 1);
                    int i = 0;
                    oVar.nnm = jSONObject.optInt("sc", 0);
                    oVar.nnn = jSONObject.optInt(com.thinkup.expressad.om.o.m.m0n0, 1);
                    oVar.o00o = jSONObject.optInt(com.thinkup.expressad.om.o.m.m0nm, -1);
                    oVar.o00m = jSONObject.optInt(com.thinkup.expressad.om.o.m.momo, 2);
                    oVar.o0o0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.mon0, 86400);
                    oVar.o00n = jSONObject.optString(com.thinkup.expressad.om.o.m.momm);
                    oVar.o0om = jSONObject.optString(com.thinkup.expressad.om.o.m.mnnm);
                    oVar.o0oo = jSONObject.optString(com.thinkup.expressad.om.o.m.mnno);
                    oVar.o0on = jSONObject.optInt(com.thinkup.expressad.om.o.m.n0oo);
                    oVar.mnn = jSONObject.optInt(com.thinkup.expressad.om.o.m.mmom, com.thinkup.expressad.om.o.m.mmm0);
                    oVar.mnm = jSONObject.optInt(com.thinkup.expressad.om.o.m.mmoo, 0);
                    try {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.thinkup.expressad.om.o.m.mmo0);
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            LinkedList<String> linkedList = new LinkedList<>();
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                linkedList.add(jSONArrayOptJSONArray.optString(i2));
                            }
                            oVar.mno = linkedList;
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    long jOptLong = jSONObject.optLong(com.thinkup.expressad.om.o.m.nom);
                    if (jOptLong == 0) {
                        oVar.oooo = 20L;
                    } else {
                        oVar.oooo = jOptLong;
                    }
                    long jOptLong2 = jSONObject.optLong(com.thinkup.expressad.om.o.m.non);
                    if (jOptLong2 == 0) {
                        oVar.ooom = 10L;
                    } else {
                        oVar.ooom = jOptLong2;
                        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(com.thinkup.expressad.om.o.m.oom);
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                            HashMap map = new HashMap();
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i3);
                                map.put(jSONObjectOptJSONObject.optString("domain"), jSONObjectOptJSONObject.optString("format"));
                            }
                            oVar.m0 = map;
                        }
                    }
                    oVar.m0o = jSONObject.optInt(com.thinkup.expressad.om.o.m.o00n, 3);
                    oVar.m0m = jSONObject.optInt(com.thinkup.expressad.om.o.m.o0o0, 86400);
                    oVar.m0n = jSONObject.optInt("iex", 1);
                    JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(com.thinkup.expressad.om.o.m.o0om);
                    if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() <= 0) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                        for (int i4 = 0; i4 < jSONArrayOptJSONArray3.length(); i4++) {
                            String strOptString = jSONArrayOptJSONArray3.optString(i4);
                            if (omo.m(strOptString)) {
                                arrayList.add(o0.o(new JSONObject(strOptString)));
                            }
                        }
                    }
                    if (arrayList != null) {
                        oVar.mon = arrayList;
                    }
                    try {
                        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray(com.thinkup.expressad.om.o.m.o0on);
                        if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                            arrayList2 = new ArrayList();
                            for (int i5 = 0; i5 < jSONArrayOptJSONArray4.length(); i5++) {
                                String strOptString2 = jSONArrayOptJSONArray4.optString(i5);
                                if (omo.m(strOptString2)) {
                                    JSONObject jSONObject2 = new JSONObject(strOptString2);
                                    arrayList2.add(new com.thinkup.expressad.foundation.o0.n(jSONObject2.optInt("adtype"), jSONObject2.optString("unitid")));
                                }
                            }
                        }
                        if (arrayList2 != null) {
                            oVar.mm0 = arrayList2;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    oVar.oomn = jSONObject.optInt(com.thinkup.expressad.om.o.m.o0m0, com.thinkup.expressad.om.o.m.m00o);
                    oVar.n0n = jSONObject.optInt("pf", 900);
                    oVar.noo = jSONObject.optInt(com.thinkup.expressad.om.o.m.o0nn, 20);
                    oVar.nmo = jSONObject.optString("pid");
                    JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray(com.thinkup.expressad.om.o.m.o0mm);
                    if (jSONArrayOptJSONArray5 != null && jSONArrayOptJSONArray5.length() > 0) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i6 = 0; i6 < jSONArrayOptJSONArray5.length(); i6++) {
                            arrayList3.add(jSONArrayOptJSONArray5.optString(i6));
                        }
                        oVar.no0 = arrayList3;
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(com.thinkup.expressad.om.o.m.o0mn);
                    if (jSONObjectOptJSONObject2 != null) {
                        oVar.nom = jSONObjectOptJSONObject2.optInt(com.thinkup.expressad.om.o.m.o0n0, 1);
                        oVar.non = jSONObjectOptJSONObject2.optInt(com.thinkup.expressad.om.o.m.o0no, 1);
                        oVar.nm0 = jSONObjectOptJSONObject2.optInt(com.thinkup.expressad.om.o.m.o0nm, 1);
                    }
                    oVar.oon0 = jSONObject.optString(com.thinkup.expressad.om.o.m.mn0o, "");
                    oVar.oono = jSONObject.optString(com.thinkup.expressad.om.o.m.mn0m, "");
                    oVar.oonm = jSONObject.optString(com.thinkup.expressad.om.o.m.mn0n, "");
                    oVar.oonn = jSONObject.optString(com.thinkup.expressad.om.o.m.mno0, "");
                    oVar.om00 = jSONObject.optString(com.thinkup.expressad.om.o.m.mnoo, "");
                    oVar.om0o = jSONObject.optInt(com.thinkup.expressad.om.o.m.mnom, 0);
                    oVar.om0m = jSONObject.optInt(com.thinkup.expressad.om.o.m.mnon, 21600);
                    oVar.om0n = jSONObject.optInt(com.thinkup.expressad.om.o.m.mnm0, 2);
                    oVar.omo0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.mnmo, 0);
                    oVar.omoo = jSONObject.optInt(com.thinkup.expressad.om.o.m.mnmm, 0);
                    oVar.omom = jSONObject.optInt(com.thinkup.expressad.om.o.m.mnmn, 604800);
                    oVar.omon = jSONObject.optInt(com.thinkup.expressad.om.o.m.mnn0, 0);
                    oVar.omm0 = jSONObject.optString("adchoice_icon", "");
                    oVar.ommm = jSONObject.optString("adchoice_link", "");
                    oVar.ommo = jSONObject.optString("adchoice_size", "");
                    oVar.omn0 = jSONObject.optString("platform_logo", "");
                    oVar.ommn = jSONObject.optString("platform_name", "");
                    oVar.omno = omm(jSONObject.optString(com.thinkup.expressad.om.o.m.n0o0, ""));
                    oVar.o = jSONObject.optInt(com.thinkup.expressad.om.o.m.n0om, 0);
                    oVar.on00 = jSONObject.optInt(com.thinkup.expressad.om.o.m.n0m0, 0);
                    oVar.n0o = jSONObject.optInt(com.thinkup.expressad.om.o.m.nomm, 120);
                    oVar.n00 = jSONObject.optInt(com.thinkup.expressad.om.o.m.nom0, 10);
                    oVar.n0m = jSONObject.optString(com.thinkup.expressad.om.o.m.nno0, "");
                    oVar.on0o = jSONObject.optString(com.thinkup.expressad.om.o.m.n0mn, "");
                    oVar.on0m = jSONObject.optInt(com.thinkup.expressad.om.o.m.n0n0, 2);
                    oVar.on0n = jSONObject.optInt(com.thinkup.expressad.om.o.m.n0no, 7200);
                    oVar.onoo = jSONObject.optString(com.thinkup.expressad.om.o.m.nmo0);
                    oVar.ono0 = jSONObject.optString(com.thinkup.expressad.om.o.m.nmn0);
                    int iOptInt = jSONObject.optInt(com.thinkup.expressad.om.o.m.nmoo, 0);
                    if (iOptInt > 2 || iOptInt < 0) {
                        iOptInt = 0;
                    }
                    oVar.onom = iOptInt;
                    oVar.onon = jSONObject.optBoolean(com.thinkup.expressad.om.o.m.nmm0, false);
                    JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray(com.thinkup.expressad.om.o.m.nm0n);
                    if (jSONArrayOptJSONArray6 != null && jSONArrayOptJSONArray6.length() > 0) {
                        for (int i7 = 0; i7 < jSONArrayOptJSONArray6.length(); i7++) {
                            JSONObject jSONObject3 = jSONArrayOptJSONArray6.getJSONObject(i7);
                            Iterator<String> itKeys = jSONObject3.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (!TextUtils.isEmpty(next) && jSONObject3.getBoolean(next)) {
                                    oVar.oo0m.add(Integer.valueOf(Integer.parseInt(next)));
                                }
                            }
                        }
                    }
                    try {
                        int iOptInt2 = jSONObject.optInt("lqcnt", 30);
                        int iOptInt3 = jSONObject.optInt("lqto", 5);
                        int iOptInt4 = jSONObject.optInt("lqswt", 0);
                        int iOptInt5 = jSONObject.optInt("lqtype", 0);
                        oVar.o0mo = iOptInt3;
                        oVar.o0m0 = iOptInt2;
                        oVar.o0mm = iOptInt4;
                        oVar.o0mn = iOptInt5;
                        int i8 = Integer.parseInt(com.thinkup.core.express.o.o.m(jSONObject.optString("lqpt")));
                        if (i8 > 0 && i8 < 65535) {
                            oVar.o0n0 = i8;
                        }
                    } catch (Exception unused) {
                    }
                    oVar.onm0 = jSONObject.optInt(com.thinkup.expressad.om.o.m.nmno, 0);
                    try {
                        int iOptInt6 = jSONObject.optInt("l", 3);
                        boolean z2 = jSONObject.optInt("k", 0) == 1;
                        if (jSONObject.optInt("m", 1) != 1) {
                            z = false;
                        }
                        oVar.mmm = iOptInt6;
                        oVar.mmo = z2;
                        oVar.mmn = z;
                    } catch (Exception e2) {
                        e2.getMessage();
                    }
                    oVar.omnm = jSONObject.optInt(com.thinkup.expressad.om.o.m.nnom, 0);
                    oVar.omnn = m.o(jSONObject.optJSONObject(com.thinkup.expressad.om.o.m.nnon));
                    try {
                        int iOptInt7 = jSONObject.optInt(com.thinkup.expressad.om.o.m.nnn0, com.thinkup.expressad.foundation.on.o.n00m);
                        int iOptInt8 = jSONObject.optInt(com.thinkup.expressad.om.o.m.nnno, com.thinkup.expressad.foundation.on.o.n0o0);
                        int iOptInt9 = jSONObject.optInt(com.thinkup.expressad.om.o.m.nnnm, com.thinkup.expressad.foundation.on.o.n0oo);
                        int iOptInt10 = jSONObject.optInt(com.thinkup.expressad.om.o.m.a, com.thinkup.expressad.foundation.on.o.n0mm);
                        if (iOptInt7 <= 0) {
                            iOptInt7 = com.thinkup.expressad.foundation.on.o.n00m;
                        }
                        if (iOptInt8 <= 0) {
                            iOptInt8 = com.thinkup.expressad.foundation.on.o.n0o0;
                        }
                        if (iOptInt9 <= 0) {
                            iOptInt9 = com.thinkup.expressad.foundation.on.o.n0oo;
                        }
                        if (iOptInt10 < 0) {
                            iOptInt10 = com.thinkup.expressad.foundation.on.o.n0mm;
                        }
                        oVar.o0nn = iOptInt7;
                        oVar.o0no = iOptInt8;
                        oVar.o0nm = iOptInt9;
                        oVar.oo00 = iOptInt10;
                        int iOptInt11 = jSONObject.optInt(com.thinkup.expressad.om.o.m.nnnn, 0);
                        if (iOptInt11 >= 0) {
                            i = iOptInt11;
                        }
                        oVar.mn0 = i;
                        oVar.m(jSONObject.optInt(com.thinkup.expressad.om.o.m.b, 10));
                        return oVar;
                    } catch (Exception unused2) {
                        arrayList2 = oVar;
                    }
                } catch (Exception e3) {
                    e = e3;
                    arrayList2 = oVar;
                    e.printStackTrace();
                    return arrayList2;
                }
            }
        } catch (Exception e4) {
            e = e4;
        }
        return arrayList2;
    }

    public static String n(String str) {
        try {
            com.thinkup.expressad.om.m.o();
            com.thinkup.expressad.foundation.m.m.n().om();
            o oVarM = com.thinkup.expressad.om.m.m();
            if (oVarM != null && oVarM.m0 != null) {
                String host = Uri.parse(str).getHost();
                Iterator<Map.Entry<String, String>> it = oVarM.m0.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (!TextUtils.isEmpty(host) && host.contains(key)) {
                        String str2 = oVarM.m0.get(key);
                        if (TextUtils.isEmpty(str2)) {
                            return "";
                        }
                        return str2.replace("{gaid}", no.om());
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public final void o(String str) {
        this.moo = str;
    }

    public final void o0(String str) {
        this.on0o = str;
    }

    private void o(long j) {
        this.onn = j;
    }

    private void o(Map<String, String> map) {
        this.m0 = map;
    }

    private void o(boolean z) {
        this.on = z;
    }

    private void o(m mVar) {
        this.omnn = mVar;
    }

    private void n(boolean z) {
        this.mmn = z;
    }

    private void m(Map<String, C0581o> map) {
        this.omno = map;
    }

    private void m(boolean z) {
        this.mmo = z;
    }
}
