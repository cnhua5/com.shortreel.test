package com.thinkup.core.m.o;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.chartboost.sdk.privacy.model.COPPA;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.basead.adx.api.TUAdxSetting;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n0.m.o0;
import com.thinkup.core.common.n0.o0o;
import com.thinkup.core.common.n0.oo;
import com.thinkup.core.common.nn;
import com.thinkup.core.common.ooo.mn;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.o0.n0;
import com.thinkup.core.o0.nm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o extends com.thinkup.core.common.n0.o {
    public static final int m = 1;
    private static final String moo = "o";
    public static final String n = "ex_pkg";
    public static final int o = 0;
    String m0;
    public long m00;
    public long m0m;
    public int m0n;
    public long m0o;
    String mm;
    String mn;
    String mo;
    public long mo0;
    private int mom;
    int n0;
    private int no0;
    private long nom;
    private long non;
    private TUAdRequest noo;
    String o0;
    String om;
    String om0;
    String omm;
    String omn;
    String omo;
    String on;
    JSONObject on0;
    public long onm;
    public long onn;
    public long ono;
    String oo;
    int oom;
    String oon;
    int ooo;
    private final String mon = n0.o.mm;
    private final String mm0 = "request_id";
    private final String mmo = "ch_info";
    private final String mmm = oo.onm0;
    private final String mmn = "np";
    private final String mn0 = "hb_size";
    private final String mno = "last_wf";
    private final String mnm = "co";
    private final String mnn = n0.o.mno;
    private final String n00 = "debug";
    private final String n0o = oo.on0o;
    private final String n0m = "last_win";
    private final String n0n = "last_m_data";

    public o(String str, String str2, String str3, List<JSONObject> list, int i, n0 n0Var) {
        this.no0 = 0;
        this.o0 = str3;
        this.on = str;
        this.m0 = str2;
        this.mom = i;
        JSONArray jSONArray = new JSONArray();
        Iterator<JSONObject> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        this.oo = mn.o(jSONArray.toString().getBytes());
        if (n0Var != null) {
            this.n0 = n0Var.nno();
            this.ooo = n0Var.o0no();
            this.no0 = n0Var.omoo();
        }
    }

    private void o0(int i) {
        this.oom = i;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m0() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String mm() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> mn() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context mo() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        if (this.mom == 0) {
            map.put("Accept-Encoding", "gzip");
        }
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int n0() {
        return 246;
    }

    @Override // com.thinkup.core.common.n0.o
    public final o0 no() {
        return o0.o("bid");
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 1;
    }

    @Override // com.thinkup.core.common.n0.o
    public final List<String> o0o() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(mo.omn.o);
        return arrayList;
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject om() {
        JSONObject jSONObjectOm = super.om();
        try {
            jSONObjectOm.put("p_ls", this.m0n);
            jSONObjectOm.put("p_lt_f_i", this.mo0);
        } catch (Throwable unused) {
        }
        return jSONObjectOm;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String on() throws JSONException {
        String string = oo().toString();
        String string2 = om().toString();
        HashMap map = new HashMap();
        String strO = mn.o(string);
        String strO2 = mn.o(string2);
        map.put("p", strO);
        map.put(oo.n0o, strO2);
        map.put(n0.o.mm, this.oo);
        map.put("request_id", this.o0);
        int i = this.oom;
        if (i > 0) {
            map.put("hb_size", Integer.valueOf(i));
        }
        if (this.mom == 0) {
            if (!TextUtils.isEmpty(this.om)) {
                map.put("ch_info", this.om);
            }
            if (!TextUtils.isEmpty(this.mo)) {
                map.put(oo.onm0, this.mo);
            }
            if (!TextUtils.isEmpty(this.mm)) {
                map.put("np", this.mm);
            }
            if (!TextUtils.isEmpty(this.oon)) {
                map.put("last_wf", this.oon);
            }
            if (!TextUtils.isEmpty(this.om0)) {
                map.put("co", this.om0);
            }
            map.put(n0.o.mno, this.omo);
            if (o0n.m().n0() != null) {
                map.put(n, mn.o(o0n.m().n0().toString()));
            }
            if (o0n.m().m00() && o0n.m().omo()) {
                map.put("debug", 1);
            }
            if (!TextUtils.isEmpty(this.mn)) {
                map.put(oo.on0o, this.mn);
            }
            if (!TextUtils.isEmpty(this.omm)) {
                map.put("last_win", this.omm);
            }
            if (!TextUtils.isEmpty(this.omn)) {
                map.put("last_m_data", this.omn);
            }
        }
        Set<String> setKeySet = map.keySet();
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : setKeySet) {
                jSONObject.put(str, map.get(str));
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject oo() throws JSONException {
        n0 n0VarM;
        JSONObject jSONObjectOonn;
        Object obj;
        JSONObject jSONObjectO;
        JSONObject jSONObjectOo = super.oo();
        try {
            jSONObjectOo.put("app_id", o0n.m().o00());
            jSONObjectOo.put(oo.onoo, this.m0);
            jSONObjectOo.put("session_id", o0n.m().on(this.m0));
            jSONObjectOo.put("t_g_id", this.n0);
            jSONObjectOo.put("gro_id", this.ooo);
            String strOno = o0n.m().ono();
            if (!TextUtils.isEmpty(strOno)) {
                jSONObjectOo.put("sy_id", strOno);
            }
            String strOnm = o0n.m().onm();
            if (TextUtils.isEmpty(strOnm)) {
                o0n.m().mn(o0n.m().on0());
                jSONObjectOo.put("bk_id", o0n.m().on0());
            } else {
                jSONObjectOo.put("bk_id", strOnm);
            }
            jSONObjectOo.put("deny", no.o0o(o0n.m().on()));
            if (this.mom == 0) {
                jSONObjectOo.put("misk_spt", nn.o().n());
                nn.o();
                jSONObjectOo.put("misk_pt_det", nn.m());
            }
            JSONObject jSONObjectO2 = oo.o(this.m0);
            if (jSONObjectO2 != null) {
                jSONObjectOo.put("customs", jSONObjectO2);
            }
            oo.o(jSONObjectOo);
            nm nmVarO = nm.o(o0n.m().on());
            String str = this.m0;
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (!TextUtils.isEmpty(str) && (n0VarM = nmVarO.m(str)) != null && (jSONObjectOonn = n0VarM.oonn()) != null) {
                        jSONObjectOo.put(n0.o.noo, jSONObjectOonn);
                    }
                } catch (Exception unused) {
                }
            }
            if (this.no0 > 0 && (jSONObjectO = com.thinkup.core.n.m.o().o(this.m0, this.no0)) != null) {
                jSONObjectOo.put(oo.o0om, jSONObjectO);
            }
            if (TUAdxSetting.getInstance().isAdxNetworkMode(this.m0)) {
                jSONObjectOo.put(oo.omnn, 1);
                jSONObjectOo.put("adap_c", this.on0);
            }
            boolean zM = o00.m();
            com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00());
            jSONObjectOo.put(COPPA.COPPA_STANDARD, (mVarM.ono() == 2 && zM) ? 1 : 2);
            jSONObjectOo.put("ccpa", mVarM.on0() == 3 ? 1 : 2);
            jSONObjectOo.put("bid_ver", 1);
            o0m o0mVarN = o0n.m().n();
            if (o0mVarN != null) {
                o0mVarN.fillRequestDataForDl(jSONObjectOo);
            }
            long j = this.ono;
            if (j > 0) {
                jSONObjectOo.put("l_t_bstart", j);
            }
            long j2 = this.onm;
            if (j2 > 0) {
                jSONObjectOo.put("l_t_breq", j2);
            }
            long j3 = this.onn;
            if (j3 > 0) {
                jSONObjectOo.put("h_s_t", j3);
            }
            long j4 = this.m00;
            if (j4 > 0) {
                jSONObjectOo.put("h_b_to", j4);
            }
            long j5 = this.m0o;
            if (j5 > 0) {
                jSONObjectOo.put(n0.o.on0, j5);
            }
            long j6 = this.m0m;
            if (j6 > 0) {
                jSONObjectOo.put("sp_to", j6);
            }
            Pair<Integer, List<String>> pairM0n = o0n.m().m0n();
            if (pairM0n != null && (obj = pairM0n.first) != null) {
                jSONObjectOo.put(oo.onmn, ((Integer) obj).intValue());
            }
            String strOm = mVarM.om();
            if (!TextUtils.isEmpty(strOm)) {
                jSONObjectOo.put(oo.onn0, strOm);
            }
            TUAdRequest tUAdRequest = this.noo;
            if (tUAdRequest != null) {
                jSONObjectOo.put(oo.onmm, tUAdRequest.getChannelSource());
            } else {
                jSONObjectOo.put(oo.onmm, o0n.m().onn());
            }
        } catch (Exception unused2) {
        }
        return jSONObjectOo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        return this.on;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() {
        return on().getBytes();
    }

    public final void o(m mVar) {
        String str = mVar.o;
        if (str != null) {
            this.om = mn.o(str.getBytes());
        }
        this.oom = mVar.om;
        if (!TextUtils.isEmpty(mVar.m) && !TextUtils.equals("[]", mVar.m)) {
            this.mo = mn.o(mVar.m.getBytes());
        }
        if (!TextUtils.isEmpty(mVar.n) && !TextUtils.equals("[]", mVar.n)) {
            this.mm = mn.o(mVar.n.getBytes());
        }
        if (!TextUtils.isEmpty(mVar.o0) && !TextUtils.equals("[]", mVar.o0)) {
            this.oon = mn.o(mVar.o0.getBytes());
        }
        if (!TextUtils.isEmpty(mVar.oo) && !TextUtils.equals("[]", mVar.oo)) {
            this.om0 = mn.o(mVar.oo.getBytes());
        }
        this.omo = "";
        if (!TextUtils.isEmpty(mVar.on)) {
            this.omo = mn.o(mVar.on.getBytes());
        }
        if (!TextUtils.isEmpty(mVar.m0)) {
            this.mn = mn.o(mVar.m0.getBytes());
        }
        if (!TextUtils.isEmpty(mVar.mo) && !TextUtils.equals(JsonUtils.EMPTY_JSON, mVar.mo)) {
            this.omm = mn.o(mVar.mo.getBytes());
        }
        if (!TextUtils.isEmpty(mVar.mm) && !TextUtils.equals("[]", mVar.mm)) {
            this.omn = mn.o(mVar.mm.getBytes());
        }
        this.on0 = mVar.mn;
        this.ono = mVar.n0;
        this.onm = mVar.no;
        this.onn = mVar.nm;
        this.m00 = mVar.nn;
        this.m0o = mVar.o00;
        this.m0m = mVar.o0o;
        this.m0n = mVar.o0m;
        this.mo0 = mVar.o0n;
        this.noo = mVar.oo0;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i, Object obj) {
        super.o(i, obj);
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i, o0o o0oVar) {
        this.nom = System.currentTimeMillis();
        this.non = SystemClock.elapsedRealtime();
        super.o(i, o0oVar);
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        try {
            com.thinkup.core.common.oo0.oo.o("bid", this.m0, this.nom, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.non, this.noo);
            return new JSONObject(obj.toString());
        } catch (Exception unused) {
            return null;
        }
    }
}
