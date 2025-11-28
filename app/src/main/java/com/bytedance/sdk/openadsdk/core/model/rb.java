package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rb {
    private ArrayList<fxn> fxn;
    private hm kg;

    public static class fxn {
        private final String fxn;
        private com.bytedance.sdk.openadsdk.core.mvp.hm gff;
        private Set<com.bytedance.sdk.openadsdk.core.mvp.hie> hm;
        private final String kg;

        public fxn(JSONObject jSONObject) {
            this.fxn = jSONObject.optString("vast_url");
            this.kg = jSONObject.optString("vast_content");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("videoTrackers");
            if (jSONObjectOptJSONObject != null) {
                com.bytedance.sdk.openadsdk.core.mvp.hm hmVar = new com.bytedance.sdk.openadsdk.core.mvp.hm();
                this.gff = hmVar;
                hmVar.fxn(jSONObjectOptJSONObject);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("viewabilityVendor");
            if (jSONArrayOptJSONArray != null) {
                this.hm = com.bytedance.sdk.openadsdk.core.mvp.hie.fxn(jSONArrayOptJSONArray);
            }
        }

        public com.bytedance.sdk.openadsdk.core.mvp.hm fxn() {
            return this.gff;
        }

        public String gff() {
            return this.fxn;
        }

        public String hm() {
            return this.kg;
        }

        public Set<com.bytedance.sdk.openadsdk.core.mvp.hie> kg() {
            return this.hm;
        }

        public JSONObject rb() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("vast_url", this.fxn);
            jSONObject.put("vast_content", this.kg);
            com.bytedance.sdk.openadsdk.core.mvp.hm hmVar = this.gff;
            if (hmVar != null) {
                jSONObject.put("videoTrackers", hmVar.fxn());
            }
            if (this.hm != null) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.mvp.hie hieVar : this.hm) {
                    if (hieVar != null) {
                        jSONArray.put(hieVar.hm());
                    }
                }
                jSONObject.put("viewabilityVendor", jSONArray);
            }
            return jSONObject;
        }

        public void fxn(com.bytedance.sdk.openadsdk.core.mvp.hm hmVar) {
            this.gff = hmVar;
        }

        public void fxn(Set<com.bytedance.sdk.openadsdk.core.mvp.hie> set) {
            this.hm = set;
        }
    }

    public rb(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            fxn fxnVar = new fxn(jSONArray.optJSONObject(i));
            if (this.fxn == null) {
                this.fxn = new ArrayList<>();
            }
            this.fxn.add(fxnVar);
        }
    }

    public static boolean fxn(jz jzVar) {
        if (jzVar == null || jzVar.ke()) {
            return false;
        }
        int iMd = jzVar.md();
        int iPfi = jzVar.pfi();
        return (iMd == 3 || iMd == 7 || iMd == 8) && (iPfi == 5 || iPfi == 15 || iPfi == 50);
    }

    @Nullable
    public hm gff() {
        if (this.kg == null) {
            this.kg = new hm();
            ArrayList<fxn> arrayList = this.fxn;
            if (arrayList != null) {
                Iterator<fxn> it = arrayList.iterator();
                while (it.hasNext()) {
                    fxn next = it.next();
                    com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn = next.fxn();
                    Set<com.bytedance.sdk.openadsdk.core.mvp.hie> setKg = next.kg();
                    if (hmVarFxn != null) {
                        this.kg.fxn().fxn(hmVarFxn);
                    }
                    if (setKg != null) {
                        this.kg.kg().addAll(setKg);
                    }
                }
            }
        }
        return this.kg;
    }

    public boolean hm() {
        ArrayList<fxn> arrayList = this.fxn;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public JSONArray kg() {
        JSONArray jSONArray = new JSONArray();
        ArrayList<fxn> arrayList = this.fxn;
        if (arrayList != null) {
            try {
                Iterator<fxn> it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().rb());
                }
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }

    public ArrayList<fxn> fxn() {
        return this.fxn;
    }
}
