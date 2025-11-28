package com.thinkup.core.common.on;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class mmo {
    public static final String m0 = "business_type";
    public static final int mm = 1001;
    public static final int mo = 1000;
    public int m;
    public String n;
    public String o;
    public String o0;
    public long om;
    public String on;
    public String oo;

    public static String o(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m0, i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }

    public final String o() {
        return this.o0 + "--extra: " + this.on + "--requestType: " + this.m + "--content:" + this.oo;
    }
}
