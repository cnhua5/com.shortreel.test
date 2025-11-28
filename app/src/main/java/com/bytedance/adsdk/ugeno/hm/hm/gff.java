package com.bytedance.adsdk.ugeno.hm.hm;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.hm.bh;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class gff {
    protected String bh;
    protected com.bytedance.adsdk.ugeno.hm.dgx fxn;
    protected com.bytedance.adsdk.ugeno.hm.bh gff;
    protected Context hie;
    protected bh.fxn hm;
    protected String jq;
    protected com.bytedance.adsdk.ugeno.kg.gff kg;
    protected Map<String, String> rb;

    /* renamed from: sg */
    protected String f19927sg;
    protected String tw;

    public static class fxn {
        public static gff fxn(Context context, com.bytedance.adsdk.ugeno.kg.gff gffVar, JSONObject jSONObject, JSONObject jSONObject2) {
            com.bytedance.adsdk.ugeno.hm.bh bhVarFxn;
            bh.fxn fxnVarFxn;
            if (gffVar == null || jSONObject == null || (bhVarFxn = com.bytedance.adsdk.ugeno.hm.bh.fxn(jSONObject, jSONObject2)) == null || (fxnVarFxn = bhVarFxn.fxn()) == null) {
                return null;
            }
            String strFxn = fxnVarFxn.fxn();
            if (TextUtils.equals(strFxn, "custom")) {
                hm hmVar = new hm(context);
                hmVar.fxn(gffVar);
                hmVar.fxn(bhVarFxn);
                hmVar.gff();
                return hmVar;
            }
            com.bytedance.adsdk.ugeno.hm.sg sgVarFxn = (TextUtils.isEmpty(strFxn) || TextUtils.equals(strFxn, "global")) ? com.bytedance.adsdk.ugeno.hm.hie.fxn(fxnVarFxn.kg()) : com.bytedance.adsdk.ugeno.hm.hie.fxn(fxnVarFxn.rb());
            if (sgVarFxn == null) {
                return null;
            }
            gff gffVarFxn = sgVarFxn.fxn(context);
            gffVarFxn.fxn(gffVar);
            gffVarFxn.fxn(bhVarFxn);
            gffVarFxn.gff();
            return gffVarFxn;
        }
    }

    public gff(Context context) {
        this.hie = context;
    }

    public com.bytedance.adsdk.ugeno.hm.bh bh() {
        return this.gff;
    }

    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        this.kg = gffVar;
    }

    public abstract boolean fxn(Object... objArr);

    public void gff() {
        this.hm = this.gff.fxn();
        com.bytedance.adsdk.ugeno.hm.bh bhVar = this.gff;
        if (bhVar == null) {
            return;
        }
        bh.fxn fxnVarFxn = bhVar.fxn();
        this.hm = fxnVarFxn;
        if (fxnVarFxn == null) {
            return;
        }
        this.rb = fxnVarFxn.gff();
        this.bh = this.hm.kg();
        this.f19927sg = this.hm.fxn();
        this.tw = this.hm.hm();
        this.jq = this.hm.rb();
    }

    public String hm() {
        return this.bh;
    }

    public String rb() {
        return this.tw;
    }

    public void fxn(com.bytedance.adsdk.ugeno.hm.bh bhVar) {
        this.gff = bhVar;
    }

    public void fxn(com.bytedance.adsdk.ugeno.hm.dgx dgxVar) {
        this.fxn = dgxVar;
    }
}
