package com.bytedance.sdk.component.adexpress.dynamic.hm;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class tw {
    private float bh;
    private tw dgx;
    private String fxn;
    private float gff;
    private List<tw> hie;
    private float hm;
    private rb jq;
    private float kg;
    private List<List<tw>> mvp;
    private float rb;
    private String rlu;

    /* renamed from: sg, reason: collision with root package name */
    private float f19974sg;
    private float tw;
    private boolean zu;
    private Map<String, String> ckl = new HashMap();
    private Map<Integer, String> xdg = new HashMap();

    public float bh() {
        return this.kg;
    }

    public boolean bx() {
        return this.jq.rb().gs() < 0 || this.jq.rb().fa() < 0 || this.jq.rb().ig() < 0 || this.jq.rb().mcr() < 0;
    }

    public float ckl() {
        bh bhVarRb = this.jq.rb();
        return rlu() + bhVarRb.ckl() + bhVarRb.xdg() + (bhVarRb.mvp() * 2.0f);
    }

    public List<tw> dgx() {
        return this.hie;
    }

    public Map<String, String> dx() {
        return this.ckl;
    }

    public String fxn() {
        return this.rlu;
    }

    public String gff() {
        return this.fxn;
    }

    public rb hie() {
        return this.jq;
    }

    public float hm() {
        return this.hm;
    }

    public boolean iwp() {
        return TextUtils.equals(this.jq.rb().zn(), "flex");
    }

    public boolean je() {
        List<tw> list = this.hie;
        return list == null || list.size() <= 0;
    }

    public float jq() {
        return this.f19974sg;
    }

    public String jz() {
        return this.jq.rb().jz();
    }

    public Map<Integer, String> kg() {
        return this.xdg;
    }

    public tw mvp() {
        return this.dgx;
    }

    public float rb() {
        return this.rb;
    }

    public int rlu() {
        bh bhVarRb = this.jq.rb();
        return bhVarRb.pjf() + bhVarRb.xtn();
    }

    public List<List<tw>> rmu() {
        return this.mvp;
    }

    public float sg() {
        return this.gff;
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.fxn + "', x=" + this.kg + ", y=" + this.gff + ", width=" + this.bh + ", height=" + this.f19974sg + ", remainWidth=" + this.tw + ", rootBrick=" + this.jq + ", childrenBrickUnits=" + this.hie + AbstractJsonLexerKt.END_OBJ;
    }

    public float tw() {
        return this.bh;
    }

    public boolean ud() {
        return this.zu;
    }

    public void ums() {
        List<List<tw>> list = this.mvp;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (List<tw> list2 : this.mvp) {
            if (list2 != null && list2.size() > 0) {
                arrayList.add(list2);
            }
        }
        this.mvp = arrayList;
    }

    public float xdg() {
        bh bhVarRb = this.jq.rb();
        return zu() + bhVarRb.rmu() + bhVarRb.zu() + (bhVarRb.mvp() * 2.0f);
    }

    public int zu() {
        bh bhVarRb = this.jq.rb();
        return bhVarRb.deg() + bhVarRb.np();
    }

    public void bh(float f) {
        this.f19974sg = f;
    }

    public void fxn(String str) {
        this.rlu = str;
    }

    public void gff(float f) {
        this.kg = f;
    }

    public void hm(float f) {
        this.gff = f;
    }

    public void kg(String str) {
        this.fxn = str;
    }

    public void rb(float f) {
        this.bh = f;
    }

    public void sg(float f) {
        this.tw = f;
    }

    public void fxn(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    this.xdg.put(Integer.valueOf(jSONObjectOptJSONObject.optInt("id")), jSONObjectOptJSONObject.optString("value"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void gff(String str) {
        this.jq.rb().bh(str);
    }

    public void kg(float f) {
        this.rb = f;
    }

    public void kg(List<List<tw>> list) {
        this.mvp = list;
    }

    public void fxn(float f) {
        this.hm = f;
    }

    public void fxn(rb rbVar) {
        this.jq = rbVar;
    }

    public void fxn(List<tw> list) {
        this.hie = list;
    }

    public void fxn(tw twVar) {
        this.dgx = twVar;
    }

    public void fxn(boolean z) {
        this.zu = z;
    }

    public void fxn(String str, String str2) {
        this.ckl.put(str, str2);
    }

    public String fxn(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.jq.kg());
        sb.append(":");
        sb.append(this.fxn);
        if (this.jq.rb() != null) {
            sb.append(":");
            sb.append(this.jq.rb().op());
        }
        sb.append(":");
        sb.append(i);
        return sb.toString();
    }
}
