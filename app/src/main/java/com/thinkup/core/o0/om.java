package com.thinkup.core.o0;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class om {
    private String m0;
    private int[] on;
    private int o = 1;
    private int m = 0;
    private int n = 3;
    private int o0 = 1;
    private double oo = 2.0d;
    private int om = 3;

    public final int m() {
        return this.m;
    }

    public final String m0() {
        return this.m0;
    }

    public final int n() {
        return this.n;
    }

    public final int o() {
        return this.o;
    }

    public final int o0() {
        return this.o0;
    }

    public final int om() {
        return this.om;
    }

    public final int[] on() {
        return this.on;
    }

    public final double oo() {
        return this.oo;
    }

    public final String toString() {
        return "DynamicWaterfallStrategy{limitSegmentSwitch=" + this.o + ", latestDay=" + this.m + ", maxCollectCount=" + this.n + ", minCollectCount=" + this.o0 + ", premiumRate=" + this.oo + ", premiumLevel=" + this.om + AbstractJsonLexerKt.END_OBJ;
    }

    public static om o(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            om omVar = new om();
            omVar.o = jSONObject.optInt("limit_sw", 1);
            omVar.m = jSONObject.optInt("latest_day", 0);
            omVar.n = jSONObject.optInt("max_n", 3);
            omVar.o0 = jSONObject.optInt("min_m", 1);
            omVar.oo = jSONObject.optDouble("premium_rate", 2.0d);
            omVar.om = jSONObject.optInt("premium_level", 3);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("not_filter_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                omVar.m0 = jSONArrayOptJSONArray.toString();
                omVar.on = new int[jSONArrayOptJSONArray.length()];
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    omVar.on[i] = jSONArrayOptJSONArray.optInt(i);
                }
            }
            return omVar;
        } catch (Throwable unused) {
            return null;
        }
    }
}
