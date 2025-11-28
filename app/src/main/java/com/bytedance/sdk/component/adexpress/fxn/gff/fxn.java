package com.bytedance.sdk.component.adexpress.fxn.gff;

import android.text.TextUtils;
import android.util.Pair;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class fxn {
    private String bh;
    private String fxn;
    private String gff;
    private List<C0153fxn> hm;
    private String kg;
    private kg rb;

    /* renamed from: sg, reason: collision with root package name */
    private Map<String, fxn> f19977sg = new ConcurrentHashMap();

    /* renamed from: com.bytedance.sdk.component.adexpress.fxn.gff.fxn$fxn, reason: collision with other inner class name */
    public static class C0153fxn {
        private String fxn;
        private int gff;
        private String kg;

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0153fxn)) {
                return super.equals(obj);
            }
            String str2 = this.fxn;
            if (str2 != null) {
                C0153fxn c0153fxn = (C0153fxn) obj;
                if (str2.equals(c0153fxn.fxn()) && (str = this.kg) != null && str.equals(c0153fxn.kg())) {
                    return true;
                }
            }
            return false;
        }

        public String fxn() {
            return this.fxn;
        }

        public int gff() {
            return this.gff;
        }

        public String kg() {
            return this.kg;
        }

        public void fxn(String str) {
            this.fxn = str;
        }

        public void kg(String str) {
            this.kg = str;
        }

        public void fxn(int i) {
            this.gff = i;
        }
    }

    public static class kg {
        private String fxn;
        private List<Pair<String, String>> gff;
        private String kg;

        public String fxn() {
            return this.fxn;
        }

        public void kg(String str) {
            this.kg = str;
        }

        public void fxn(String str) {
            this.fxn = str;
        }

        public List<Pair<String, String>> kg() {
            return this.gff;
        }

        public void fxn(List<Pair<String, String>> list) {
            this.gff = list;
        }
    }

    public List<C0153fxn> bh() {
        if (this.hm == null) {
            this.hm = new ArrayList();
        }
        return this.hm;
    }

    public Map<String, fxn> fxn() {
        return this.f19977sg;
    }

    public String gff() {
        return this.kg;
    }

    public String hie() {
        JSONObject jSONObjectJq;
        if (!tw() || (jSONObjectJq = jq()) == null) {
            return null;
        }
        return jSONObjectJq.toString();
    }

    public String hm() {
        return this.gff;
    }

    public JSONObject jq() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", kg());
            jSONObject.putOpt("version", gff());
            jSONObject.putOpt("main", hm());
            if (!TextUtils.isEmpty(this.bh)) {
                jSONObject.put("template_fetch_url", this.bh);
            }
            JSONArray jSONArray = new JSONArray();
            if (bh() != null) {
                for (C0153fxn c0153fxn : bh()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", c0153fxn.fxn());
                    jSONObject2.putOpt("md5", c0153fxn.kg());
                    jSONObject2.putOpt(AppLovinEventTypes.USER_COMPLETED_LEVEL, Integer.valueOf(c0153fxn.gff()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            if (!this.f19977sg.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                boolean z = false;
                for (String str : this.f19977sg.keySet()) {
                    fxn fxnVar = this.f19977sg.get(str);
                    if (fxnVar != null) {
                        jSONObject3.put(str, fxnVar.jq());
                        z = true;
                    }
                }
                if (z) {
                    jSONObject.put("engines", jSONObject3);
                }
            }
            kg kgVarRb = rb();
            if (kgVarRb != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", kgVarRb.fxn);
                jSONObject4.put("md5", kgVarRb.kg);
                JSONObject jSONObject5 = new JSONObject();
                List<Pair<String, String>> listKg = kgVarRb.kg();
                if (listKg != null) {
                    for (Pair<String, String> pair : listKg) {
                        jSONObject5.put((String) pair.first, pair.second);
                    }
                }
                jSONObject4.put("map", jSONObject5);
                jSONObject.putOpt("resources_archive", jSONObject4);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String kg() {
        return this.fxn;
    }

    public kg rb() {
        return this.rb;
    }

    public String sg() {
        return this.bh;
    }

    public boolean tw() {
        return (TextUtils.isEmpty(hm()) || TextUtils.isEmpty(gff()) || TextUtils.isEmpty(kg())) ? false : true;
    }

    public static fxn rb(String str) {
        if (str == null) {
            return null;
        }
        try {
            return fxn(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public void fxn(String str) {
        this.fxn = str;
    }

    public void gff(String str) {
        this.gff = str;
    }

    public void hm(String str) {
        this.bh = str;
    }

    public void kg(String str) {
        this.kg = str;
    }

    public void fxn(kg kgVar) {
        this.rb = kgVar;
    }

    public void fxn(List<C0153fxn> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.hm = list;
    }

    public static fxn fxn(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return null;
        }
        fxn fxnVar = new fxn();
        fxnVar.fxn(jSONObject.optString("name"));
        fxnVar.kg(jSONObject.optString("version"));
        fxnVar.gff(jSONObject.optString("main"));
        fxnVar.hm(jSONObject.optString("template_fetch_url", ""));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                C0153fxn c0153fxn = new C0153fxn();
                c0153fxn.fxn(jSONObjectOptJSONObject2.optString("url"));
                c0153fxn.kg(jSONObjectOptJSONObject2.optString("md5"));
                c0153fxn.fxn(jSONObjectOptJSONObject2.optInt(AppLovinEventTypes.USER_COMPLETED_LEVEL));
                arrayList.add(c0153fxn);
            }
        }
        fxnVar.fxn(arrayList);
        try {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("engines");
            if (jSONObjectOptJSONObject3 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    fxn fxnVarFxn = fxn(jSONObjectOptJSONObject3.optJSONObject(next));
                    if (fxnVarFxn != null) {
                        fxnVar.fxn().put(next, fxnVarFxn);
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        if (jSONObject.has("resources_archive") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            kg kgVar = new kg();
            kgVar.fxn(jSONObjectOptJSONObject.optString("url"));
            kgVar.kg(jSONObjectOptJSONObject.optString("md5"));
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("map");
            if (jSONObjectOptJSONObject4 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject4.keys();
                ArrayList arrayList2 = new ArrayList();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    arrayList2.add(new Pair<>(next2, jSONObjectOptJSONObject4.optString(next2)));
                }
                kgVar.fxn(arrayList2);
            }
            fxnVar.fxn(kgVar);
        }
        if (fxnVar.tw()) {
            return fxnVar;
        }
        return null;
    }
}
