package com.bytedance.adsdk.ugeno.core;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class sg {
    private JSONObject bh;
    private JSONObject fxn;
    private String gff;
    private JSONObject hm;
    private float jq;
    private JSONObject kg;
    private String rb;

    /* renamed from: sg, reason: collision with root package name */
    private boolean f19917sg;
    private float tw;

    public static class fxn {
        private fxn bh;
        private String fxn;
        private JSONObject gff;
        private boolean hie;
        private JSONObject hm;
        private boolean jq;
        private String kg;
        private LinkedList<fxn> rb;

        /* renamed from: sg, reason: collision with root package name */
        private String f19918sg;
        private String tw;

        public JSONObject bh() {
            return this.hm;
        }

        public List<fxn> rb() {
            return this.rb;
        }

        public String toString() {
            return "UGNode{id='" + this.fxn + "', name='" + this.kg + '\'' + AbstractJsonLexerKt.END_OBJ;
        }

        public JSONObject hm() {
            return this.gff;
        }

        public String gff() {
            return this.kg;
        }

        public String kg() {
            return this.f19918sg;
        }

        public String fxn() {
            return this.fxn;
        }

        public void kg(boolean z) {
            this.hie = z;
        }

        public void fxn(String str) {
            this.kg = str;
        }

        public void kg(fxn fxnVar) {
            if (this.rb == null) {
                this.rb = new LinkedList<>();
            }
            this.rb.addLast(fxnVar);
        }

        public void fxn(boolean z) {
            this.jq = z;
        }

        public void fxn(fxn fxnVar) {
            if (this.rb == null) {
                this.rb = new LinkedList<>();
            }
            this.rb.add(fxnVar);
        }

        public void fxn(int i, fxn fxnVar) {
            if (this.rb == null) {
                this.rb = new LinkedList<>();
            }
            this.rb.add(i, fxnVar);
        }
    }

    public sg(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, null);
    }

    private fxn rb() throws JSONException {
        if (!hm()) {
            return fxn(this.fxn, (fxn) null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("flexDirection", "row");
            jSONObject.put("justifyContent", "flex_start");
            jSONObject.put("alignItems", "flex_start");
            jSONObject.put("clickable", false);
            jSONObject.put("width", "match_parent");
            jSONObject.put("height", "wrap_content");
            float f = this.tw;
            if (f > 0.0f) {
                jSONObject.put("width", f);
            }
            float f2 = this.jq;
            if (f2 > 0.0f) {
                jSONObject.put("height", f2);
            }
            String strOptString = this.hm.optString("xSize");
            if (!TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (jSONObject2.optInt("width") > 0) {
                    jSONObject.put("width", jSONObject2.optInt("width"));
                }
                if (jSONObject2.optInt("height") > 0) {
                    jSONObject.put("height", jSONObject2.optInt("height"));
                }
            }
        } catch (JSONException unused) {
        }
        fxn fxnVar = new fxn();
        fxnVar.kg = "View";
        fxnVar.fxn = "virtualNode";
        fxnVar.gff = jSONObject;
        fxnVar.bh = null;
        fxnVar.f19918sg = this.gff;
        fxnVar.tw = this.rb;
        fxnVar.fxn(fxn(this.fxn, fxnVar));
        return fxnVar;
    }

    public fxn fxn() {
        return rb();
    }

    public List<fxn> gff() throws JSONException {
        if (this.kg == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = this.kg.keys();
        while (itKeys.hasNext()) {
            fxn fxnVarFxn = fxn(this.kg.optJSONObject(itKeys.next()), (fxn) null);
            if (fxnVarFxn != null) {
                arrayList.add(fxnVarFxn);
            }
        }
        return arrayList;
    }

    public boolean hm() {
        return this.f19917sg;
    }

    public String kg() {
        return this.gff;
    }

    public sg(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject != null) {
            if (jSONObject.has("body")) {
                this.fxn = jSONObject.optJSONObject("body");
            } else {
                this.fxn = jSONObject.optJSONObject("main_template");
            }
            this.kg = jSONObject.optJSONObject("sub_templates");
            JSONObject jSONObjectOptJSONObject = jSONObject.has(Constants.REFERRER_API_META) ? jSONObject.optJSONObject(Constants.REFERRER_API_META) : jSONObject.optJSONObject("template_info");
            if (jSONObjectOptJSONObject != null) {
                if (jSONObject.has("body")) {
                    this.f19917sg = true;
                    String strOptString = jSONObjectOptJSONObject.optString("version");
                    this.gff = strOptString;
                    if (TextUtils.isEmpty(strOptString)) {
                        this.gff = "3.0";
                    }
                } else {
                    this.gff = jSONObjectOptJSONObject.optString("sdk_version");
                }
                if (jSONObjectOptJSONObject.has("adType")) {
                    this.rb = jSONObjectOptJSONObject.optString("adType");
                }
            } else if (jSONObject.has("body")) {
                this.gff = "3.0";
                this.f19917sg = true;
            }
            this.hm = jSONObject2;
            this.bh = jSONObject3;
        }
    }

    public static boolean hm(fxn fxnVar) {
        return (fxnVar == null || fxnVar.gff == null) ? false : true;
    }

    public void fxn(float f, float f2) {
        this.tw = f;
        this.jq = f2;
    }

    public boolean kg(fxn fxnVar) {
        JSONObject jSONObjectHm;
        if (fxnVar == null || (jSONObjectHm = fxnVar.hm()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectHm.optString("height"), "match_parent");
    }

    private fxn fxn(JSONObject jSONObject, fxn fxnVar) throws JSONException {
        String strOptString;
        String strOptString2;
        fxn fxnVarFxn;
        if (jSONObject == null) {
            return null;
        }
        if (jSONObject.has("type")) {
            strOptString = jSONObject.optString("type");
        } else {
            strOptString = jSONObject.optString("name");
        }
        String strOptString3 = jSONObject.optString("id");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.equals(next, "children")) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
        fxn fxnVar2 = new fxn();
        fxnVar2.fxn = strOptString3;
        if (!this.f19917sg || !TextUtils.equals("Video", strOptString)) {
            fxnVar2.kg = strOptString;
        } else {
            fxnVar2.kg = strOptString + "V3";
        }
        fxnVar2.gff = jSONObject2;
        fxnVar2.bh = fxnVar;
        fxnVar2.f19918sg = this.gff;
        fxnVar2.tw = this.rb;
        if (jSONObject2.has("i18n")) {
            fxnVar2.hm = jSONObject2.optJSONObject("i18n");
        }
        if (TextUtils.equals(strOptString, "CustomComponent")) {
            fxn(jSONObject, fxnVar2.gff);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int i = 0;
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObject.has("type")) {
                    strOptString2 = jSONObject.optString("type");
                } else {
                    strOptString2 = jSONObject.optString("name");
                }
                String strFxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObjectOptJSONObject.optString("id"), this.hm);
                if (TextUtils.equals(strOptString2, "Template")) {
                    JSONObject jSONObject3 = this.kg;
                    if (jSONObject3 != null) {
                        jSONObjectOptJSONObject = jSONObject3.optJSONObject(strFxn);
                        fxnVarFxn = fxn(jSONObjectOptJSONObject, fxnVar2);
                    } else {
                        fxnVarFxn = null;
                    }
                } else {
                    fxnVarFxn = fxn(jSONObjectOptJSONObject, fxnVar2);
                }
                if (fxnVarFxn != null) {
                    fxnVarFxn.kg(kg(fxnVarFxn));
                    fxnVarFxn.fxn(fxn(fxnVarFxn));
                }
                if (gff(fxnVarFxn)) {
                    i++;
                    fxnVar2.kg(fxnVarFxn);
                } else if (fxnVarFxn != null) {
                    fxnVar2.fxn(i2 - i, fxnVarFxn);
                }
            }
        }
        return fxnVar2;
    }

    public boolean gff(fxn fxnVar) {
        JSONObject jSONObjectHm;
        if (fxnVar == null || (jSONObjectHm = fxnVar.hm()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectHm.optString(m.nom), "absolute");
    }

    public boolean fxn(fxn fxnVar) {
        JSONObject jSONObjectHm;
        if (fxnVar == null || (jSONObjectHm = fxnVar.hm()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectHm.optString("width"), "match_parent");
    }

    private void fxn(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (this.bh == null || jSONObject2 == null) {
            return;
        }
        try {
            String strOptString = this.bh.optString(jSONObject2.optString("targetId"));
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(strOptString);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("targetProps");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (TextUtils.equals(next, "events") && jSONObject3.has("events")) {
                        if (objOpt instanceof JSONArray) {
                            com.bytedance.adsdk.ugeno.sg.kg.fxn(jSONObject3.optJSONArray("events"), (JSONArray) objOpt);
                        }
                    } else {
                        jSONObject3.put(next, objOpt);
                    }
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                jSONArrayOptJSONArray.put(jSONObject3);
                if (jSONObject.has("children")) {
                    return;
                }
                jSONObject.put("children", jSONArrayOptJSONArray);
            }
        } catch (JSONException unused) {
        }
    }
}
