package com.bytedance.adsdk.ugeno.hm;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class bh {
    private fxn fxn;
    private List<fxn> kg;

    public static class fxn {
        private Map<String, Object> bh;
        private String fxn;
        private String gff = "global";
        private String hm;
        private String kg;
        private Map<String, String> rb;

        public String fxn() {
            return this.gff;
        }

        public Map<String, String> gff() {
            return this.rb;
        }

        public String hm() {
            return this.fxn;
        }

        public String kg() {
            return this.hm;
        }

        public String rb() {
            return this.kg;
        }

        public String toString() {
            return "Action{scheme='" + this.gff + "', name='" + this.hm + "', params=" + this.rb + ", host='" + this.kg + "', origin='" + this.fxn + "', extra=" + this.bh + AbstractJsonLexerKt.END_OBJ;
        }

        public void fxn(String str) {
            this.gff = str;
        }

        public void gff(String str) {
            this.fxn = str;
        }

        public void hm(String str) {
            this.kg = str;
        }

        public void kg(String str) {
            this.hm = str;
        }

        public void fxn(Map<String, String> map) {
            this.rb = map;
        }

        public void kg(Map<String, Object> map) {
            this.bh = map;
        }
    }

    public fxn fxn() {
        return this.fxn;
    }

    public List<fxn> kg() {
        return this.kg;
    }

    public static bh fxn(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        bh bhVar = new bh();
        String strOptString = jSONObject.optString("on");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("handlers");
        bhVar.fxn = mvp.fxn(strOptString, jSONObject2);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            fxn fxnVarFxn = mvp.fxn(jSONArrayOptJSONArray.optString(i), jSONObject2);
            if (fxnVarFxn != null) {
                arrayList.add(fxnVarFxn);
            }
        }
        bhVar.kg = arrayList;
        return bhVar;
    }
}
