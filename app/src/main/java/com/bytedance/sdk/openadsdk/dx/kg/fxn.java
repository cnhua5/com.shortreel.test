package com.bytedance.sdk.openadsdk.dx.kg;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {
    private String fxn;
    private List<C0211fxn> gff;
    private List<C0211fxn> kg;

    /* renamed from: com.bytedance.sdk.openadsdk.dx.kg.fxn$fxn, reason: collision with other inner class name */
    public static class C0211fxn {
        private String fxn;
        private int gff;
        private String kg;

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0211fxn)) {
                return super.equals(obj);
            }
            String str2 = this.fxn;
            if (str2 != null) {
                C0211fxn c0211fxn = (C0211fxn) obj;
                if (str2.equals(c0211fxn.fxn) && (str = this.kg) != null && str.equals(c0211fxn.kg)) {
                    return true;
                }
            }
            return false;
        }

        public static C0211fxn fxn(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0211fxn c0211fxn = new C0211fxn();
            c0211fxn.fxn = jSONObject.optString("url");
            c0211fxn.kg = jSONObject.optString("md5");
            c0211fxn.gff = jSONObject.optInt("type");
            return c0211fxn;
        }

        public String fxn() {
            return this.fxn;
        }
    }

    public void fxn(String str) {
        this.fxn = str;
    }

    public List<C0211fxn> gff() {
        return this.gff;
    }

    public void kg(List<C0211fxn> list) {
        this.gff = list;
    }

    public void fxn(List<C0211fxn> list) {
        this.kg = list;
    }

    public List<C0211fxn> kg() {
        return this.kg;
    }

    public static fxn kg(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            fxn fxnVar = new fxn();
            fxnVar.fxn(jSONObject.optString("version"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    C0211fxn c0211fxnFxn = C0211fxn.fxn(jSONArrayOptJSONArray.optJSONObject(i));
                    if (c0211fxnFxn != null) {
                        if (c0211fxnFxn.gff != 1) {
                            if (c0211fxnFxn.gff == 2 && arrayList2.size() < 10) {
                                arrayList2.add(c0211fxnFxn);
                            }
                        } else {
                            arrayList.add(c0211fxnFxn);
                        }
                    }
                }
            }
            fxnVar.fxn(arrayList);
            fxnVar.kg(arrayList2);
            return fxnVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String fxn() {
        return this.fxn;
    }
}
