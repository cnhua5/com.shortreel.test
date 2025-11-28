package com.thinkup.core.common.on;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.basead.adx.api.ITUAdxHandler;
import com.thinkup.core.common.o0.o00;
import com.thinkup.core.o0.n0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class on0 extends om0 implements Comparable<on0> {
    public static final String om0 = "";
    public static final String omm = "PD";
    public static final String omn = "PA";
    public static final String omo = "PDB";
    public static final int on0 = 0;
    public static final int onm = 2;
    public static final int onn = 3;
    public static final int ono = 1;
    public String m;
    public String m0;
    private final String m00;
    private o0mm m0m;
    private String m0n;
    private boolean m0o;
    public String mm;
    private int mm0;
    private String mmm;
    private int mmn;
    private boolean mmo;
    public String mn;
    private String mn0;
    private int mnm;
    private String mnn;
    private String mno;
    public String mo;
    private o mo0;
    private double mom;
    private String mon;
    private ITUAdxHandler moo;
    public String n;
    public double n0;
    private int n00;
    private String n0o;
    public int nm;
    public double nn;
    public String no;
    public int o;
    public int o0;
    public double o00;
    public double o0m;
    public com.thinkup.core.m.n.m o0n;
    public String o0o;
    public long om;
    public String on;
    public long oo;
    public boolean oo0;
    public oo0m oom;
    public JSONObject oon;
    public List<omn> ooo;

    public interface o {
        void m(Map<String, Object> map);

        void o(Map<String, Object> map);
    }

    public on0(boolean z, double d, String str, String str2, String str3, String str4, String str5) {
        super(z, d, str, str2, str3, str4, str5, TUAdConst.CURRENCY.USD);
        this.m00 = on0.class.getSimpleName() + ":";
        this.mom = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mmn = -1;
        this.mno = "";
        this.mnm = 0;
    }

    private List<omn> omm() {
        return this.ooo;
    }

    private oo0m omo() {
        return this.oom;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(on0 on0Var) {
        return com.thinkup.core.common.ooo.n0.o(this, on0Var);
    }

    public final String m() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(o00.o.n, this.token);
            jSONObject.put(BidResponsed.KEY_CUR, this.m);
            jSONObject.put("origin_price", this.originPrice);
            jSONObject.put("price", this.price);
            jSONObject.put("nurl", this.winNoticeUrl);
            jSONObject.put("lurl", this.loseNoticeUrl);
            jSONObject.put("unit_id", this.n);
            jSONObject.put("nw_firm_id", this.o0);
            jSONObject.put("is_success", this.isSuccess ? 1 : 0);
            jSONObject.put("err_code", this.o);
            jSONObject.put("err_msg", this.errorMsg);
            jSONObject.put("expire", this.oo);
            jSONObject.put("out_data_time", this.om);
            jSONObject.put("is_send_winurl", this.m0o);
            jSONObject.put("tp_bid_id", this.on);
            jSONObject.put("burl", this.displayNoticeUrl);
            jSONObject.put("ad_source_id", this.mn);
            jSONObject.put("cur_rate", this.n0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(com.thinkup.core.common.mn.nno, this.nm);
            jSONObject.put("ctrl", jSONObject2);
            if (!TextUtils.isEmpty(this.no)) {
                jSONObject.put("bid_response", this.no);
            }
            jSONObject.put("ecpm_api", this.nn);
            jSONObject.put("cny_ecpm_api", this.o00);
            jSONObject.put(com.thinkup.core.common.mn.mnm, this.o0o);
            jSONObject.put("second_price", this.o0m);
            jSONObject.put("req_url", this.m0);
            jSONObject.put("bd_type", this.useType);
            jSONObject.put(com.thinkup.core.common.mn.o0o0, this.sortPrice);
            jSONObject.put("cny_price", this.rmbPrice);
            jSONObject.put("request_id", this.m0n);
            jSONObject.put("a_r", this.mom);
            Object obj = this.oon;
            if (obj != null) {
                jSONObject.put("adx_ctrl", obj);
            }
            if (!TextUtils.isEmpty(this.mon)) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(com.thinkup.core.common.mn.om0o, this.mon);
                jSONObject3.put("id", this.mm0);
                if (!TextUtils.isEmpty(this.mmm)) {
                    jSONObject3.put("cny_e_c", this.mmm);
                }
                jSONObject.put(n0.o.oo00, jSONObject3);
            }
            jSONObject.put("adx_mtg_mix_type", this.mmn);
            jSONObject.put("deal_type", this.mno);
            jSONObject.put("deal_id", this.mnn);
            jSONObject.put("deal_pri", this.n00);
            jSONObject.put("origin_request_id", getOriginRequestId());
            jSONObject.put("x_c", this.n0o);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public final synchronized void m0() {
        List<omn> list = this.ooo;
        if (list != null) {
            list.clear();
        }
    }

    public final double mm() {
        return this.mom;
    }

    public final o mn() {
        return this.mo0;
    }

    public final ITUAdxHandler mo() {
        return this.moo;
    }

    public final String n() {
        return this.m0n;
    }

    public final o0mm n0() {
        return this.m0m;
    }

    public final String nm() {
        return this.mmm;
    }

    public final int nn() {
        return this.mm0;
    }

    public final String no() {
        return this.mon;
    }

    public final boolean o() {
        return this.om < System.currentTimeMillis();
    }

    public final synchronized boolean o0() {
        if (this.m0o) {
            return true;
        }
        this.m0o = true;
        return false;
    }

    public final boolean o00() {
        return this.mmo;
    }

    public final String o0m() {
        return this.mn0;
    }

    public final boolean o0n() {
        return this.mnm != 0;
    }

    public final void o0o() {
        this.mmo = true;
    }

    public final synchronized o0mm om() {
        o0mm o0mmVar;
        List<omn> list = this.ooo;
        o0mmVar = null;
        if (list != null) {
            Iterator<omn> it = list.iterator();
            while (it.hasNext()) {
                o0mm o0mmVarO = it.next().o();
                if (o0mmVarO != null && com.thinkup.core.common.ooo.n0.o(o0mmVarO, o0mmVar) < 0) {
                    o0mmVar = o0mmVarO;
                }
            }
        }
        return o0mmVar;
    }

    public final String om0() {
        return this.n0o;
    }

    public final synchronized o0mm on() {
        o0mm o0mmVar;
        List<omn> list = this.ooo;
        o0mmVar = null;
        if (list != null) {
            Iterator<omn> it = list.iterator();
            while (it.hasNext()) {
                o0mm o0mmVarM = it.next().m();
                if (o0mmVarM != null && com.thinkup.core.common.ooo.n0.o(o0mmVarM, o0mmVar) < 0) {
                    o0mmVar = o0mmVarM;
                }
            }
        }
        return o0mmVar;
    }

    public final synchronized void oo() {
        this.biddingNotice = null;
    }

    public final int oo0() {
        return this.mnm;
    }

    public final String oom() {
        return this.mnn;
    }

    public final int oon() {
        return this.n00;
    }

    public final String ooo() {
        return this.mno;
    }

    public static on0 o(String str) {
        try {
            return o(new JSONObject(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void n(String str) {
        this.mn0 = str;
    }

    public static on0 o(JSONObject jSONObject) {
        int i;
        try {
            on0 on0Var = new on0(jSONObject.optInt("is_success") == 1, jSONObject.has("price") ? jSONObject.optDouble("price", AudioStats.AUDIO_AMPLITUDE_NONE) : 0.0d, jSONObject.optString(o00.o.n), jSONObject.optString("nurl"), jSONObject.optString("lurl"), jSONObject.optString("burl"), jSONObject.optString("err_msg"));
            on0Var.m = jSONObject.optString(BidResponsed.KEY_CUR);
            on0Var.n = jSONObject.optString("unit_id");
            on0Var.o0 = jSONObject.optInt("nw_firm_id");
            on0Var.o = jSONObject.optInt("err_code");
            on0Var.oo = jSONObject.optLong("expire");
            on0Var.om = jSONObject.optLong("out_data_time");
            on0Var.m0o = jSONObject.optBoolean("is_send_winurl");
            on0Var.mo = jSONObject.optString("offer_data");
            on0Var.on = jSONObject.optString("tp_bid_id");
            on0Var.mm = jSONObject.optString("burl_win");
            on0Var.mn = jSONObject.optString("ad_source_id");
            on0Var.n0 = jSONObject.optDouble("cur_rate", AudioStats.AUDIO_AMPLITUDE_NONE);
            on0Var.no = jSONObject.optString("bid_response");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ctrl");
            if (jSONObjectOptJSONObject != null) {
                on0Var.nm = jSONObjectOptJSONObject.optInt(com.thinkup.core.common.mn.nno);
            }
            on0Var.nn = jSONObject.optDouble("ecpm_api", AudioStats.AUDIO_AMPLITUDE_NONE);
            on0Var.o00 = jSONObject.optDouble("cny_ecpm_api", AudioStats.AUDIO_AMPLITUDE_NONE);
            on0Var.o0o = jSONObject.optString(com.thinkup.core.common.mn.mnm);
            on0Var.o0m = jSONObject.optDouble("second_price", AudioStats.AUDIO_AMPLITUDE_NONE);
            on0Var.m0 = jSONObject.optString("req_url", "");
            on0Var.useType = jSONObject.optInt("bd_type", 1);
            double dOptDouble = jSONObject.optDouble(com.thinkup.core.common.mn.o0o0, on0Var.price);
            on0Var.sortPrice = dOptDouble;
            on0Var.originPrice = jSONObject.optDouble("origin_price", dOptDouble);
            on0Var.rmbPrice = jSONObject.optDouble("cny_price", AudioStats.AUDIO_AMPLITUDE_NONE);
            int i2 = on0Var.o0;
            if (i2 == 1) {
                double d = on0Var.nn;
                if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    on0Var.price = d;
                    on0Var.sortPrice = d;
                }
                double d2 = on0Var.o00;
                if (d2 > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    on0Var.rmbPrice = d2;
                }
            }
            if (i2 == 66) {
                on0Var.mom = jSONObject.optDouble("a_r", AudioStats.AUDIO_AMPLITUDE_NONE);
            }
            Object objOpt = jSONObject.opt("request_id");
            if (objOpt != null) {
                on0Var.m0n = objOpt.toString();
            }
            on0Var.oon = jSONObject.optJSONObject("adx_ctrl");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(n0.o.oo00);
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                on0Var.mon = jSONObjectOptJSONObject2.optString(com.thinkup.core.common.mn.om0o);
                on0Var.mmm = jSONObjectOptJSONObject2.optString("cny_e_c");
                on0Var.mm0 = jSONObjectOptJSONObject2.optInt("id");
            }
            on0Var.mmn = jSONObject.optInt("adx_mtg_mix_type", -1);
            String strOptString = jSONObject.optString("deal_type", "");
            on0Var.mno = strOptString;
            int iHashCode = strOptString.hashCode();
            if (iHashCode == 0) {
                strOptString.equals("");
            } else {
                if (iHashCode != 2545) {
                    if (iHashCode != 2548) {
                        if (iHashCode == 79054 && strOptString.equals(omo)) {
                            on0Var.mnm = 3;
                            i = 0;
                        }
                    } else if (strOptString.equals(omm)) {
                        on0Var.mnm = 2;
                        i = 0;
                    }
                } else if (strOptString.equals(omn)) {
                    on0Var.mnm = 1;
                    i = 0;
                }
                on0Var.mnn = jSONObject.optString("deal_id", "");
                on0Var.n00 = jSONObject.optInt("deal_pri", i);
                on0Var.setOriginRequestId(jSONObject.optString("origin_request_id", ""));
                on0Var.n0o = jSONObject.optString("x_c", "");
                return on0Var;
            }
            i = 0;
            on0Var.mnm = 0;
            on0Var.mnn = jSONObject.optString("deal_id", "");
            on0Var.n00 = jSONObject.optInt("deal_pri", i);
            on0Var.setOriginRequestId(jSONObject.optString("origin_request_id", ""));
            on0Var.n0o = jSONObject.optString("x_c", "");
            return on0Var;
        } catch (Throwable unused) {
            return null;
        }
    }

    private void oo(String str) {
        this.mmm = str;
    }

    private void o0(String str) {
        this.mon = str;
    }

    public on0(boolean z, double d, double d2, String str, String str2, String str3, String str4, String str5) {
        super(z, d2, str, str2, str3, str4, str5, TUAdConst.CURRENCY.USD);
        this.m00 = on0.class.getSimpleName() + ":";
        this.mom = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.mmn = -1;
        this.mno = "";
        this.mnm = 0;
        this.sortPrice = d;
    }

    public final void m(String str) {
        this.m0n = str;
    }

    private void m(int i) {
        this.mm0 = i;
    }

    private int o(on0 on0Var) {
        return com.thinkup.core.common.ooo.n0.o(this, on0Var);
    }

    public final synchronized void o(omn omnVar) {
        if (omnVar == null) {
            return;
        }
        try {
            if (this.ooo == null) {
                this.ooo = Collections.synchronizedList(new ArrayList(4));
            }
            if (!this.ooo.contains(omnVar)) {
                this.ooo.add(omnVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void o(oo0m oo0mVar) {
        this.oom = oo0mVar;
    }

    public final void o(ITUAdxHandler iTUAdxHandler) {
        this.moo = iTUAdxHandler;
    }

    public final void o(o oVar) {
        this.mo0 = oVar;
    }

    public final void o(o0mm o0mmVar, double d) {
        this.m0m = o0mmVar;
        this.o0m = d;
    }

    public final int o(int i) {
        int i2 = this.mmn;
        if (i2 < 0 || i != 4) {
            return -1;
        }
        return i2 == 5 ? 3 : 4;
    }
}
