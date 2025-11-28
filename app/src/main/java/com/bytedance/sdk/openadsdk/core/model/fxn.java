package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {
    private uhw bh;
    private String dgx;
    private String fxn;
    private String gff;
    private iwp hie;
    private int jq;
    private int kg;
    private jz mvp;
    private jz rb;
    private List<jz> hm = new ArrayList();

    /* renamed from: sg, reason: collision with root package name */
    private JSONObject f20135sg = new JSONObject();
    private volatile boolean tw = false;

    public jz bh() {
        if (this.hm.size() > 0) {
            return this.hm.get(0);
        }
        return null;
    }

    public jz ckl() {
        return this.rb;
    }

    public jz dgx() {
        return this.mvp;
    }

    public JSONObject fxn() {
        return this.f20135sg;
    }

    public int gff() {
        return this.kg;
    }

    public boolean hie() {
        return this.jq == 1;
    }

    public List<jz> hm() {
        return this.hm;
    }

    public void jq() {
        this.tw = false;
    }

    public String kg() {
        jz jzVarBh = bh();
        return jzVarBh != null ? jzVarBh.etc() : "";
    }

    public uhw mvp() {
        return this.bh;
    }

    public boolean rb() {
        List<jz> list = this.hm;
        return list != null && list.size() > 0;
    }

    @Nullable
    public JSONObject rlu() {
        try {
            JSONObject jSONObject = new JSONObject();
            iwp iwpVarSg = sg();
            if (iwpVarSg != null) {
                jSONObject.put("loop_config", iwpVarSg.dgx());
            }
            uhw uhwVarMvp = mvp();
            if (uhwVarMvp != null) {
                jSONObject.put("multi_ad_config", uhwVarMvp.rmu());
            }
            List<jz> list = this.hm;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.hm.size(); i++) {
                    jSONArray.put(this.hm.get(i).jf());
                }
                jSONObject.put("creatives", jSONArray);
            }
            jSONObject.put("multi_ad_style", this.jq);
            jSONObject.put("request_id", this.fxn);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.fxn("AdInfo", "toJsonObj: ", th);
            return null;
        }
    }

    public iwp sg() {
        return this.hie;
    }

    public boolean tw() {
        return this.tw;
    }

    public String zu() {
        return this.dgx;
    }

    public void fxn(JSONObject jSONObject) {
        this.f20135sg = jSONObject;
    }

    public void gff(String str) {
        this.dgx = str;
    }

    public void fxn(String str) {
        this.fxn = str;
    }

    public void fxn(int i) {
        this.kg = i;
    }

    public void kg(String str) {
        this.gff = str;
    }

    public void fxn(jz jzVar) {
        this.hm.add(jzVar);
        if (this.mvp == null) {
            this.mvp = jzVar;
        }
    }

    public void kg(int i) {
        this.jq = i;
    }

    public static fxn kg(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            fxn fxnVar = new fxn();
            fxnVar.fxn(iwp.fxn(jSONObject.optJSONObject("loop_config")));
            fxnVar.kg(jSONObject.optInt("multi_ad_style", 0));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    jz jzVarFxn = com.bytedance.sdk.openadsdk.core.kg.fxn(jSONArrayOptJSONArray.optJSONObject(i), null, null, fxnVar, i);
                    if (jzVarFxn != null) {
                        arrayList.add(jzVarFxn);
                    }
                }
                fxnVar.fxn(arrayList);
            }
            fxnVar.fxn(jSONObject.optString("request_id", ""));
            String strOptString = jSONObject.optString("multi_ad_config");
            if (!TextUtils.isEmpty(strOptString)) {
                fxnVar.fxn(uhw.fxn(strOptString));
            }
            return fxnVar;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.fxn("AdInfo", "fromJson: ", th);
            return null;
        }
    }

    public void fxn(List<jz> list) {
        this.hm = list;
        if (list.isEmpty()) {
            return;
        }
        this.mvp = list.get(0);
    }

    public static Map<String, jz> fxn(fxn fxnVar) {
        if (fxnVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (jz jzVar : fxnVar.hm()) {
            if (!TextUtils.isEmpty(jzVar.wh())) {
                map.put(jzVar.wh(), jzVar);
            }
        }
        if (map.size() != 0) {
            return map;
        }
        return null;
    }

    public void fxn(iwp iwpVar) {
        this.hie = iwpVar;
    }

    public void fxn(uhw uhwVar) {
        this.bh = uhwVar;
    }

    public void kg(jz jzVar) {
        this.rb = jzVar;
    }
}
