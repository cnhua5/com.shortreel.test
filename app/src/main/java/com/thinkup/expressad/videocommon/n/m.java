package com.thinkup.expressad.videocommon.n;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m {
    private int m;
    private o n;
    private int o;

    public m(int i, int i2, o oVar) {
        this.o = i;
        this.m = i2;
        this.n = oVar;
    }

    private o n() {
        return this.n;
    }

    public final int m() {
        return this.m;
    }

    public final int o() {
        return this.o;
    }

    private void m(int i) {
        this.m = i;
    }

    private void o(int i) {
        this.o = i;
    }

    private void o(o oVar) {
        this.n = oVar;
    }

    public static List<m> o(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    int iOptInt = jSONObjectOptJSONObject.optInt("id");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("timeout");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("params");
                    arrayList.add(new m(iOptInt, iOptInt2, jSONObjectOptJSONObject2 != null ? o.o(jSONObjectOptJSONObject2) : null));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return arrayList;
        }
        return null;
    }
}
