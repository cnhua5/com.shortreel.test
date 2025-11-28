package com.thinkup.expressad.foundation.o0;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.ss.texturerender.TextureRenderKeys;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class oo implements com.thinkup.expressad.on.o, Serializable {
    public static final String m = "pv_urls";
    public static final String m0 = "ads";
    public static final String m00 = "nscpt";
    public static final String m0m = "mof_tplid";
    public static final String m0n = "req_ext_data";
    public static final String m0o = "mof_template_url";
    public static final String mm = "frames";
    public static final String mn = "end_screen_url";
    public static final String mo = "template";
    public static final String mo0 = "replace_tmp";
    private static final String mom = "oo";
    private static final long mon = 1;
    public static final String n = "parent_session_id";
    public static final String n0 = "jm_do";
    public static final String nm = "vcn";
    public static final String nn = "token_r";
    public static final String no = "rks";
    public static final String o = "a";
    public static final String o0 = "ad_type";
    public static final String o00 = "encrypt_p";
    public static final String o0m = "tk_tcp_port";
    public static final String o0n = "csp";
    public static final String o0o = "irlfa";
    public static final String om = "html_url";
    public static final String om0 = "ia_url";
    public static final String omm = "ia_all_ext1";
    public static final String omn = "ia_all_ext2";
    public static final String omo = "ia_ori";
    public static final String on = "only_impression_url";
    public static final String on0 = "cam_tpl_url";
    public static final String onm = "cam_tpl_url";
    public static final String onn = "cam_html";
    public static final String ono = "cam_html";
    public static final String oo = "unit_size";
    public static final String oo0 = "do";
    public static final String oom = "ia_icon";
    public static final String oon = "ia_rst";
    public static final String ooo = "sh";
    private String mmm;
    private String mmn;
    private String mmo;
    private String mn0;
    private int mnm;
    private String mnn;
    private String mno;
    public ArrayList<o0> moo;
    private int n00;
    private String n0m;
    private String n0n;
    private String n0o;
    private String nm0;
    private List<com.thinkup.expressad.out.on> nmm;
    private int nmo;
    private HashMap<String, String> nn0;
    private String nnm;
    private String nnn;
    private HashMap<String, String> nno;
    private String no0;
    private String nom;
    private String non;
    private int noo;
    private String o000;
    private int o00m;
    private int o00o;
    private int o0o0;
    private String o0oo;
    private String mm0 = "";
    private StringBuffer nmn = new StringBuffer();
    private String o00n = "";

    private void m(String str) {
        this.mm0 = str;
    }

    private String m0() {
        return this.mmo;
    }

    private String mm() {
        return this.mmn;
    }

    private String mn() {
        return this.mn0;
    }

    private String mo() {
        return this.mmm;
    }

    private void n(String str) {
        this.mmo = str;
    }

    private String n0() {
        return this.mno;
    }

    private String nm() {
        return this.mnn;
    }

    private int nn() {
        return this.n00;
    }

    private int no() {
        return this.mnm;
    }

    private void o(int i) {
        this.mnm = i;
    }

    private void o0(String str) {
        this.mmm = str;
    }

    private String o00() {
        return this.n0o;
    }

    private String o0m() {
        return this.o00n;
    }

    private int o0n() {
        int i = this.o00o;
        if (i > 1) {
            return i;
        }
        return 1;
    }

    private String o0o() {
        return this.n0m;
    }

    private void om(String str) {
        this.mn0 = str;
    }

    private int om0() {
        return this.o0o0;
    }

    private String omm() {
        return this.no0;
    }

    private String omn() {
        return this.nom;
    }

    private List<com.thinkup.expressad.out.on> omo() {
        return this.nmm;
    }

    private String on() {
        return this.mm0;
    }

    private String on0() {
        return this.non;
    }

    private ArrayList<o0> onm() {
        return this.moo;
    }

    private int onn() {
        return this.nmo;
    }

    private String ono() {
        return this.nm0;
    }

    private void oo(String str) {
        this.mmn = str;
    }

    private int oo0() {
        int i = this.o00m;
        if (i == 1) {
            return i;
        }
        return 0;
    }

    private String oom() {
        return this.nnn;
    }

    private String oon() {
        return this.o000;
    }

    private String ooo() {
        return this.nnm;
    }

    private void m(int i) {
        this.n00 = i;
    }

    private void m0(String str) {
        this.mnn = str;
    }

    private void mm(String str) {
        this.n0m = str;
    }

    private void mn(String str) {
        this.o00n = str;
    }

    private void mo(String str) {
        this.n0o = str;
    }

    private void n(int i) {
        this.o00o = i;
    }

    private void n0(String str) {
        this.nnm = str;
    }

    private void nm(String str) {
        this.o000 = str;
    }

    private void nn(String str) {
        this.n0n = str;
    }

    private void no(String str) {
        this.nnn = str;
    }

    private void o0(int i) {
        this.o00m = i;
    }

    private void o00(String str) {
        this.no0 = str;
    }

    private void o0m(String str) {
        this.non = str;
    }

    private void o0n(String str) {
        this.nm0 = str;
    }

    private void o0o(String str) {
        this.nom = str;
    }

    private void om(int i) {
        this.noo = i;
    }

    private void on(String str) {
        this.mno = str;
    }

    private void oo(int i) {
        this.o0o0 = i;
    }

    public final HashMap<String, String> o() {
        return this.nn0;
    }

    private void o(HashMap<String, String> map) {
        this.nn0 = map;
    }

    private void on(int i) {
        this.nmo = i;
    }

    public final HashMap<String, String> m() {
        return this.nno;
    }

    public final String n() {
        return this.n0n;
    }

    public final int o0() {
        return this.noo;
    }

    public final String om() {
        try {
            if (!TextUtils.isEmpty(this.o0oo)) {
                return this.o0oo;
            }
            if (!TextUtils.isEmpty(this.nm0)) {
                Uri uri = Uri.parse(this.nm0);
                if (uri != null) {
                    this.o0oo = uri.getQueryParameter("k");
                }
                return this.o0oo;
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public final String oo() {
        StringBuffer stringBuffer = this.nmn;
        if (stringBuffer != null && stringBuffer.length() > 0) {
            return this.nmn.toString();
        }
        try {
            String strOm = com.thinkup.core.common.ooo.no.om();
            String strN = com.thinkup.core.common.ooo.no.n(com.thinkup.core.common.n.o0n.m().on());
            String strM = com.thinkup.core.common.ooo.no.m(com.thinkup.core.common.n.o0n.m().on());
            com.thinkup.core.common.n.o0n.m().on();
            String strValueOf = String.valueOf(com.thinkup.expressad.foundation.m0.nm.m());
            String str = com.thinkup.expressad.foundation.m0.nm.om(com.thinkup.core.common.n.o0n.m().on()) + TextureRenderKeys.KEY_IS_X + com.thinkup.expressad.foundation.m0.nm.on(com.thinkup.core.common.n.o0n.m().on());
            StringBuffer stringBuffer2 = this.nmn;
            stringBuffer2.append(this.noo);
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) "1"));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) Build.VERSION.RELEASE));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) com.thinkup.expressad.out.nn.o));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) com.thinkup.core.common.ooo.no.o()));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) str));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o(Integer.valueOf(com.thinkup.expressad.foundation.m0.nm.n(com.thinkup.expressad.foundation.m.m.n().oo()))));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) com.thinkup.core.common.ooo.no.oo(com.thinkup.expressad.foundation.m.m.n().oo())));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) strValueOf));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) strM));
            stringBuffer2.append(o((Object) strN));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) "at_device1"));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) "at_device2"));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) com.thinkup.core.common.ooo.no.o0(com.thinkup.core.common.n.o0n.m().on())));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) strOm));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) ""));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) com.thinkup.core.common.ooo.no.m()));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) ""));
            stringBuffer2.append("||");
            stringBuffer2.append(o((Object) ""));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            stringBuffer2.append(o((Object) (com.thinkup.core.common.n.o0n.m().ono() + "," + com.thinkup.core.common.n.o0n.m().onm())));
            stringBuffer2.append(com.thinkup.expressad.foundation.on.o.moon);
            this.nmn = stringBuffer2;
            com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
            if (o0mVarN != null) {
                return o0mVarN.fillCDataParam(this.nmn.toString());
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        String string = this.nmn.toString();
        string.replaceAll("at_device1", "");
        string.replaceAll("at_device2", "");
        return string;
    }

    private void m(HashMap<String, String> map) {
        this.nno = map;
    }

    private void o(List<com.thinkup.expressad.out.on> list) {
        this.nmm = list;
    }

    private static oo m(JSONObject jSONObject) {
        return m(jSONObject, "");
    }

    private void o(ArrayList<o0> arrayList) {
        this.moo = arrayList;
    }

    private static oo m(JSONObject jSONObject, String str) throws JSONException {
        String str2;
        int i;
        ArrayList arrayList;
        String str3 = "ads";
        String str4 = "template";
        String str5 = "parent_session_id";
        String str6 = "a";
        String str7 = "only_impression_url";
        String str8 = "html_url";
        if (jSONObject == null) {
            return null;
        }
        try {
            oo ooVar = new oo();
            try {
                String strOptString = jSONObject.optString("rks");
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    Iterator<String> itKeys = jSONObject2.keys();
                    HashMap<String, String> map = new HashMap<>();
                    while (itKeys != null && itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject2.optString(next));
                    }
                    ooVar.nn0 = map;
                }
                if (!TextUtils.isEmpty(str)) {
                    HashMap<String, String> map2 = new HashMap<>();
                    map2.put("encrypt_p", "");
                    map2.put("irlfa", "");
                    ooVar.nno = map2;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("req_ext_data");
                int iOptInt = jSONObject.optInt("nscpt", 1);
                String strOptString2 = jSONObject.optString("mof_template_url", "");
                int iOptInt2 = jSONObject.optInt("mof_tplid", 0);
                String string = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : "";
                new JSONArray();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pv_urls");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    str2 = string;
                    i = iOptInt;
                    arrayList = null;
                } else {
                    str2 = string;
                    arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                    i = iOptInt;
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        arrayList.add(jSONArrayOptJSONArray.getString(i2));
                    }
                }
                com.thinkup.expressad.foundation.n.o.o.o().o(jSONObject.optJSONObject("replace_tmp"));
                ooVar.n0n = jSONObject.optString("a");
                ooVar.no0 = jSONObject.optString("parent_session_id");
                ooVar.noo = jSONObject.optInt("ad_type");
                ooVar.nom = jSONObject.optString("unit_size");
                ooVar.non = jSONObject.optString("html_url");
                ooVar.nm0 = jSONObject.optString("only_impression_url");
                ooVar.nmo = jSONObject.optInt("template");
                ooVar.o0o0 = jSONObject.optInt("jm_do");
                ooVar.mno = jSONObject.optString("ia_icon");
                ooVar.mnm = jSONObject.optInt("ia_rst");
                ooVar.mnn = jSONObject.optString("ia_url");
                ooVar.n00 = jSONObject.optInt("ia_ori");
                ooVar.n0o = jSONObject.optString("ia_all_ext1");
                ooVar.n0m = jSONObject.optString("ia_all_ext2");
                ooVar.o00o = jSONObject.optInt("vcn");
                ooVar.o00m = jSONObject.optInt("token_r");
                ooVar.o00n = jSONObject.optString("encrypt_p");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("ads");
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("frames");
                String str9 = "parse campaign error ,campaign is null";
                String str10 = "end_screen_url";
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    String str11 = strOptString2;
                    int i3 = 0;
                    while (i3 < jSONArrayOptJSONArray3.length()) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray3.optJSONObject(i3);
                        int i4 = i3;
                        JSONArray jSONArray = jSONObjectOptJSONObject2.getJSONArray(str3);
                        String str12 = str3;
                        ArrayList arrayList3 = new ArrayList();
                        String str13 = str4;
                        JSONObject jSONObject3 = jSONObjectOptJSONObject2;
                        int i5 = 0;
                        while (i5 < jSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i5);
                            JSONArray jSONArray2 = jSONArrayOptJSONArray3;
                            String strOptString3 = jSONObject.optString(str7);
                            String str14 = str9;
                            String strOptString4 = jSONObject.optString(str8);
                            int i6 = i5;
                            String str15 = str10;
                            String strOptString5 = jSONObject.optString(str15);
                            JSONArray jSONArray3 = jSONArray;
                            String str16 = str11;
                            String str17 = str6;
                            String str18 = str2;
                            String str19 = str8;
                            ArrayList arrayList4 = arrayList2;
                            int i7 = i;
                            JSONObject jSONObject4 = jSONObject3;
                            String str20 = str5;
                            String str21 = str7;
                            int i8 = iOptInt2;
                            o0 o0VarO = o0.o(jSONObjectOptJSONObject3, strOptString3, strOptString4, strOptString5, false, ooVar, str);
                            if (o0VarO != null) {
                                o0VarO.mo(ooVar.mnn);
                                o0VarO.mm(ooVar.n00);
                                o0VarO.mo(ooVar.mnm);
                                o0VarO.m0(ooVar.mno);
                                o0VarO.m0(jSONObject.optInt("ad_type"));
                                o0VarO.om(jSONObject.optString("ia_ext1"));
                                o0VarO.on(jSONObject.optString("ia_ext2"));
                                o0VarO.om(ooVar.o0n());
                                o0VarO.oo(ooVar.oo0());
                                o0VarO.n(ooVar.o00n);
                                o0VarO.no(i8);
                                o0VarO.o0n(str16);
                                o0VarO.n0(i7);
                                o0VarO.o((List<String>) arrayList);
                                o0VarO.oo0(str18);
                                arrayList3.add(o0VarO);
                            } else {
                                ooVar.mm0 = str14;
                            }
                            str2 = str18;
                            str6 = str17;
                            str11 = str16;
                            str8 = str19;
                            str9 = str14;
                            iOptInt2 = i8;
                            str7 = str21;
                            str5 = str20;
                            jSONArrayOptJSONArray3 = jSONArray2;
                            jSONArray = jSONArray3;
                            arrayList2 = arrayList4;
                            jSONObject3 = jSONObject4;
                            str10 = str15;
                            i = i7;
                            i5 = i6 + 1;
                        }
                        String str22 = str11;
                        String str23 = str6;
                        ArrayList arrayList5 = arrayList2;
                        JSONObject jSONObject5 = jSONObject3;
                        String str24 = str5;
                        com.thinkup.expressad.out.on onVar = new com.thinkup.expressad.out.on();
                        onVar.m(jSONObject.optString(str24));
                        onVar.o(jSONObject.optString(str23));
                        onVar.o(arrayList3);
                        onVar.o(jSONObject5.optInt(str13));
                        arrayList5.add(onVar);
                        i3 = i4 + 1;
                        iOptInt2 = iOptInt2;
                        str11 = str22;
                        arrayList2 = arrayList5;
                        str8 = str8;
                        str7 = str7;
                        str10 = str10;
                        i = i;
                        str2 = str2;
                        str6 = str23;
                        str4 = str13;
                        str9 = str9;
                        str5 = str24;
                        str3 = str12;
                        jSONArrayOptJSONArray3 = jSONArrayOptJSONArray3;
                    }
                    ooVar.nmm = arrayList2;
                    return ooVar;
                }
                String str25 = "end_screen_url";
                String str26 = str2;
                int i9 = i;
                String str27 = "only_impression_url";
                String str28 = "html_url";
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    ArrayList<o0> arrayList6 = new ArrayList<>();
                    int i10 = 0;
                    while (i10 < jSONArrayOptJSONArray2.length()) {
                        JSONArray jSONArray4 = jSONArrayOptJSONArray2;
                        String str29 = str27;
                        str27 = str29;
                        String str30 = str28;
                        String str31 = str25;
                        str28 = str30;
                        str25 = str31;
                        o0 o0VarO2 = o0.o(jSONArray4.optJSONObject(i10), jSONObject.optString(str29), jSONObject.optString(str30), jSONObject.optString(str31), false, ooVar, str);
                        if (o0VarO2 != null) {
                            o0VarO2.no(iOptInt2);
                            o0VarO2.o0n(strOptString2);
                            o0VarO2.n0(i9);
                            o0VarO2.o((List<String>) arrayList);
                            o0VarO2.oo0(str26);
                            o0VarO2.om(ooVar.o0n());
                            o0VarO2.oo(ooVar.oo0());
                            o0VarO2.n(ooVar.o00n);
                            arrayList6.add(o0VarO2);
                        } else {
                            ooVar.mm0 = "parse campaign error ,campaign is null";
                        }
                        i10++;
                        jSONArrayOptJSONArray2 = jSONArray4;
                    }
                    ooVar.moo = arrayList6;
                }
                return ooVar;
            } catch (Exception unused) {
                return ooVar;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    private static Object o(Object obj) {
        return obj == null ? "" : obj;
    }

    private static oo o(JSONObject jSONObject) {
        return m(jSONObject, "");
    }

    private static oo o(JSONObject jSONObject, String str) {
        return m(jSONObject, str);
    }

    public static oo o(String str) {
        try {
            return m(new JSONObject(str), "");
        } catch (Throwable unused) {
            return null;
        }
    }
}
