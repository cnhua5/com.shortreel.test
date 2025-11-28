package com.thinkup.core.common.on;

import android.text.TextUtils;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class omn {
    static final String m = "hasShow";
    static final String m0 = "tpBidId";
    static final String mm = "deal_id";
    static final String mn = "deal_pri";
    static final String mo = "deal_type";
    static final String n = "hasClick";
    private static String n0 = "omn";
    static final String o = "reqId";
    static final String o0 = "price";
    static final String om = "isHB";
    static final String on = "adsListType";
    static final String oo = "networkFirmId";
    private final String nm;
    private boolean nn;
    private boolean no;
    private boolean o00;
    private o0mm o0m;
    private int o0n;
    private o0mm o0o;
    private String om0;
    private int omm;
    private String omo;
    private double oo0;
    private int oom;
    private String oon;
    private boolean ooo;

    public omn(String str) {
        this.nm = str;
    }

    private boolean no() {
        return this.no;
    }

    private static int o(int i) {
        if (i != 2) {
            if (i != 3) {
                if (i == 4 || i == 5) {
                    return 4;
                }
                if (i != 7) {
                    if (i != 8 && i != 11) {
                        return 1;
                    }
                }
            }
            return 2;
        }
        return 3;
    }

    public final synchronized void m(o0mm o0mmVar) {
        Objects.toString(o0mmVar);
        this.o0m = o0mmVar;
    }

    public final String m0() {
        double dO;
        int iN0;
        int iOon;
        String strOom;
        int iO;
        String str;
        String str2;
        String strOoo;
        JSONObject jSONObject = new JSONObject();
        try {
            boolean z = this.nn;
            boolean z2 = this.o00;
            if (this.no) {
                dO = this.oo0;
                iN0 = this.o0n;
                iO = o(this.oom);
                str = this.oon;
                str2 = this.om0;
                strOom = this.omo;
                iOon = this.omm;
            } else {
                dO = com.thinkup.core.common.ooo.o00.o(this.o0o);
                iN0 = this.o0o.n0();
                on0 on0VarN0o = this.o0o.n0o();
                int iO2 = o(this.o0o.mo());
                String str3 = (on0VarN0o == null || TextUtils.isEmpty(on0VarN0o.on)) ? "" : on0VarN0o.on;
                iOon = 0;
                if (on0VarN0o != null) {
                    if (TextUtils.isEmpty(on0VarN0o.ooo())) {
                        strOoo = "";
                    } else {
                        strOoo = on0VarN0o.ooo();
                        iOon = on0VarN0o.oon();
                    }
                    if (TextUtils.isEmpty(on0VarN0o.oom())) {
                        iO = iO2;
                        str = str3;
                        str2 = strOoo;
                        strOom = "";
                    } else {
                        String str4 = strOoo;
                        strOom = on0VarN0o.oom();
                        iO = iO2;
                        str = str3;
                        str2 = str4;
                    }
                } else {
                    strOom = "";
                    iO = iO2;
                    str = str3;
                    str2 = strOom;
                }
            }
            jSONObject.put("price", dO);
            jSONObject.put(oo, iN0);
            jSONObject.put("demandType", iO);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("tp_bid_id", str);
            }
            jSONObject.put("imp", z ? 1 : 0);
            jSONObject.put("click", z2 ? 1 : 0);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(mo, str2);
                jSONObject.put(mn, iOon);
            }
            if (!TextUtils.isEmpty(strOom)) {
                jSONObject.put(mm, strOom);
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public final double mm() {
        if (this.no) {
            return this.oo0;
        }
        o0mm o0mmVar = this.o0o;
        if (o0mmVar != null) {
            return com.thinkup.core.common.ooo.o00.o(o0mmVar);
        }
        return -1.0d;
    }

    public final int mn() {
        if (this.no) {
            return this.o0n;
        }
        o0mm o0mmVar = this.o0o;
        if (o0mmVar != null) {
            return o0mmVar.n0();
        }
        return 0;
    }

    public final synchronized JSONObject mo() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put(o, this.nm);
            jSONObject.put(m, this.nn);
            jSONObject.put(n, this.o00);
            o0mm o0mmVar = this.o0o;
            if (o0mmVar != null) {
                jSONObject.put("price", com.thinkup.core.common.ooo.o00.o(o0mmVar));
                jSONObject.put(oo, this.o0o.n0());
                jSONObject.put(om, this.o0o.oo0());
                jSONObject.put(on, this.o0o.mo());
                on0 on0VarN0o = this.o0o.n0o();
                if (on0VarN0o != null && !TextUtils.isEmpty(on0VarN0o.on)) {
                    jSONObject.put(m0, on0VarN0o.on);
                }
                if (on0VarN0o != null) {
                    if (!TextUtils.isEmpty(on0VarN0o.ooo())) {
                        jSONObject.put(mo, on0VarN0o.ooo());
                        jSONObject.put(mn, on0VarN0o.oon());
                    }
                    if (!TextUtils.isEmpty(on0VarN0o.oom())) {
                        jSONObject.put(mm, on0VarN0o.oom());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    public final String n() {
        return this.nm;
    }

    public final boolean n0() {
        if (this.no) {
            return this.ooo;
        }
        o0mm o0mmVar = this.o0o;
        if (o0mmVar != null) {
            return o0mmVar.oo0();
        }
        return false;
    }

    public final void o0() {
        this.nn = true;
    }

    public final boolean om() {
        return this.nn;
    }

    public final boolean on() {
        return this.o00;
    }

    public final void oo() {
        this.o00 = true;
    }

    public String toString() {
        String str;
        if (this.no) {
            str = ", priceInDisk=" + this.oo0 + ", networkFirmIdInDisk=" + this.o0n + ", winnerIsHBInDisk=" + this.ooo + ", adsListTypeInDisk=" + this.oom + ", tpBidIdInDisk=" + this.oon + ", pmpTypeStringInDisk=" + this.om0 + ", pmpOrderIdInDisk=" + this.omo + ", pmpPriorityInDisk=" + this.omm;
        } else {
            str = null;
        }
        StringBuilder sb = new StringBuilder("BiddingRecorder{fromLocalDisk=");
        sb.append(this.no);
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(", requestId=");
        sb.append(this.nm);
        sb.append(", hasShow=");
        sb.append(this.nn);
        sb.append(", hasClick=");
        sb.append(this.o00);
        sb.append(", loadedMaxPriceUgInMemory=");
        sb.append(this.o0o);
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    public final synchronized void o(o0mm o0mmVar) {
        Objects.toString(o0mmVar);
        this.o0o = o0mmVar;
    }

    public final synchronized o0mm m() {
        return this.o0m;
    }

    public final synchronized o0mm o() {
        return this.o0o;
    }

    public static omn o(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            omn omnVar = new omn(jSONObject.getString(o));
            omnVar.no = true;
            omnVar.nn = jSONObject.optBoolean(m);
            omnVar.o00 = jSONObject.optBoolean(n);
            omnVar.oo0 = jSONObject.optDouble("price", -1.0d);
            omnVar.o0n = jSONObject.optInt(oo);
            omnVar.ooo = jSONObject.optBoolean(om);
            omnVar.oom = jSONObject.optInt(on);
            omnVar.oon = jSONObject.optString(m0);
            omnVar.om0 = jSONObject.optString(mo, "");
            omnVar.omo = jSONObject.optString(mm, "");
            omnVar.omm = jSONObject.optInt(mn, 0);
            return omnVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
