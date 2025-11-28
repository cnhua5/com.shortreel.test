package com.thinkup.expressad.videocommon.n;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o {
    private String m;
    private String o;

    private o(String str, String str2) {
        this.o = str;
        this.m = str2;
    }

    private String m() {
        return this.m;
    }

    private String o() {
        return this.o;
    }

    private void m(String str) {
        this.m = str;
    }

    private void o(String str) {
        this.o = str;
    }

    public static o o(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return new o(jSONObject.optString(com.thinkup.expressad.videocommon.oo.m.ooo), jSONObject.optString("placementId"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
