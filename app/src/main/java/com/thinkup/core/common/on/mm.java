package com.thinkup.core.common.on;

import com.thinkup.core.common.o0.o;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class mm {
    private static final int o = 10;
    private int m;
    private long m0;
    private int n;
    private int o0;
    private int om;
    private int on;
    private long oo;

    public interface o {
        public static final int m = 2;
        public static final int n = 3;
        public static final int o = 1;
    }

    private mm() {
    }

    public static mm o(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return null;
        }
        long jOptLong = jSONObject.optLong("req_pacing");
        if (jOptLong <= 0) {
            return null;
        }
        mm mmVar = new mm();
        int iOptInt = jSONObject.optInt("id");
        if (iOptInt == 1) {
            mmVar.n = jSONObject.optInt("req_no_fill_nc");
        } else if (iOptInt == 2) {
            mmVar.o0 = jSONObject.optInt("req_no_fill_s");
            mmVar.oo = jSONObject.optLong("req_no_fill_sgt");
        } else {
            if (iOptInt != 3) {
                return null;
            }
            mmVar.om = jSONObject.optInt("req_no_fill_sr");
            mmVar.oo = jSONObject.optLong("req_no_fill_sgt");
            mmVar.on = jSONObject.optInt(o.C0542o.nm, 10);
        }
        mmVar.m = iOptInt;
        mmVar.m0 = jOptLong;
        if (mmVar.n > 0 || mmVar.o0 > 0 || mmVar.oo > 0 || mmVar.om > 0 || jOptLong > 0) {
            return mmVar;
        }
        return null;
    }

    public final int m() {
        return this.n;
    }

    public final int n() {
        return this.o0;
    }

    public final long o0() {
        return this.oo;
    }

    public final long om() {
        return this.m0;
    }

    public final int on() {
        return this.on;
    }

    public final int oo() {
        return this.om;
    }

    public final String toString() {
        return "AdSourceFltRuleEntity{id=" + this.m + ", reqNoFillNc=" + this.n + ", reqNoFillS=" + this.o0 + ", reqNoFillSgtTime=" + this.oo + ", reqNoFillSr=" + this.om + ", reqPacingTime=" + this.m0 + AbstractJsonLexerKt.END_OBJ;
    }

    private void m(int i) {
        this.n = i;
    }

    private void n(int i) {
        this.o0 = i;
    }

    private void o0(int i) {
        this.om = i;
    }

    private void oo(int i) {
        this.on = i;
    }

    private void m(long j) {
        this.m0 = j;
    }

    public final int o() {
        return this.m;
    }

    private void o(int i) {
        this.m = i;
    }

    private void o(long j) {
        this.oo = j;
    }
}
